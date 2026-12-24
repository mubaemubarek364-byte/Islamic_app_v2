package com.example.data

/**
 * Curated directory of world languages for Quran translations & app localization.
 *  - Amharic (am), English (en), Arabic (ar) are 100% bundled OFFLINE.
 *  - Additional languages fetch published Quran translations from api.alquran.cloud
 *    when available, or auto-translate via Google Translate when online, and cache
 *    locally so they work offline after first load.
 */
data class WorldLanguage(
    val code: String,
    val nameEnglish: String,
    val nameNative: String,
    val isOfflineBundled: Boolean = false,
    val alquranEdition: String? = null
)

object WorldLanguages {
    val all: List<WorldLanguage> = listOf(
        // Offline-bundled core languages
        WorldLanguage("am", "Amharic", "አማርኛ", isOfflineBundled = true, alquranEdition = "am.sadiq"),
        WorldLanguage("en", "English", "English", isOfflineBundled = true, alquranEdition = "en.sahih"),
        WorldLanguage("ar", "Arabic", "العربية", isOfflineBundled = true, alquranEdition = null),

        // Horn of Africa & East Africa
        WorldLanguage("om", "Afaan Oromo", "Afaan Oromoo", alquranEdition = null),
        WorldLanguage("so", "Somali", "Soomaali", alquranEdition = "so.abduh"),
        WorldLanguage("ti", "Tigrinya", "ትግርኛ", alquranEdition = null),
        WorldLanguage("sw", "Swahili", "Kiswahili", alquranEdition = "sw.barwani"),
        WorldLanguage("ha", "Hausa", "Hausa", alquranEdition = "ha.gumi"),
        WorldLanguage("yo", "Yoruba", "Yorùbá", alquranEdition = null),
        WorldLanguage("ig", "Igbo", "Igbo", alquranEdition = null),
        WorldLanguage("rw", "Kinyarwanda", "Ikinyarwanda", alquranEdition = null),
        WorldLanguage("zu", "Zulu", "isiZulu", alquranEdition = null),
        WorldLanguage("af", "Afrikaans", "Afrikaans", alquranEdition = null),

        // Major Global Languages with published Quran editions
        WorldLanguage("fr", "French", "Français", alquranEdition = "fr.hamidullah"),
        WorldLanguage("tr", "Turkish", "Türkçe", alquranEdition = "tr.diyanet"),
        WorldLanguage("ur", "Urdu", "اردو", alquranEdition = "ur.jalandhry"),
        WorldLanguage("id", "Indonesian", "Bahasa Indonesia", alquranEdition = "id.indonesian"),
        WorldLanguage("ms", "Malay", "Bahasa Melayu", alquranEdition = "ms.basmeih"),
        WorldLanguage("bn", "Bengali", "বাংলা", alquranEdition = "bn.bengali"),
        WorldLanguage("hi", "Hindi", "हिन्दी", alquranEdition = "hi.hindi"),
        WorldLanguage("fa", "Persian", "فارسی", alquranEdition = "fa.makarem"),
        WorldLanguage("ru", "Russian", "Русский", alquranEdition = "ru.kuliev"),
        WorldLanguage("es", "Spanish", "Español", alquranEdition = "es.cortes"),
        WorldLanguage("de", "German", "Deutsch", alquranEdition = "de.bubenheim"),
        WorldLanguage("pt", "Portuguese", "Português", alquranEdition = "pt.elhayek"),
        WorldLanguage("it", "Italian", "Italiano", alquranEdition = "it.piccardo"),
        WorldLanguage("nl", "Dutch", "Nederlands", alquranEdition = "nl.keyzer"),
        WorldLanguage("zh", "Chinese", "中文", alquranEdition = "zh.jian"),
        WorldLanguage("ja", "Japanese", "日本語", alquranEdition = "ja.japanese"),
        WorldLanguage("ko", "Korean", "한국어", alquranEdition = "ko.korean"),
        WorldLanguage("th", "Thai", "ไทย", alquranEdition = "th.thai"),
        WorldLanguage("vi", "Vietnamese", "Tiếng Việt", alquranEdition = "vi.hassan"),
        WorldLanguage("bs", "Bosnian", "Bosanski", alquranEdition = "bs.korkut"),
        WorldLanguage("sq", "Albanian", "Shqip", alquranEdition = "sq.mehdiu"),
        WorldLanguage("az", "Azerbaijani", "Azərbaycan", alquranEdition = "az.mammadaliyev"),
        WorldLanguage("uz", "Uzbek", "Oʻzbekcha", alquranEdition = "uz.sodik"),
        WorldLanguage("sv", "Swedish", "Svenska", alquranEdition = "sv.bernstrom"),
        WorldLanguage("no", "Norwegian", "Norsk", alquranEdition = "no.berg"),
        WorldLanguage("da", "Danish", "Dansk", alquranEdition = "da.hadi"),
        WorldLanguage("pl", "Polish", "Polski", alquranEdition = "pl.bielawskiego"),
        WorldLanguage("cs", "Czech", "Čeština", alquranEdition = "cs.hrbek"),
        WorldLanguage("ro", "Romanian", "Română", alquranEdition = "ro.grigore"),
        WorldLanguage("ta", "Tamil", "தமிழ்", alquranEdition = "ta.tamil"),
        WorldLanguage("ml", "Malayalam", "മലയാളം", alquranEdition = "ml.abdulhameed"),
        WorldLanguage("ku", "Kurdish", "Kurdî", alquranEdition = "ku.asan"),
        WorldLanguage("ps", "Pashto", "پښتو", alquranEdition = "ps.abdulwali"),

        // Additional Google-supported world languages (online auto-translate + cache)
        WorldLanguage("uk", "Ukrainian", "Українська"),
        WorldLanguage("fi", "Finnish", "Suomi"),
        WorldLanguage("hu", "Hungarian", "Magyar"),
        WorldLanguage("el", "Greek", "Ελληνικά"),
        WorldLanguage("bg", "Bulgarian", "Български"),
        WorldLanguage("kk", "Kazakh", "Қазақша"),
        WorldLanguage("ky", "Kyrgyz", "Кыргызча"),
        WorldLanguage("tg", "Tajik", "Тоҷикӣ"),
        WorldLanguage("te", "Telugu", "తెలుగు"),
        WorldLanguage("kn", "Kannada", "ಕನ್ನಡ"),
        WorldLanguage("mr", "Marathi", "मराठी"),
        WorldLanguage("gu", "Gujarati", "ગુજરાતી"),
        WorldLanguage("pa", "Punjabi", "ਪੰਜਾਬੀ"),
        WorldLanguage("ne", "Nepali", "नेपाली"),
        WorldLanguage("si", "Sinhala", "සිංහල"),
        WorldLanguage("tl", "Filipino (Tagalog)", "Filipino"),
        WorldLanguage("my", "Burmese", "မြန်မာ"),
        WorldLanguage("km", "Khmer", "ខ្មែរ"),
        WorldLanguage("he", "Hebrew", "עברית"),
        WorldLanguage("ca", "Catalan", "Català"),
        WorldLanguage("hr", "Croatian", "Hrvatski"),
        WorldLanguage("sr", "Serbian", "Српски"),
        WorldLanguage("sk", "Slovak", "Slovenčina")
    )

    fun findByCode(code: String): WorldLanguage {
        return all.find { it.code.equals(code, ignoreCase = true) } ?: all[1] // default English
    }
}
