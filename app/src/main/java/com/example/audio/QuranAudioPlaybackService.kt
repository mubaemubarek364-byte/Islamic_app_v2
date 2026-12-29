package com.example.audio

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.content.res.AssetFileDescriptor
import android.graphics.BitmapFactory
import android.media.AudioAttributes
import android.media.MediaMetadata
import android.media.MediaPlayer
import android.media.session.MediaSession
import android.media.session.PlaybackState
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.PowerManager
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import com.example.data.QuranAudioCacheManager
import com.example.data.Reciter
import com.example.data.SurahMetadataList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.io.FileInputStream

/**
 * Foreground media playback service for Holy Quran audio recitations.
 * Keeps playback alive when leaving the app, auto-plays the next Surah on completion,
 * and exposes Play/Pause, Previous, Next, Seek, and Stop controls via MediaSession
 * in the pull-down notification shade and Quick Settings media card.
 */
class QuranAudioPlaybackService : Service() {

    companion object {
        const val ACTION_PLAY = "com.example.audio.QURAN_PLAY"
        const val ACTION_PAUSE = "com.example.audio.QURAN_PAUSE"
        const val ACTION_RESUME = "com.example.audio.QURAN_RESUME"
        const val ACTION_TOGGLE = "com.example.audio.QURAN_TOGGLE"
        const val ACTION_NEXT = "com.example.audio.QURAN_NEXT"
        const val ACTION_PREV = "com.example.audio.QURAN_PREV"
        const val ACTION_SEEK = "com.example.audio.QURAN_SEEK"
        const val ACTION_STOP = "com.example.audio.QURAN_STOP"
        const val ACTION_SET_RECITER = "com.example.audio.QURAN_SET_RECITER"

        const val EXTRA_SURAH_NUMBER = "extra_surah_number"
        const val EXTRA_RECITER_ID = "extra_reciter_id"
        const val EXTRA_SEEK_MS = "extra_seek_ms"

        private const val CHANNEL_ID = "quran_audio_playback_v1"
        private const val NOTIFICATION_ID = 7802
        private const val REQ_OPEN_APP = 7810
        private const val REQ_PREV = 7811
        private const val REQ_TOGGLE = 7812
        private const val REQ_NEXT = 7813
        private const val REQ_STOP = 7814

        // Shared reactive playback state observed by IslamicViewModel & UI
        private val _currentReciter = MutableStateFlow(Reciter.defaultReciters.first())
        val currentReciter: StateFlow<Reciter> = _currentReciter.asStateFlow()

        private val _currentPlayingSurah = MutableStateFlow<Int?>(null)
        val currentPlayingSurah: StateFlow<Int?> = _currentPlayingSurah.asStateFlow()

        private val _isPlaying = MutableStateFlow(false)
        val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

        private val _isLoading = MutableStateFlow(false)
        val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

        private val _isCurrentOffline = MutableStateFlow(false)
        val isCurrentOffline: StateFlow<Boolean> = _isCurrentOffline.asStateFlow()

        private val _errorMessage = MutableStateFlow<String?>(null)
        val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

        private val _positionMs = MutableStateFlow(0)
        val positionMs: StateFlow<Int> = _positionMs.asStateFlow()

        private val _durationMs = MutableStateFlow(0)
        val durationMs: StateFlow<Int> = _durationMs.asStateFlow()

        fun clearError() {
            _errorMessage.value = null
        }

        fun setError(message: String?) {
            _errorMessage.value = message
        }

        fun setReciterSelection(context: Context, reciter: Reciter) {
            val prevPlaying = _currentPlayingSurah.value
            val wasActive = _isPlaying.value || _isLoading.value
            _currentReciter.value = reciter
            _errorMessage.value = null
            if (prevPlaying != null && wasActive) {
                playSurah(context, reciter.id, prevPlaying)
            }
        }

        fun playSurah(context: Context, reciterId: String, surahNumber: Int) {
            val reciter = Reciter.defaultReciters.find { it.id == reciterId } ?: Reciter.defaultReciters.first()
            _currentReciter.value = reciter
            _errorMessage.value = null
            val intent = Intent(context, QuranAudioPlaybackService::class.java).apply {
                action = ACTION_PLAY
                putExtra(EXTRA_RECITER_ID, reciter.id)
                putExtra(EXTRA_SURAH_NUMBER, surahNumber.coerceIn(1, 114))
            }
            try {
                ContextCompat.startForegroundService(context, intent)
            } catch (_: Exception) {
                try {
                    context.startService(intent)
                } catch (_: Exception) {
                }
            }
        }

        fun sendCommand(context: Context, action: String, seekMs: Int? = null) {
            if (_currentPlayingSurah.value == null && action != ACTION_STOP) return
            val intent = Intent(context, QuranAudioPlaybackService::class.java).apply {
                this.action = action
                if (seekMs != null) putExtra(EXTRA_SEEK_MS, seekMs)
            }
            try {
                context.startService(intent)
            } catch (_: Exception) {
            }
        }
    }

    private var mediaPlayer: MediaPlayer? = null
    private var activeAudioStream: FileInputStream? = null
    private var activeAssetFd: AssetFileDescriptor? = null
    private var mediaSession: MediaSession? = null
    private var wakeLock: PowerManager.WakeLock? = null
    private val mainHandler = Handler(Looper.getMainLooper())
    private var isForegroundStarted = false
    private var playSessionToken = 0

    private val progressRunnable = object : Runnable {
        override fun run() {
            try {
                val p = mediaPlayer
                if (p != null && _isPlaying.value) {
                    val pos = p.currentPosition.coerceAtLeast(0)
                    val dur = p.duration.coerceAtLeast(0)
                    _positionMs.value = pos
                    if (dur > 0) _durationMs.value = dur
                    updateMediaSessionState()
                }
            } catch (_: Exception) {
            }
            if (_isPlaying.value) {
                mainHandler.postDelayed(this, 500L)
            }
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        QuranAudioCacheManager.initIfNeeded(applicationContext)
        createNotificationChannel()
        setupMediaSession()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_PLAY -> {
                val reciterId = intent.getStringExtra(EXTRA_RECITER_ID) ?: _currentReciter.value.id
                val surahNum = intent.getIntExtra(EXTRA_SURAH_NUMBER, _currentPlayingSurah.value ?: 1).coerceIn(1, 114)
                val reciter = Reciter.defaultReciters.find { it.id == reciterId } ?: Reciter.defaultReciters.first()
                _currentReciter.value = reciter
                _errorMessage.value = null
                startSurah(reciter, surahNum, useFallback = false, isAutoAdvance = false, startSurahForLoopGuard = surahNum)
            }
            ACTION_PAUSE -> pausePlayback()
            ACTION_RESUME -> resumePlayback()
            ACTION_TOGGLE -> {
                if (_isPlaying.value) pausePlayback() else resumePlayback()
            }
            ACTION_NEXT -> playNextSurah(isAutoAdvance = false)
            ACTION_PREV -> playPreviousSurah()
            ACTION_SEEK -> {
                val ms = intent.getIntExtra(EXTRA_SEEK_MS, 0)
                seekTo(ms)
            }
            ACTION_STOP -> stopAndCloseService()
            ACTION_SET_RECITER -> {
                val reciterId = intent.getStringExtra(EXTRA_RECITER_ID) ?: return START_NOT_STICKY
                val reciter = Reciter.defaultReciters.find { it.id == reciterId } ?: return START_NOT_STICKY
                _currentReciter.value = reciter
                val current = _currentPlayingSurah.value
                if (current != null && (_isPlaying.value || _isLoading.value)) {
                    startSurah(reciter, current, useFallback = false, isAutoAdvance = false, startSurahForLoopGuard = current)
                }
            }
        }
        return START_NOT_STICKY
    }

    private fun setupMediaSession() {
        mediaSession = MediaSession(this, "IslamicAppQuranMediaSession").apply {
            setCallback(object : MediaSession.Callback() {
                override fun onPlay() {
                    resumePlayback()
                }

                override fun onPause() {
                    pausePlayback()
                }

                override fun onSkipToNext() {
                    playNextSurah(isAutoAdvance = false)
                }

                override fun onSkipToPrevious() {
                    playPreviousSurah()
                }

                override fun onSeekTo(pos: Long) {
                    seekTo(pos.toInt())
                }

                override fun onStop() {
                    stopAndCloseService()
                }
            })
            isActive = true
        }
    }

    private fun startSurah(
        reciter: Reciter,
        surahNumber: Int,
        useFallback: Boolean,
        isAutoAdvance: Boolean,
        startSurahForLoopGuard: Int
    ) {
        val token = ++playSessionToken
        releasePlayer()

        _currentReciter.value = reciter
        _currentPlayingSurah.value = surahNumber
        _isLoading.value = true
        _isPlaying.value = false
        _positionMs.value = 0
        _durationMs.value = 0

        val localFile = QuranAudioCacheManager.getLocalFileIfValid(applicationContext, reciter.id, surahNumber)
        val bundledPath = QuranAudioCacheManager.getBundledAssetPath(surahNumber)

        val shouldUseBundled = localFile == null &&
            reciter.id == Reciter.BUNDLED_RECITER_ID &&
            bundledPath != null

        _isCurrentOffline.value = localFile != null || shouldUseBundled

        acquireWakeLock()
        updateMediaSessionMetadata()
        updateMediaSessionState()
        ensureForegroundWithNotification()

        val audioAttrs = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_MEDIA)
            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
            .build()

        try {
            if (shouldUseBundled && bundledPath != null) {
                val afd = assets.openFd(bundledPath)
                activeAssetFd = afd
                mediaPlayer = MediaPlayer().apply {
                    setAudioAttributes(audioAttrs)
                    setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                    attachListeners(this, token, reciter, surahNumber, useFallback = true, isAutoAdvance = isAutoAdvance, startSurahForLoopGuard = startSurahForLoopGuard, isLocalFile = false)
                    prepareAsync()
                }
            } else if (localFile != null) {
                val fis = FileInputStream(localFile)
                activeAudioStream = fis
                mediaPlayer = MediaPlayer().apply {
                    setAudioAttributes(audioAttrs)
                    setDataSource(fis.fd)
                    attachListeners(this, token, reciter, surahNumber, useFallback = true, isAutoAdvance = isAutoAdvance, startSurahForLoopGuard = startSurahForLoopGuard, isLocalFile = true)
                    prepareAsync()
                }
            } else {
                val audioUrl = if (useFallback) reciter.getFallbackUrl(surahNumber) else reciter.getAudioUrl(surahNumber)
                mediaPlayer = MediaPlayer().apply {
                    setAudioAttributes(audioAttrs)
                    setDataSource(audioUrl)
                    attachListeners(this, token, reciter, surahNumber, useFallback = useFallback, isAutoAdvance = isAutoAdvance, startSurahForLoopGuard = startSurahForLoopGuard, isLocalFile = false)
                    prepareAsync()
                }
            }
        } catch (_: Exception) {
            handlePlaybackFailure(token, reciter, surahNumber, useFallback, isAutoAdvance, startSurahForLoopGuard, isCorruptLocal = false)
        }
    }

    private fun attachListeners(
        player: MediaPlayer,
        token: Int,
        reciter: Reciter,
        surahNumber: Int,
        useFallback: Boolean,
        isAutoAdvance: Boolean,
        startSurahForLoopGuard: Int,
        isLocalFile: Boolean
    ) {
        player.setOnPreparedListener { mp ->
            if (token != playSessionToken) return@setOnPreparedListener
            try {
                _durationMs.value = mp.duration.coerceAtLeast(0)
                _positionMs.value = 0
                mp.start()
                _isLoading.value = false
                _isPlaying.value = true
                _errorMessage.value = null
                startProgressUpdates()
                updateMediaSessionMetadata()
                updateMediaSessionState()
                postNotification()

                // Auto-cache smaller streamed Surahs for offline reuse
                if (!_isCurrentOffline.value) {
                    QuranAudioCacheManager.downloadSurah(
                        context = applicationContext,
                        reciter = reciter,
                        surahNumber = surahNumber,
                        maxAutoBytes = 15L * 1024L * 1024L
                    )
                }
            } catch (_: Exception) {
                handlePlaybackFailure(token, reciter, surahNumber, useFallback, isAutoAdvance, startSurahForLoopGuard, isLocalFile)
            }
        }

        player.setOnCompletionListener {
            if (token != playSessionToken) return@setOnCompletionListener
            // AUTO-PLAY NEXT SURAH (e.g., 1 Al-Fatihah -> 2 Al-Baqarah -> ... -> 114 -> 1)
            val nextSurah = if (surahNumber >= 114) 1 else surahNumber + 1
            startSurah(
                reciter = reciter,
                surahNumber = nextSurah,
                useFallback = false,
                isAutoAdvance = true,
                startSurahForLoopGuard = nextSurah
            )
        }

        player.setOnErrorListener { _, _, _ ->
            if (token != playSessionToken) return@setOnErrorListener true
            handlePlaybackFailure(token, reciter, surahNumber, useFallback, isAutoAdvance, startSurahForLoopGuard, isLocalFile)
            true
        }
    }

    private fun handlePlaybackFailure(
        token: Int,
        reciter: Reciter,
        surahNumber: Int,
        useFallback: Boolean,
        isAutoAdvance: Boolean,
        startSurahForLoopGuard: Int,
        isCorruptLocal: Boolean
    ) {
        if (token != playSessionToken) return

        val bundledPath = QuranAudioCacheManager.getBundledAssetPath(surahNumber)
        if (!isCorruptLocal && !useFallback) {
            startSurah(reciter, surahNumber, useFallback = true, isAutoAdvance = isAutoAdvance, startSurahForLoopGuard = startSurahForLoopGuard)
            return
        }

        if (!isCorruptLocal && bundledPath != null && reciter.id == Reciter.BUNDLED_RECITER_ID && !_isCurrentOffline.value) {
            // Try built-in offline file for Maher if online failed
            startSurah(reciter, surahNumber, useFallback = true, isAutoAdvance = isAutoAdvance, startSurahForLoopGuard = startSurahForLoopGuard)
            return
        }

        // If auto-advancing while offline, jump forward to the next offline/bundled Surah
        // so continuous recitation (e.g. after 001 Al-Fatihah) keeps going seamlessly!
        if (isAutoAdvance) {
            val nextOffline = findNextOfflineSurah(reciter.id, surahNumber)
            if (nextOffline != null && nextOffline != startSurahForLoopGuard && nextOffline != surahNumber) {
                startSurah(
                    reciter = reciter,
                    surahNumber = nextOffline,
                    useFallback = true,
                    isAutoAdvance = true,
                    startSurahForLoopGuard = startSurahForLoopGuard
                )
                return
            }
        }

        _errorMessage.value = if (isCorruptLocal) {
            corruptAudioErrorText()
        } else {
            offlineErrorText()
        }
        stopAndCloseService(keepError = true)
    }

    private fun findNextOfflineSurah(reciterId: String, fromSurah: Int): Int? {
        for (offset in 1..114) {
            val candidate = ((fromSurah - 1 + offset) % 114) + 1
            val hasDownloaded = QuranAudioCacheManager.getLocalFileIfValid(applicationContext, reciterId, candidate) != null
            val hasBundled = reciterId == Reciter.BUNDLED_RECITER_ID && QuranAudioCacheManager.isBundled(candidate)
            if (hasDownloaded || hasBundled) {
                return candidate
            }
        }
        return null
    }

    private fun playNextSurah(isAutoAdvance: Boolean) {
        val current = _currentPlayingSurah.value ?: return
        val next = if (current >= 114) 1 else current + 1
        startSurah(_currentReciter.value, next, useFallback = false, isAutoAdvance = isAutoAdvance, startSurahForLoopGuard = next)
    }

    private fun playPreviousSurah() {
        val current = _currentPlayingSurah.value ?: return
        val prev = if (current <= 1) 114 else current - 1
        startSurah(_currentReciter.value, prev, useFallback = false, isAutoAdvance = false, startSurahForLoopGuard = prev)
    }

    private fun pausePlayback() {
        try {
            if (mediaPlayer?.isPlaying == true) {
                mediaPlayer?.pause()
            }
        } catch (_: Exception) {
        }
        mainHandler.removeCallbacks(progressRunnable)
        _isPlaying.value = false
        releaseWakeLock()
        updateMediaSessionState()
        postNotification()
    }

    private fun resumePlayback() {
        val p = mediaPlayer ?: return
        try {
            if (!_isPlaying.value && !_isLoading.value) {
                acquireWakeLock()
                p.start()
                _isPlaying.value = true
                startProgressUpdates()
                updateMediaSessionState()
                ensureForegroundWithNotification()
            }
        } catch (_: Exception) {
        }
    }

    private fun seekTo(posMs: Int) {
        val dur = _durationMs.value
        val clamped = if (dur > 0) posMs.coerceIn(0, dur) else posMs.coerceAtLeast(0)
        try {
            mediaPlayer?.seekTo(clamped)
            _positionMs.value = clamped
            updateMediaSessionState()
        } catch (_: Exception) {
        }
    }

    private fun startProgressUpdates() {
        mainHandler.removeCallbacks(progressRunnable)
        mainHandler.post(progressRunnable)
    }

    private fun releasePlayer() {
        mainHandler.removeCallbacks(progressRunnable)
        try {
            mediaPlayer?.stop()
        } catch (_: Exception) {
        }
        try {
            mediaPlayer?.release()
        } catch (_: Exception) {
        }
        mediaPlayer = null
        try {
            activeAudioStream?.close()
        } catch (_: Exception) {
        }
        activeAudioStream = null
        try {
            activeAssetFd?.close()
        } catch (_: Exception) {
        }
        activeAssetFd = null
    }

    private fun stopAndCloseService(keepError: Boolean = false) {
        playSessionToken++
        releasePlayer()
        releaseWakeLock()
        _isPlaying.value = false
        _isLoading.value = false
        _isCurrentOffline.value = false
        _currentPlayingSurah.value = null
        _positionMs.value = 0
        _durationMs.value = 0
        if (!keepError) {
            _errorMessage.value = null
        }
        updateMediaSessionState()
        if (isForegroundStarted) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                stopForeground(STOP_FOREGROUND_REMOVE)
            } else {
                @Suppress("DEPRECATION")
                stopForeground(true)
            }
            isForegroundStarted = false
        }
        stopSelf()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Quran Audio Playback",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Background Quran recitation playback controls"
                setSound(null, null)
                enableVibration(false)
                setShowBadge(false)
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
            }
            manager.createNotificationChannel(channel)
        }
    }

    private fun updateMediaSessionMetadata() {
        val surahNum = _currentPlayingSurah.value ?: return
        val surah = SurahMetadataList.surahs.find { it.number == surahNum }
        val reciter = _currentReciter.value
        val title = if (surah != null) "${surah.number}. ${surah.nameEnglish}" else "Surah $surahNum"
        val subtitle = if (surah != null) "${reciter.name} • ${surah.nameArabic}" else reciter.name
        val art = try {
            BitmapFactory.decodeResource(resources, R.drawable.ic_menu_quran_audio)
        } catch (_: Exception) {
            null
        }
        val builder = MediaMetadata.Builder()
            .putString(MediaMetadata.METADATA_KEY_TITLE, title)
            .putString(MediaMetadata.METADATA_KEY_ARTIST, subtitle)
            .putString(MediaMetadata.METADATA_KEY_ALBUM, "Holy Quran")
            .putLong(MediaMetadata.METADATA_KEY_DURATION, _durationMs.value.toLong())
        if (art != null) {
            builder.putBitmap(MediaMetadata.METADATA_KEY_ALBUM_ART, art)
        }
        mediaSession?.setMetadata(builder.build())
    }

    private fun updateMediaSessionState() {
        val state = when {
            _currentPlayingSurah.value == null -> PlaybackState.STATE_STOPPED
            _isLoading.value -> PlaybackState.STATE_BUFFERING
            _isPlaying.value -> PlaybackState.STATE_PLAYING
            else -> PlaybackState.STATE_PAUSED
        }
        val actions = PlaybackState.ACTION_PLAY or
            PlaybackState.ACTION_PAUSE or
            PlaybackState.ACTION_PLAY_PAUSE or
            PlaybackState.ACTION_SKIP_TO_NEXT or
            PlaybackState.ACTION_SKIP_TO_PREVIOUS or
            PlaybackState.ACTION_SEEK_TO or
            PlaybackState.ACTION_STOP

        val playbackState = PlaybackState.Builder()
            .setActions(actions)
            .setState(
                state,
                _positionMs.value.toLong(),
                if (_isPlaying.value) 1.0f else 0.0f
            )
            .build()
        mediaSession?.setPlaybackState(playbackState)
    }

    private fun buildNotification(): Notification {
        val surahNum = _currentPlayingSurah.value ?: 1
        val surah = SurahMetadataList.surahs.find { it.number == surahNum }
        val reciter = _currentReciter.value
        val appLang = getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
            .getString("language", "en") ?: "en"

        val title = when {
            surah != null && appLang == "am" -> "${surah.number}. ${surah.nameAmharic} (${surah.nameEnglish})"
            surah != null && appLang == "ar" -> "${surah.number}. ${surah.nameArabic}"
            surah != null -> "${surah.number}. ${surah.nameEnglish} • ${surah.nameArabic}"
            else -> "Surah $surahNum"
        }
        val subtitle = when {
            _isLoading.value && appLang == "am" -> "${reciter.name} • በመጫን ላይ..."
            _isLoading.value -> "${reciter.name} • Loading..."
            appLang == "ar" -> reciter.arabicName
            else -> reciter.name
        }

        val openAppIntent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val openAppPi = PendingIntent.getActivity(
            this,
            REQ_OPEN_APP,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val prevPi = serviceActionPi(ACTION_PREV, REQ_PREV)
        val togglePi = serviceActionPi(ACTION_TOGGLE, REQ_TOGGLE)
        val nextPi = serviceActionPi(ACTION_NEXT, REQ_NEXT)
        val stopPi = serviceActionPi(ACTION_STOP, REQ_STOP)

        val toggleIcon = if (_isPlaying.value) android.R.drawable.ic_media_pause else android.R.drawable.ic_media_play
        val toggleLabel = if (_isPlaying.value) "Pause" else "Play"

        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(this, CHANNEL_ID)
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(this)
        }

        val largeIcon = try {
            BitmapFactory.decodeResource(resources, R.drawable.ic_menu_quran_audio)
        } catch (_: Exception) {
            null
        }

        @Suppress("DEPRECATION")
        builder
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setContentTitle(title)
            .setContentText(subtitle)
            .setContentIntent(openAppPi)
            .setVisibility(Notification.VISIBILITY_PUBLIC)
            .setOngoing(_isPlaying.value || _isLoading.value)
            .setOnlyAlertOnce(true)
            .setShowWhen(false)
            .addAction(android.R.drawable.ic_media_previous, "Previous", prevPi)
            .addAction(toggleIcon, toggleLabel, togglePi)
            .addAction(android.R.drawable.ic_media_next, "Next", nextPi)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Stop", stopPi)
            .setStyle(
                Notification.MediaStyle()
                    .setMediaSession(mediaSession?.sessionToken)
                    .setShowActionsInCompactView(0, 1, 2)
            )

        if (largeIcon != null) {
            builder.setLargeIcon(largeIcon)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            builder.setColorized(false)
        }
        return builder.build()
    }

    private fun serviceActionPi(action: String, requestCode: Int): PendingIntent {
        val intent = Intent(this, QuranAudioPlaybackService::class.java).apply {
            this.action = action
        }
        return PendingIntent.getService(
            this,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun ensureForegroundWithNotification() {
        val notification = buildNotification()
        if (!isForegroundStarted) {
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    startForeground(
                        NOTIFICATION_ID,
                        notification,
                        ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK
                    )
                } else {
                    startForeground(NOTIFICATION_ID, notification)
                }
                isForegroundStarted = true
            } catch (_: Exception) {
                postNotification()
            }
        } else {
            postNotification()
        }
    }

    private fun postNotification() {
        try {
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.notify(NOTIFICATION_ID, buildNotification())
        } catch (_: Exception) {
        }
    }

    private fun acquireWakeLock() {
        try {
            if (wakeLock?.isHeld == true) return
            val pm = getSystemService(Context.POWER_SERVICE) as PowerManager
            wakeLock = pm.newWakeLock(
                PowerManager.PARTIAL_WAKE_LOCK,
                "IslamicApp:QuranAudioWakeLock"
            ).apply {
                acquire(60 * 60 * 1000L) // Safety ceiling: 1 hour per recitation segment
            }
        } catch (_: Exception) {
        }
    }

    private fun releaseWakeLock() {
        try {
            if (wakeLock?.isHeld == true) {
                wakeLock?.release()
            }
        } catch (_: Exception) {
        }
        wakeLock = null
    }

    private fun offlineErrorText(): String {
        val lang = getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
            .getString("language", "en") ?: "en"
        return when (lang) {
            "am" -> "ኢንተርኔት የለም። ይህን ሱራ ኦፍላይን ለማዳመጥ መጀመሪያ በኢንተርኔት አንድ ጊዜ ያውርዱት።"
            "ar" -> "لا يوجد اتصال بالإنترنت. قم بتنزيل السورة مرة واحدة للاستماع إليها بدون إنترنت."
            else -> "No internet connection. Download this Surah once while online to listen offline."
        }
    }

    private fun corruptAudioErrorText(): String {
        val lang = getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
            .getString("language", "en") ?: "en"
        return when (lang) {
            "am" -> "የተቀመጠው MP3 ፋይል ተበላሽቷል። እባክዎ አጥፍተው እንደገና ያውርዱት።"
            "ar" -> "ملف الصوت المحفوظ تالف. يرجى حذفه وإعادة تنزيله."
            else -> "Saved MP3 file is corrupted. Please delete and download it again."
        }
    }

    override fun onDestroy() {
        playSessionToken++
        releasePlayer()
        releaseWakeLock()
        try {
            mediaSession?.isActive = false
            mediaSession?.release()
        } catch (_: Exception) {
        }
        mediaSession = null
        super.onDestroy()
    }
}
