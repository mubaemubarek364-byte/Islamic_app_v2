package com.example.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONArray

/**
 * Offline Quran data loader backed by bundled JSON assets:
 *  - quran_uthmani.json (114 surahs, 6,236 ayahs, 604 Medina Mushaf pages, Uthmani script)
 *  - quran_en.json      (Sahih International English translation, 1:1 aligned)
 *  - quran_am.json      (Sadiq & Sani Habib Amharic translation, 1:1 aligned)
 *
 * Works 100% offline with zero network dependency.
 */
data class MushafAyah(
    val surahNumber: Int,
    val ayahNumber: Int,
    val page: Int,
    val juz: Int,
    val textArabic: String
)

object OfflineQuranStore {
    private val loadMutex = Mutex()

    @Volatile
    private var isArabicLoaded = false

    @Volatile
    private var isTranslationsLoaded = false

    private val surahAyahsMap: MutableMap<Int, List<MushafAyah>> = HashMap(114)
    private val pageAyahsMap: MutableMap<Int, MutableList<MushafAyah>> = HashMap(604)
    private val englishMap: MutableMap<Int, List<String>> = HashMap(114)
    private val amharicMap: MutableMap<Int, List<String>> = HashMap(114)

    suspend fun ensureArabicLoaded(context: Context) {
        if (isArabicLoaded) return
        loadMutex.withLock {
            if (isArabicLoaded) return
            withContext(Dispatchers.IO) {
                val raw = context.assets.open("quran_uthmani.json").bufferedReader().use { it.readText() }
                val root = JSONArray(raw)
                surahAyahsMap.clear()
                pageAyahsMap.clear()
                for (i in 0 until root.length()) {
                    val sObj = root.getJSONObject(i)
                    val sNum = sObj.getInt("n")
                    val arr = sObj.getJSONArray("a")
                    val list = ArrayList<MushafAyah>(arr.length())
                    for (j in 0 until arr.length()) {
                        val item = arr.getJSONArray(j)
                        val ayahNum = item.getInt(0)
                        val page = item.getInt(1)
                        val juz = item.getInt(2)
                        val text = item.getString(3).trimStart('\uFEFF').trim()
                        val ayah = MushafAyah(sNum, ayahNum, page, juz, text)
                        list.add(ayah)
                        pageAyahsMap.getOrPut(page) { ArrayList() }.add(ayah)
                    }
                    surahAyahsMap[sNum] = list
                }
                isArabicLoaded = true
            }
        }
    }

    suspend fun ensureTranslationsLoaded(context: Context) {
        ensureArabicLoaded(context)
        if (isTranslationsLoaded) return
        loadMutex.withLock {
            if (isTranslationsLoaded) return
            withContext(Dispatchers.IO) {
                val enRaw = context.assets.open("quran_en.json").bufferedReader().use { it.readText() }
                val enRoot = JSONArray(enRaw)
                englishMap.clear()
                for (i in 0 until enRoot.length()) {
                    val arr = enRoot.getJSONArray(i)
                    val list = ArrayList<String>(arr.length())
                    for (j in 0 until arr.length()) {
                        list.add(arr.getString(j))
                    }
                    englishMap[i + 1] = list
                }

                val amRaw = context.assets.open("quran_am.json").bufferedReader().use { it.readText() }
                val amRoot = JSONArray(amRaw)
                amharicMap.clear()
                for (i in 0 until amRoot.length()) {
                    val arr = amRoot.getJSONArray(i)
                    val list = ArrayList<String>(arr.length())
                    for (j in 0 until arr.length()) {
                        list.add(arr.getString(j))
                    }
                    amharicMap[i + 1] = list
                }
                isTranslationsLoaded = true
            }
        }
    }

    suspend fun getPageAyahs(context: Context, page: Int): List<MushafAyah> {
        ensureArabicLoaded(context)
        return pageAyahsMap[page.coerceIn(1, 604)] ?: emptyList()
    }

    suspend fun getSurahVerses(context: Context, surahNumber: Int): List<QuranVerse> {
        ensureTranslationsLoaded(context)
        val meta = SurahMetadataList.surahs.find { it.number == surahNumber } ?: return emptyList()
        val arabicList = surahAyahsMap[surahNumber] ?: return emptyList()
        val enList = englishMap[surahNumber] ?: emptyList()
        val amList = amharicMap[surahNumber] ?: emptyList()

        return arabicList.mapIndexed { idx, ayah ->
            QuranVerse(
                surahNumber = surahNumber,
                surahNameEnglish = meta.nameEnglish,
                surahNameArabic = meta.nameArabic,
                surahNameAmharic = meta.nameAmharic,
                verseNumber = ayah.ayahNumber,
                textArabic = ayah.textArabic,
                textEnglish = enList.getOrElse(idx) { "" },
                textAmharic = amList.getOrElse(idx) { "" }
            )
        }
    }
}
