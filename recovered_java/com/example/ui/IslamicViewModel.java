/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.media.AudioAttributes$Builder
 *  android.media.MediaPlayer
 *  android.speech.tts.TextToSpeech
 *  android.util.Log
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.lifecycle.AndroidViewModel
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.io.CloseableKt
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function5
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.Job$DefaultImpls
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharingStarted
 *  kotlinx.coroutines.flow.SharingStarted$Companion
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.example.ui;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.example.data.CachedQuranVerse;
import com.example.data.DatabaseKt;
import com.example.data.IslamicData;
import com.example.data.IslamicDatabase;
import com.example.data.IslamicRepository;
import com.example.data.PrayerLog;
import com.example.data.PrayerTimesCalculator;
import com.example.data.QuranBookmark;
import com.example.data.QuranService;
import com.example.data.QuranVerse;
import com.example.data.Reciter;
import com.example.data.SurahMetadata;
import com.example.data.SurahMetadataList;
import com.example.data.Tasbih;
import com.example.ui.IslamicViewModel;
import com.example.ui.IslamicViewModel$special$;
import com.example.ui.IslamicViewModelKt;
import com.example.ui.Muazzin;
import com.example.ui.SurahVersesState;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\u00de\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010&\u001a\u00020'J\u000e\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0010J\u0006\u0010*\u001a\u00020'J\u0006\u0010+\u001a\u00020'J\u000e\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020\u0017J\u000e\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020!J\u000e\u00100\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0010J\u000e\u00101\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0010J\u000e\u00102\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u0010J\u000e\u00108\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0010J\u001e\u00109\u001a\b\u0012\u0004\u0012\u00020;0:2\u0006\u0010<\u001a\u00020!2\u0006\u0010)\u001a\u00020\u0010H\u0002J\u000e\u0010H\u001a\u00020'2\u0006\u0010I\u001a\u00020!J\u0016\u0010`\u001a\u00020'2\u0006\u0010a\u001a\u00020!2\u0006\u0010b\u001a\u00020\u0010J\u000e\u0010p\u001a\u00020'2\u0006\u0010q\u001a\u00020!J\u000e\u0010r\u001a\u00020'2\u0006\u0010s\u001a\u00020!J\u0006\u0010t\u001a\u00020'J\t\u0010\u009b\u0001\u001a\u00020'H\u0002J\t\u0010\u009c\u0001\u001a\u00020'H\u0002J\u0016\u0010\u00a0\u0001\u001a\u00020'2\r\u0010\u00a1\u0001\u001a\b\u0012\u0004\u0012\u00020;0:J\u0007\u0010\u00a2\u0001\u001a\u00020'J\u0010\u0010\u00a3\u0001\u001a\u00020'2\u0007\u0010\u00a4\u0001\u001a\u00020;J\u0007\u0010\u00a5\u0001\u001a\u00020'J\u001b\u0010\u00a6\u0001\u001a\u00020!2\u0007\u0010\u00a7\u0001\u001a\u00020!2\u0007\u0010\u00a8\u0001\u001a\u00020\u0010H\u0002J-\u0010\u00a9\u0001\u001a\u00020'2\u0007\u0010\u00aa\u0001\u001a\u00020K2\u0007\u0010\u00ab\u0001\u001a\u00020K2\u0007\u0010\u00ac\u0001\u001a\u00020@2\u0007\u0010\u00ad\u0001\u001a\u00020vH\u0002J\t\u0010\u00ae\u0001\u001a\u00020'H\u0002J \u0010\u00af\u0001\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0005\u0012\u00030\u00b1\u00010\u00b0\u00012\u0007\u0010\u00b2\u0001\u001a\u00020zH\u0002J\u0013\u0010\u00b3\u0001\u001a\u00030\u00b1\u00012\u0007\u0010\u00a7\u0001\u001a\u00020!H\u0002J\u0013\u0010\u00b4\u0001\u001a\u00020!2\b\u0010\u00b5\u0001\u001a\u00030\u00b1\u0001H\u0002J\u0010\u0010\u00b6\u0001\u001a\u00020'2\u0007\u0010\u00b7\u0001\u001a\u00020!J\u0010\u0010\u00b8\u0001\u001a\u00020'2\u0007\u0010\u00ac\u0001\u001a\u00020@J\u0010\u0010\u00b9\u0001\u001a\u00020'2\u0007\u0010\u00ad\u0001\u001a\u00020vJ\"\u0010\u00ba\u0001\u001a\u00020'2\u0007\u0010\u00bb\u0001\u001a\u00020!2\u0007\u0010\u00aa\u0001\u001a\u00020K2\u0007\u0010\u00ab\u0001\u001a\u00020KJ\u0018\u0010\u00bc\u0001\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00102\u0007\u0010\u00bd\u0001\u001a\u00020\u0010J\u0018\u0010\u00be\u0001\u001a\u00020'2\u0006\u0010s\u001a\u00020!2\u0007\u0010\u00bf\u0001\u001a\u00020\u0014J\u0011\u0010\u00c0\u0001\u001a\u00020'2\b\u0010\u00c1\u0001\u001a\u00030\u008a\u0001J\u0011\u0010\u00c2\u0001\u001a\u00020'2\b\u0010\u00c1\u0001\u001a\u00030\u008a\u0001J\u0019\u0010\u00c3\u0001\u001a\u00020'2\u0007\u0010\u00bb\u0001\u001a\u00020!2\u0007\u0010\u00c4\u0001\u001a\u00020\u0010J\u000f\u0010\u00c5\u0001\u001a\u00020'2\u0006\u0010q\u001a\u00020\u0010J\t\u0010\u00c6\u0001\u001a\u00020'H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012R#\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00170$0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0012R\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020504X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u00106\u001a\b\u0012\u0004\u0012\u0002050\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0012R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020!0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0012R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0012R\u0016\u0010B\u001a\n D*\u0004\u0018\u00010C0CX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010E\u001a\b\u0012\u0004\u0012\u00020!04X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020!0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0012R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bL\u0010\u0012R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020K0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0012R\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020!0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bP\u0010\u0012R\u0014\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0012R\u0014\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bV\u0010\u0012R\u0014\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bY\u0010\u0012R\u0014\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u001004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\\\u0010\u0012R\u0014\u0010]\u001a\b\u0012\u0004\u0012\u00020\u001004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b_\u0010\u0012R\u0010\u0010c\u001a\u0004\u0018\u00010dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010e\u001a\b\u0012\u0004\u0012\u00020!04X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020!0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bg\u0010\u0012R\u0014\u0010h\u001a\b\u0012\u0004\u0012\u00020\u001404X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bi\u0010\u0012R\u0014\u0010j\u001a\b\u0012\u0004\u0012\u00020!04X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020!0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bl\u0010\u0012R\u0016\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!04X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bo\u0010\u0012R\u0014\u0010u\u001a\b\u0012\u0004\u0012\u00020v04X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020v0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bx\u0010\u0012R\u0016\u0010y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010z04X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010z0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b|\u0010\u0012R\u0014\u0010}\u001a\b\u0012\u0004\u0012\u00020!04X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010~\u001a\b\u0012\u0004\u0012\u00020!0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\u0012R\u0015\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020!04X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020!0\u000f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010\u0012R\u0015\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020!04X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020!0\u000f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010\u0012R \u0010\u0086\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0087\u00010:0\u000f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010\u0012R \u0010\u0089\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008a\u00010:0\u000f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008b\u0001\u0010\u0012R \u0010\u008c\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008d\u00010:0\u000f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008e\u0001\u0010\u0012R\u001f\u0010\u008f\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0:0\u000f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0090\u0001\u0010\u0012R\u0012\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0015\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\u001404X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010\u0012R\u0017\u0010\u0096\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;04X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0097\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0\u000f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0098\u0001\u0010\u0012R\u0012\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u009a\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009a\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0015\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020\u001404X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009f\u0001\u0010\u0012\u00a8\u0006\u00c7\u0001"}, d2={"Lcom/example/ui/IslamicViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "db", "Lcom/example/data/IslamicDatabase;", "repository", "Lcom/example/data/IslamicRepository;", "quranService", "Lcom/example/data/QuranService;", "getQuranService", "()Lcom/example/data/QuranService;", "currentPlayingSurah", "Lkotlinx/coroutines/flow/StateFlow;", "", "getCurrentPlayingSurah", "()Lkotlinx/coroutines/flow/StateFlow;", "isAudioPlaying", "", "isAudioLoading", "audioProgress", "", "getAudioProgress", "audioDuration", "getAudioDuration", "audioPosition", "getAudioPosition", "currentReciter", "Lcom/example/data/Reciter;", "getCurrentReciter", "audioErrorMessage", "", "getAudioErrorMessage", "downloadProgress", "", "getDownloadProgress", "clearAudioError", "", "playSurahAudio", "surahNumber", "toggleSurahAudio", "stopSurahAudio", "seekSurahAudio", "progress", "selectReciter", "reciterId", "downloadSurah", "deleteDownloadedSurah", "isSurahDownloaded", "_surahVersesState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/ui/SurahVersesState;", "surahVersesState", "getSurahVersesState", "loadSurahVerses", "parseMultipleEditionsJson", "", "Lcom/example/data/QuranVerse;", "jsonString", "appLanguage", "getAppLanguage", "calcMethod", "Lcom/example/data/PrayerTimesCalculator$CalculationMethod;", "getCalcMethod", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "_themeMode", "themeMode", "getThemeMode", "setThemeMode", "mode", "latitude", "", "getLatitude", "longitude", "getLongitude", "locationName", "getLocationName", "_fajrAdjust", "fajrAdjust", "getFajrAdjust", "_dhuhrAdjust", "dhuhrAdjust", "getDhuhrAdjust", "_asrAdjust", "asrAdjust", "getAsrAdjust", "_maghribAdjust", "maghribAdjust", "getMaghribAdjust", "_ishaAdjust", "ishaAdjust", "getIshaAdjust", "updatePrayerAdjustment", "prayerKey", "minutes", "adhanPlayer", "Landroid/media/MediaPlayer;", "_selectedMuazzinId", "selectedMuazzinId", "getSelectedMuazzinId", "_isAdhanPlaying", "isAdhanPlaying", "_activeAdhanPrayerName", "activeAdhanPrayerName", "getActiveAdhanPrayerName", "_adhanErrorMessage", "adhanErrorMessage", "getAdhanErrorMessage", "selectMuazzin", "id", "playAdhan", "prayerName", "stopAdhan", "_asrJuristic", "Lcom/example/data/PrayerTimesCalculator$AsrJuristic;", "asrJuristic", "getAsrJuristic", "_prayerTimes", "Lcom/example/data/PrayerTimesCalculator$PrayerTimes;", "prayerTimes", "getPrayerTimes", "_nextPrayerName", "nextPrayerName", "getNextPrayerName", "_nextPrayerCountdown", "nextPrayerCountdown", "getNextPrayerCountdown", "_currentDateString", "currentDateString", "getCurrentDateString", "todayPrayerLogs", "Lcom/example/data/PrayerLog;", "getTodayPrayerLogs", "tasbihList", "Lcom/example/data/Tasbih;", "getTasbihList", "bookmarkedVerses", "Lcom/example/data/QuranBookmark;", "getBookmarkedVerses", "allCachedVerses", "getAllCachedVerses", "tts", "Landroid/speech/tts/TextToSpeech;", "_ttsReady", "ttsReady", "getTtsReady", "_ttsActiveVerse", "ttsActiveVerse", "getTtsActiveVerse", "countdownJob", "Lkotlinx/coroutines/Job;", "updateLocalDate", "initializeTts", "continuousTtsJob", "_isContinuousTtsPlaying", "isContinuousTtsPlaying", "playSurahTts", "verses", "stopSurahTts", "speakVerse", "verse", "stopSpeaking", "adjustTime", "timeStr", "minutesToAdjust", "calculateAndFormatTimes", "lat", "lng", "method", "juristic", "startCountdownTimer", "computeNextPrayer", "Lkotlin/Pair;", "", "times", "parseTimeToMillis", "formatMillisToTime", "millis", "setLanguage", "lang", "setCalcMethod", "setAsrJuristic", "selectLocationPreset", "name", "toggleBookmark", "verseNumber", "togglePrayerLog", "isCompleted", "incrementTasbih", "tasbih", "resetTasbih", "addCustomTasbih", "target", "removeTasbih", "onCleared", "app"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nIslamicViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslamicViewModel.kt\ncom/example/ui/IslamicViewModel\n+ 2 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,703:1\n189#2:704\n49#3:705\n51#3:709\n46#4:706\n51#4:708\n105#5:707\n1#6:710\n*S KotlinDebug\n*F\n+ 1 IslamicViewModel.kt\ncom/example/ui/IslamicViewModel\n*L\n356#1:704\n371#1:705\n371#1:709\n371#1:706\n371#1:708\n371#1:707\n*E\n"})
public final class IslamicViewModel
extends AndroidViewModel {
    @NotNull
    private final IslamicDatabase db;
    @NotNull
    private final IslamicRepository repository;
    @NotNull
    private final QuranService quranService;
    @NotNull
    private final StateFlow<Integer> currentPlayingSurah;
    @NotNull
    private final StateFlow<Boolean> isAudioPlaying;
    @NotNull
    private final StateFlow<Boolean> isAudioLoading;
    @NotNull
    private final StateFlow<Float> audioProgress;
    @NotNull
    private final StateFlow<Integer> audioDuration;
    @NotNull
    private final StateFlow<Integer> audioPosition;
    @NotNull
    private final StateFlow<Reciter> currentReciter;
    @NotNull
    private final StateFlow<String> audioErrorMessage;
    @NotNull
    private final StateFlow<Map<String, Float>> downloadProgress;
    @NotNull
    private final MutableStateFlow<SurahVersesState> _surahVersesState;
    @NotNull
    private final StateFlow<SurahVersesState> surahVersesState;
    @NotNull
    private final StateFlow<String> appLanguage;
    @NotNull
    private final StateFlow<PrayerTimesCalculator.CalculationMethod> calcMethod;
    private final SharedPreferences prefs;
    @NotNull
    private final MutableStateFlow<String> _themeMode;
    @NotNull
    private final StateFlow<String> themeMode;
    @NotNull
    private final StateFlow<Double> latitude;
    @NotNull
    private final StateFlow<Double> longitude;
    @NotNull
    private final StateFlow<String> locationName;
    @NotNull
    private final MutableStateFlow<Integer> _fajrAdjust;
    @NotNull
    private final StateFlow<Integer> fajrAdjust;
    @NotNull
    private final MutableStateFlow<Integer> _dhuhrAdjust;
    @NotNull
    private final StateFlow<Integer> dhuhrAdjust;
    @NotNull
    private final MutableStateFlow<Integer> _asrAdjust;
    @NotNull
    private final StateFlow<Integer> asrAdjust;
    @NotNull
    private final MutableStateFlow<Integer> _maghribAdjust;
    @NotNull
    private final StateFlow<Integer> maghribAdjust;
    @NotNull
    private final MutableStateFlow<Integer> _ishaAdjust;
    @NotNull
    private final StateFlow<Integer> ishaAdjust;
    @Nullable
    private MediaPlayer adhanPlayer;
    @NotNull
    private final MutableStateFlow<String> _selectedMuazzinId;
    @NotNull
    private final StateFlow<String> selectedMuazzinId;
    @NotNull
    private final MutableStateFlow<Boolean> _isAdhanPlaying;
    @NotNull
    private final StateFlow<Boolean> isAdhanPlaying;
    @NotNull
    private final MutableStateFlow<String> _activeAdhanPrayerName;
    @NotNull
    private final StateFlow<String> activeAdhanPrayerName;
    @NotNull
    private final MutableStateFlow<String> _adhanErrorMessage;
    @NotNull
    private final StateFlow<String> adhanErrorMessage;
    @NotNull
    private final MutableStateFlow<PrayerTimesCalculator.AsrJuristic> _asrJuristic;
    @NotNull
    private final StateFlow<PrayerTimesCalculator.AsrJuristic> asrJuristic;
    @NotNull
    private final MutableStateFlow<PrayerTimesCalculator.PrayerTimes> _prayerTimes;
    @NotNull
    private final StateFlow<PrayerTimesCalculator.PrayerTimes> prayerTimes;
    @NotNull
    private final MutableStateFlow<String> _nextPrayerName;
    @NotNull
    private final StateFlow<String> nextPrayerName;
    @NotNull
    private final MutableStateFlow<String> _nextPrayerCountdown;
    @NotNull
    private final StateFlow<String> nextPrayerCountdown;
    @NotNull
    private final MutableStateFlow<String> _currentDateString;
    @NotNull
    private final StateFlow<String> currentDateString;
    @NotNull
    private final StateFlow<List<PrayerLog>> todayPrayerLogs;
    @NotNull
    private final StateFlow<List<Tasbih>> tasbihList;
    @NotNull
    private final StateFlow<List<QuranBookmark>> bookmarkedVerses;
    @NotNull
    private final StateFlow<List<QuranVerse>> allCachedVerses;
    @Nullable
    private TextToSpeech tts;
    @NotNull
    private final MutableStateFlow<Boolean> _ttsReady;
    @NotNull
    private final StateFlow<Boolean> ttsReady;
    @NotNull
    private final MutableStateFlow<QuranVerse> _ttsActiveVerse;
    @NotNull
    private final StateFlow<QuranVerse> ttsActiveVerse;
    @Nullable
    private Job countdownJob;
    @Nullable
    private Job continuousTtsJob;
    @NotNull
    private final MutableStateFlow<Boolean> _isContinuousTtsPlaying;
    @NotNull
    private final StateFlow<Boolean> isContinuousTtsPlaying;
    public static final int $stable = 8;

    public IslamicViewModel(@NotNull Application application) {
        Intrinsics.checkNotNullParameter((Object)application, (String)"application");
        super(application);
        this.db = IslamicDatabase.Companion.getDatabase((Context)application);
        this.repository = new IslamicRepository(this.db.dao());
        this.quranService = new QuranService((Context)application);
        this.currentPlayingSurah = this.quranService.getCurrentPlayingSurah();
        this.isAudioPlaying = this.quranService.isPlaying();
        this.isAudioLoading = this.quranService.isLoading();
        this.audioProgress = this.quranService.getPlaybackProgress();
        this.audioDuration = this.quranService.getPlaybackDuration();
        this.audioPosition = this.quranService.getPlaybackPosition();
        this.currentReciter = this.quranService.getCurrentReciter();
        this.audioErrorMessage = this.quranService.getErrorMessage();
        this.downloadProgress = this.quranService.getDownloadProgress();
        this._surahVersesState = StateFlowKt.MutableStateFlow((Object)SurahVersesState.Idle.INSTANCE);
        this.surahVersesState = FlowKt.asStateFlow(this._surahVersesState);
        this.appLanguage = this.repository.getAppLanguage();
        this.calcMethod = this.repository.getCalcMethod();
        this.prefs = this.getApplication().getSharedPreferences("islamic_settings", 0);
        String string = this.prefs.getString("theme_mode", "system");
        if (string == null) {
            string = "system";
        }
        this._themeMode = StateFlowKt.MutableStateFlow((Object)string);
        this.themeMode = FlowKt.asStateFlow(this._themeMode);
        this.latitude = this.repository.getLatitude();
        this.longitude = this.repository.getLongitude();
        this.locationName = this.repository.getLocationName();
        this._fajrAdjust = StateFlowKt.MutableStateFlow((Object)this.prefs.getInt("fajr_adjust", 0));
        this.fajrAdjust = FlowKt.asStateFlow(this._fajrAdjust);
        this._dhuhrAdjust = StateFlowKt.MutableStateFlow((Object)this.prefs.getInt("dhuhr_adjust", 0));
        this.dhuhrAdjust = FlowKt.asStateFlow(this._dhuhrAdjust);
        this._asrAdjust = StateFlowKt.MutableStateFlow((Object)this.prefs.getInt("asr_adjust", 0));
        this.asrAdjust = FlowKt.asStateFlow(this._asrAdjust);
        this._maghribAdjust = StateFlowKt.MutableStateFlow((Object)this.prefs.getInt("maghrib_adjust", 0));
        this.maghribAdjust = FlowKt.asStateFlow(this._maghribAdjust);
        this._ishaAdjust = StateFlowKt.MutableStateFlow((Object)this.prefs.getInt("isha_adjust", 0));
        this.ishaAdjust = FlowKt.asStateFlow(this._ishaAdjust);
        String string2 = this.prefs.getString("selected_muazzin_id", "ali_mulla");
        if (string2 == null) {
            string2 = "ali_mulla";
        }
        this._selectedMuazzinId = StateFlowKt.MutableStateFlow((Object)string2);
        this.selectedMuazzinId = FlowKt.asStateFlow(this._selectedMuazzinId);
        this._isAdhanPlaying = StateFlowKt.MutableStateFlow((Object)false);
        this.isAdhanPlaying = FlowKt.asStateFlow(this._isAdhanPlaying);
        this._activeAdhanPrayerName = StateFlowKt.MutableStateFlow((Object)"");
        this.activeAdhanPrayerName = FlowKt.asStateFlow(this._activeAdhanPrayerName);
        this._adhanErrorMessage = StateFlowKt.MutableStateFlow(null);
        this.adhanErrorMessage = FlowKt.asStateFlow(this._adhanErrorMessage);
        this._asrJuristic = StateFlowKt.MutableStateFlow((Object)((Object)PrayerTimesCalculator.AsrJuristic.STANDARD));
        this.asrJuristic = FlowKt.asStateFlow(this._asrJuristic);
        this._prayerTimes = StateFlowKt.MutableStateFlow(null);
        this.prayerTimes = FlowKt.asStateFlow(this._prayerTimes);
        this._nextPrayerName = StateFlowKt.MutableStateFlow((Object)"");
        this.nextPrayerName = FlowKt.asStateFlow(this._nextPrayerName);
        this._nextPrayerCountdown = StateFlowKt.MutableStateFlow((Object)"");
        this.nextPrayerCountdown = FlowKt.asStateFlow(this._nextPrayerCountdown);
        this._currentDateString = StateFlowKt.MutableStateFlow((Object)"");
        this.currentDateString = FlowKt.asStateFlow(this._currentDateString);
        Flow flow = (Flow)this._currentDateString;
        boolean bl = false;
        this.todayPrayerLogs = FlowKt.stateIn((Flow)FlowKt.transformLatest((Flow)flow, (Function3)((Function3)new Function3<FlowCollector<? super List<? extends PrayerLog>>, String, Continuation<? super Unit>, Object>(null, this){
            int label;
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            final /* synthetic */ IslamicViewModel this$0;
            {
                this.this$0 = islamicViewModel;
                super(3, $completion);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        FlowCollector $this$transformLatest = (FlowCollector)this.L$0;
                        Object it = this.L$1;
                        FlowCollector flowCollector = $this$transformLatest;
                        Continuation continuation = (Continuation)this;
                        String string = (String)it;
                        boolean bl = false;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$transformLatest);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)it);
                        this.label = 1;
                        Object object2 = FlowKt.emitAll((FlowCollector)flowCollector, ((CharSequence)string).length() == 0 ? FlowKt.flowOf((Object)CollectionsKt.emptyList()) : IslamicViewModel.access$getRepository$p(this.this$0).getPrayerLogsForDate(string), (Continuation)((Continuation)this));
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        Object it = this.L$1;
                        FlowCollector $this$transformLatest = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * Ignored method signature, as it can't be verified against descriptor
             */
            public final Object invoke(FlowCollector p1, Object p2, Continuation p3) {
                var var4_4 = new /* invalid duplicate definition of identical inner class */;
                var4_4.L$0 = p1;
                var4_4.L$1 = p2;
                return var4_4.invokeSuspend(Unit.INSTANCE);
            }
        })), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), (SharingStarted)SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)5000L, (long)0L, (int)2, null), (Object)CollectionsKt.emptyList());
        this.tasbihList = FlowKt.stateIn(this.repository.getAllTasbihs(), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), (SharingStarted)SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)5000L, (long)0L, (int)2, null), (Object)CollectionsKt.emptyList());
        this.bookmarkedVerses = FlowKt.stateIn(this.repository.getAllBookmarks(), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), (SharingStarted)SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)5000L, (long)0L, (int)2, null), (Object)CollectionsKt.emptyList());
        Flow<List<CachedQuranVerse>> flow2 = this.repository.getAllCachedVerses();
        boolean bl2 = false;
        Flow<List<CachedQuranVerse>> flow3 = flow2;
        boolean bl3 = false;
        boolean bl4 = false;
        this.allCachedVerses = FlowKt.stateIn((Flow)((Flow)new Flow<List<? extends QuranVerse>>(flow3){
            final /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            public Object collect(FlowCollector collector, Continuation $completion) {
                Continuation continuation = $completion;
                FlowCollector $this$unsafeTransform_u24lambda_u240 = collector;
                boolean bl = false;
                Object object = this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240){
                    final /* synthetic */ FlowCollector $this_unsafeFlow;
                    {
                        this.$this_unsafeFlow = $receiver;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object emit(Object value, Continuation $completion) {
                        if (!($completion instanceof special$$inlined$map$1$2$1)) ** GOTO lbl-1000
                        var3_3 = $completion;
                        if ((var3_3.label & -2147483648) != 0) {
                            var3_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, $completion){
                                /* synthetic */ Object result;
                                int label;
                                Object L$0;
                                final /* synthetic */ special$$inlined$map$1$2 this$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                int I$0;
                                {
                                    this.this$0 = this$0;
                                    super($completion);
                                }

                                public final Object invokeSuspend(Object $result) {
                                    this.result = $result;
                                    this.label |= Integer.MIN_VALUE;
                                    return this.this$0.emit(null, (Continuation)this);
                                }
                            };
                        }
                        $result = $continuation.result;
                        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch ($continuation.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                var6_6 = $continuation;
                                var7_8 = value;
                                $this$map_u24lambda_u245 = this.$this_unsafeFlow;
                                $i$a$-unsafeTransform-FlowKt__TransformKt$map$1\1\49\0 = 0;
                                var10_14 = $this$map_u24lambda_u245;
                                var11_15 = (Continuation)$continuation;
                                cachedList\1 = (List)value;
                                $i$a$-map-IslamicViewModel$allCachedVerses$1\1\50\0 = false;
                                offline\1 = IslamicData.INSTANCE.getSurahs();
                                var15_19 = cachedList\1;
                                var16_20 = offline\1;
                                $i$f$map\2\52 = false;
                                var18_22 = $this$map\2;
                                destination\3 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map\2, (int)10));
                                $i$f$mapTo\3\53 = false;
                                for (T item\3 : $this$mapTo\3) {
                                    var23_27 = (CachedQuranVerse)item\3;
                                    var24_28 = destination\3;
                                    $i$a$-map-IslamicViewModel$allCachedVerses$1$1\4\55\1 = false;
                                    var24_28.add(DatabaseKt.toQuranVerse((CachedQuranVerse)it\4));
                                }
                                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)value);
                                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$completion);
                                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u245);
                                $continuation.I$0 = $i$a$-unsafeTransform-FlowKt__TransformKt$map$1\1\49\0;
                                $continuation.label = 1;
                                v0 = var10_14.emit((Object)CollectionsKt.plus((Collection)var16_20, (Iterable)((List)destination\3)), (Continuation)$continuation);
                                if (v0 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl52
                            }
                            case 1: {
                                $i$a$-unsafeTransform-FlowKt__TransformKt$map$1\1\49\0 = $continuation.I$0;
                                $this$map_u24lambda_u245 = (FlowCollector)$continuation.L$3;
                                value = $continuation.L$2;
                                $completion = $continuation.L$1;
                                value = $continuation.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl52:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }, $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        }), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), (SharingStarted)SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)5000L, (long)0L, (int)2, null), IslamicData.INSTANCE.getSurahs());
        this._ttsReady = StateFlowKt.MutableStateFlow((Object)false);
        this.ttsReady = FlowKt.asStateFlow(this._ttsReady);
        this._ttsActiveVerse = StateFlowKt.MutableStateFlow(null);
        this.ttsActiveVerse = FlowKt.asStateFlow(this._ttsActiveVerse);
        this.updateLocalDate();
        this.initializeTts();
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            int label;
            final /* synthetic */ IslamicViewModel this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        Object object2 = FlowKt.collect((Flow)FlowKt.combine((Flow)((Flow)this.this$0.getLatitude()), (Flow)((Flow)this.this$0.getLongitude()), (Flow)((Flow)this.this$0.getCalcMethod()), (Flow)((Flow)this.this$0.getAsrJuristic()), (Function5)((Function5)new Function5<Double, Double, PrayerTimesCalculator.CalculationMethod, PrayerTimesCalculator.AsrJuristic, Continuation<? super Unit>, Object>(this.this$0, null){
                            int label;
                            /* synthetic */ double D$0;
                            /* synthetic */ double D$1;
                            /* synthetic */ Object L$0;
                            /* synthetic */ Object L$1;
                            final /* synthetic */ IslamicViewModel this$0;
                            {
                                this.this$0 = $receiver;
                                super(5, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                double d = this.D$0;
                                double d2 = this.D$1;
                                PrayerTimesCalculator.CalculationMethod calculationMethod = (PrayerTimesCalculator.CalculationMethod)((Object)this.L$0);
                                PrayerTimesCalculator.AsrJuristic asrJuristic = (PrayerTimesCalculator.AsrJuristic)((Object)this.L$1);
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        void juristic;
                                        void method;
                                        void lng;
                                        void lat;
                                        ResultKt.throwOnFailure((Object)$result);
                                        this.this$0.calculateAndFormatTimes((double)lat, (double)lng, (PrayerTimesCalculator.CalculationMethod)method, (PrayerTimesCalculator.AsrJuristic)juristic);
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Object invoke(double p1, double p2, PrayerTimesCalculator.CalculationMethod p3, PrayerTimesCalculator.AsrJuristic p4, Continuation<? super Unit> p5) {
                                var var8_6 = new /* invalid duplicate definition of identical inner class */;
                                var8_6.D$0 = p1;
                                var8_6.D$1 = p2;
                                var8_6.L$0 = p3;
                                var8_6.L$1 = p4;
                                return var8_6.invokeSuspend(Unit.INSTANCE);
                            }
                        })), (Continuation)((Continuation)this));
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        Object object2 = $result;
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
        this.startCountdownTimer();
        this._isContinuousTtsPlaying = StateFlowKt.MutableStateFlow((Object)false);
        this.isContinuousTtsPlaying = FlowKt.asStateFlow(this._isContinuousTtsPlaying);
    }

    @NotNull
    public final QuranService getQuranService() {
        return this.quranService;
    }

    @NotNull
    public final StateFlow<Integer> getCurrentPlayingSurah() {
        return this.currentPlayingSurah;
    }

    @NotNull
    public final StateFlow<Boolean> isAudioPlaying() {
        return this.isAudioPlaying;
    }

    @NotNull
    public final StateFlow<Boolean> isAudioLoading() {
        return this.isAudioLoading;
    }

    @NotNull
    public final StateFlow<Float> getAudioProgress() {
        return this.audioProgress;
    }

    @NotNull
    public final StateFlow<Integer> getAudioDuration() {
        return this.audioDuration;
    }

    @NotNull
    public final StateFlow<Integer> getAudioPosition() {
        return this.audioPosition;
    }

    @NotNull
    public final StateFlow<Reciter> getCurrentReciter() {
        return this.currentReciter;
    }

    @NotNull
    public final StateFlow<String> getAudioErrorMessage() {
        return this.audioErrorMessage;
    }

    @NotNull
    public final StateFlow<Map<String, Float>> getDownloadProgress() {
        return this.downloadProgress;
    }

    public final void clearAudioError() {
        this.quranService.clearError();
    }

    public final void playSurahAudio(int surahNumber) {
        this.quranService.playSurah(surahNumber);
    }

    public final void toggleSurahAudio() {
        this.quranService.togglePlayback();
    }

    public final void stopSurahAudio() {
        QuranService.stopPlayback$default(this.quranService, false, 1, null);
    }

    public final void seekSurahAudio(float progress) {
        this.quranService.seekTo(progress);
    }

    public final void selectReciter(@NotNull String reciterId) {
        Intrinsics.checkNotNullParameter((Object)reciterId, (String)"reciterId");
        this.quranService.selectReciter(reciterId);
    }

    public final void downloadSurah(int surahNumber) {
        Reciter reciter = (Reciter)this.quranService.getCurrentReciter().getValue();
        QuranService.downloadSurah$default(this.quranService, reciter, surahNumber, null, 4, null);
    }

    public final void deleteDownloadedSurah(int surahNumber) {
        Reciter reciter = (Reciter)this.quranService.getCurrentReciter().getValue();
        this.quranService.deleteDownloadedSurah(reciter, surahNumber);
    }

    public final boolean isSurahDownloaded(int surahNumber) {
        Reciter reciter = (Reciter)this.quranService.getCurrentReciter().getValue();
        return this.quranService.isSurahDownloaded(reciter, surahNumber);
    }

    @NotNull
    public final StateFlow<SurahVersesState> getSurahVersesState() {
        return this.surahVersesState;
    }

    public final void loadSurahVerses(int surahNumber) {
        this._surahVersesState.setValue((Object)SurahVersesState.Loading.INSTANCE);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, surahNumber, null){
            Object L$0;
            int label;
            final /* synthetic */ IslamicViewModel this$0;
            final /* synthetic */ int $surahNumber;
            {
                this.this$0 = $receiver;
                this.$surahNumber = $surahNumber;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var16_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var3_3 = IslamicData.INSTANCE.getSurahs();
                        var4_4 = this.$surahNumber;
                        $i$f$filter\1\83 = false;
                        var6_8 = $this$filter\1;
                        destination\2 = new ArrayList<E>();
                        $i$f$filterTo\2\704 = false;
                        for (T element\2 : $this$filterTo\2) {
                            it\3 = (QuranVerse)element\2;
                            $i$a$-filter-IslamicViewModel$loadSurahVerses$1$offlineVerses$1\3\705\0 = false;
                            if (!(it\3.getSurahNumber() == var4_4)) continue;
                            destination\2.add(element\2);
                        }
                        offlineVerses = (List)destination\2;
                        if (((Collection)offlineVerses).isEmpty() == false) {
                            IslamicViewModel.access$get_surahVersesState$p(this.this$0).setValue((Object)new SurahVersesState.Success(offlineVerses));
                            return Unit.INSTANCE;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)offlineVerses);
                        this.label = 1;
                        v0 = IslamicViewModel.access$getRepository$p(this.this$0).getCachedVersesForSurahDirect(this.$surahNumber, (Continuation<? super List<CachedQuranVerse>>)((Continuation)this));
                        ** if (v0 != var16_2) goto lbl29
lbl28:
                        // 1 sources

                        return var16_2;
lbl29:
                        // 1 sources

                        ** GOTO lbl36
                    }
                    case 1: {
                        offlineVerses = (List)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl36:
                            // 2 sources

                            if (((Collection)(cached = (List)v0)).isEmpty() == false) {
                                var4_5 = cached;
                                var13_16 = IslamicViewModel.access$get_surahVersesState$p(this.this$0);
                                $i$f$map\4\93 = false;
                                $this$filterTo\2 = $this$map\4;
                                destination\5 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map\4, (int)10));
                                $i$f$mapTo\5\707 = false;
                                for (T item\5 : $this$mapTo\5) {
                                    it\3 = (CachedQuranVerse)item\5;
                                    var14_17 = destination\5;
                                    $i$a$-map-IslamicViewModel$loadSurahVerses$1$1\6\709\0 = false;
                                    var14_17.add(DatabaseKt.toQuranVerse((CachedQuranVerse)it\6));
                                }
                                var15_18 = (List)destination\5;
                                var13_16.setValue((Object)new SurahVersesState.Success(var15_18));
                                return Unit.INSTANCE;
                            }
                        }
                        catch (Exception e) {
                            Log.e((String)"IslamicViewModel", (String)"Error reading local Quran cache", (Throwable)e);
                        }
                        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this.this$0)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$surahNumber, this.this$0, null){
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            Object L$4;
                            int label;
                            final /* synthetic */ int $surahNumber;
                            final /* synthetic */ IslamicViewModel this$0;
                            {
                                this.$surahNumber = $surahNumber;
                                this.this$0 = $receiver;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - Removed try catching itself - possible behaviour change.
                             * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
                             * Unable to fully structure code
                             * Enabled aggressive block sorting
                             * Enabled unnecessary exception pruning
                             * Enabled aggressive exception aggregation
                             */
                            public final Object invokeSuspend(Object $result) {
                                var18_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        try {
                                            urlString = "https://api.alquran.cloud/v1/surah/" + this.$surahNumber + "/editions/quran-simple,en.sahih,am.sadiq";
                                            url = new URL(urlString);
                                            v0 = url.openConnection();
                                            Intrinsics.checkNotNull((Object)v0, (String)"null cannot be cast to non-null type java.net.HttpURLConnection");
                                            connection = (HttpURLConnection)v0;
                                            connection.setRequestMethod("GET");
                                            connection.setConnectTimeout(12000);
                                            connection.setReadTimeout(12000);
                                            if (connection.getResponseCode() != 200) break;
                                            v1 = connection.getInputStream();
                                            Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getInputStream(...)");
                                            var6_10 /* !! */  = v1;
                                            var7_11 = Charsets.UTF_8;
                                            var8_12 = new InputStreamReader(var6_10 /* !! */ , (Charset)var7_11);
                                            var9_15 = 8192;
                                            var6_10 /* !! */  = var8_12 instanceof BufferedReader != false ? (BufferedReader)var8_12 : new BufferedReader(var8_12, var9_15);
                                            var7_11 = null;
                                            try {
                                                it\1 = (BufferedReader)var6_10 /* !! */ ;
                                                $i$a$-use-IslamicViewModel$loadSurahVerses$1$2$text$1\1\111\0 = false;
                                                it\1 = TextStreamsKt.readText((Reader)((Reader)it\1));
                                            }
                                            catch (Throwable $i$a$-use-IslamicViewModel$loadSurahVerses$1$2$text$1\1\111\0) {
                                                var7_11 = $i$a$-use-IslamicViewModel$loadSurahVerses$1$2$text$1\1\111\0;
                                                throw $i$a$-use-IslamicViewModel$loadSurahVerses$1$2$text$1\1\111\0;
                                            }
                                            finally {
                                                CloseableKt.closeFinally((Closeable)var6_10 /* !! */ , (Throwable)var7_11);
                                            }
                                            text = it\1;
                                            verses = IslamicViewModel.access$parseMultipleEditionsJson(this.this$0, (String)text, this.$surahNumber);
                                            try {
                                                var7_11 = verses;
                                                var16_21 = IslamicViewModel.access$getRepository$p(this.this$0);
                                                $i$f$map\2\116 = false;
                                                $i$a$-use-IslamicViewModel$loadSurahVerses$1$2$text$1\1\111\0 = $this$map\2;
                                                destination\3 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map\2, (int)10));
                                                $i$f$mapTo\3\705 = false;
                                                for (T item\3 : $this$mapTo\3) {
                                                    var14_26 = (QuranVerse)item\3;
                                                    var17_28 = destination\3;
                                                    $i$a$-map-IslamicViewModel$loadSurahVerses$1$2$1\4\707\0 = false;
                                                    var17_28.add(DatabaseKt.toCachedQuranVerse((QuranVerse)it\4));
                                                }
                                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)urlString);
                                                this.L$1 = SpillingKt.nullOutSpilledVariable((Object)url);
                                                this.L$2 = SpillingKt.nullOutSpilledVariable((Object)connection);
                                                this.L$3 = SpillingKt.nullOutSpilledVariable((Object)text);
                                                this.L$4 = verses;
                                                this.label = 1;
                                                v2 = var16_21.insertCachedVerses((List)destination\3, (Continuation<? super Unit>)((Continuation)this));
                                            }
                                            catch (Exception e) {
                                                Log.e((String)"IslamicViewModel", (String)"Error saving verses to local cache", (Throwable)e);
                                                ** GOTO lbl87
                                            }
                                        }
                                        catch (Exception e) {
                                            Log.e((String)"IslamicViewModel", (String)("Error fetching Surah " + this.$surahNumber), (Throwable)e);
                                            v3 = IslamicViewModel.access$get_surahVersesState$p(this.this$0);
                                            v4 = e.getLocalizedMessage();
                                            if (v4 == null) {
                                                v4 = "Network error. Please check internet connection.";
                                            }
                                            v3.setValue((Object)new SurahVersesState.Error(v4));
                                            return Unit.INSTANCE;
                                        }
                                        v5 = v2;
                                        if (v2 == var18_2) {
                                            return var18_2;
                                        }
                                        ** GOTO lbl87
                                    }
                                    case 1: {
                                        verses = (List)this.L$4;
                                        text = (String)this.L$3;
                                        connection = (HttpURLConnection)this.L$2;
                                        url = (URL)this.L$1;
                                        urlString = (String)this.L$0;
                                        {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v5 = $result;
                                        }
lbl87:
                                        // 3 sources

                                        IslamicViewModel.access$get_surahVersesState$p(this.this$0).setValue((Object)new SurahVersesState.Success(verses));
                                        return Unit.INSTANCE;
                                    }
                                }
                                IslamicViewModel.access$get_surahVersesState$p(this.this$0).setValue((Object)new SurahVersesState.Error("Failed to fetch. HTTP Code: " + connection.getResponseCode()));
                                return Unit.INSTANCE;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)2, null);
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

    private final List<QuranVerse> parseMultipleEditionsJson(String jsonString, int surahNumber) {
        SurahMetadata meta;
        Object object;
        Object v5;
        Object arabicName;
        Object englishName;
        JSONObject amharicAyahs;
        JSONObject englishAyahs;
        JSONObject arabicAyahs;
        block25: {
            Object object2;
            Object object3;
            JSONObject jSONObject;
            JSONObject jSONObject2;
            JSONObject jSONObject3;
            JSONObject root = new JSONObject(jsonString);
            JSONArray dataArray = root.getJSONArray("data");
            JSONObject arabicObj = null;
            JSONObject englishObj = null;
            JSONObject amharicObj = null;
            int n = dataArray.length();
            block10: for (int i = 0; i < n; ++i) {
                JSONObject obj = dataArray.getJSONObject(i);
                JSONObject edition = obj.getJSONObject("edition");
                String identifier = edition.getString("identifier");
                if (identifier == null) continue;
                int n2 = -1;
                switch (identifier.hashCode()) {
                    case 0x22040444: {
                        if (identifier.equals("quran-simple")) {
                            n2 = 1;
                        }
                        break;
                    }
                    case 197480692: {
                        if (identifier.equals("en.sahih")) {
                            n2 = 2;
                        }
                        break;
                    }
                    case 928666428: {
                        if (identifier.equals("am.sadiq")) {
                            n2 = 3;
                        }
                        break;
                    }
                }
                switch (n2) {
                    case 1: {
                        arabicObj = obj;
                        continue block10;
                    }
                    case 2: {
                        englishObj = obj;
                        continue block10;
                    }
                    case 3: {
                        amharicObj = obj;
                    }
                }
            }
            if (arabicObj == null && dataArray.length() > 0) {
                arabicObj = dataArray.getJSONObject(0);
            }
            if (englishObj == null && dataArray.length() > 1) {
                englishObj = dataArray.getJSONObject(1);
            }
            if (amharicObj == null && dataArray.length() > 2) {
                amharicObj = dataArray.getJSONObject(2);
            }
            if ((jSONObject3 = arabicObj) == null || (jSONObject3 = jSONObject3.getJSONArray("ayahs")) == null) {
                jSONObject3 = arabicAyahs = new JSONArray();
            }
            if ((jSONObject2 = englishObj) == null || (jSONObject2 = jSONObject2.getJSONArray("ayahs")) == null) {
                jSONObject2 = englishAyahs = new JSONArray();
            }
            if ((jSONObject = amharicObj) == null || (jSONObject = jSONObject.getJSONArray("ayahs")) == null) {
                jSONObject = amharicAyahs = new JSONArray();
            }
            if ((object3 = arabicObj) == null || (object3 = object3.getString("englishName")) == null) {
                object3 = englishName = "Surah " + surahNumber;
            }
            if ((object2 = arabicObj) == null || (object2 = object2.getString("name")) == null || (object2 = StringsKt.replace$default((String)object2, (String)"\u0633\u064f\u0648\u0631\u064e\u0629\u064f ", (String)"", (boolean)false, (int)4, null)) == null || (object2 = StringsKt.replace$default((String)object2, (String)"\u0633\u0648\u0631\u0629 ", (String)"", (boolean)false, (int)4, null)) == null) {
                object2 = "";
            }
            arabicName = object2;
            Iterable iterable = SurahMetadataList.INSTANCE.getSurahs();
            for (Object t : iterable) {
                SurahMetadata surahMetadata = (SurahMetadata)t;
                boolean bl = false;
                if (!(surahMetadata.getNumber() == surahNumber)) continue;
                v5 = t;
                break block25;
            }
            v5 = null;
        }
        if ((object = (meta = (SurahMetadata)v5)) == null || (object = ((SurahMetadata)object).getNameAmharic()) == null) {
            object = englishName;
        }
        Object amharicName = object;
        List list = new ArrayList();
        int length = arabicAyahs.length();
        for (int i = 0; i < length; ++i) {
            JSONObject arAyah = arabicAyahs.getJSONObject(i);
            int verseNum = arAyah.getInt("numberInSurah");
            String arText = arAyah.getString("text");
            String enText = i < englishAyahs.length() ? englishAyahs.getJSONObject(i).getString("text") : "";
            String amText = i < amharicAyahs.length() ? amharicAyahs.getJSONObject(i).getString("text") : "";
            Intrinsics.checkNotNull((Object)arText);
            Intrinsics.checkNotNull((Object)enText);
            Intrinsics.checkNotNull((Object)amText);
            list.add(new QuranVerse(surahNumber, (String)englishName, (String)arabicName, (String)amharicName, verseNum, arText, enText, amText));
        }
        return list;
    }

    @NotNull
    public final StateFlow<String> getAppLanguage() {
        return this.appLanguage;
    }

    @NotNull
    public final StateFlow<PrayerTimesCalculator.CalculationMethod> getCalcMethod() {
        return this.calcMethod;
    }

    @NotNull
    public final StateFlow<String> getThemeMode() {
        return this.themeMode;
    }

    public final void setThemeMode(@NotNull String mode) {
        Intrinsics.checkNotNullParameter((Object)mode, (String)"mode");
        this._themeMode.setValue((Object)mode);
        this.prefs.edit().putString("theme_mode", mode).apply();
    }

    @NotNull
    public final StateFlow<Double> getLatitude() {
        return this.latitude;
    }

    @NotNull
    public final StateFlow<Double> getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final StateFlow<String> getLocationName() {
        return this.locationName;
    }

    @NotNull
    public final StateFlow<Integer> getFajrAdjust() {
        return this.fajrAdjust;
    }

    @NotNull
    public final StateFlow<Integer> getDhuhrAdjust() {
        return this.dhuhrAdjust;
    }

    @NotNull
    public final StateFlow<Integer> getAsrAdjust() {
        return this.asrAdjust;
    }

    @NotNull
    public final StateFlow<Integer> getMaghribAdjust() {
        return this.maghribAdjust;
    }

    @NotNull
    public final StateFlow<Integer> getIshaAdjust() {
        return this.ishaAdjust;
    }

    public final void updatePrayerAdjustment(@NotNull String prayerKey, int minutes) {
        Intrinsics.checkNotNullParameter((Object)prayerKey, (String)"prayerKey");
        String string = prayerKey.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toLowerCase(...)");
        String key = string;
        this.prefs.edit().putInt(key + "_adjust", minutes).apply();
        switch (key) {
            case "fajr": {
                this._fajrAdjust.setValue((Object)minutes);
                break;
            }
            case "dhuhr": {
                this._dhuhrAdjust.setValue((Object)minutes);
                break;
            }
            case "asr": {
                this._asrAdjust.setValue((Object)minutes);
                break;
            }
            case "maghrib": {
                this._maghribAdjust.setValue((Object)minutes);
                break;
            }
            case "isha": {
                this._ishaAdjust.setValue((Object)minutes);
            }
        }
        this.calculateAndFormatTimes(((Number)this.latitude.getValue()).doubleValue(), ((Number)this.longitude.getValue()).doubleValue(), (PrayerTimesCalculator.CalculationMethod)((Object)this.calcMethod.getValue()), (PrayerTimesCalculator.AsrJuristic)((Object)this._asrJuristic.getValue()));
    }

    @NotNull
    public final StateFlow<String> getSelectedMuazzinId() {
        return this.selectedMuazzinId;
    }

    @NotNull
    public final StateFlow<Boolean> isAdhanPlaying() {
        return this.isAdhanPlaying;
    }

    @NotNull
    public final StateFlow<String> getActiveAdhanPrayerName() {
        return this.activeAdhanPrayerName;
    }

    @NotNull
    public final StateFlow<String> getAdhanErrorMessage() {
        return this.adhanErrorMessage;
    }

    public final void selectMuazzin(@NotNull String id) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this._selectedMuazzinId.setValue((Object)id);
        this.prefs.edit().putString("selected_muazzin_id", id).apply();
        if (((Boolean)this._isAdhanPlaying.getValue()).booleanValue()) {
            String prayer = (String)this._activeAdhanPrayerName.getValue();
            this.stopAdhan();
            this.playAdhan(prayer);
        }
    }

    public final void playAdhan(@NotNull String prayerName) {
        Muazzin muazzin;
        Object v0;
        block2: {
            Intrinsics.checkNotNullParameter((Object)prayerName, (String)"prayerName");
            this.stopSurahAudio();
            this.stopSpeaking();
            this.stopAdhan();
            Iterable iterable = IslamicViewModelKt.getMUAZZINS();
            for (Object t : iterable) {
                Muazzin muazzin2 = (Muazzin)t;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)muazzin2.getId(), (Object)this._selectedMuazzinId.getValue())) continue;
                v0 = t;
                break block2;
            }
            v0 = null;
        }
        if ((muazzin = (Muazzin)v0) == null) {
            muazzin = (Muazzin)CollectionsKt.first(IslamicViewModelKt.getMUAZZINS());
        }
        Muazzin muazzin3 = muazzin;
        this._activeAdhanPrayerName.setValue((Object)prayerName);
        this._isAdhanPlaying.setValue((Object)true);
        this._adhanErrorMessage.setValue(null);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, muazzin3, null){
            int label;
            final /* synthetic */ IslamicViewModel this$0;
            final /* synthetic */ Muazzin $muazzin;
            {
                this.this$0 = $receiver;
                this.$muazzin = $muazzin;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        try {
                            MediaPlayer mediaPlayer = new MediaPlayer();
                            Muazzin muazzin = this.$muazzin;
                            IslamicViewModel islamicViewModel = this.this$0;
                            MediaPlayer mediaPlayer2 = mediaPlayer;
                            boolean bl = false;
                            mediaPlayer2.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
                            mediaPlayer2.setDataSource(muazzin.getUrl());
                            mediaPlayer2.prepare();
                            mediaPlayer2.start();
                            mediaPlayer2.setOnCompletionListener(arg_0 -> playAdhan.1.invokeSuspend$lambda$2$lambda$0(islamicViewModel, arg_0));
                            mediaPlayer2.setOnErrorListener((arg_0, arg_1, arg_2) -> playAdhan.1.invokeSuspend$lambda$2$lambda$1(islamicViewModel, arg_0, arg_1, arg_2));
                            MediaPlayer player = mediaPlayer;
                            IslamicViewModel.access$setAdhanPlayer$p(this.this$0, player);
                        }
                        catch (Exception e) {
                            Log.e((String)"IslamicViewModel", (String)"Error starting Adhan", (Throwable)e);
                            IslamicViewModel.access$get_adhanErrorMessage$p(this.this$0).setValue((Object)("Error: " + e.getLocalizedMessage()));
                            this.this$0.stopAdhan();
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

            private static final void invokeSuspend$lambda$2$lambda$0(IslamicViewModel this$0, MediaPlayer it) {
                this$0.stopAdhan();
            }

            private static final boolean invokeSuspend$lambda$2$lambda$1(IslamicViewModel this$0, MediaPlayer mediaPlayer, int what, int extra) {
                Log.e((String)"IslamicViewModel", (String)("Adhan error: " + what + ", " + extra));
                IslamicViewModel.access$get_adhanErrorMessage$p(this$0).setValue((Object)"Failed to play Adhan. Check connection.");
                this$0.stopAdhan();
                return true;
            }
        }), (int)2, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void stopAdhan() {
        try {
            MediaPlayer mediaPlayer = this.adhanPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
            MediaPlayer mediaPlayer2 = this.adhanPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.release();
            }
        }
        catch (Exception e) {
            Log.e((String)"IslamicViewModel", (String)"Error stopping Adhan", (Throwable)e);
        }
        finally {
            this.adhanPlayer = null;
            this._isAdhanPlaying.setValue((Object)false);
            this._activeAdhanPrayerName.setValue((Object)"");
        }
    }

    @NotNull
    public final StateFlow<PrayerTimesCalculator.AsrJuristic> getAsrJuristic() {
        return this.asrJuristic;
    }

    @NotNull
    public final StateFlow<PrayerTimesCalculator.PrayerTimes> getPrayerTimes() {
        return this.prayerTimes;
    }

    @NotNull
    public final StateFlow<String> getNextPrayerName() {
        return this.nextPrayerName;
    }

    @NotNull
    public final StateFlow<String> getNextPrayerCountdown() {
        return this.nextPrayerCountdown;
    }

    @NotNull
    public final StateFlow<String> getCurrentDateString() {
        return this.currentDateString;
    }

    @NotNull
    public final StateFlow<List<PrayerLog>> getTodayPrayerLogs() {
        return this.todayPrayerLogs;
    }

    @NotNull
    public final StateFlow<List<Tasbih>> getTasbihList() {
        return this.tasbihList;
    }

    @NotNull
    public final StateFlow<List<QuranBookmark>> getBookmarkedVerses() {
        return this.bookmarkedVerses;
    }

    @NotNull
    public final StateFlow<List<QuranVerse>> getAllCachedVerses() {
        return this.allCachedVerses;
    }

    @NotNull
    public final StateFlow<Boolean> getTtsReady() {
        return this.ttsReady;
    }

    @NotNull
    public final StateFlow<QuranVerse> getTtsActiveVerse() {
        return this.ttsActiveVerse;
    }

    private final void updateLocalDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String string = sdf.format(new Date());
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"format(...)");
        this._currentDateString.setValue((Object)string);
    }

    private final void initializeTts() {
        try {
            this.tts = new TextToSpeech((Context)this.getApplication(), arg_0 -> IslamicViewModel.initializeTts$lambda$5(this, arg_0));
        }
        catch (Exception e) {
            Log.e((String)"IslamicViewModel", (String)"Error starting TTS", (Throwable)e);
        }
    }

    @NotNull
    public final StateFlow<Boolean> isContinuousTtsPlaying() {
        return this.isContinuousTtsPlaying;
    }

    public final void playSurahTts(@NotNull List<QuranVerse> verses) {
        Intrinsics.checkNotNullParameter(verses, (String)"verses");
        this.stopSurahAudio();
        this.stopSpeaking();
        this._isContinuousTtsPlaying.setValue((Object)true);
        this.continuousTtsJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(verses, this, null){
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ List<QuranVerse> $verses;
            final /* synthetic */ IslamicViewModel this$0;
            {
                this.$verses = $verses;
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                block0 : switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var2_3 = this.$verses.iterator();
lbl6:
                        // 3 sources

                        while (var2_3.hasNext()) {
                            verse = (QuranVerse)var2_3.next();
                            if (!((Boolean)IslamicViewModel.access$get_isContinuousTtsPlaying$p(this.this$0).getValue()).booleanValue()) break block0;
                            this.this$0.speakVerse(verse);
                            this.L$0 = var2_3;
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)verse);
                            this.label = 1;
                            v0 = DelayKt.delay((long)350L, (Continuation)((Continuation)this));
                            if (v0 == var4_2) {
                                return var4_2;
                            }
                            ** GOTO lbl23
                        }
                        break;
                    }
                    case 1: {
                        verse = (QuranVerse)this.L$1;
                        var2_3 = (Iterator)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl23:
                        // 3 sources

                        while (true) {
                            v1 = IslamicViewModel.access$getTts$p(this.this$0);
                            v2 = v1 != null ? v1.isSpeaking() : false;
                            if (!v2 || !((Boolean)IslamicViewModel.access$get_isContinuousTtsPlaying$p(this.this$0).getValue()).booleanValue()) break block0;
                            this.L$0 = var2_3;
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)verse);
                            this.label = 2;
                            v3 = DelayKt.delay((long)100L, (Continuation)((Continuation)this));
                            if (v3 != var4_2) continue;
                            return var4_2;
                        }
                    }
                    case 2: {
                        verse = (QuranVerse)this.L$1;
                        var2_3 = (Iterator)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
                        ** continue;
                    }
                }
                this.L$0 = var2_3;
                this.L$1 = SpillingKt.nullOutSpilledVariable((Object)verse);
                this.label = 3;
                v4 = DelayKt.delay((long)850L, (Continuation)((Continuation)this));
                if (v4 != var4_2) ** GOTO lbl6
                return var4_2;
                {
                    case 3: {
                        verse = (QuranVerse)this.L$1;
                        var2_3 = (Iterator)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
                        ** GOTO lbl6
                    }
                }
                IslamicViewModel.access$get_isContinuousTtsPlaying$p(this.this$0).setValue((Object)Boxing.boxBoolean((boolean)false));
                IslamicViewModel.access$get_ttsActiveVerse$p(this.this$0).setValue(null);
                return Unit.INSTANCE;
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

    public final void stopSurahTts() {
        Job job = this.continuousTtsJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default((Job)job, null, (int)1, null);
        }
        this.continuousTtsJob = null;
        this._isContinuousTtsPlaying.setValue((Object)false);
        this.stopSpeaking();
    }

    public final void speakVerse(@NotNull QuranVerse verse) {
        Locale locale;
        Intrinsics.checkNotNullParameter((Object)verse, (String)"verse");
        TextToSpeech textToSpeech = this.tts;
        if (textToSpeech == null) {
            return;
        }
        TextToSpeech speechEngine = textToSpeech;
        if (!((Boolean)this._ttsReady.getValue()).booleanValue()) {
            return;
        }
        this._ttsActiveVerse.setValue((Object)verse);
        String lang = (String)this.appLanguage.getValue();
        Locale locale2 = locale = Intrinsics.areEqual((Object)lang, (Object)"ar") ? new Locale("ar") : Locale.US;
        String speechText = Intrinsics.areEqual((Object)lang, (Object)"ar") ? verse.getCleanTextArabic() : (Intrinsics.areEqual((Object)lang, (Object)"am") ? verse.getTextAmharic() : verse.getTextEnglish());
        int languageCheck = speechEngine.setLanguage(locale);
        switch (languageCheck) {
            case -2: 
            case -1: {
                speechEngine.setLanguage(Locale.US);
                int n = speechEngine.speak((CharSequence)verse.getTextEnglish(), 0, null, "verse_" + verse.getVerseNumber());
                break;
            }
            default: {
                int n = speechEngine.speak((CharSequence)speechText, 0, null, "verse_" + verse.getVerseNumber());
            }
        }
    }

    public final void stopSpeaking() {
        Job job = this.continuousTtsJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default((Job)job, null, (int)1, null);
        }
        this.continuousTtsJob = null;
        this._isContinuousTtsPlaying.setValue((Object)false);
        TextToSpeech textToSpeech = this.tts;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
        this._ttsActiveVerse.setValue(null);
    }

    private final String adjustTime(String timeStr, int minutesToAdjust) {
        String string;
        if (minutesToAdjust == 0) {
            return timeStr;
        }
        try {
            Calendar calendar;
            String[] stringArray = new String[]{":"};
            List parts = StringsKt.split$default((CharSequence)timeStr, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
            int hours = Integer.parseInt((String)parts.get(0));
            int minutes = Integer.parseInt((String)parts.get(1));
            Calendar calendar2 = calendar = Calendar.getInstance();
            boolean bl = false;
            calendar2.set(11, hours);
            calendar2.set(12, minutes);
            calendar2.add(12, minutesToAdjust);
            Calendar calendar3 = calendar;
            SimpleDateFormat format = new SimpleDateFormat("HH:mm", Locale.US);
            string = format.format(calendar3.getTime());
            Intrinsics.checkNotNull((Object)string);
        }
        catch (Exception e) {
            string = timeStr;
        }
        return string;
    }

    private final void calculateAndFormatTimes(double lat, double lng, PrayerTimesCalculator.CalculationMethod method, PrayerTimesCalculator.AsrJuristic juristic) {
        PrayerTimesCalculator.PrayerTimes times = PrayerTimesCalculator.calculateTimes$default(PrayerTimesCalculator.INSTANCE, lat, lng, 0.0, null, method, juristic, 12, null);
        PrayerTimesCalculator.PrayerTimes adjustedTimes = PrayerTimesCalculator.PrayerTimes.copy$default(times, this.adjustTime(times.getFajr(), ((Number)this._fajrAdjust.getValue()).intValue()), null, this.adjustTime(times.getDhuhr(), ((Number)this._dhuhrAdjust.getValue()).intValue()), this.adjustTime(times.getAsr(), ((Number)this._asrAdjust.getValue()).intValue()), this.adjustTime(times.getMaghrib(), ((Number)this._maghribAdjust.getValue()).intValue()), this.adjustTime(times.getIsha(), ((Number)this._ishaAdjust.getValue()).intValue()), 2, null);
        this._prayerTimes.setValue((Object)adjustedTimes);
    }

    private final void startCountdownTimer() {
        Job job = this.countdownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default((Job)job, null, (int)1, null);
        }
        this.countdownJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            Object L$0;
            int label;
            final /* synthetic */ IslamicViewModel this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
lbl6:
                        // 2 sources

                        while (true) {
                            IslamicViewModel.access$updateLocalDate(this.this$0);
                            times = (PrayerTimesCalculator.PrayerTimes)IslamicViewModel.access$get_prayerTimes$p(this.this$0).getValue();
                            if (times != null) {
                                next = IslamicViewModel.access$computeNextPrayer(this.this$0, times);
                                IslamicViewModel.access$get_nextPrayerName$p(this.this$0).setValue(next.getFirst());
                                IslamicViewModel.access$get_nextPrayerCountdown$p(this.this$0).setValue((Object)IslamicViewModel.access$formatMillisToTime(this.this$0, ((Number)next.getSecond()).longValue()));
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)times);
                            this.label = 1;
                            v0 = DelayKt.delay((long)1000L, (Continuation)((Continuation)this));
                            if (v0 != var4_2) continue;
                            return var4_2;
                        }
                    }
                    case 1: {
                        times = (PrayerTimesCalculator.PrayerTimes)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
                        ** continue;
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

    private final Pair<String, Long> computeNextPrayer(PrayerTimesCalculator.PrayerTimes times) {
        Calendar now = Calendar.getInstance();
        int currentHour = now.get(11);
        int currentMinute = now.get(12);
        int currentSecond = now.get(13);
        long currentMillis = (currentHour * 3600 + currentMinute * 60 + currentSecond) * 1000;
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"Fajr", (Object)this.parseTimeToMillis(times.getFajr())), TuplesKt.to((Object)"Sunrise", (Object)this.parseTimeToMillis(times.getSunrise())), TuplesKt.to((Object)"Dhuhr", (Object)this.parseTimeToMillis(times.getDhuhr())), TuplesKt.to((Object)"Asr", (Object)this.parseTimeToMillis(times.getAsr())), TuplesKt.to((Object)"Maghrib", (Object)this.parseTimeToMillis(times.getMaghrib())), TuplesKt.to((Object)"Isha", (Object)this.parseTimeToMillis(times.getIsha()))};
        List prayerTimePairs = CollectionsKt.listOf((Object[])pairArray);
        for (Pair pair : prayerTimePairs) {
            if (((Number)pair.getSecond()).longValue() <= currentMillis) continue;
            return new Pair(pair.getFirst(), (Object)(((Number)pair.getSecond()).longValue() - currentMillis));
        }
        long fajrTomorrowMillis = this.parseTimeToMillis(times.getFajr()) + (long)86400000;
        return new Pair((Object)"Fajr", (Object)(fajrTomorrowMillis - currentMillis));
    }

    private final long parseTimeToMillis(String timeStr) {
        long l;
        try {
            String[] stringArray = new String[]{":"};
            List parts = StringsKt.split$default((CharSequence)timeStr, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
            int h = Integer.parseInt((String)parts.get(0));
            int m = Integer.parseInt((String)parts.get(1));
            l = (h * 3600 + m * 60) * 1000;
        }
        catch (Exception e) {
            l = 0L;
        }
        return l;
    }

    private final String formatMillisToTime(long millis) {
        long totalSeconds = millis / (long)1000;
        long hours = totalSeconds / (long)3600;
        long minutes = totalSeconds % (long)3600 / (long)60;
        long seconds = totalSeconds % (long)60;
        String string = "%02d:%02d:%02d";
        Object[] objectArray = new Object[]{hours, minutes, seconds};
        String string2 = String.format(string, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"format(...)");
        return string2;
    }

    public final void setLanguage(@NotNull String lang) {
        Intrinsics.checkNotNullParameter((Object)lang, (String)"lang");
        this.repository.setAppLanguage(lang);
    }

    public final void setCalcMethod(@NotNull PrayerTimesCalculator.CalculationMethod method) {
        Intrinsics.checkNotNullParameter((Object)((Object)method), (String)"method");
        this.repository.setCalculationMethod(method);
    }

    public final void setAsrJuristic(@NotNull PrayerTimesCalculator.AsrJuristic juristic) {
        Intrinsics.checkNotNullParameter((Object)((Object)juristic), (String)"juristic");
        this._asrJuristic.setValue((Object)juristic);
    }

    public final void selectLocationPreset(@NotNull String name, double lat, double lng) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.repository.setLocation(name, lat, lng);
    }

    public final void toggleBookmark(int surahNumber, int verseNumber) {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, surahNumber, verseNumber, null){
            Object L$0;
            int I$0;
            int label;
            final /* synthetic */ IslamicViewModel this$0;
            final /* synthetic */ int $surahNumber;
            final /* synthetic */ int $verseNumber;
            {
                this.this$0 = $receiver;
                this.$surahNumber = $surahNumber;
                this.$verseNumber = $verseNumber;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var12_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        list = (List)this.this$0.getBookmarkedVerses().getValue();
                        var4_6 = list;
                        var5_7 = this.$surahNumber;
                        var6_8 = this.$verseNumber;
                        $i$f$any\1\630 = false;
                        if (!($this$any\1 instanceof Collection) || !((Collection)$this$any\1).isEmpty()) ** GOTO lbl13
                        v0 = 0;
                        ** GOTO lbl20
lbl13:
                        // 2 sources

                        for (T element\1 : $this$any\1) {
                            it\2 = (QuranBookmark)element\1;
                            $i$a$-any-IslamicViewModel$toggleBookmark$1$isBookmarked$1\2\705\0 = false;
                            if (!(it\2.getSurahNumber() == var5_7 && it\2.getVerseNumber() == var6_8)) continue;
                            v0 = 1;
                            ** GOTO lbl20
                        }
                        v0 = isBookmarked = 0;
lbl20:
                        // 3 sources

                        if (isBookmarked == 0) break;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)list);
                        this.I$0 = isBookmarked;
                        this.label = 1;
                        v1 = IslamicViewModel.access$getRepository$p(this.this$0).removeBookmark(this.$surahNumber, this.$verseNumber, (Continuation<? super Unit>)((Continuation)this));
                        if (v1 == var12_2) {
                            return var12_2;
                        }
                        ** GOTO lbl46
                    }
                    case 1: {
                        isBookmarked = this.I$0;
                        list = (List)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
                        ** GOTO lbl46
                    }
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)list);
                this.I$0 = isBookmarked;
                this.label = 2;
                v2 = IslamicViewModel.access$getRepository$p(this.this$0).addBookmark(this.$surahNumber, this.$verseNumber, (Continuation<? super Unit>)((Continuation)this));
                if (v2 == var12_2) {
                    return var12_2;
                }
                ** GOTO lbl46
                {
                    case 2: {
                        isBookmarked = this.I$0;
                        list = (List)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl46:
                        // 4 sources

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

    public final void togglePrayerLog(@NotNull String prayerName, boolean isCompleted) {
        Intrinsics.checkNotNullParameter((Object)prayerName, (String)"prayerName");
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, prayerName, isCompleted, null){
            int label;
            final /* synthetic */ IslamicViewModel this$0;
            final /* synthetic */ String $prayerName;
            final /* synthetic */ boolean $isCompleted;
            {
                this.this$0 = $receiver;
                this.$prayerName = $prayerName;
                this.$isCompleted = $isCompleted;
                super(2, $completion);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        Object object2 = IslamicViewModel.access$getRepository$p(this.this$0).logPrayer((String)IslamicViewModel.access$get_currentDateString$p(this.this$0).getValue(), this.$prayerName, this.$isCompleted, (Continuation<? super Unit>)((Continuation)this));
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        Object object2 = $result;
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

    public final void incrementTasbih(@NotNull Tasbih tasbih) {
        Intrinsics.checkNotNullParameter((Object)tasbih, (String)"tasbih");
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(tasbih, this, null){
            int I$0;
            int label;
            final /* synthetic */ Tasbih $tasbih;
            final /* synthetic */ IslamicViewModel this$0;
            {
                this.$tasbih = $tasbih;
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        int updatedCount;
                        ResultKt.throwOnFailure((Object)$result);
                        this.I$0 = updatedCount = (this.$tasbih.getCount() + 1) % (this.$tasbih.getTarget() + 1);
                        this.label = 1;
                        Object object2 = IslamicViewModel.access$getRepository$p(this.this$0).saveTasbih(Tasbih.copy$default(this.$tasbih, 0, null, updatedCount, 0, 0L, 27, null), (Continuation<? super Unit>)((Continuation)this));
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        int updatedCount = this.I$0;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object2 = $result;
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

    public final void resetTasbih(@NotNull Tasbih tasbih) {
        Intrinsics.checkNotNullParameter((Object)tasbih, (String)"tasbih");
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, tasbih, null){
            int label;
            final /* synthetic */ IslamicViewModel this$0;
            final /* synthetic */ Tasbih $tasbih;
            {
                this.this$0 = $receiver;
                this.$tasbih = $tasbih;
                super(2, $completion);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        Object object2 = IslamicViewModel.access$getRepository$p(this.this$0).saveTasbih(Tasbih.copy$default(this.$tasbih, 0, null, 0, 0, 0L, 27, null), (Continuation<? super Unit>)((Continuation)this));
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        Object object2 = $result;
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

    public final void addCustomTasbih(@NotNull String name, int target) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, name, target, null){
            int label;
            final /* synthetic */ IslamicViewModel this$0;
            final /* synthetic */ String $name;
            final /* synthetic */ int $target;
            {
                this.this$0 = $receiver;
                this.$name = $name;
                this.$target = $target;
                super(2, $completion);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        Object object2 = IslamicViewModel.access$getRepository$p(this.this$0).saveTasbih(new Tasbih(0, this.$name, 0, this.$target, 0L, 17, null), (Continuation<? super Unit>)((Continuation)this));
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        Object object2 = $result;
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

    public final void removeTasbih(int id) {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)((ViewModel)this)), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, id, null){
            int label;
            final /* synthetic */ IslamicViewModel this$0;
            final /* synthetic */ int $id;
            {
                this.this$0 = $receiver;
                this.$id = $id;
                super(2, $completion);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        Object object2 = IslamicViewModel.access$getRepository$p(this.this$0).deleteTasbih(this.$id, (Continuation<? super Unit>)((Continuation)this));
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        Object object2 = $result;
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

    protected void onCleared() {
        super.onCleared();
        Job job = this.countdownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default((Job)job, null, (int)1, null);
        }
        TextToSpeech textToSpeech = this.tts;
        if (textToSpeech != null) {
            textToSpeech.shutdown();
        }
        QuranService.stopPlayback$default(this.quranService, false, 1, null);
        this.stopAdhan();
    }

    private static final void initializeTts$lambda$5(IslamicViewModel this$0, int status) {
        if (status == 0) {
            this$0._ttsReady.setValue((Object)true);
        } else {
            Log.e((String)"IslamicViewModel", (String)"TextToSpeech initialization failed.");
        }
    }

    public static final /* synthetic */ MutableStateFlow access$get_surahVersesState$p(IslamicViewModel $this) {
        return $this._surahVersesState;
    }

    public static final /* synthetic */ IslamicRepository access$getRepository$p(IslamicViewModel $this) {
        return $this.repository;
    }

    public static final /* synthetic */ List access$parseMultipleEditionsJson(IslamicViewModel $this, String jsonString, int surahNumber) {
        return $this.parseMultipleEditionsJson(jsonString, surahNumber);
    }

    public static final /* synthetic */ void access$setAdhanPlayer$p(IslamicViewModel $this, MediaPlayer mediaPlayer) {
        $this.adhanPlayer = mediaPlayer;
    }

    public static final /* synthetic */ MutableStateFlow access$get_adhanErrorMessage$p(IslamicViewModel $this) {
        return $this._adhanErrorMessage;
    }

    public static final /* synthetic */ MutableStateFlow access$get_isContinuousTtsPlaying$p(IslamicViewModel $this) {
        return $this._isContinuousTtsPlaying;
    }

    public static final /* synthetic */ TextToSpeech access$getTts$p(IslamicViewModel $this) {
        return $this.tts;
    }

    public static final /* synthetic */ MutableStateFlow access$get_ttsActiveVerse$p(IslamicViewModel $this) {
        return $this._ttsActiveVerse;
    }

    public static final /* synthetic */ void access$updateLocalDate(IslamicViewModel $this) {
        $this.updateLocalDate();
    }

    public static final /* synthetic */ MutableStateFlow access$get_prayerTimes$p(IslamicViewModel $this) {
        return $this._prayerTimes;
    }

    public static final /* synthetic */ Pair access$computeNextPrayer(IslamicViewModel $this, PrayerTimesCalculator.PrayerTimes times) {
        return $this.computeNextPrayer(times);
    }

    public static final /* synthetic */ MutableStateFlow access$get_nextPrayerName$p(IslamicViewModel $this) {
        return $this._nextPrayerName;
    }

    public static final /* synthetic */ MutableStateFlow access$get_nextPrayerCountdown$p(IslamicViewModel $this) {
        return $this._nextPrayerCountdown;
    }

    public static final /* synthetic */ String access$formatMillisToTime(IslamicViewModel $this, long millis) {
        return $this.formatMillisToTime(millis);
    }

    public static final /* synthetic */ MutableStateFlow access$get_currentDateString$p(IslamicViewModel $this) {
        return $this._currentDateString;
    }
}
