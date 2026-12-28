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
            val cleaned = textArabic.trimStart('\uFEFF').trim()
            if (surahNumber != 1 && surahNumber != 9 && verseNumber == 1) {
                val prefixes = listOf(
                    "بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ",
                    "بِّسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ",
                    "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                    "بِّسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                    "بِسْمِ اللهِ الرَّحْمَنِ الرَّحِيمِ"
                )
                for (p in prefixes) {
                    if (cleaned.startsWith(p)) {
                        val rest = cleaned.removePrefix(p).trim()
                        if (rest.isNotEmpty()) return rest
                    }
                }
            }
            return cleaned
        }
}
