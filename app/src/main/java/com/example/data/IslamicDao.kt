package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface IslamicDao {
    @Query("SELECT * FROM cached_quran_verses WHERE surahNumber = :surahNumber ORDER BY verseNumber ASC")
    fun getCachedVersesForSurah(surahNumber: Int): Flow<List<CachedQuranVerse>>

    @Query("SELECT * FROM cached_quran_verses WHERE surahNumber = :surahNumber ORDER BY verseNumber ASC")
    suspend fun getCachedVersesForSurahDirect(surahNumber: Int): List<CachedQuranVerse>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCachedVerses(verses: List<CachedQuranVerse>)

    @Query("SELECT * FROM cached_quran_verses")
    fun getAllCachedVerses(): Flow<List<CachedQuranVerse>>

    @Query("SELECT * FROM prayer_logs WHERE date = :date")
    fun getPrayerLogsForDate(date: String): Flow<List<PrayerLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdatePrayerLog(log: PrayerLog)

    @Query("DELETE FROM prayer_logs WHERE date = :date AND prayerName = :prayerName")
    suspend fun deletePrayerLog(date: String, prayerName: String)

    @Query("SELECT * FROM quran_bookmarks ORDER BY timestamp DESC")
    fun getAllBookmarks(): Flow<List<QuranBookmark>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addBookmark(bookmark: QuranBookmark)

    @Query("DELETE FROM quran_bookmarks WHERE surahNumber = :surahNumber AND verseNumber = :verseNumber")
    suspend fun deleteBookmark(surahNumber: Int, verseNumber: Int)

    @Query("SELECT EXISTS(SELECT 1 FROM quran_bookmarks WHERE surahNumber = :surahNumber AND verseNumber = :verseNumber)")
    fun isBookmarked(surahNumber: Int, verseNumber: Int): Flow<Boolean>

    @Query("SELECT * FROM tasbihs ORDER BY timestamp DESC")
    fun getAllTasbihs(): Flow<List<Tasbih>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateTasbih(tasbih: Tasbih)

    @Query("DELETE FROM tasbihs WHERE id = :id")
    suspend fun deleteTasbih(id: Int)
}
