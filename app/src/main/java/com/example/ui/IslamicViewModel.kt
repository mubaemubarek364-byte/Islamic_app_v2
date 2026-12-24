package com.example.ui

import android.app.Application
import android.content.Context
import android.media.MediaPlayer
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class IslamicViewModel(application: Application) : AndroidViewModel(application) {

    private val database = IslamicDatabase.getDatabase(application)
    private val repository = IslamicRepository(database.dao())

    // Language & Location settings
    val appLanguage = repository.appLanguage
    val calcMethod = repository.calcMethod
    val latitude = repository.latitude
    val longitude = repository.longitude
    val locationName = repository.locationName

    // General app states
    val allTasbihs = repository.allTasbihs
    val allBookmarks = repository.allBookmarks

    // Temperature (drifts realistically around Addis Ababa values)
    private val _temperature = MutableStateFlow(17)
    val temperature: StateFlow<Int> = _temperature.asStateFlow()

    // Timezone Offset (UTC hours offset, defaults to +3.0 for Ethiopia)
    private val _timezoneOffset = MutableStateFlow(3.0)
    val timezoneOffset: StateFlow<Double> = _timezoneOffset.asStateFlow()

    // Auto Adhan Playback Toggle
    private val _autoAdhanEnabled = MutableStateFlow(true)
    val autoAdhanEnabled: StateFlow<Boolean> = _autoAdhanEnabled.asStateFlow()

    // World language for Quran translation (65+ languages, offline core: am/en/ar)
    private val _quranTranslationLang = MutableStateFlow("am")
    val quranTranslationLang: StateFlow<String> = _quranTranslationLang.asStateFlow()

    // Allow fetching/auto-translating non-bundled world languages when online
    private val _onlineAutoTranslateEnabled = MutableStateFlow(true)
    val onlineAutoTranslateEnabled: StateFlow<Boolean> = _onlineAutoTranslateEnabled.asStateFlow()

    // Prayer time calibration offsets (in minutes)
    private val _fajrOffset = MutableStateFlow(0)
    val fajrOffset: StateFlow<Int> = _fajrOffset.asStateFlow()

    private val _dhuhrOffset = MutableStateFlow(0)
    val dhuhrOffset: StateFlow<Int> = _dhuhrOffset.asStateFlow()

    private val _asrOffset = MutableStateFlow(0)
    val asrOffset: StateFlow<Int> = _asrOffset.asStateFlow()

    private val _maghribOffset = MutableStateFlow(0)
    val maghribOffset: StateFlow<Int> = _maghribOffset.asStateFlow()

    private val _ishaOffset = MutableStateFlow(0)
    val ishaOffset: StateFlow<Int> = _ishaOffset.asStateFlow()

    // Iqamah waiting times (in minutes)
    private val _fajrEqamaWait = MutableStateFlow(24)
    val fajrEqamaWait: StateFlow<Int> = _fajrEqamaWait.asStateFlow()

    private val _dhuhrEqamaWait = MutableStateFlow(15)
    val dhuhrEqamaWait: StateFlow<Int> = _dhuhrEqamaWait.asStateFlow()

    private val _asrEqamaWait = MutableStateFlow(15)
    val asrEqamaWait: StateFlow<Int> = _asrEqamaWait.asStateFlow()

    private val _maghribEqamaWait = MutableStateFlow(12)
    val maghribEqamaWait: StateFlow<Int> = _maghribEqamaWait.asStateFlow()

    private val _ishaEqamaWait = MutableStateFlow(20)
    val ishaEqamaWait: StateFlow<Int> = _ishaEqamaWait.asStateFlow()

    // Main clock calibration / offset in minutes
    private val _clockOffsetMinutes = MutableStateFlow(0)
    val clockOffsetMinutes: StateFlow<Int> = _clockOffsetMinutes.asStateFlow()

    // Real-time ticking clock
    private val _currentDateTime = MutableStateFlow(Calendar.getInstance())
    val currentDateTime: StateFlow<Calendar> = _currentDateTime.asStateFlow()

    // Calculated prayer times
    private val _prayerTimes = MutableStateFlow<PrayerTimesCalculator.PrayerTimes?>(null)
    val prayerTimes: StateFlow<PrayerTimesCalculator.PrayerTimes?> = _prayerTimes.asStateFlow()

    // Next Prayer info
    private val _nextPrayerName = MutableStateFlow("")
    val nextPrayerName: StateFlow<String> = _nextPrayerName.asStateFlow()

    private val _nextPrayerCountdown = MutableStateFlow("00:00:00")
    val nextPrayerCountdown: StateFlow<String> = _nextPrayerCountdown.asStateFlow()

    // Next Iqamah info
    private val _nextIqamahName = MutableStateFlow("Fajr")
    val nextIqamahName: StateFlow<String> = _nextIqamahName.asStateFlow()

    private val _nextIqamahCountdown = MutableStateFlow("00:00:00")
    val nextIqamahCountdown: StateFlow<String> = _nextIqamahCountdown.asStateFlow()

    // Adhan Voice / Muazzin selection
    val muazzinNames = listOf(
        "Ali Al-Mulla (Makkah)",
        "Madinah Adhan",
        "Al-Aqsa Adhan",
        "Abdul Basit (Egypt)",
        "Yusuf Islam (UK)"
    )

    val muazzinUrls = listOf(
        "https://www.islamcan.com/audio/adhan/azan1.mp3",
        "https://www.islamcan.com/audio/adhan/azan2.mp3",
        "https://www.islamcan.com/audio/adhan/azan3.mp3",
        "https://www.islamcan.com/audio/adhan/azan16.mp3",
        "https://www.islamcan.com/audio/adhan/azan10.mp3"
    )

    private val _selectedMuazzinIndex = MutableStateFlow(0)
    val selectedMuazzinIndex: StateFlow<Int> = _selectedMuazzinIndex.asStateFlow()

    // Iqamah Sound Alert selection
    val iqamahSoundNames = listOf(
        "Makkah Takbeer",
        "Standard Beep Alert",
        "Soft Chime / Bell"
    )

    private val _selectedIqamahSoundIndex = MutableStateFlow(0)
    val selectedIqamahSoundIndex: StateFlow<Int> = _selectedIqamahSoundIndex.asStateFlow()

    // Today's prayer logging
    private val _currentDateString = MutableStateFlow("")
    val currentDateString: StateFlow<String> = _currentDateString.asStateFlow()

    val todayPrayerLogs: StateFlow<List<PrayerLog>> = _currentDateString
        .flatMapLatest { date ->
            if (date.isEmpty()) flowOf(emptyList())
            else repository.getPrayerLogsForDate(date)
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // Adhan playback
    private var adhanPlayer: MediaPlayer? = null
    private val _isAdhanPlaying = MutableStateFlow(false)
    val isAdhanPlaying: StateFlow<Boolean> = _isAdhanPlaying.asStateFlow()

    // Quran MP3 playback
    private var quranAudioPlayer: MediaPlayer? = null
    private val _currentReciter = MutableStateFlow<Reciter>(Reciter.defaultReciters.first())
    val currentReciter: StateFlow<Reciter> = _currentReciter.asStateFlow()

    private val _currentPlayingSurah = MutableStateFlow<Int?>(null)
    val currentPlayingSurah: StateFlow<Int?> = _currentPlayingSurah.asStateFlow()

    private val _isQuranAudioPlaying = MutableStateFlow(false)
    val isQuranAudioPlaying: StateFlow<Boolean> = _isQuranAudioPlaying.asStateFlow()

    private val _isQuranLoading = MutableStateFlow(false)
    val isQuranLoading: StateFlow<Boolean> = _isQuranLoading.asStateFlow()

    // Mushaf last read page (1 to 604)
    private val _mushafPage = MutableStateFlow(1)
    val mushafPage: StateFlow<Int> = _mushafPage.asStateFlow()

    fun setMushafPage(page: Int) {
        val coerced = page.coerceIn(1, 604)
        _mushafPage.value = coerced
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        prefs.edit().putInt("mushaf_last_page", coerced).apply()
    }

    // Mushaf bookmarked pages
    private val _bookmarkedPages = MutableStateFlow<Set<Int>>(emptySet())
    val bookmarkedPages: StateFlow<Set<Int>> = _bookmarkedPages.asStateFlow()

    fun togglePageBookmark(page: Int) {
        val current = _bookmarkedPages.value.toMutableSet()
        if (current.contains(page)) {
            current.remove(page)
        } else {
            current.add(page)
        }
        _bookmarkedPages.value = current
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        prefs.edit().putStringSet("mushaf_bookmarked_pages", current.map { it.toString() }.toSet()).apply()
    }

    private var clockJob: Job? = null

    // Location Presets
    val locationPresets = listOf(
        LocationPreset("Addis Ababa", 9.0192, 38.7468),
        LocationPreset("Gondar", 12.6000, 37.4667),
        LocationPreset("Mekelle", 13.4967, 39.4794),
        LocationPreset("Hawassa", 7.0500, 38.4833),
        LocationPreset("Adama", 8.5414, 39.2689),
        LocationPreset("Dire Dawa", 9.6000, 41.8667),
        LocationPreset("Bahir Dar", 11.5900, 37.3900),
        LocationPreset("Harar", 9.3139, 42.1181),
        LocationPreset("Jimma", 7.6667, 36.8333),
        LocationPreset("Dessie", 11.1333, 39.6333)
    )

    data class LocationPreset(val name: String, val lat: Double, val lng: Double)

    init {
        // Load saved settings from SharedPreferences
        val prefs = application.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val savedLang = prefs.getString("language", "en") ?: "en"
        val savedMethodName = prefs.getString("calc_method", "MWL") ?: "MWL"
        val savedCity = prefs.getString("city_name", "Addis Ababa, Ethiopia") ?: "Addis Ababa, Ethiopia"
        val savedLat = prefs.getFloat("latitude", 9.0192f).toDouble()
        val savedLng = prefs.getFloat("longitude", 38.7468f).toDouble()

        repository.setAppLanguage(savedLang)
        val method = try {
            PrayerTimesCalculator.CalculationMethod.valueOf(savedMethodName)
        } catch (e: Exception) {
            PrayerTimesCalculator.CalculationMethod.MWL
        }
        repository.setCalculationMethod(method)
        repository.setLocation(savedCity, savedLat, savedLng)

        // Load saved offsets & timezone
        val savedTimezone = prefs.getFloat("timezone_offset", 3.0f).toDouble()
        _timezoneOffset.value = savedTimezone

        val savedAutoAdhan = prefs.getBoolean("auto_adhan_enabled", true)
        _autoAdhanEnabled.value = savedAutoAdhan

        _quranTranslationLang.value = prefs.getString("quran_translation_lang", savedLang) ?: savedLang
        _onlineAutoTranslateEnabled.value = prefs.getBoolean("online_auto_translate_enabled", true)

        _fajrOffset.value = prefs.getInt("offset_Fajr", 0)
        _dhuhrOffset.value = prefs.getInt("offset_Dhuhr", 0)
        _asrOffset.value = prefs.getInt("offset_Asr", 0)
        _maghribOffset.value = prefs.getInt("offset_Maghrib", 0)
        _ishaOffset.value = prefs.getInt("offset_Isha", 0)

        _fajrEqamaWait.value = prefs.getInt("eqama_wait_Fajr", 24)
        _dhuhrEqamaWait.value = prefs.getInt("eqama_wait_Dhuhr", 15)
        _asrEqamaWait.value = prefs.getInt("eqama_wait_Asr", 15)
        _maghribEqamaWait.value = prefs.getInt("eqama_wait_Maghrib", 12)
        _ishaEqamaWait.value = prefs.getInt("eqama_wait_Isha", 20)

        _clockOffsetMinutes.value = prefs.getInt("clock_offset_minutes", 0)

        _selectedMuazzinIndex.value = prefs.getInt("selected_muazzin_index", 0)
        _selectedIqamahSoundIndex.value = prefs.getInt("selected_iqamah_sound_index", 0)

        // Load saved last read Mushaf page
        _mushafPage.value = prefs.getInt("mushaf_last_page", 1)

        // Load saved page bookmarks
        val savedPageBookmarks = prefs.getStringSet("mushaf_bookmarked_pages", emptySet()) ?: emptySet()
        _bookmarkedPages.value = savedPageBookmarks.mapNotNull { it.toIntOrNull() }.toSet()

        // Start Clock Ticker
        startClockTicker()

        // Schedule daily Adhan Notifications on startup
        try {
            com.example.worker.AdhanNotificationWorker.schedulePrayerNotifications(
                application,
                savedLat,
                savedLng
            )
        } catch (t: Throwable) {
            t.printStackTrace()
        }

        // Temperature drift coroutine
        viewModelScope.launch {
            while (true) {
                delay(60000) // update temp every minute slightly
                val drift = (-1..1).random()
                val current = _temperature.value
                val next = (current + drift).coerceIn(15, 23)
                _temperature.value = next
            }
        }

        // Pre-populate default Tasbihs if none exist
        viewModelScope.launch {
            try {
                val currentList = repository.allTasbihs.first()
                if (currentList.isEmpty()) {
                    val defaultTasbihs = listOf(
                        Tasbih(name = "Subhanallah", target = 33, count = 0),
                        Tasbih(name = "Alhamdulillah", target = 33, count = 0),
                        Tasbih(name = "Allahu Akbar", target = 34, count = 0),
                        Tasbih(name = "La ilaha illa Allah", target = 100, count = 0),
                        Tasbih(name = "Astaghfirullah", target = 100, count = 0),
                        Tasbih(name = "Subhanallahi wa bihamdihi", target = 100, count = 0),
                        Tasbih(name = "La hawla wa la quwwata illa billah", target = 100, count = 0),
                        Tasbih(name = "Allahumma Salli ala Muhammad", target = 100, count = 0)
                    )
                    defaultTasbihs.forEach {
                        repository.saveTasbih(it)
                    }
                }
            } catch (e: Exception) {
                // Ignore
            }
        }
    }

    private fun selectedTimeZone(): TimeZone {
        val offsetMs = Math.round(_timezoneOffset.value * 3600000.0).toInt()
        val id = WorldLocations.formatUtcOffset(_timezoneOffset.value)
        return SimpleTimeZone(offsetMs, id)
    }

    private fun calibratedNow(): Calendar {
        val tz = selectedTimeZone()
        val now = Calendar.getInstance(tz)
        val offset = _clockOffsetMinutes.value
        if (offset != 0) {
            now.add(Calendar.MINUTE, offset)
        }
        return now
    }

    private fun refreshTimesAndAlarms(rescheduleAlarms: Boolean = true) {
        val now = calibratedNow()
        _currentDateTime.value = now
        recalculatePrayerTimes(now)
        updateNextPrayerCountdown(now)
        if (rescheduleAlarms) {
            com.example.alarm.AdhanAlarmScheduler.scheduleAll(getApplication())
        }
    }

    fun setClockOffsetMinutes(minutes: Int) {
        _clockOffsetMinutes.value = minutes
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        prefs.edit().putInt("clock_offset_minutes", minutes).apply()
        refreshTimesAndAlarms(rescheduleAlarms = true)
    }

    private fun startClockTicker() {
        clockJob?.cancel()
        clockJob = viewModelScope.launch {
            while (true) {
                val tz = selectedTimeZone()
                val now = calibratedNow()
                val sdfDate = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
                    timeZone = tz
                }
                _currentDateTime.value = now
                _currentDateString.value = sdfDate.format(now.time)

                // Calculate times and next countdown
                recalculatePrayerTimes(now)
                updateNextPrayerCountdown(now)

                delay(1000)
            }
        }
    }

    private fun applyOffset(timeStr: String, offsetMinutes: Int): String {
        if (offsetMinutes == 0) return timeStr
        try {
            val parts = timeStr.split(":")
            if (parts.size != 2) return timeStr
            val h = parts[0].toInt()
            val m = parts[1].toInt()
            var totalMinutes = h * 60 + m + offsetMinutes
            totalMinutes = (totalMinutes + 1440) % 1440
            val finalH = totalMinutes / 60
            val finalM = totalMinutes % 60
            return String.format("%02d:%02d", finalH, finalM)
        } catch (e: Exception) {
            return timeStr
        }
    }

    private fun recalculatePrayerTimes(calendar: Calendar) {
        val lat = latitude.value
        val lng = longitude.value
        val method = calcMethod.value

        // Calculate
        val rawTimes = PrayerTimesCalculator.calculateTimes(
            latitude = lat,
            longitude = lng,
            timezoneOffset = _timezoneOffset.value,
            calendar = calendar,
            method = method
        )

        // Apply individual prayer time offset calibrations
        val calibratedTimes = PrayerTimesCalculator.PrayerTimes(
            fajr = applyOffset(rawTimes.fajr, _fajrOffset.value),
            sunrise = rawTimes.sunrise,
            dhuhr = applyOffset(rawTimes.dhuhr, _dhuhrOffset.value),
            asr = applyOffset(rawTimes.asr, _asrOffset.value),
            maghrib = applyOffset(rawTimes.maghrib, _maghribOffset.value),
            isha = applyOffset(rawTimes.isha, _ishaOffset.value)
        )

        _prayerTimes.value = calibratedTimes
    }

    private fun addMinutes(timeStr: String, minutesToAdd: Int): String {
        return try {
            val parts = timeStr.split(":")
            val h = parts[0].toInt()
            val m = parts[1].toInt()
            val totalMin = (h * 60 + m + minutesToAdd) % 1440
            val finalH = totalMin / 60
            val finalM = totalMin % 60
            String.format("%02d:%02d", finalH, finalM)
        } catch (e: Exception) {
            timeStr
        }
    }

    private fun updateNextPrayerCountdown(now: Calendar) {
        val times = _prayerTimes.value ?: return

        // Parse times to Calendar instances in the selected city's timezone
        val tz = selectedTimeZone()
        val format = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).apply { timeZone = tz }
        val dateOnlyFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply { timeZone = tz }
        val datePrefix = dateOnlyFormat.format(now.time)

        // Track the 5 obligatory prayers (Adhans) — Shuruq (Sunrise) is NOT an Adhan!
        val prayerTimeMap = listOf(
            "Fajr" to times.fajr,
            "Zuhr" to times.dhuhr,
            "Asr" to times.asr,
            "Magrib" to times.maghrib,
            "Isha" to times.isha
        )

        val nowMs = now.timeInMillis
        var nextName = "Fajr"
        var nextMs = 0L

        // Find next prayer today
        for ((name, timeStr) in prayerTimeMap) {
            try {
                val fullTimeStr = "$datePrefix $timeStr:00"
                val pCal = Calendar.getInstance(tz)
                pCal.time = format.parse(fullTimeStr) ?: Date()
                if (pCal.timeInMillis > nowMs) {
                    nextName = name
                    nextMs = pCal.timeInMillis
                    break
                }
            } catch (e: Exception) {
                // Ignore parsing issues
            }
        }

        // If all prayers today have passed, next prayer is Fajr tomorrow
        if (nextMs == 0L) {
            try {
                val tomCal = Calendar.getInstance(tz).apply {
                    timeInMillis = nowMs
                    add(Calendar.DAY_OF_YEAR, 1)
                }
                val tomPrefix = dateOnlyFormat.format(tomCal.time)
                val fullTimeStr = "$tomPrefix ${times.fajr}:00"
                val pCal = Calendar.getInstance(tz)
                pCal.time = format.parse(fullTimeStr) ?: Date()
                nextName = "Fajr"
                nextMs = pCal.timeInMillis
            } catch (e: Exception) {
                // Ignore parsing issues
            }
        }

        _nextPrayerName.value = nextName
        val diffMs = nextMs - nowMs
        if (diffMs > 0) {
            val hours = diffMs / 3600000
            val minutes = (diffMs % 3600000) / 60000
            val seconds = (diffMs % 60000) / 1000
            _nextPrayerCountdown.value = String.format("%02d:%02d:%02d", hours, minutes, seconds)
        } else {
            _nextPrayerCountdown.value = "00:00:00"
        }

        // Calculate Next Iqamah Countdown
        val eqamaTimeMap = listOf(
            "Fajr" to addMinutes(times.fajr, _fajrEqamaWait.value),
            "Zuhr" to addMinutes(times.dhuhr, _dhuhrEqamaWait.value),
            "Asr" to addMinutes(times.asr, _asrEqamaWait.value),
            "Magrib" to addMinutes(times.maghrib, _maghribEqamaWait.value),
            "Isha" to addMinutes(times.isha, _ishaEqamaWait.value)
        )

        var nextIqamaName = "Fajr"
        var nextIqamaMs = 0L

        // Find next Iqamah today
        for ((name, timeStr) in eqamaTimeMap) {
            try {
                val fullTimeStr = "$datePrefix $timeStr:00"
                val pCal = Calendar.getInstance(tz)
                pCal.time = format.parse(fullTimeStr) ?: Date()
                if (pCal.timeInMillis > nowMs) {
                    nextIqamaName = name
                    nextIqamaMs = pCal.timeInMillis
                    break
                }
            } catch (e: Exception) {
                // Ignore
            }
        }

        // If all Iqamahs today have passed, next Iqamah is Fajr tomorrow
        if (nextIqamaMs == 0L) {
            try {
                val tomCal = Calendar.getInstance(tz).apply {
                    timeInMillis = nowMs
                    add(Calendar.DAY_OF_YEAR, 1)
                }
                val tomPrefix = dateOnlyFormat.format(tomCal.time)
                val fullTimeStr = "$tomPrefix ${addMinutes(times.fajr, _fajrEqamaWait.value)}:00"
                val pCal = Calendar.getInstance(tz)
                pCal.time = format.parse(fullTimeStr) ?: Date()
                nextIqamaName = "Fajr"
                nextIqamaMs = pCal.timeInMillis
            } catch (e: Exception) {
                // Ignore
            }
        }

        _nextIqamahName.value = nextIqamaName
        val diffIqamaMs = nextIqamaMs - nowMs
        if (diffIqamaMs > 0) {
            val hours = diffIqamaMs / 3600000
            val minutes = (diffIqamaMs % 3600000) / 60000
            val seconds = (diffIqamaMs % 60000) / 1000
            _nextIqamahCountdown.value = String.format("%02d:%02d:%02d", hours, minutes, seconds)
        } else {
            _nextIqamahCountdown.value = "00:00:00"
        }
    }

    // Settings actions
    fun setLanguage(lang: String) {
        repository.setAppLanguage(lang)
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        prefs.edit().putString("language", lang).apply()
    }

    fun setQuranTranslationLang(code: String) {
        _quranTranslationLang.value = code
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        prefs.edit().putString("quran_translation_lang", code).apply()
        // If one of the UI-localized core languages, also keep appLanguage aligned if desired
        if (code == "am" || code == "en" || code == "ar") {
            setLanguage(code)
        }
    }

    fun setOnlineAutoTranslateEnabled(enabled: Boolean) {
        _onlineAutoTranslateEnabled.value = enabled
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        prefs.edit().putBoolean("online_auto_translate_enabled", enabled).apply()
    }

    fun setTimezoneOffset(offset: Double) {
        _timezoneOffset.value = offset
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        prefs.edit().putFloat("timezone_offset", offset.toFloat()).apply()
        refreshTimesAndAlarms(rescheduleAlarms = true)
    }

    fun setAutoAdhanEnabled(enabled: Boolean) {
        _autoAdhanEnabled.value = enabled
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        prefs.edit().putBoolean("auto_adhan_enabled", enabled).apply()
        com.example.alarm.AdhanAlarmScheduler.scheduleAll(getApplication())
    }

    fun setPrayerOffset(prayerName: String, offset: Int) {
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        when (prayerName) {
            "Fajr" -> {
                _fajrOffset.value = offset
                prefs.edit().putInt("offset_Fajr", offset).apply()
            }
            "Dhuhr" -> {
                _dhuhrOffset.value = offset
                prefs.edit().putInt("offset_Dhuhr", offset).apply()
            }
            "Asr" -> {
                _asrOffset.value = offset
                prefs.edit().putInt("offset_Asr", offset).apply()
            }
            "Maghrib" -> {
                _maghribOffset.value = offset
                prefs.edit().putInt("offset_Maghrib", offset).apply()
            }
            "Isha" -> {
                _ishaOffset.value = offset
                prefs.edit().putInt("offset_Isha", offset).apply()
            }
        }
        refreshTimesAndAlarms(rescheduleAlarms = true)
    }

    fun setEqamaWait(prayerName: String, minutes: Int) {
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val clamped = minutes.coerceIn(0, 60)
        when (prayerName) {
            "Fajr" -> {
                _fajrEqamaWait.value = clamped
                prefs.edit().putInt("eqama_wait_Fajr", clamped).apply()
            }
            "Dhuhr" -> {
                _dhuhrEqamaWait.value = clamped
                prefs.edit().putInt("eqama_wait_Dhuhr", clamped).apply()
            }
            "Asr" -> {
                _asrEqamaWait.value = clamped
                prefs.edit().putInt("eqama_wait_Asr", clamped).apply()
            }
            "Maghrib" -> {
                _maghribEqamaWait.value = clamped
                prefs.edit().putInt("eqama_wait_Maghrib", clamped).apply()
            }
            "Isha" -> {
                _ishaEqamaWait.value = clamped
                prefs.edit().putInt("eqama_wait_Isha", clamped).apply()
            }
        }
        refreshTimesAndAlarms(rescheduleAlarms = true)
    }

    fun setCalculationMethod(method: PrayerTimesCalculator.CalculationMethod) {
        repository.setCalculationMethod(method)
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        prefs.edit().putString("calc_method", method.name).apply()
        refreshTimesAndAlarms(rescheduleAlarms = true)
    }

    fun setLocation(cityName: String, lat: Double, lng: Double) {
        repository.setLocation(cityName, lat, lng)
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        prefs.edit().apply {
            putString("city_name", cityName)
            putFloat("latitude", lat.toFloat())
            putFloat("longitude", lng.toFloat())
        }.apply()
        refreshTimesAndAlarms(rescheduleAlarms = true)
    }

    /**
     * Atomically updates city, country, coordinates, UTC timezone offset,
     * and recommended calculation method when selecting any worldwide location.
     */
    fun selectWorldLocation(loc: WorldLocation) {
        repository.setLocation(loc.displayName, loc.latitude, loc.longitude)
        repository.setCalculationMethod(loc.recommendedMethod)
        _timezoneOffset.value = loc.timezoneOffset
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        prefs.edit().apply {
            putString("city_name", loc.displayName)
            putFloat("latitude", loc.latitude.toFloat())
            putFloat("longitude", loc.longitude.toFloat())
            putFloat("timezone_offset", loc.timezoneOffset.toFloat())
            putString("calc_method", loc.recommendedMethod.name)
        }.apply()
        refreshTimesAndAlarms(rescheduleAlarms = true)
        try {
            com.example.worker.AdhanNotificationWorker.schedulePrayerNotifications(
                getApplication(),
                loc.latitude,
                loc.longitude
            )
        } catch (t: Throwable) {
            t.printStackTrace()
        }
    }

    // Prayer checking logger
    fun togglePrayerLog(prayerName: String, dateStr: String, completed: Boolean) {
        viewModelScope.launch {
            repository.logPrayer(dateStr, prayerName, completed)
        }
    }

    // Tasbih Actions
    fun updateTasbihCount(tasbih: Tasbih, newCount: Int) {
        viewModelScope.launch {
            val updated = tasbih.copy(count = newCount.coerceAtLeast(0))
            repository.saveTasbih(updated)
        }
    }

    fun incrementTasbih(tasbih: Tasbih) {
        viewModelScope.launch {
            val updated = tasbih.copy(count = tasbih.count + 1)
            repository.saveTasbih(updated)
        }
    }

    fun resetTasbih(tasbih: Tasbih) {
        viewModelScope.launch {
            val updated = tasbih.copy(count = 0)
            repository.saveTasbih(updated)
        }
    }

    fun addCustomTasbih(name: String, target: Int) {
        viewModelScope.launch {
            val newTasbih = Tasbih(name = name, target = target, count = 0)
            repository.saveTasbih(newTasbih)
        }
    }

    fun removeTasbih(id: Int) {
        viewModelScope.launch {
            repository.deleteTasbih(id)
        }
    }

    // Bookmarks for Quran
    fun toggleBookmark(surahNumber: Int, verseNumber: Int, isBookmarked: Boolean) {
        viewModelScope.launch {
            if (isBookmarked) {
                repository.removeBookmark(surahNumber, verseNumber)
            } else {
                repository.addBookmark(surahNumber, verseNumber)
            }
        }
    }

    // Play Adhan
    fun toggleAdhanPlay() {
        if (_isAdhanPlaying.value) {
            stopAdhan()
        } else {
            playAdhan()
        }
    }

    private fun playAdhan() {
        try {
            stopAdhan()
            val index = _selectedMuazzinIndex.value
            val url = muazzinUrls.getOrElse(index) { muazzinUrls[0] }
            val attrs = android.media.AudioAttributes.Builder()
                .setUsage(android.media.AudioAttributes.USAGE_ALARM)
                .setContentType(android.media.AudioAttributes.CONTENT_TYPE_MUSIC)
                .build()
            adhanPlayer = MediaPlayer().apply {
                setAudioAttributes(attrs)
                setDataSource(url)
                setOnPreparedListener {
                    start()
                    _isAdhanPlaying.value = true
                }
                setOnCompletionListener {
                    stopAdhan()
                }
                setOnErrorListener { _, _, _ ->
                    _isAdhanPlaying.value = false
                    true
                }
                prepareAsync()
            }
        } catch (e: Exception) {
            _isAdhanPlaying.value = false
        }
    }

    fun stopAdhan() {
        try {
            adhanPlayer?.stop()
            adhanPlayer?.release()
        } catch (e: Exception) {
            // Ignore
        } finally {
            adhanPlayer = null
            _isAdhanPlaying.value = false
        }
    }

    fun setSelectedMuazzinIndex(index: Int) {
        _selectedMuazzinIndex.value = index
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        prefs.edit().putInt("selected_muazzin_index", index).apply()
    }

    fun setSelectedIqamahSoundIndex(index: Int) {
        _selectedIqamahSoundIndex.value = index
        val prefs = getApplication<Application>().getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        prefs.edit().putInt("selected_iqamah_sound_index", index).apply()
    }

    // Iqamah Preview Playback
    private var iqamahPlayer: MediaPlayer? = null
    private val _isIqamahPlaying = MutableStateFlow(false)
    val isIqamahPlaying: StateFlow<Boolean> = _isIqamahPlaying.asStateFlow()

    fun toggleIqamahPlay() {
        if (_isIqamahPlaying.value) {
            stopIqamah()
        } else {
            playIqamah()
        }
    }

    private fun playIqamah() {
        try {
            stopIqamah()
            val index = _selectedIqamahSoundIndex.value
            if (index == 0) {
                // Play Makkah Takbeer URL
                iqamahPlayer = MediaPlayer().apply {
                    setDataSource("https://www.islamcan.com/audio/adhan/takbeer.mp3")
                    setOnPreparedListener {
                        start()
                        _isIqamahPlaying.value = true
                    }
                    setOnCompletionListener {
                        stopIqamah()
                    }
                    prepareAsync()
                }
            } else if (index == 1) {
                // Synthesize Standard Beep Alert
                _isIqamahPlaying.value = true
                viewModelScope.launch {
                    try {
                        val toneGen = android.media.ToneGenerator(android.media.AudioManager.STREAM_ALARM, 100)
                        for (i in 1..4) {
                            if (!_isIqamahPlaying.value) break
                            toneGen.startTone(android.media.ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 200)
                            kotlinx.coroutines.delay(400)
                        }
                    } catch (e: Exception) {
                        // ignore
                    } finally {
                        _isIqamahPlaying.value = false
                    }
                }
            } else {
                // Chime Alert
                _isIqamahPlaying.value = true
                viewModelScope.launch {
                    try {
                        val toneGen = android.media.ToneGenerator(android.media.AudioManager.STREAM_ALARM, 100)
                        for (i in 1..3) {
                            if (!_isIqamahPlaying.value) break
                            toneGen.startTone(android.media.ToneGenerator.TONE_DTMF_D, 150)
                            kotlinx.coroutines.delay(300)
                            toneGen.startTone(android.media.ToneGenerator.TONE_DTMF_S, 150)
                            kotlinx.coroutines.delay(500)
                        }
                    } catch (e: Exception) {
                        // ignore
                    } finally {
                        _isIqamahPlaying.value = false
                    }
                }
            }
        } catch (e: Exception) {
            _isIqamahPlaying.value = false
        }
    }

    fun stopIqamah() {
        try {
            iqamahPlayer?.stop()
            iqamahPlayer?.release()
        } catch (e: Exception) {
            // Ignore
        } finally {
            iqamahPlayer = null
            _isIqamahPlaying.value = false
        }
    }

    // Quran MP3 playback functions
    fun setReciter(reciter: Reciter) {
        _currentReciter.value = reciter
        // If a surah is playing, let's restart it with the new reciter!
        val surah = _currentPlayingSurah.value
        if (surah != null && (_isQuranAudioPlaying.value || _isQuranLoading.value)) {
            playQuranSurah(reciter, surah)
        }
    }

    fun playQuranSurah(reciter: Reciter, surahNumber: Int) {
        // Stop adhan if playing
        stopAdhan()
        
        try {
            stopQuranSurah()
            _isQuranLoading.value = true
            _currentReciter.value = reciter
            _currentPlayingSurah.value = surahNumber

            val surahFormatted = if (reciter.paddingType == AudioPaddingType.THREE_DIGITS) {
                String.format("%03d", surahNumber)
            } else {
                surahNumber.toString()
            }

            val audioUrl = "${reciter.baseUrl}$surahFormatted.mp3"

            quranAudioPlayer = MediaPlayer().apply {
                setDataSource(audioUrl)
                setOnPreparedListener {
                    start()
                    _isQuranLoading.value = false
                    _isQuranAudioPlaying.value = true
                }
                setOnCompletionListener {
                    stopQuranSurah()
                    _currentPlayingSurah.value = null
                }
                setOnErrorListener { _, _, _ ->
                    _isQuranLoading.value = false
                    _isQuranAudioPlaying.value = false
                    _currentPlayingSurah.value = null
                    true
                }
                prepareAsync()
            }
        } catch (e: Exception) {
            _isQuranLoading.value = false
            _isQuranAudioPlaying.value = false
            _currentPlayingSurah.value = null
        }
    }

    fun pauseQuranSurah() {
        try {
            if (quranAudioPlayer?.isPlaying == true) {
                quranAudioPlayer?.pause()
                _isQuranAudioPlaying.value = false
            }
        } catch (e: Exception) {
            // Ignore
        }
    }

    fun resumeQuranSurah() {
        try {
            if (quranAudioPlayer != null && !_isQuranAudioPlaying.value) {
                // Stop adhan if playing
                stopAdhan()
                quranAudioPlayer?.start()
                _isQuranAudioPlaying.value = true
            }
        } catch (e: Exception) {
            // Ignore
        }
    }

    fun stopQuranSurah() {
        try {
            quranAudioPlayer?.stop()
            quranAudioPlayer?.release()
        } catch (e: Exception) {
            // Ignore
        } finally {
            quranAudioPlayer = null
            _isQuranAudioPlaying.value = false
            _isQuranLoading.value = false
        }
    }

    fun toggleQuranPlayPause(surahNumber: Int) {
        val playingSurah = _currentPlayingSurah.value
        if (playingSurah == surahNumber) {
            if (_isQuranAudioPlaying.value) {
                pauseQuranSurah()
            } else {
                resumeQuranSurah()
            }
        } else {
            playQuranSurah(_currentReciter.value, surahNumber)
        }
    }

    override fun onCleared() {
        super.onCleared()
        clockJob?.cancel()
        stopAdhan()
        stopIqamah()
        stopQuranSurah()
    }
}
