package com.example.data

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Locale

/**
 * Local offline storage for the 604 Madinah Mushaf (Hafs) page image files.
 * Never generates or redraws Quran text — serves only image files provided by the user.
 */
object MushafPageStore {

    const val TOTAL_PAGES = 604
    private const val PREFS_NAME = "mushaf_image_reader_prefs"
    private const val KEY_BOOKMARKS = "bookmarked_pages"
    private const val KEY_LAST_PAGE = "last_read_page"
    private const val LOCAL_DIR = "mushaf"
    private const val ASSET_DIR = "mushaf"

    private val SUPPORTED_EXTS = listOf("png", "jpg", "jpeg", "webp")

    @Volatile
    private var cachedBundledPages: Map<Int, String>? = null

    private fun bundledPages(context: Context): Map<Int, String> {
        cachedBundledPages?.let { return it }
        val map = mutableMapOf<Int, String>()
        try {
            val files = context.assets.list(ASSET_DIR).orEmpty()
            for (name in files) {
                val page = extractPageNumber(name) ?: continue
                val ext = name.substringAfterLast('.', "").lowercase(Locale.US)
                if (ext in SUPPORTED_EXTS) {
                    map[page] = "file:///android_asset/$ASSET_DIR/$name"
                }
            }
        } catch (_: Exception) {
        }
        cachedBundledPages = map
        return map
    }

    private fun localDir(context: Context): File {
        val dir = File(context.filesDir, LOCAL_DIR)
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    /**
     * Resolves a Mushaf page (1..604) to a Coil-loadable local model (File or android_asset URI),
     * or null if no image file has been provided for this page yet.
     */
    fun resolvePageSource(context: Context, page: Int): Any? {
        if (page !in 1..TOTAL_PAGES) return null
        val dir = File(context.filesDir, LOCAL_DIR)
        if (dir.exists()) {
            val padded = String.format(Locale.US, "%03d", page)
            for (ext in SUPPORTED_EXTS) {
                val file = File(dir, "page_$padded.$ext")
                if (file.exists() && file.length() > 0L) return file
                val altFile = File(dir, "$padded.$ext")
                if (altFile.exists() && altFile.length() > 0L) return altFile
            }
        }
        return bundledPages(context)[page]
    }

    /**
     * Returns all page numbers (1..604) currently stored locally (bundled assets + user imports).
     */
    fun getAvailablePages(context: Context): List<Int> {
        val pages = mutableSetOf<Int>()
        pages.addAll(bundledPages(context).keys)
        val dir = File(context.filesDir, LOCAL_DIR)
        if (dir.exists()) {
            dir.listFiles()?.forEach { file ->
                if (file.isFile && file.length() > 0L) {
                    val ext = file.extension.lowercase(Locale.US)
                    if (ext in SUPPORTED_EXTS) {
                        extractPageNumber(file.name)?.let { pages.add(it) }
                    }
                }
            }
        }
        return pages.sorted()
    }

    /**
     * Copies user-selected image files into app-private offline storage (filesDir/mushaf/).
     * Extracts page number from filename when present (e.g. page_127.png, 001.jpg, 604.webp);
     * otherwise assigns sequentially starting from fallbackStartPage.
     */
    suspend fun importPageUris(
        context: Context,
        uris: List<Uri>,
        fallbackStartPage: Int
    ): Int = withContext(Dispatchers.IO) {
        if (uris.isEmpty()) return@withContext 0
        val dir = localDir(context)
        val resolver = context.contentResolver
        var imported = 0
        var nextFallback = fallbackStartPage.coerceIn(1, TOTAL_PAGES)

        for (uri in uris) {
            try {
                val displayName = queryDisplayName(context, uri)
                val parsedPage = displayName?.let { extractPageNumber(it) }
                val targetPage = if (parsedPage != null && parsedPage in 1..TOTAL_PAGES) {
                    parsedPage
                } else {
                    val assigned = nextFallback
                    if (nextFallback < TOTAL_PAGES) nextFallback++
                    assigned
                }

                val mimeExt = when (resolver.getType(uri)?.lowercase(Locale.US)) {
                    "image/jpeg", "image/jpg" -> "jpg"
                    "image/webp" -> "webp"
                    else -> "png"
                }
                val nameExt = displayName?.substringAfterLast('.', "")?.lowercase(Locale.US)
                val ext = if (nameExt != null && nameExt in SUPPORTED_EXTS) nameExt else mimeExt

                val padded = String.format(Locale.US, "%03d", targetPage)
                // Remove older extensions for the same page so updates cleanly replace prior files
                for (oldExt in SUPPORTED_EXTS) {
                    val oldFile = File(dir, "page_$padded.$oldExt")
                    if (oldFile.exists()) oldFile.delete()
                }
                val dest = File(dir, "page_$padded.$ext")
                resolver.openInputStream(uri)?.use { input ->
                    dest.outputStream().use { output ->
                        input.copyTo(output)
                    }
                }
                if (dest.exists() && dest.length() > 0L) {
                    imported++
                }
            } catch (_: Exception) {
            }
        }
        imported
    }

    private fun queryDisplayName(context: Context, uri: Uri): String? {
        return try {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
                ?.use { cursor ->
                    if (cursor.moveToFirst()) cursor.getString(0) else null
                }
        } catch (_: Exception) {
            null
        }
    }

    private fun extractPageNumber(filename: String): Int? {
        val base = filename.substringBeforeLast('.')
        // Match trailing 1..3 digit number (e.g. "page_127", "001", "madinah-604")
        val match = Regex("(?:^|[^0-9])([0-9]{1,3})$").find(base)
            ?: Regex("([0-9]{1,3})").find(base)
        val num = match?.groupValues?.getOrNull(1)?.toIntOrNull() ?: return null
        return if (num in 1..TOTAL_PAGES) num else null
    }

    fun getLastReadPage(context: Context): Int {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getInt(KEY_LAST_PAGE, 1).coerceIn(1, TOTAL_PAGES)
    }

    fun saveLastReadPage(context: Context, page: Int) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putInt(KEY_LAST_PAGE, page.coerceIn(1, TOTAL_PAGES)).apply()
    }

    fun getBookmarks(context: Context): Set<Int> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val raw = prefs.getStringSet(KEY_BOOKMARKS, emptySet()).orEmpty()
        return raw.mapNotNull { it.toIntOrNull() }.filter { it in 1..TOTAL_PAGES }.toSortedSet()
    }

    fun toggleBookmark(context: Context, page: Int): Set<Int> {
        val current = getBookmarks(context).toMutableSet()
        if (current.contains(page)) {
            current.remove(page)
        } else {
            current.add(page)
        }
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putStringSet(KEY_BOOKMARKS, current.map { it.toString() }.toSet()).apply()
        return current.toSortedSet()
    }
}
