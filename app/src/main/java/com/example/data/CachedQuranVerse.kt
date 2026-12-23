package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cached_quran_verses")
data class CachedQuranVerse(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val surahNumber: Int,
    val surahNameEnglish: String,
    val surahNameArabic: String,
    val surahNameAmharic: String,
    val verseNumber: Int,
    val textArabic: String,
    val textEnglish: String,
    val textAmharic: String
)
