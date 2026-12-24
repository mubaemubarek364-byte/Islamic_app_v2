package com.example.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

/**
 * Fetches & caches Quran Surah translations for any language in WorldLanguages:
 *  1) Checks local disk cache first (filesDir/quran_trans_cache/{lang}_{surah}.json)
 *  2) If online and language has an authentic AlQuran Cloud edition, downloads it directly
 *  3) Otherwise auto-translates the English ayahs via Google Translate public endpoint
 *  4) Saves the result to disk so future reads work 100% OFFLINE!
 */
object OnlineTranslationService {

    private fun cacheFile(context: Context, langCode: String, surahNumber: Int): File {
        val dir = File(context.filesDir, "quran_trans_cache")
        if (!dir.exists()) dir.mkdirs()
        return File(dir, "${langCode.lowercase()}_${surahNumber}.json")
    }

    suspend fun getCachedTranslation(
        context: Context,
        langCode: String,
        surahNumber: Int
    ): List<String>? = withContext(Dispatchers.IO) {
        val file = cacheFile(context, langCode, surahNumber)
        if (!file.exists()) return@withContext null
        try {
            val arr = JSONArray(file.readText(Charsets.UTF_8))
            List(arr.length()) { idx -> arr.getString(idx) }
        } catch (e: Exception) {
            null
        }
    }

    suspend fun fetchAndCacheSurahTranslation(
        context: Context,
        lang: WorldLanguage,
        surahNumber: Int,
        englishFallbackVerses: List<String>
    ): Result<List<String>> = withContext(Dispatchers.IO) {
        // 1. Check cache first
        val existing = getCachedTranslation(context, lang.code, surahNumber)
        if (existing != null && existing.size == englishFallbackVerses.size) {
            return@withContext Result.success(existing)
        }

        // 2. Try AlQuran Cloud authentic published translation if available
        val edition = lang.alquranEdition
        if (edition != null) {
            try {
                val url = URL("https://api.alquran.cloud/v1/surah/$surahNumber/$edition")
                val conn = (url.openConnection() as HttpURLConnection).apply {
                    connectTimeout = 8000
                    readTimeout = 10000
                    requestMethod = "GET"
                    setRequestProperty("User-Agent", "IslamicApp/1.0")
                }
                if (conn.responseCode == 200) {
                    val body = conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
                    val json = JSONObject(body)
                    if (json.optInt("code") == 200) {
                        val ayahs = json.getJSONObject("data").getJSONArray("ayahs")
                        val list = List(ayahs.length()) { idx ->
                            ayahs.getJSONObject(idx).getString("text").trim()
                        }
                        if (list.isNotEmpty()) {
                            saveCache(context, lang.code, surahNumber, list)
                            return@withContext Result.success(list)
                        }
                    }
                }
            } catch (_: Exception) {
                // Fall through to Google Translate fallback
            }
        }

        // 3. Fallback: auto-translate English verses in safe batches via Google Translate
        try {
            val translatedAll = ArrayList<String>(englishFallbackVerses.size)
            val chunkSize = 10
            for (start in englishFallbackVerses.indices step chunkSize) {
                val end = (start + chunkSize).coerceAtMost(englishFallbackVerses.size)
                val chunk = englishFallbackVerses.subList(start, end)
                val joined = chunk.joinToString("\n|||VERSE|||\n")
                val translatedChunk = translateTextGoogle(joined, "en", lang.code)
                val split = translatedChunk.split(Regex("\\s*\\|\\|\\|\\s*[^|]+\\s*\\|\\|\\|\\s*"))
                if (split.size == chunk.size) {
                    translatedAll.addAll(split.map { it.trim() })
                } else {
                    // Translate individually if delimiter shifted
                    for (verse in chunk) {
                        translatedAll.add(translateTextGoogle(verse, "en", lang.code))
                    }
                }
            }
            if (translatedAll.size == englishFallbackVerses.size) {
                saveCache(context, lang.code, surahNumber, translatedAll)
                return@withContext Result.success(translatedAll)
            }
        } catch (e: Exception) {
            return@withContext Result.failure(e)
        }

        Result.failure(Exception("Translation unavailable offline"))
    }

    private fun saveCache(context: Context, langCode: String, surahNumber: Int, verses: List<String>) {
        try {
            val arr = JSONArray()
            verses.forEach { arr.put(it) }
            cacheFile(context, langCode, surahNumber).writeText(arr.toString(), Charsets.UTF_8)
        } catch (_: Exception) {
        }
    }

    private fun translateTextGoogle(text: String, sourceLang: String, targetLang: String): String {
        val encoded = URLEncoder.encode(text, "UTF-8")
        val url = URL("https://translate.googleapis.com/translate_a/single?client=gtx&sl=$sourceLang&tl=$targetLang&dt=t&q=$encoded")
        val conn = (url.openConnection() as HttpURLConnection).apply {
            connectTimeout = 8000
            readTimeout = 10000
            requestMethod = "GET"
            setRequestProperty("User-Agent", "Mozilla/5.0")
        }
        val body = conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
        val root = JSONArray(body)
        val sentences = root.getJSONArray(0)
        val sb = StringBuilder()
        for (i in 0 until sentences.length()) {
            val seg = sentences.getJSONArray(i).optString(0, "")
            sb.append(seg)
        }
        return sb.toString().trim()
    }
}
