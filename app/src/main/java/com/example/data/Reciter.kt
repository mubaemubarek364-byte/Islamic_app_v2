package com.example.data

data class Reciter(
    val id: String,
    val name: String,
    val arabicName: String,
    val baseUrl: String,
    val fallbackBaseUrl: String,
    val paddingType: AudioPaddingType
) {
    fun formatSurahNumber(surahNumber: Int): String {
        return if (paddingType == AudioPaddingType.THREE_DIGITS) {
            String.format(java.util.Locale.US, "%03d", surahNumber)
        } else {
            surahNumber.toString()
        }
    }

    fun getAudioUrl(surahNumber: Int): String {
        return "${baseUrl}${formatSurahNumber(surahNumber)}.mp3"
    }

    fun getFallbackUrl(surahNumber: Int): String {
        return "${fallbackBaseUrl}${formatSurahNumber(surahNumber)}.mp3"
    }

    companion object {
        const val BUNDLED_RECITER_ID = "maher"

        val defaultReciters = listOf(
            Reciter(
                id = "maher",
                name = "Maher Al-Muaiqly",
                arabicName = "ماهر المعيقلي",
                baseUrl = "https://cdn.mp3quran.net/audio/maher-muaiqly/r1/",
                fallbackBaseUrl = "https://download.quranicaudio.com/quran/maher_almu3aiqly/year1440/",
                paddingType = AudioPaddingType.THREE_DIGITS
            ),
            Reciter(
                id = "yasser",
                name = "Yasser Al-Dosari",
                arabicName = "ياسر الدوسري",
                baseUrl = "https://cdn.mp3quran.net/audio/yasser-dosari/r1/",
                fallbackBaseUrl = "https://download.quranicaudio.com/quran/yasser_ad-dussary/",
                paddingType = AudioPaddingType.THREE_DIGITS
            ),
            Reciter(
                id = "sudais",
                name = "Abdul Rahman Al-Sudais",
                arabicName = "عبد الرحمن السديس",
                baseUrl = "https://cdn.mp3quran.net/audio/abdulrahman-sudais/r1/",
                fallbackBaseUrl = "https://download.quranicaudio.com/quran/abdurrahmaan_as-sudays/",
                paddingType = AudioPaddingType.THREE_DIGITS
            ),
            Reciter(
                id = "alafasy",
                name = "Mishary Rashid Alafasy",
                arabicName = "مشاري العفاسي",
                baseUrl = "https://cdn.mp3quran.net/audio/mishary-alafasy/r1/",
                fallbackBaseUrl = "https://download.quranicaudio.com/quran/mishaari_raashid_al_3afaasee/",
                paddingType = AudioPaddingType.THREE_DIGITS
            )
        )
    }
}
