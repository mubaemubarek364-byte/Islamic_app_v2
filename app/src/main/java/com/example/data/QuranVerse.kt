package com.example.data

import kotlin.text.Regex

data class QuranVerse(
    val surahNumber: Int,
    val surahNameEnglish: String,
    val surahNameArabic: String,
    val surahNameAmharic: String,
    val verseNumber: Int,
    val textArabic: String,
    val textEnglish: String,
    val textAmharic: String
) {
    val cleanTextArabic: String
        get() {
            if (surahNumber != 1 && surahNumber != 9 && verseNumber == 1) {
                val bismillahRegex = Regex("^(\u0628\u0650\u0633\u0652\u0645\u0650\\s+.*?\u0627\u0644\u0631\u064e\u0651\u062d\u0650\u064a\u0645\u0650\\s*|\u0628\u0650\u0633\u0652\u0645\u0650\\s+.*?\u0627\u0644\u0631\u064e\u0651\u062d\u0650\u064a\u0652\u0645\u0650\\s*|\u0628\u0650\u0633\u0652\u0645\u0650\\s+.*?\u0627\u0644\u0631\u0651\u064e\u062d\u0650\u064a\u0645\u0650\\s*|\u0628\u0650\u0633\u0652\u0645\u0650\\s+.*?\u0627\u0644\u0631\u0651\u064e\u062d\u0650\u064a\u0652\u0645\u0650\\s*)")
                return bismillahRegex.replace(textArabic, "")
            }
            return textArabic
        }
}
