package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class IslamicRepository(private val dao: IslamicDao) {
    private val _appLanguage = MutableStateFlow("en")
    val appLanguage: StateFlow<String> = _appLanguage.asStateFlow()

    private val _calcMethod = MutableStateFlow(PrayerTimesCalculator.CalculationMethod.MWL)
    val calcMethod: StateFlow<PrayerTimesCalculator.CalculationMethod> = _calcMethod.asStateFlow()

    private val _latitude = MutableStateFlow(9.0192)
    val latitude: StateFlow<Double> = _latitude.asStateFlow()

    private val _longitude = MutableStateFlow(38.7468)
    val longitude: StateFlow<Double> = _longitude.asStateFlow()

    private val _locationName = MutableStateFlow("Addis Ababa, Ethiopia")
    val locationName: StateFlow<String> = _locationName.asStateFlow()

    val quranVerses: List<QuranVerse> = IslamicData.surahs
    val allBookmarks: Flow<List<QuranBookmark>> = dao.getAllBookmarks()
    val duas: List<Dua> = IslamicData.duas
    val allTasbihs: Flow<List<Tasbih>> = dao.getAllTasbihs()

    fun setAppLanguage(lang: String) {
        _appLanguage.value = lang
    }

    fun setCalculationMethod(method: PrayerTimesCalculator.CalculationMethod) {
        _calcMethod.value = method
    }

    fun setLocation(name: String, lat: Double, lng: Double) {
        _locationName.value = name
        _latitude.value = lat
        _longitude.value = lng
    }

    fun getSurahsGrouped(): Map<Int, List<QuranVerse>> {
        return quranVerses.groupBy { it.surahNumber }
    }

    fun getCachedVersesForSurah(surahNumber: Int): Flow<List<CachedQuranVerse>> {
        return dao.getCachedVersesForSurah(surahNumber)
    }

    suspend fun getCachedVersesForSurahDirect(surahNumber: Int): List<CachedQuranVerse> {
        return dao.getCachedVersesForSurahDirect(surahNumber)
    }

    suspend fun insertCachedVerses(verses: List<CachedQuranVerse>) {
        dao.insertCachedVerses(verses)
    }

    fun getAllCachedVerses(): Flow<List<CachedQuranVerse>> {
        return dao.getAllCachedVerses()
    }

    suspend fun addBookmark(surahNumber: Int, verseNumber: Int) {
        dao.addBookmark(QuranBookmark(id = 0, surahNumber = surahNumber, verseNumber = verseNumber, timestamp = System.currentTimeMillis()))
    }

    suspend fun removeBookmark(surahNumber: Int, verseNumber: Int) {
        dao.deleteBookmark(surahNumber, verseNumber)
    }

    fun isBookmarked(surahNumber: Int, verseNumber: Int): Flow<Boolean> {
        return dao.isBookmarked(surahNumber, verseNumber)
    }

    fun getDuasByCategory(): Map<String, List<Dua>> {
        return duas.groupBy { it.category }
    }

    fun getPrayerLogsForDate(date: String): Flow<List<PrayerLog>> {
        return dao.getPrayerLogsForDate(date)
    }

    suspend fun logPrayer(date: String, prayerName: String, isCompleted: Boolean) {
        if (isCompleted) {
            dao.insertOrUpdatePrayerLog(PrayerLog(id = 0, date = date, prayerName = prayerName, isCompleted = true, timestamp = System.currentTimeMillis()))
        } else {
            dao.deletePrayerLog(date, prayerName)
        }
    }

    suspend fun saveTasbih(tasbih: Tasbih) {
        dao.insertOrUpdateTasbih(tasbih)
    }

    suspend fun deleteTasbih(id: Int) {
        dao.deleteTasbih(id)
    }
}
