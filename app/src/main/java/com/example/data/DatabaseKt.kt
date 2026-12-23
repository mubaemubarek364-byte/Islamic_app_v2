package com.example.data

fun CachedQuranVerse.toQuranVerse(): QuranVerse {
    return QuranVerse(
        surahNumber = surahNumber,
        surahNameEnglish = surahNameEnglish,
        surahNameArabic = surahNameArabic,
        surahNameAmharic = surahNameAmharic,
        verseNumber = verseNumber,
        textArabic = textArabic,
        textEnglish = textEnglish,
        textAmharic = textAmharic
    )
}

fun QuranVerse.toCachedQuranVerse(): CachedQuranVerse {
    return CachedQuranVerse(
        id = 0,
        surahNumber = surahNumber,
        surahNameEnglish = surahNameEnglish,
        surahNameArabic = surahNameArabic,
        surahNameAmharic = surahNameAmharic,
        verseNumber = verseNumber,
        textArabic = textArabic,
        textEnglish = textEnglish,
        textAmharic = textAmharic
    )
}
