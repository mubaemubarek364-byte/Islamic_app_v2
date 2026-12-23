package com.example.data

data class Reciter(
    val id: String,
    val name: String,
    val arabicName: String,
    val baseUrl: String,
    val paddingType: AudioPaddingType
) {
    companion object {
        val defaultReciters = listOf(
            Reciter(
                id = "yasser",
                name = "Yasser Al-Dosari",
                arabicName = "ياسر الدوسري",
                baseUrl = "https://server11.mp3quran.net/yasser/",
                paddingType = AudioPaddingType.THREE_DIGITS
            ),
            Reciter(
                id = "sudais",
                name = "Abdul Rahman Al-Sudais",
                arabicName = "عبد الرحمن السديس",
                baseUrl = "https://server11.mp3quran.net/sds/",
                paddingType = AudioPaddingType.THREE_DIGITS
            ),
            Reciter(
                id = "maher",
                name = "Maher Al-Muaiqly",
                arabicName = "ماهر المعيقلي",
                baseUrl = "https://server11.mp3quran.net/muaiqly/",
                paddingType = AudioPaddingType.THREE_DIGITS
            ),
            Reciter(
                id = "alafasy",
                name = "Mishary Rashid Alafasy",
                arabicName = "مشاري العفاسي",
                baseUrl = "https://server11.mp3quran.net/afs/",
                paddingType = AudioPaddingType.THREE_DIGITS
            )
        )
    }
}
