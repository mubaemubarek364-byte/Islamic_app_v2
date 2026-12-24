package com.example.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.util.Locale
import kotlin.math.roundToInt

enum class WorldRegion(val labelEn: String, val labelAm: String, val labelAr: String) {
    ALL("All", "ሁሉም", "الكل"),
    ETHIOPIA("Ethiopia", "ኢትዮጵያ", "إثيوبيا"),
    ARAB_GULF("Arab / Gulf", "አረብ / ገልፍ", "العرب والخليج"),
    CHINA("China", "ቻይና", "الصين"),
    AFRICA("Africa", "አፍሪካ", "أفريقيا"),
    ASIA("Asia", "እስያ", "آسيا"),
    EUROPE("Europe", "አውሮፓ", "أوروبا"),
    AMERICAS("Americas", "አሜሪካ", "الأمريكتان"),
    OCEANIA("Oceania", "ኦሺኒያ", "أوقيانوسيا");

    fun label(appLang: String): String = when (appLang) {
        "am" -> labelAm
        "ar" -> labelAr
        else -> labelEn
    }
}

data class WorldLocation(
    val city: String,
    val country: String,
    val latitude: Double,
    val longitude: Double,
    val timezoneOffset: Double,
    val recommendedMethod: PrayerTimesCalculator.CalculationMethod,
    val region: WorldRegion,
    val isOnlineResult: Boolean = false
) {
    val displayName: String get() = "$city, $country"
}

object WorldLocations {

    fun formatUtcOffset(offset: Double): String {
        val sign = if (offset >= 0) "+" else "-"
        val abs = kotlin.math.abs(offset)
        val hours = abs.toInt()
        val minutes = ((abs - hours) * 60.0).roundToInt()
        return if (minutes == 0) {
            "UTC$sign$hours"
        } else {
            String.format(Locale.US, "UTC%s%d:%02d", sign, hours, minutes)
        }
    }

    private val Mwl = PrayerTimesCalculator.CalculationMethod.MWL
    private val Isna = PrayerTimesCalculator.CalculationMethod.ISNA
    private val Egypt = PrayerTimesCalculator.CalculationMethod.EGYPT
    private val Umm = PrayerTimesCalculator.CalculationMethod.UMM_AL_QURA
    private val Karachi = PrayerTimesCalculator.CalculationMethod.KARACHI

    val cities: List<WorldLocation> = listOf(
        // --- ETHIOPIA ---
        WorldLocation("Addis Ababa", "Ethiopia", 9.0192, 38.7468, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Dire Dawa", "Ethiopia", 9.6000, 41.8667, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Dessie", "Ethiopia", 11.1333, 39.6333, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Kombolcha", "Ethiopia", 11.0815, 39.7434, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Gondar", "Ethiopia", 12.6000, 37.4667, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Mekelle", "Ethiopia", 13.4967, 39.4794, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Hawassa", "Ethiopia", 7.0500, 38.4833, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Adama", "Ethiopia", 8.5414, 39.2689, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Bahir Dar", "Ethiopia", 11.5900, 37.3900, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Harar", "Ethiopia", 9.3139, 42.1181, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Jimma", "Ethiopia", 7.6667, 36.8333, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Jijiga", "Ethiopia", 9.3500, 42.8000, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Shashamane", "Ethiopia", 7.2000, 38.6000, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Arba Minch", "Ethiopia", 6.0333, 37.5500, 3.0, Mwl, WorldRegion.ETHIOPIA),
        WorldLocation("Debre Birhan", "Ethiopia", 9.6833, 39.5333, 3.0, Mwl, WorldRegion.ETHIOPIA),

        // --- ARAB & GULF COUNTRIES ---
        WorldLocation("Makkah", "Saudi Arabia", 21.4225, 39.8262, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Madinah", "Saudi Arabia", 24.4672, 39.6112, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Riyadh", "Saudi Arabia", 24.7136, 46.6753, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Jeddah", "Saudi Arabia", 21.4858, 39.1925, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Dammam", "Saudi Arabia", 26.4207, 50.0888, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Khobar", "Saudi Arabia", 26.2172, 50.1971, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Taif", "Saudi Arabia", 21.2703, 40.4158, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Tabuk", "Saudi Arabia", 28.3838, 36.5550, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Abha", "Saudi Arabia", 18.2164, 42.5053, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Dubai", "UAE", 25.2048, 55.2708, 4.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Abu Dhabi", "UAE", 24.4539, 54.3773, 4.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Sharjah", "UAE", 25.3463, 55.4209, 4.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Ajman", "UAE", 25.4052, 55.5136, 4.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Al Ain", "UAE", 24.1302, 55.8023, 4.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Ras Al Khaimah", "UAE", 25.7895, 55.9432, 4.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Doha", "Qatar", 25.2854, 51.5310, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Kuwait City", "Kuwait", 29.3759, 47.9774, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Manama", "Bahrain", 26.2285, 50.5860, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Muscat", "Oman", 23.5880, 58.3829, 4.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Salalah", "Oman", 17.0151, 54.0924, 4.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Amman", "Jordan", 31.9454, 35.9284, 3.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Zarqa", "Jordan", 32.0728, 36.0880, 3.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Cairo", "Egypt", 30.0444, 31.2357, 2.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Alexandria", "Egypt", 31.2001, 29.9187, 2.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Giza", "Egypt", 30.0131, 31.2089, 2.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Luxor", "Egypt", 25.6872, 32.6396, 2.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Aswan", "Egypt", 24.0889, 32.8998, 2.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Khartoum", "Sudan", 15.5007, 32.5599, 2.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Port Sudan", "Sudan", 19.6158, 37.2164, 2.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Beirut", "Lebanon", 33.8938, 35.5018, 2.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Baghdad", "Iraq", 33.3152, 44.3661, 3.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Basra", "Iraq", 30.5085, 47.7804, 3.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Erbil", "Iraq", 36.1901, 43.9930, 3.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Sana'a", "Yemen", 15.3694, 44.1910, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Aden", "Yemen", 12.7855, 45.0187, 3.0, Umm, WorldRegion.ARAB_GULF),
        WorldLocation("Damascus", "Syria", 33.5138, 36.2765, 3.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Aleppo", "Syria", 36.2021, 37.1343, 3.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Jerusalem", "Palestine", 31.7683, 35.2137, 2.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Gaza", "Palestine", 31.5017, 34.4668, 2.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Casablanca", "Morocco", 33.5731, -7.5898, 1.0, Mwl, WorldRegion.ARAB_GULF),
        WorldLocation("Rabat", "Morocco", 34.0209, -6.8416, 1.0, Mwl, WorldRegion.ARAB_GULF),
        WorldLocation("Fes", "Morocco", 34.0181, -5.0078, 1.0, Mwl, WorldRegion.ARAB_GULF),
        WorldLocation("Marrakech", "Morocco", 31.6295, -7.9811, 1.0, Mwl, WorldRegion.ARAB_GULF),
        WorldLocation("Algiers", "Algeria", 36.7538, 3.0588, 1.0, Mwl, WorldRegion.ARAB_GULF),
        WorldLocation("Oran", "Algeria", 35.6969, -0.6331, 1.0, Mwl, WorldRegion.ARAB_GULF),
        WorldLocation("Tunis", "Tunisia", 36.8065, 10.1815, 1.0, Mwl, WorldRegion.ARAB_GULF),
        WorldLocation("Tripoli", "Libya", 32.8872, 13.1913, 2.0, Egypt, WorldRegion.ARAB_GULF),
        WorldLocation("Nouakchott", "Mauritania", 18.0735, -15.9582, 0.0, Mwl, WorldRegion.ARAB_GULF),

        // --- CHINA ---
        WorldLocation("Beijing", "China", 39.9042, 116.4074, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Shanghai", "China", 31.2304, 121.4737, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Guangzhou", "China", 23.1291, 113.2644, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Shenzhen", "China", 22.5431, 114.0579, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Yiwu", "China", 29.3069, 120.0750, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Urumqi", "China", 43.8256, 87.6168, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Kashgar", "China", 39.4677, 75.9898, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Xi'an", "China", 34.3416, 108.9398, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Lanzhou", "China", 36.0611, 103.8343, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Chengdu", "China", 30.5728, 104.0668, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Kunming", "China", 24.8801, 102.8329, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Hangzhou", "China", 30.2741, 120.1551, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Wuhan", "China", 30.5928, 114.3055, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Nanjing", "China", 32.0603, 118.7969, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Tianjin", "China", 39.3434, 117.3616, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Chongqing", "China", 29.4316, 106.9123, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Hong Kong", "China", 22.3193, 114.1694, 8.0, Mwl, WorldRegion.CHINA),
        WorldLocation("Macau", "China", 22.1987, 113.5439, 8.0, Mwl, WorldRegion.CHINA),

        // --- AFRICA ---
        WorldLocation("Nairobi", "Kenya", -1.2921, 36.8219, 3.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Mombasa", "Kenya", -4.0435, 39.6682, 3.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Dar es Salaam", "Tanzania", -6.7924, 39.2083, 3.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Zanzibar", "Tanzania", -6.1659, 39.2026, 3.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Kampala", "Uganda", 0.3476, 32.5825, 3.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Kigali", "Rwanda", -1.9441, 30.0619, 2.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Mogadishu", "Somalia", 2.0469, 45.3182, 3.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Hargeisa", "Somalia", 9.5600, 44.0650, 3.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Djibouti", "Djibouti", 11.8251, 42.5903, 3.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Asmara", "Eritrea", 15.3229, 38.9251, 3.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Lagos", "Nigeria", 6.5244, 3.3792, 1.0, Egypt, WorldRegion.AFRICA),
        WorldLocation("Kano", "Nigeria", 12.0022, 8.5920, 1.0, Egypt, WorldRegion.AFRICA),
        WorldLocation("Abuja", "Nigeria", 9.0765, 7.3986, 1.0, Egypt, WorldRegion.AFRICA),
        WorldLocation("Dakar", "Senegal", 14.7167, -17.4677, 0.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Accra", "Ghana", 5.6037, -0.1870, 0.0, Egypt, WorldRegion.AFRICA),
        WorldLocation("Abidjan", "Côte d'Ivoire", 5.3600, -4.0083, 0.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Bamako", "Mali", 12.6392, -8.0029, 0.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Conakry", "Guinea", 9.6412, -13.5784, 0.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Niamey", "Niger", 13.5116, 2.1254, 1.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("N'Djamena", "Chad", 12.1348, 15.0557, 1.0, Egypt, WorldRegion.AFRICA),
        WorldLocation("Kinshasa", "DR Congo", -4.4419, 15.2663, 1.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Johannesburg", "South Africa", -26.2041, 28.0473, 2.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Cape Town", "South Africa", -33.9249, 18.4241, 2.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Durban", "South Africa", -29.8587, 31.0218, 2.0, Mwl, WorldRegion.AFRICA),
        WorldLocation("Lusaka", "Zambia", -15.3875, 28.3228, 2.0, Mwl, WorldRegion.AFRICA),

        // --- ASIA & MIDDLE EAST ---
        WorldLocation("Istanbul", "Turkey", 41.0082, 28.9784, 3.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Ankara", "Turkey", 39.9334, 32.8597, 3.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Izmir", "Turkey", 38.4237, 27.1428, 3.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Bursa", "Turkey", 40.1885, 29.0610, 3.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Konya", "Turkey", 37.8746, 32.4932, 3.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Tehran", "Iran", 35.6892, 51.3890, 3.5, Karachi, WorldRegion.ASIA),
        WorldLocation("Isfahan", "Iran", 32.6546, 51.6680, 3.5, Karachi, WorldRegion.ASIA),
        WorldLocation("Kabul", "Afghanistan", 34.5553, 69.2075, 4.5, Karachi, WorldRegion.ASIA),
        WorldLocation("Tashkent", "Uzbekistan", 41.2995, 69.2401, 5.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Almaty", "Kazakhstan", 43.2220, 76.8512, 5.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Baku", "Azerbaijan", 40.4093, 49.8671, 4.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Islamabad", "Pakistan", 33.6844, 73.0479, 5.0, Karachi, WorldRegion.ASIA),
        WorldLocation("Karachi", "Pakistan", 24.8607, 67.0011, 5.0, Karachi, WorldRegion.ASIA),
        WorldLocation("Lahore", "Pakistan", 31.5204, 74.3587, 5.0, Karachi, WorldRegion.ASIA),
        WorldLocation("Peshawar", "Pakistan", 34.0151, 71.5249, 5.0, Karachi, WorldRegion.ASIA),
        WorldLocation("New Delhi", "India", 28.6139, 77.2090, 5.5, Karachi, WorldRegion.ASIA),
        WorldLocation("Mumbai", "India", 19.0760, 72.8777, 5.5, Karachi, WorldRegion.ASIA),
        WorldLocation("Hyderabad", "India", 17.3850, 78.4867, 5.5, Karachi, WorldRegion.ASIA),
        WorldLocation("Bengaluru", "India", 12.9716, 77.5946, 5.5, Karachi, WorldRegion.ASIA),
        WorldLocation("Kolkata", "India", 22.5726, 88.3639, 5.5, Karachi, WorldRegion.ASIA),
        WorldLocation("Srinagar", "India", 34.0837, 74.7973, 5.5, Karachi, WorldRegion.ASIA),
        WorldLocation("Dhaka", "Bangladesh", 23.8103, 90.4125, 6.0, Karachi, WorldRegion.ASIA),
        WorldLocation("Chittagong", "Bangladesh", 22.3569, 91.7832, 6.0, Karachi, WorldRegion.ASIA),
        WorldLocation("Colombo", "Sri Lanka", 6.9271, 79.8612, 5.5, Karachi, WorldRegion.ASIA),
        WorldLocation("Malé", "Maldives", 4.1755, 73.5093, 5.0, Karachi, WorldRegion.ASIA),
        WorldLocation("Jakarta", "Indonesia", -6.2088, 106.8456, 7.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Surabaya", "Indonesia", -7.2575, 112.7521, 7.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Bandung", "Indonesia", -6.9175, 107.6191, 7.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Kuala Lumpur", "Malaysia", 3.1390, 101.6869, 8.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Singapore", "Singapore", 1.3521, 103.8198, 8.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Bangkok", "Thailand", 13.7563, 100.5018, 7.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Manila", "Philippines", 14.5995, 120.9842, 8.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Tokyo", "Japan", 35.6762, 139.6503, 9.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Osaka", "Japan", 34.6937, 135.5023, 9.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Seoul", "South Korea", 37.5665, 126.9780, 9.0, Mwl, WorldRegion.ASIA),
        WorldLocation("Taipei", "Taiwan", 25.0330, 121.5654, 8.0, Mwl, WorldRegion.ASIA),

        // --- EUROPE ---
        WorldLocation("London", "United Kingdom", 51.5072, -0.1276, 0.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Birmingham", "United Kingdom", 52.4862, -1.8904, 0.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Manchester", "United Kingdom", 53.4808, -2.2426, 0.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Glasgow", "United Kingdom", 55.8642, -4.2518, 0.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Paris", "France", 48.8566, 2.3522, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Marseille", "France", 43.2965, 5.3698, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Lyon", "France", 45.7640, 4.8357, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Berlin", "Germany", 52.5200, 13.4050, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Frankfurt", "Germany", 50.1109, 8.6821, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Munich", "Germany", 48.1351, 11.5820, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Hamburg", "Germany", 53.5511, 9.9937, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Cologne", "Germany", 50.9375, 6.9603, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Amsterdam", "Netherlands", 52.3676, 4.9041, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Rotterdam", "Netherlands", 51.9244, 4.4777, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Brussels", "Belgium", 50.8503, 4.3517, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Madrid", "Spain", 40.4168, -3.7038, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Barcelona", "Spain", 41.3874, 2.1686, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Rome", "Italy", 41.9028, 12.4964, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Milan", "Italy", 45.4642, 9.1900, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Vienna", "Austria", 48.2082, 16.3738, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Zurich", "Switzerland", 47.3769, 8.5417, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Geneva", "Switzerland", 46.2044, 6.1432, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Stockholm", "Sweden", 59.3293, 18.0686, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Oslo", "Norway", 59.9139, 10.7522, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Copenhagen", "Denmark", 55.6761, 12.5683, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Helsinki", "Finland", 60.1699, 24.9384, 2.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Dublin", "Ireland", 53.3498, -6.2603, 0.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Athens", "Greece", 37.9838, 23.7275, 2.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Sarajevo", "Bosnia", 43.8563, 18.4131, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Tirana", "Albania", 41.3275, 19.8187, 1.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Moscow", "Russia", 55.7558, 37.6173, 3.0, Mwl, WorldRegion.EUROPE),
        WorldLocation("Kazan", "Russia", 55.7887, 49.1221, 3.0, Mwl, WorldRegion.EUROPE),

        // --- AMERICAS ---
        WorldLocation("New York", "USA", 40.7128, -74.0060, -5.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Washington DC", "USA", 38.9072, -77.0369, -5.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Chicago", "USA", 41.8781, -87.6298, -6.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Houston", "USA", 29.7604, -95.3698, -6.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Dallas", "USA", 32.7767, -96.7970, -6.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Los Angeles", "USA", 34.0522, -118.2437, -8.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("San Francisco", "USA", 37.7749, -122.4194, -8.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Dearborn", "USA", 42.3223, -83.1763, -5.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Atlanta", "USA", 33.7490, -84.3880, -5.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Miami", "USA", 25.7617, -80.1918, -5.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Boston", "USA", 42.3601, -71.0589, -5.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Seattle", "USA", 47.6062, -122.3321, -8.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Minneapolis", "USA", 44.9778, -93.2650, -6.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Toronto", "Canada", 43.6532, -79.3832, -5.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Montreal", "Canada", 45.5017, -73.5673, -5.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Ottawa", "Canada", 45.4215, -75.6972, -5.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Calgary", "Canada", 51.0447, -114.0719, -7.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Vancouver", "Canada", 49.2827, -123.1207, -8.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("Mexico City", "Mexico", 19.4326, -99.1332, -6.0, Isna, WorldRegion.AMERICAS),
        WorldLocation("São Paulo", "Brazil", -23.5505, -46.6333, -3.0, Mwl, WorldRegion.AMERICAS),
        WorldLocation("Buenos Aires", "Argentina", -34.6037, -58.3816, -3.0, Mwl, WorldRegion.AMERICAS),

        // --- OCEANIA ---
        WorldLocation("Sydney", "Australia", -33.8688, 151.2093, 10.0, Mwl, WorldRegion.OCEANIA),
        WorldLocation("Melbourne", "Australia", -37.8136, 144.9631, 10.0, Mwl, WorldRegion.OCEANIA),
        WorldLocation("Brisbane", "Australia", -27.4705, 153.0260, 10.0, Mwl, WorldRegion.OCEANIA),
        WorldLocation("Perth", "Australia", -31.9505, 115.8605, 8.0, Mwl, WorldRegion.OCEANIA),
        WorldLocation("Auckland", "New Zealand", -36.8509, 174.7645, 12.0, Mwl, WorldRegion.OCEANIA)
    )

    private fun inferMethodForCountry(countryCode: String): PrayerTimesCalculator.CalculationMethod {
        return when (countryCode.lowercase(Locale.US)) {
            "sa", "ae", "qa", "kw", "bh", "om", "ye" -> Umm
            "eg", "sd", "jo", "sy", "iq", "lb", "ps", "ly", "ng", "gh", "td" -> Egypt
            "pk", "in", "bd", "af", "lk", "mv", "ir" -> Karachi
            "us", "ca", "mx" -> Isna
            else -> Mwl
        }
    }

    private fun inferTimezoneForPlace(countryCode: String, longitude: Double): Double {
        return when (countryCode.lowercase(Locale.US)) {
            "cn", "hk", "mo", "my", "sg", "ph", "tw" -> 8.0
            "in", "lk" -> 5.5
            "ir" -> 3.5
            "af" -> 4.5
            "pk", "uz", "kz", "mv" -> 5.0
            "bd" -> 6.0
            "th" -> 7.0
            "jp", "kr" -> 9.0
            "et", "sa", "qa", "kw", "bh", "ye", "ke", "tz", "ug", "so", "dj", "er", "tr", "iq", "sy", "jo", "ru" -> 3.0
            "ae", "om", "az" -> 4.0
            "eg", "sd", "lb", "ps", "ly", "za", "zm", "rw", "gr", "fi" -> 2.0
            "gb", "ie", "ma", "sn", "gh", "ci", "ml", "gn", "mr" -> 0.0
            "fr", "de", "nl", "be", "es", "it", "at", "ch", "se", "no", "dk", "ba", "al", "dz", "tn", "ng", "ne", "td", "cd" -> 1.0
            else -> (longitude / 15.0).roundToInt().toDouble().coerceIn(-12.0, 14.0)
        }
    }

    private fun inferRegion(countryCode: String): WorldRegion {
        return when (countryCode.lowercase(Locale.US)) {
            "et" -> WorldRegion.ETHIOPIA
            "sa", "ae", "qa", "kw", "bh", "om", "ye", "eg", "sd", "jo", "sy", "iq", "lb", "ps", "ma", "dz", "tn", "ly", "mr" -> WorldRegion.ARAB_GULF
            "cn", "hk", "mo" -> WorldRegion.CHINA
            "us", "ca", "mx", "br", "ar", "cl", "co" -> WorldRegion.AMERICAS
            "au", "nz" -> WorldRegion.OCEANIA
            "gb", "ie", "fr", "de", "nl", "be", "es", "it", "at", "ch", "se", "no", "dk", "fi", "gr", "ba", "al", "pl", "cz", "pt", "ru" -> WorldRegion.EUROPE
            "ke", "tz", "ug", "rw", "so", "dj", "er", "ng", "sn", "gh", "ci", "ml", "gn", "ne", "td", "cd", "za", "zm" -> WorldRegion.AFRICA
            else -> WorldRegion.ASIA
        }
    }

    /**
     * Searches any city or town worldwide using OpenStreetMap Nominatim (no API key required).
     * Automatically infers timezone offset and recommended prayer calculation method.
     */
    suspend fun searchCitiesOnline(query: String): List<WorldLocation> = withContext(Dispatchers.IO) {
        val trimmed = query.trim()
        if (trimmed.length < 2) return@withContext emptyList()
        var conn: HttpURLConnection? = null
        try {
            val encoded = URLEncoder.encode(trimmed, "UTF-8")
            val url = URL("https://nominatim.openstreetmap.org/search?format=json&addressdetails=1&limit=12&q=$encoded")
            conn = (url.openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 7000
                readTimeout = 7000
                setRequestProperty("User-Agent", "IslamicApp/2.0 (Android Prayer Clock)")
                setRequestProperty("Accept", "application/json")
            }
            if (conn.responseCode != HttpURLConnection.HTTP_OK) return@withContext emptyList()
            val body = conn.inputStream.bufferedReader().use { it.readText() }
            val arr = JSONArray(body)
            val results = mutableListOf<WorldLocation>()
            val seen = mutableSetOf<String>()
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val lat = obj.optString("lat").toDoubleOrNull() ?: continue
                val lng = obj.optString("lon").toDoubleOrNull() ?: continue
                val addr = obj.optJSONObject("address")
                val city = addr?.optString("city")?.takeIf { it.isNotBlank() }
                    ?: addr?.optString("town")?.takeIf { it.isNotBlank() }
                    ?: addr?.optString("village")?.takeIf { it.isNotBlank() }
                    ?: addr?.optString("state")?.takeIf { it.isNotBlank() }
                    ?: obj.optString("name").takeIf { it.isNotBlank() }
                    ?: continue
                val country = addr?.optString("country")?.takeIf { it.isNotBlank() } ?: ""
                val countryCode = addr?.optString("country_code") ?: ""
                val dedupKey = "${city.lowercase(Locale.US)}|${country.lowercase(Locale.US)}"
                if (!seen.add(dedupKey)) continue
                results.add(
                    WorldLocation(
                        city = city,
                        country = country.ifBlank { "World" },
                        latitude = lat,
                        longitude = lng,
                        timezoneOffset = inferTimezoneForPlace(countryCode, lng),
                        recommendedMethod = inferMethodForCountry(countryCode),
                        region = inferRegion(countryCode),
                        isOnlineResult = true
                    )
                )
            }
            results
        } catch (_: Exception) {
            emptyList()
        } finally {
            try {
                conn?.disconnect()
            } catch (_: Exception) {
            }
        }
    }
}
