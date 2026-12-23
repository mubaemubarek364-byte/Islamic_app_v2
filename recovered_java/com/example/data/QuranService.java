/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.media.AudioAttributes$Builder
 *  android.media.MediaPlayer
 *  android.util.Log
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.data;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.util.Log;
import androidx.compose.runtime.internal.StabilityInferred;
import com.example.data.AudioPaddingType;
import com.example.data.Reciter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0010J\u0016\u00103\u001a\u00020\u00142\u0006\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0010J,\u00104\u001a\u0002052\u0006\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\u00102\u0014\b\u0002\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020507J\u0016\u00108\u001a\u00020\u00142\u0006\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0010J\u0006\u00109\u001a\u000205J\u0016\u0010:\u001a\u00020\u00192\u0006\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0010J\u000e\u0010;\u001a\u0002052\u0006\u0010<\u001a\u00020\u0019J\u000e\u0010=\u001a\u0002052\u0006\u00102\u001a\u00020\u0010J\u0006\u0010>\u001a\u000205J\u0006\u0010?\u001a\u000205J\u0006\u0010@\u001a\u000205J\u0010\u0010A\u001a\u0002052\b\b\u0002\u0010B\u001a\u00020\u0014J\u000e\u0010C\u001a\u0002052\u0006\u0010D\u001a\u00020\u001dJ\b\u0010E\u001a\u000205H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000eR\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000eR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000eR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u000eR\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\f\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000eR\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001d0,0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001d0,0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u000e\u00a8\u0006G"}, d2={"Lcom/example/data/QuranService;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mediaPlayer", "Landroid/media/MediaPlayer;", "_currentReciter", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/data/Reciter;", "currentReciter", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentReciter", "()Lkotlinx/coroutines/flow/StateFlow;", "_currentPlayingSurah", "", "currentPlayingSurah", "getCurrentPlayingSurah", "_isPlaying", "", "isPlaying", "_isLoading", "isLoading", "_errorMessage", "", "errorMessage", "getErrorMessage", "_playbackProgress", "", "playbackProgress", "getPlaybackProgress", "_playbackDuration", "playbackDuration", "getPlaybackDuration", "_playbackPosition", "playbackPosition", "getPlaybackPosition", "progressThread", "Ljava/lang/Thread;", "isTrackingProgress", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "_downloadProgress", "", "downloadProgress", "getDownloadProgress", "getLocalAudioFile", "Ljava/io/File;", "reciter", "surahNumber", "isSurahDownloaded", "downloadSurah", "", "onComplete", "Lkotlin/Function1;", "deleteDownloadedSurah", "clearError", "getAudioUrl", "selectReciter", "reciterId", "playSurah", "pausePlayback", "resumePlayback", "togglePlayback", "stopPlayback", "resetCurrentSurah", "seekTo", "progress", "startProgressTracker", "Companion", "app"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nQuranService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuranService.kt\ncom/example/data/QuranService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,447:1\n1#2:448\n*E\n"})
public final class QuranService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Context context;
    @Nullable
    private MediaPlayer mediaPlayer;
    @NotNull
    private final MutableStateFlow<Reciter> _currentReciter;
    @NotNull
    private final StateFlow<Reciter> currentReciter;
    @NotNull
    private final MutableStateFlow<Integer> _currentPlayingSurah;
    @NotNull
    private final StateFlow<Integer> currentPlayingSurah;
    @NotNull
    private final MutableStateFlow<Boolean> _isPlaying;
    @NotNull
    private final StateFlow<Boolean> isPlaying;
    @NotNull
    private final MutableStateFlow<Boolean> _isLoading;
    @NotNull
    private final StateFlow<Boolean> isLoading;
    @NotNull
    private final MutableStateFlow<String> _errorMessage;
    @NotNull
    private final StateFlow<String> errorMessage;
    @NotNull
    private final MutableStateFlow<Float> _playbackProgress;
    @NotNull
    private final StateFlow<Float> playbackProgress;
    @NotNull
    private final MutableStateFlow<Integer> _playbackDuration;
    @NotNull
    private final StateFlow<Integer> playbackDuration;
    @NotNull
    private final MutableStateFlow<Integer> _playbackPosition;
    @NotNull
    private final StateFlow<Integer> playbackPosition;
    @Nullable
    private Thread progressThread;
    private boolean isTrackingProgress;
    @NotNull
    private final CoroutineScope serviceScope;
    @NotNull
    private final MutableStateFlow<Map<String, Float>> _downloadProgress;
    @NotNull
    private final StateFlow<Map<String, Float>> downloadProgress;
    public static final int $stable = 8;
    @NotNull
    private static final List<Reciter> RECITERS;

    public QuranService(@NotNull Context context) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        this.context = context;
        this._currentReciter = StateFlowKt.MutableStateFlow((Object)CollectionsKt.first(RECITERS));
        this.currentReciter = FlowKt.asStateFlow(this._currentReciter);
        this._currentPlayingSurah = StateFlowKt.MutableStateFlow(null);
        this.currentPlayingSurah = FlowKt.asStateFlow(this._currentPlayingSurah);
        this._isPlaying = StateFlowKt.MutableStateFlow((Object)false);
        this.isPlaying = FlowKt.asStateFlow(this._isPlaying);
        this._isLoading = StateFlowKt.MutableStateFlow((Object)false);
        this.isLoading = FlowKt.asStateFlow(this._isLoading);
        this._errorMessage = StateFlowKt.MutableStateFlow(null);
        this.errorMessage = FlowKt.asStateFlow(this._errorMessage);
        this._playbackProgress = StateFlowKt.MutableStateFlow((Object)Float.valueOf(0.0f));
        this.playbackProgress = FlowKt.asStateFlow(this._playbackProgress);
        this._playbackDuration = StateFlowKt.MutableStateFlow((Object)0);
        this.playbackDuration = FlowKt.asStateFlow(this._playbackDuration);
        this._playbackPosition = StateFlowKt.MutableStateFlow((Object)0);
        this.playbackPosition = FlowKt.asStateFlow(this._playbackPosition);
        this.serviceScope = CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
        this._downloadProgress = StateFlowKt.MutableStateFlow((Object)MapsKt.emptyMap());
        this.downloadProgress = FlowKt.asStateFlow(this._downloadProgress);
        BuildersKt.launch$default((CoroutineScope)this.serviceScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            int label;
            final /* synthetic */ QuranService this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        Map initialMap = new LinkedHashMap();
                        File audioDir = new File(this.this$0.context.getFilesDir(), "quran_audio");
                        if (audioDir.exists()) {
                            Iterable iterable = Companion.getRECITERS();
                            boolean bl = false;
                            for (Object t : iterable) {
                                Reciter reciter = (Reciter)t;
                                boolean bl2 = false;
                                for (int i = 1; i < 115; ++i) {
                                    File file = new File(audioDir, reciter.getId() + "_" + i + ".mp3");
                                    if (!file.exists() || file.length() <= 0L) continue;
                                    initialMap.put(reciter.getId() + "_" + i, Boxing.boxFloat((float)1.0f));
                                }
                            }
                        }
                        this.this$0._downloadProgress.setValue((Object)initialMap);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    @NotNull
    public final StateFlow<Reciter> getCurrentReciter() {
        return this.currentReciter;
    }

    @NotNull
    public final StateFlow<Integer> getCurrentPlayingSurah() {
        return this.currentPlayingSurah;
    }

    @NotNull
    public final StateFlow<Boolean> isPlaying() {
        return this.isPlaying;
    }

    @NotNull
    public final StateFlow<Boolean> isLoading() {
        return this.isLoading;
    }

    @NotNull
    public final StateFlow<String> getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final StateFlow<Float> getPlaybackProgress() {
        return this.playbackProgress;
    }

    @NotNull
    public final StateFlow<Integer> getPlaybackDuration() {
        return this.playbackDuration;
    }

    @NotNull
    public final StateFlow<Integer> getPlaybackPosition() {
        return this.playbackPosition;
    }

    @NotNull
    public final StateFlow<Map<String, Float>> getDownloadProgress() {
        return this.downloadProgress;
    }

    @NotNull
    public final File getLocalAudioFile(@NotNull Reciter reciter, int surahNumber) {
        Intrinsics.checkNotNullParameter((Object)reciter, (String)"reciter");
        File audioDir = new File(this.context.getFilesDir(), "quran_audio");
        if (!audioDir.exists()) {
            audioDir.mkdirs();
        }
        return new File(audioDir, reciter.getId() + "_" + surahNumber + ".mp3");
    }

    public final boolean isSurahDownloaded(@NotNull Reciter reciter, int surahNumber) {
        Intrinsics.checkNotNullParameter((Object)reciter, (String)"reciter");
        File file = this.getLocalAudioFile(reciter, surahNumber);
        return file.exists() && file.length() > 0L;
    }

    public final void downloadSurah(@NotNull Reciter reciter, int surahNumber, @NotNull Function1<? super Boolean, Unit> onComplete) {
        Intrinsics.checkNotNullParameter((Object)reciter, (String)"reciter");
        Intrinsics.checkNotNullParameter(onComplete, (String)"onComplete");
        String key = reciter.getId() + "_" + surahNumber;
        Map currentMap = MapsKt.toMutableMap((Map)((Map)this._downloadProgress.getValue()));
        currentMap.put(key, Float.valueOf(0.01f));
        this._downloadProgress.setValue((Object)currentMap);
        BuildersKt.launch$default((CoroutineScope)this.serviceScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, reciter, surahNumber, key, onComplete, null){
            int label;
            final /* synthetic */ QuranService this$0;
            final /* synthetic */ Reciter $reciter;
            final /* synthetic */ int $surahNumber;
            final /* synthetic */ String $key;
            final /* synthetic */ Function1<Boolean, Unit> $onComplete;
            {
                this.this$0 = $receiver;
                this.$reciter = $reciter;
                this.$surahNumber = $surahNumber;
                this.$key = $key;
                this.$onComplete = $onComplete;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        File file = this.this$0.getLocalAudioFile(this.$reciter, this.$surahNumber);
                        String urlString = this.this$0.getAudioUrl(this.$reciter, this.$surahNumber);
                        try {
                            URL currentUrl = new URL(urlString);
                            HttpURLConnection connection = null;
                            int responseCode = 0;
                            int redirectCount = 0;
                            int maxRedirects = 5;
                            block8: while (true) {
                                URLConnection uRLConnection = currentUrl.openConnection();
                                Intrinsics.checkNotNull((Object)uRLConnection, (String)"null cannot be cast to non-null type java.net.HttpURLConnection");
                                connection = (HttpURLConnection)uRLConnection;
                                connection.setRequestMethod("GET");
                                connection.setConnectTimeout(15000);
                                connection.setReadTimeout(15000);
                                connection.setInstanceFollowRedirects(true);
                                connection.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/114.0.0.0 Mobile Safari/537.36");
                                connection.connect();
                                responseCode = connection.getResponseCode();
                                switch (responseCode) {
                                    case 301: 
                                    case 302: 
                                    case 303: 
                                    case 307: 
                                    case 308: {
                                        String location;
                                        if (redirectCount >= maxRedirects) {
                                            throw new Exception("Too many redirects");
                                        }
                                        if (connection.getHeaderField("Location") == null) {
                                            throw new Exception("Redirect with no Location header");
                                        }
                                        currentUrl = new URL(currentUrl, location);
                                        ++redirectCount;
                                        connection.disconnect();
                                        Log.d((String)"QuranService", (String)("Following redirect to " + location));
                                        continue block8;
                                    }
                                }
                                break;
                            }
                            if (responseCode == 200) {
                                int fileLength = connection.getContentLength();
                                InputStream inputStream = connection.getInputStream();
                                FileOutputStream outputStream = new FileOutputStream(file);
                                byte[] data = new byte[8192];
                                long total = 0L;
                                int count = 0;
                                long lastProgressUpdate = 0L;
                                while (true) {
                                    int n;
                                    int n2 = n = inputStream.read(data);
                                    boolean bl = false;
                                    count = n2;
                                    if (n == -1) break;
                                    total += (long)count;
                                    outputStream.write(data, 0, count);
                                    long now = System.currentTimeMillis();
                                    if (fileLength <= 0 || now - lastProgressUpdate <= 250L) continue;
                                    float progress = (float)total / (float)fileLength;
                                    Map updateMap = MapsKt.toMutableMap((Map)((Map)QuranService.access$get_downloadProgress$p(this.this$0).getValue()));
                                    updateMap.put(this.$key, Boxing.boxFloat((float)RangesKt.coerceIn((float)progress, (float)0.01f, (float)0.99f)));
                                    QuranService.access$get_downloadProgress$p(this.this$0).setValue((Object)updateMap);
                                    lastProgressUpdate = now;
                                }
                                outputStream.flush();
                                outputStream.close();
                                inputStream.close();
                                connection.disconnect();
                                Map updateMap = MapsKt.toMutableMap((Map)((Map)QuranService.access$get_downloadProgress$p(this.this$0).getValue()));
                                updateMap.put(this.$key, Boxing.boxFloat((float)1.0f));
                                QuranService.access$get_downloadProgress$p(this.this$0).setValue((Object)updateMap);
                                QuranService.access$get_errorMessage$p(this.this$0).setValue((Object)"download_success");
                                this.$onComplete.invoke((Object)Boxing.boxBoolean((boolean)true));
                            } else {
                                connection.disconnect();
                                file.delete();
                                Map updateMap = MapsKt.toMutableMap((Map)((Map)QuranService.access$get_downloadProgress$p(this.this$0).getValue()));
                                updateMap.put(this.$key, Boxing.boxFloat((float)-1.0f));
                                QuranService.access$get_downloadProgress$p(this.this$0).setValue((Object)updateMap);
                                QuranService.access$get_errorMessage$p(this.this$0).setValue((Object)"download_error");
                                this.$onComplete.invoke((Object)Boxing.boxBoolean((boolean)false));
                            }
                        }
                        catch (Exception e) {
                            Log.e((String)"QuranService", (String)("Error downloading surah " + this.$surahNumber), (Throwable)e);
                            if (file.exists()) {
                                file.delete();
                            }
                            Map updateMap = MapsKt.toMutableMap((Map)((Map)QuranService.access$get_downloadProgress$p(this.this$0).getValue()));
                            updateMap.put(this.$key, Boxing.boxFloat((float)-1.0f));
                            QuranService.access$get_downloadProgress$p(this.this$0).setValue((Object)updateMap);
                            QuranService.access$get_errorMessage$p(this.this$0).setValue((Object)"download_error");
                            this.$onComplete.invoke((Object)Boxing.boxBoolean((boolean)false));
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    public static /* synthetic */ void downloadSurah$default(QuranService quranService, Reciter reciter, int n, Function1 function1, int n2, Object object) {
        if ((n2 & 4) != 0) {
            function1 = QuranService::downloadSurah$lambda$0;
        }
        quranService.downloadSurah(reciter, n, (Function1<? super Boolean, Unit>)function1);
    }

    public final boolean deleteDownloadedSurah(@NotNull Reciter reciter, int surahNumber) {
        Intrinsics.checkNotNullParameter((Object)reciter, (String)"reciter");
        File file = this.getLocalAudioFile(reciter, surahNumber);
        if (file.exists()) {
            boolean deleted = file.delete();
            if (deleted) {
                String key = reciter.getId() + "_" + surahNumber;
                Map updateMap = MapsKt.toMutableMap((Map)((Map)this._downloadProgress.getValue()));
                updateMap.remove(key);
                this._downloadProgress.setValue((Object)updateMap);
            }
            return deleted;
        }
        return false;
    }

    public final void clearError() {
        this._errorMessage.setValue(null);
    }

    @NotNull
    public final String getAudioUrl(@NotNull Reciter reciter, int surahNumber) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)reciter, (String)"reciter");
        switch (WhenMappings.$EnumSwitchMapping$0[reciter.getPaddingType().ordinal()]) {
            case 1: {
                String string = "%03d.mp3";
                Object[] objectArray = new Object[]{surahNumber};
                String string2 = String.format(string, Arrays.copyOf(objectArray, objectArray.length));
                object = string2;
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"format(...)");
                break;
            }
            case 2: {
                object = surahNumber + ".mp3";
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        String fileName = object;
        return reciter.getBaseUrl() + fileName;
    }

    public final void selectReciter(@NotNull String reciterId) {
        Object v0;
        block3: {
            Intrinsics.checkNotNullParameter((Object)reciterId, (String)"reciterId");
            Iterable iterable = RECITERS;
            for (Object t : iterable) {
                Reciter reciter = (Reciter)t;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)reciter.getId(), (Object)reciterId)) continue;
                v0 = t;
                break block3;
            }
            v0 = null;
        }
        Reciter reciter = v0;
        if (reciter == null) {
            return;
        }
        Reciter reciter2 = reciter;
        this._currentReciter.setValue((Object)reciter2);
        Integer currentSurah = (Integer)this._currentPlayingSurah.getValue();
        if (currentSurah != null && (((Boolean)this._isPlaying.getValue()).booleanValue() || ((Boolean)this._isLoading.getValue()).booleanValue())) {
            this.playSurah(currentSurah);
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void playSurah(int surahNumber) {
        this.stopPlayback(false);
        this._isLoading.setValue((Object)true);
        this._currentPlayingSurah.setValue((Object)surahNumber);
        Reciter reciter = (Reciter)this._currentReciter.getValue();
        File localFile = this.getLocalAudioFile(reciter, surahNumber);
        boolean isDownloaded = localFile.exists() && localFile.length() > 0L;
        try {
            void $this$playSurah_u24lambda_u245\1;
            MediaPlayer mediaPlayer;
            MediaPlayer mediaPlayer2 = mediaPlayer = new MediaPlayer();
            QuranService quranService = this;
            boolean bl = false;
            $this$playSurah_u24lambda_u245\1.setWakeMode(this.context, 1);
            $this$playSurah_u24lambda_u245\1.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
            if (isDownloaded) {
                Log.d((String)"QuranService", (String)("Playing offline downloaded file for Surah " + surahNumber + ": " + localFile.getAbsolutePath()));
                $this$playSurah_u24lambda_u245\1.setDataSource(localFile.getAbsolutePath());
            } else {
                String string = this.getAudioUrl(reciter, surahNumber);
                Log.d((String)"QuranService", (String)("Streaming online for Surah " + surahNumber + " from URL: " + string));
                $this$playSurah_u24lambda_u245\1.setDataSource(string);
            }
            $this$playSurah_u24lambda_u245\1.setOnPreparedListener(arg_0 -> QuranService.playSurah$lambda$5$lambda$2(this, arg_0));
            $this$playSurah_u24lambda_u245\1.setOnCompletionListener(arg_0 -> QuranService.playSurah$lambda$5$lambda$3(surahNumber, this, arg_0));
            $this$playSurah_u24lambda_u245\1.setOnErrorListener((arg_0, arg_1, arg_2) -> QuranService.playSurah$lambda$5$lambda$4(this, arg_0, arg_1, arg_2));
            $this$playSurah_u24lambda_u245\1.prepareAsync();
            quranService.mediaPlayer = mediaPlayer;
        }
        catch (Exception e) {
            Log.e((String)"QuranService", (String)"Error preparing media player", (Throwable)e);
            this._isLoading.setValue((Object)false);
            this._isPlaying.setValue((Object)false);
            this._currentPlayingSurah.setValue(null);
            this._errorMessage.setValue((Object)"audio_play_error");
        }
    }

    public final void pausePlayback() {
        block3: {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer == null) break block3;
            MediaPlayer mediaPlayer2 = mediaPlayer;
            boolean bl = false;
            try {
                if (mediaPlayer2.isPlaying()) {
                    mediaPlayer2.pause();
                    this._isPlaying.setValue((Object)false);
                }
                Unit unit = Unit.INSTANCE;
            }
            catch (Exception exception) {
                Integer n = Log.e((String)"QuranService", (String)"Error pausing playback", (Throwable)exception);
            }
        }
    }

    public final void resumePlayback() {
        block3: {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer == null) break block3;
            MediaPlayer mediaPlayer2 = mediaPlayer;
            boolean bl = false;
            try {
                if (!mediaPlayer2.isPlaying()) {
                    mediaPlayer2.start();
                    this._isPlaying.setValue((Object)true);
                }
                Unit unit = Unit.INSTANCE;
            }
            catch (Exception exception) {
                Integer n = Log.e((String)"QuranService", (String)"Error resuming playback", (Throwable)exception);
            }
        }
    }

    public final void togglePlayback() {
        if (((Boolean)this._isLoading.getValue()).booleanValue()) {
            this.stopPlayback(true);
            return;
        }
        MediaPlayer mp = this.mediaPlayer;
        if (mp != null) {
            boolean bl;
            try {
                bl = mp.isPlaying();
            }
            catch (Exception e) {
                bl = false;
            }
            boolean isPlayingNow = bl;
            if (isPlayingNow) {
                this.pausePlayback();
            } else {
                this.resumePlayback();
            }
        } else {
            Integer n = (Integer)this._currentPlayingSurah.getValue();
            int surah = n != null ? n : 1;
            this.playSurah(surah);
        }
    }

    public final void stopPlayback(boolean resetCurrentSurah) {
        if (resetCurrentSurah) {
            this._currentPlayingSurah.setValue(null);
        }
        this.isTrackingProgress = false;
        Thread thread = this.progressThread;
        if (thread != null) {
            thread.interrupt();
        }
        this.progressThread = null;
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            MediaPlayer mediaPlayer2 = mediaPlayer;
            boolean bl = false;
            try {
                boolean bl2 = false;
                try {
                    bl2 = mediaPlayer2.isPlaying();
                }
                catch (Exception exception) {
                    Log.w((String)"QuranService", (String)"Could not check isPlaying", (Throwable)exception);
                }
                if (bl2) {
                    mediaPlayer2.stop();
                }
                mediaPlayer2.release();
                Unit unit = Unit.INSTANCE;
            }
            catch (Exception exception) {
                Integer n = Log.e((String)"QuranService", (String)"Error releasing player", (Throwable)exception);
            }
        }
        this.mediaPlayer = null;
        this._isPlaying.setValue((Object)false);
        this._isLoading.setValue((Object)false);
        this._playbackProgress.setValue((Object)Float.valueOf(0.0f));
        this._playbackPosition.setValue((Object)0);
        this._playbackDuration.setValue((Object)0);
    }

    public static /* synthetic */ void stopPlayback$default(QuranService quranService, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = true;
        }
        quranService.stopPlayback(bl);
    }

    public final void seekTo(float progress) {
        block1: {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer == null) break block1;
            MediaPlayer mediaPlayer2 = mediaPlayer;
            boolean bl = false;
            int n = ((Number)this._playbackDuration.getValue()).intValue();
            if (n > 0) {
                int n2 = (int)(progress * (float)n);
                mediaPlayer2.seekTo(n2);
                this._playbackPosition.setValue((Object)n2);
                this._playbackProgress.setValue((Object)Float.valueOf(progress));
            }
        }
    }

    private final void startProgressTracker() {
        block0: {
            this.isTrackingProgress = true;
            Thread thread = this.progressThread = new Thread(() -> QuranService.startProgressTracker$lambda$10(this));
            if (thread == null) break block0;
            thread.start();
        }
    }

    private static final Unit downloadSurah$lambda$0(boolean it) {
        return Unit.INSTANCE;
    }

    private static final void playSurah$lambda$5$lambda$2(QuranService this$0, MediaPlayer mp) {
        this$0._isLoading.setValue((Object)false);
        this$0._isPlaying.setValue((Object)true);
        this$0._playbackDuration.setValue((Object)mp.getDuration());
        mp.start();
        this$0.startProgressTracker();
    }

    private static final void playSurah$lambda$5$lambda$3(int $surahNumber, QuranService this$0, MediaPlayer it) {
        int nextSurah = $surahNumber + 1;
        if (nextSurah <= 114) {
            this$0.stopPlayback(false);
            this$0.playSurah(nextSurah);
        } else {
            this$0.stopPlayback(true);
        }
    }

    private static final boolean playSurah$lambda$5$lambda$4(QuranService this$0, MediaPlayer mediaPlayer, int what, int extra) {
        Log.e((String)"QuranService", (String)("MediaPlayer error: " + what + ", " + extra));
        this$0._isLoading.setValue((Object)false);
        this$0._isPlaying.setValue((Object)false);
        this$0._currentPlayingSurah.setValue(null);
        this$0._errorMessage.setValue((Object)"audio_play_error");
        return true;
    }

    private static final void startProgressTracker$lambda$10(QuranService this$0) {
        while (this$0.isTrackingProgress) {
            try {
                MediaPlayer mp = this$0.mediaPlayer;
                if (mp != null && mp.isPlaying()) {
                    int pos = mp.getCurrentPosition();
                    int dur = mp.getDuration();
                    if (dur > 0) {
                        this$0._playbackPosition.setValue((Object)pos);
                        this$0._playbackProgress.setValue((Object)Float.valueOf((float)pos / (float)dur));
                    }
                }
                Thread.sleep(500L);
            }
            catch (InterruptedException e) {
                break;
            }
            catch (Exception exception) {
            }
        }
    }

    public static final /* synthetic */ MutableStateFlow access$get_errorMessage$p(QuranService $this) {
        return $this._errorMessage;
    }

    static {
        Object[] objectArray = new Reciter[]{new Reciter("alafasy", "Mishary Rashid Alafasy (Server 1)", "\u0645\u0634\u0627\u0631\u064a \u0631\u0627\u0634\u062f \u0627\u0644\u0639\u0641\u0627\u0633\u064a (\u0633\u064a\u0631\u0641\u0631 \u0661)", "https://server8.mp3quran.net/afs/", AudioPaddingType.THREE_DIGITS), new Reciter("maher", "Maher Al-Muaiqly (Server 2)", "\u0645\u0627\u0647\u0631 \u0627\u0644\u0645\u0639\u064a\u0642\u0644\u064a (\u0633\u064a\u0631\u0641\u0631 \u0662)", "https://server12.mp3quran.net/maher/", AudioPaddingType.THREE_DIGITS), new Reciter("abdul_basit", "Abdul Basit (Server 3)", "\u0639\u0628\u062f \u0627\u0644\u0628\u0627\u0633\u0637 \u0639\u0628\u062f \u0627\u0644\u0635\u0645\u062f (\u0633\u064a\u0631\u0641\u0631 \u0663)", "https://download.quranicaudio.com/quran/abdul_basit_murattal/", AudioPaddingType.THREE_DIGITS), new Reciter("shuraim", "Sa'ud ash-Shuraym (Server 4)", "\u0633\u0639\u0648\u062f \u0627\u0644\u0634\u0631\u064a\u0645 (\u0633\u064a\u0631\u0641\u0631 \u0664)", "https://server7.mp3quran.net/shur/", AudioPaddingType.THREE_DIGITS)};
        RECITERS = CollectionsKt.listOf((Object[])objectArray);
    }

    @Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2={"Lcom/example/data/QuranService$Companion;", "", "<init>", "()V", "RECITERS", "", "Lcom/example/data/Reciter;", "getRECITERS", "()Ljava/util/List;", "app"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final List<Reciter> getRECITERS() {
            return RECITERS;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={2, 2, 0}, k=3, xi=48)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[AudioPaddingType.values().length];
            try {
                nArray[AudioPaddingType.THREE_DIGITS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AudioPaddingType.RAW_NUMBER.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}
