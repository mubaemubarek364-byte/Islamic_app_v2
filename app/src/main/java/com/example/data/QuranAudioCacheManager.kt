package com.example.data

import android.content.Context
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.ConcurrentHashMap

/**
 * Durable on-device MP3 cache and download manager for offline Quran recitation.
 * Stores files in filesDir/quran_audio/{reciterId}/{001..114}.mp3 so they survive
 * restarts and are never evicted by Android's temporary cache cleaner.
 */
object QuranAudioCacheManager {

    private const val MIN_VALID_MP3_BYTES = 10_240L
    private const val ROOT_DIR_NAME = "quran_audio"

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val activeJobs = ConcurrentHashMap<String, Job>()
    private val downloadSemaphore = Semaphore(2)

    private val _downloadedKeys = MutableStateFlow<Set<String>>(emptySet())
    val downloadedKeys: StateFlow<Set<String>> = _downloadedKeys.asStateFlow()

    private val _downloadProgress = MutableStateFlow<Map<String, Int>>(emptyMap())
    val downloadProgress: StateFlow<Map<String, Int>> = _downloadProgress.asStateFlow()

    private val _storageBytesByReciter = MutableStateFlow<Map<String, Long>>(emptyMap())
    val storageBytesByReciter: StateFlow<Map<String, Long>> = _storageBytesByReciter.asStateFlow()

    private val _bundledSurahs = MutableStateFlow<Set<Int>>(emptySet())
    val bundledSurahs: StateFlow<Set<Int>> = _bundledSurahs.asStateFlow()

    @Volatile
    private var initialized = false

    fun keyFor(reciterId: String, surahNumber: Int): String = "$reciterId:$surahNumber"

    private const val BUNDLED_ASSETS_DIR = "offline_audio"

    fun getBundledAssetPath(surahNumber: Int): String? {
        return if (_bundledSurahs.value.contains(surahNumber)) {
            "$BUNDLED_ASSETS_DIR/${String.format(java.util.Locale.US, "%03d", surahNumber)}.mp3"
        } else {
            null
        }
    }

    fun isBundled(surahNumber: Int): Boolean = _bundledSurahs.value.contains(surahNumber)

    private fun rootDir(context: Context): File = File(context.filesDir, ROOT_DIR_NAME)

    fun getFile(context: Context, reciterId: String, surahNumber: Int): File {
        val dir = File(rootDir(context), reciterId)
        val padded = String.format(java.util.Locale.US, "%03d", surahNumber)
        return File(dir, "$padded.mp3")
    }

    fun getLocalFileIfValid(context: Context, reciterId: String, surahNumber: Int): File? {
        val file = getFile(context, reciterId, surahNumber)
        return if (file.exists() && file.length() >= MIN_VALID_MP3_BYTES) file else null
    }

    fun isDownloaded(context: Context, reciterId: String, surahNumber: Int): Boolean {
        return getLocalFileIfValid(context, reciterId, surahNumber) != null
    }

    fun refreshIndex(context: Context) {
        scope.launch {
            scanDisk(context.applicationContext)
        }
    }

    fun initIfNeeded(context: Context) {
        if (!initialized) {
            initialized = true
            refreshIndex(context.applicationContext)
        }
    }

    private fun scanDisk(context: Context) {
        // 1. Index MP3s bundled right inside the APK (always available offline!)
        try {
            val bundled = context.assets.list(BUNDLED_ASSETS_DIR)
                ?.mapNotNull { fileName ->
                    if (fileName.endsWith(".mp3")) fileName.removeSuffix(".mp3").toIntOrNull() else null
                }
                ?.filter { it in 1..114 }
                ?.toSet()
                ?: emptySet()
            _bundledSurahs.value = bundled
        } catch (_: Exception) {
        }

        // 2. Index user-downloaded MP3s stored in filesDir/quran_audio/
        val root = rootDir(context)
        if (!root.exists()) {
            _downloadedKeys.value = emptySet()
            _storageBytesByReciter.value = emptyMap()
            return
        }
        val keys = mutableSetOf<String>()
        val sizes = mutableMapOf<String, Long>()
        root.listFiles()?.forEach { reciterDir ->
            if (reciterDir.isDirectory) {
                var totalBytes = 0L
                reciterDir.listFiles()?.forEach { file ->
                    if (file.isFile && file.name.endsWith(".mp3") && file.length() >= MIN_VALID_MP3_BYTES) {
                        val num = file.name.removeSuffix(".mp3").toIntOrNull()
                        if (num != null && num in 1..114) {
                            keys.add(keyFor(reciterDir.name, num))
                            totalBytes += file.length()
                        }
                    }
                }
                if (totalBytes > 0L) {
                    sizes[reciterDir.name] = totalBytes
                }
            }
        }
        _downloadedKeys.value = keys
        _storageBytesByReciter.value = sizes
    }

    fun downloadSurah(
        context: Context,
        reciter: Reciter,
        surahNumber: Int,
        maxAutoBytes: Long = Long.MAX_VALUE,
        onComplete: ((Boolean, String?) -> Unit)? = null
    ) {
        val appCtx = context.applicationContext
        val key = keyFor(reciter.id, surahNumber)
        if (isDownloaded(appCtx, reciter.id, surahNumber)) {
            onComplete?.invoke(true, null)
            return
        }
        if (activeJobs[key]?.isActive == true) {
            return
        }

        val job = scope.launch {
            _downloadProgress.update { it + (key to 0) }
            var success = false
            var errorReason: String? = null
            val targetFile = getFile(appCtx, reciter.id, surahNumber)
            val tmpFile = File(targetFile.parentFile, "${targetFile.name}.tmp")
            targetFile.parentFile?.mkdirs()

            try {
                downloadSemaphore.withPermit {
                    val urls = listOf(
                        reciter.getAudioUrl(surahNumber),
                        reciter.getFallbackUrl(surahNumber)
                    )
                    var lastErr: Exception? = null
                    for (urlStr in urls) {
                        try {
                            val downloaded = downloadUrlToFile(
                                urlStr = urlStr,
                                tmpFile = tmpFile,
                                maxBytes = maxAutoBytes
                            ) { progress ->
                                _downloadProgress.update { it + (key to progress) }
                            }
                            if (downloaded == DownloadResult.SKIPPED_TOO_LARGE) {
                                tmpFile.delete()
                                errorReason = "TOO_LARGE"
                                break
                            }
                            if (downloaded == DownloadResult.SUCCESS && tmpFile.length() >= MIN_VALID_MP3_BYTES) {
                                if (targetFile.exists()) targetFile.delete()
                                if (tmpFile.renameTo(targetFile)) {
                                    success = true
                                    break
                                }
                            }
                        } catch (e: CancellationException) {
                            throw e
                        } catch (e: Exception) {
                            lastErr = e
                            tmpFile.delete()
                        }
                    }
                    if (!success && errorReason == null) {
                        errorReason = lastErr?.localizedMessage ?: "NETWORK_ERROR"
                    }
                }
            } catch (_: CancellationException) {
                tmpFile.delete()
                errorReason = "CANCELLED"
            } finally {
                _downloadProgress.update { it - key }
                activeJobs.remove(key)
                if (success) {
                    scanDisk(appCtx)
                }
            }
            withContext(Dispatchers.Main) {
                onComplete?.invoke(success, errorReason)
            }
        }
        activeJobs[key] = job
    }

    fun cancelDownload(reciterId: String, surahNumber: Int) {
        val key = keyFor(reciterId, surahNumber)
        activeJobs.remove(key)?.cancel()
        _downloadProgress.update { it - key }
    }

    fun deleteSurah(context: Context, reciterId: String, surahNumber: Int) {
        val appCtx = context.applicationContext
        cancelDownload(reciterId, surahNumber)
        scope.launch {
            val file = getFile(appCtx, reciterId, surahNumber)
            if (file.exists()) file.delete()
            val tmp = File(file.parentFile, "${file.name}.tmp")
            if (tmp.exists()) tmp.delete()
            scanDisk(appCtx)
        }
    }

    fun deleteAllForReciter(context: Context, reciterId: String) {
        val appCtx = context.applicationContext
        activeJobs.keys.filter { it.startsWith("$reciterId:") }.forEach { key ->
            activeJobs.remove(key)?.cancel()
            _downloadProgress.update { it - key }
        }
        scope.launch {
            val dir = File(rootDir(appCtx), reciterId)
            if (dir.exists()) {
                dir.deleteRecursively()
            }
            scanDisk(appCtx)
        }
    }

    fun formatBytes(bytes: Long): String {
        return when {
            bytes < 1024L -> "$bytes B"
            bytes < 1024L * 1024L -> String.format("%.1f KB", bytes / 1024.0)
            else -> String.format("%.1f MB", bytes / (1024.0 * 1024.0))
        }
    }

    private enum class DownloadResult {
        SUCCESS,
        SKIPPED_TOO_LARGE,
        FAILED
    }

    private suspend fun downloadUrlToFile(
        urlStr: String,
        tmpFile: File,
        maxBytes: Long,
        onProgress: (Int) -> Unit
    ): DownloadResult {
        var currentUrl = urlStr
        var redirects = 0
        var conn: HttpURLConnection? = null
        try {
            while (redirects < 5) {
                conn = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
                    requestMethod = "GET"
                    instanceFollowRedirects = true
                    connectTimeout = 10_000
                    readTimeout = 25_000
                    setRequestProperty("User-Agent", "IslamicApp/2.0 (Android Offline Quran Audio)")
                }
                val code = conn.responseCode
                if (code == HttpURLConnection.HTTP_MOVED_PERM ||
                    code == HttpURLConnection.HTTP_MOVED_TEMP ||
                    code == 307 || code == 308
                ) {
                    val loc = conn.getHeaderField("Location") ?: return DownloadResult.FAILED
                    conn.disconnect()
                    currentUrl = loc
                    redirects++
                    continue
                }
                if (code != HttpURLConnection.HTTP_OK) {
                    return DownloadResult.FAILED
                }
                break
            }

            val connection = conn ?: return DownloadResult.FAILED
            val totalLength = connection.contentLengthLong
            if (totalLength > maxBytes && maxBytes < Long.MAX_VALUE) {
                return DownloadResult.SKIPPED_TOO_LARGE
            }

            connection.inputStream.use { input ->
                FileOutputStream(tmpFile).use { output ->
                    val buffer = ByteArray(16 * 1024)
                    var bytesRead: Int
                    var downloaded = 0L
                    var lastPercent = -1
                    while (input.read(buffer).also { bytesRead = it } != -1) {
                        kotlinx.coroutines.currentCoroutineContext().let {
                            if (it[Job]?.isActive == false) throw CancellationException()
                        }
                        output.write(buffer, 0, bytesRead)
                        downloaded += bytesRead
                        if (downloaded > maxBytes && maxBytes < Long.MAX_VALUE) {
                            return DownloadResult.SKIPPED_TOO_LARGE
                        }
                        if (totalLength > 0) {
                            val pct = ((downloaded * 100L) / totalLength).toInt().coerceIn(0, 99)
                            if (pct != lastPercent) {
                                lastPercent = pct
                                onProgress(pct)
                            }
                        }
                    }
                    output.flush()
                }
            }
            onProgress(100)
            return DownloadResult.SUCCESS
        } finally {
            try {
                conn?.disconnect()
            } catch (_: Exception) {
            }
        }
    }
}
