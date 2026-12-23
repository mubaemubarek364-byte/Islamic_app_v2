/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.data;

import androidx.compose.runtime.internal.StabilityInferred;
import com.example.data.CachedQuranVerse;
import com.example.data.Dua;
import com.example.data.IslamicDao;
import com.example.data.IslamicData;
import com.example.data.PrayerLog;
import com.example.data.PrayerTimesCalculator;
import com.example.data.QuranBookmark;
import com.example.data.QuranVerse;
import com.example.data.Tasbih;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0011J\u001e\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0017J\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00020+\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0*J\u001a\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0%0-2\u0006\u0010/\u001a\u00020+J\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020.0%2\u0006\u0010/\u001a\u00020+H\u0086@\u00a2\u0006\u0002\u00101J\u001c\u00102\u001a\u00020\u000e2\f\u00103\u001a\b\u0012\u0004\u0012\u00020.0%H\u0086@\u00a2\u0006\u0002\u00104J\u0012\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0%0-J\u001e\u0010:\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020+2\u0006\u0010;\u001a\u00020+H\u0086@\u00a2\u0006\u0002\u0010<J\u001e\u0010=\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020+2\u0006\u0010;\u001a\u00020+H\u0086@\u00a2\u0006\u0002\u0010<J\u001c\u0010>\u001a\b\u0012\u0004\u0012\u00020?0-2\u0006\u0010/\u001a\u00020+2\u0006\u0010;\u001a\u00020+J\u0018\u0010C\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0%0*J\u001a\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0%0-2\u0006\u0010F\u001a\u00020\bJ&\u0010G\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\b2\u0006\u0010H\u001a\u00020\b2\u0006\u0010I\u001a\u00020?H\u0086@\u00a2\u0006\u0002\u0010JJ\u0016\u0010N\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020LH\u0086@\u00a2\u0006\u0002\u0010PJ\u0016\u0010Q\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020+H\u0086@\u00a2\u0006\u0002\u00101R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\fR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001d\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070%0-\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020A0%\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010(R\u001d\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0%0-\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u00109\u00a8\u0006S"}, d2={"Lcom/example/data/IslamicRepository;", "", "dao", "Lcom/example/data/IslamicDao;", "<init>", "(Lcom/example/data/IslamicDao;)V", "_appLanguage", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "appLanguage", "Lkotlinx/coroutines/flow/StateFlow;", "getAppLanguage", "()Lkotlinx/coroutines/flow/StateFlow;", "setAppLanguage", "", "lang", "_calcMethod", "Lcom/example/data/PrayerTimesCalculator$CalculationMethod;", "calcMethod", "getCalcMethod", "setCalculationMethod", "method", "_latitude", "", "_longitude", "_locationName", "latitude", "getLatitude", "longitude", "getLongitude", "locationName", "getLocationName", "setLocation", "name", "lat", "lng", "quranVerses", "", "Lcom/example/data/QuranVerse;", "getQuranVerses", "()Ljava/util/List;", "getSurahsGrouped", "", "", "getCachedVersesForSurah", "Lkotlinx/coroutines/flow/Flow;", "Lcom/example/data/CachedQuranVerse;", "surahNumber", "getCachedVersesForSurahDirect", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertCachedVerses", "verses", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCachedVerses", "allBookmarks", "Lcom/example/data/QuranBookmark;", "getAllBookmarks", "()Lkotlinx/coroutines/flow/Flow;", "addBookmark", "verseNumber", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeBookmark", "isBookmarked", "", "duas", "Lcom/example/data/Dua;", "getDuas", "getDuasByCategory", "getPrayerLogsForDate", "Lcom/example/data/PrayerLog;", "date", "logPrayer", "prayerName", "isCompleted", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "allTasbihs", "Lcom/example/data/Tasbih;", "getAllTasbihs", "saveTasbih", "tasbih", "(Lcom/example/data/Tasbih;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTasbih", "id", "app"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nIslamicRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslamicRepository.kt\ncom/example/data/IslamicRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,118:1\n1491#2:119\n1516#2,3:120\n1519#2,3:130\n1491#2:133\n1516#2,3:134\n1519#2,3:144\n382#3,7:123\n382#3,7:137\n*S KotlinDebug\n*F\n+ 1 IslamicRepository.kt\ncom/example/data/IslamicRepository\n*L\n47#1:119\n47#1:120,3\n47#1:130,3\n85#1:133\n85#1:134,3\n85#1:144,3\n47#1:123,7\n85#1:137,7\n*E\n"})
public final class IslamicRepository {
    @NotNull
    private final IslamicDao dao;
    @NotNull
    private final MutableStateFlow<String> _appLanguage;
    @NotNull
    private final StateFlow<String> appLanguage;
    @NotNull
    private final MutableStateFlow<PrayerTimesCalculator.CalculationMethod> _calcMethod;
    @NotNull
    private final StateFlow<PrayerTimesCalculator.CalculationMethod> calcMethod;
    @NotNull
    private final MutableStateFlow<Double> _latitude;
    @NotNull
    private final MutableStateFlow<Double> _longitude;
    @NotNull
    private final MutableStateFlow<String> _locationName;
    @NotNull
    private final StateFlow<Double> latitude;
    @NotNull
    private final StateFlow<Double> longitude;
    @NotNull
    private final StateFlow<String> locationName;
    @NotNull
    private final List<QuranVerse> quranVerses;
    @NotNull
    private final Flow<List<QuranBookmark>> allBookmarks;
    @NotNull
    private final List<Dua> duas;
    @NotNull
    private final Flow<List<Tasbih>> allTasbihs;
    public static final int $stable = 8;

    public IslamicRepository(@NotNull IslamicDao dao) {
        Intrinsics.checkNotNullParameter((Object)dao, (String)"dao");
        this.dao = dao;
        this._appLanguage = StateFlowKt.MutableStateFlow((Object)"en");
        this.appLanguage = FlowKt.asStateFlow(this._appLanguage);
        this._calcMethod = StateFlowKt.MutableStateFlow((Object)((Object)PrayerTimesCalculator.CalculationMethod.MWL));
        this.calcMethod = FlowKt.asStateFlow(this._calcMethod);
        this._latitude = StateFlowKt.MutableStateFlow((Object)9.0192);
        this._longitude = StateFlowKt.MutableStateFlow((Object)38.7468);
        this._locationName = StateFlowKt.MutableStateFlow((Object)"Addis Ababa, Ethiopia");
        this.latitude = FlowKt.asStateFlow(this._latitude);
        this.longitude = FlowKt.asStateFlow(this._longitude);
        this.locationName = FlowKt.asStateFlow(this._locationName);
        this.quranVerses = IslamicData.INSTANCE.getSurahs();
        this.allBookmarks = this.dao.getAllBookmarks();
        this.duas = IslamicData.INSTANCE.getDuas();
        this.allTasbihs = this.dao.getAllTasbihs();
    }

    @NotNull
    public final StateFlow<String> getAppLanguage() {
        return this.appLanguage;
    }

    public final void setAppLanguage(@NotNull String lang) {
        Intrinsics.checkNotNullParameter((Object)lang, (String)"lang");
        this._appLanguage.setValue((Object)lang);
    }

    @NotNull
    public final StateFlow<PrayerTimesCalculator.CalculationMethod> getCalcMethod() {
        return this.calcMethod;
    }

    public final void setCalculationMethod(@NotNull PrayerTimesCalculator.CalculationMethod method) {
        Intrinsics.checkNotNullParameter((Object)((Object)method), (String)"method");
        this._calcMethod.setValue((Object)method);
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

    public final void setLocation(@NotNull String name, double lat, double lng) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this._locationName.setValue((Object)name);
        this._latitude.setValue((Object)lat);
        this._longitude.setValue((Object)lng);
    }

    @NotNull
    public final List<QuranVerse> getQuranVerses() {
        return this.quranVerses;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<Integer, List<QuranVerse>> getSurahsGrouped() {
        void $this$groupByTo\2;
        Iterable iterable = this.quranVerses;
        boolean bl = false;
        Iterable iterable2 = iterable;
        Map map = new LinkedHashMap();
        boolean bl2 = false;
        for (Object t : $this$groupByTo\2) {
            Object object;
            QuranVerse quranVerse = (QuranVerse)t;
            boolean bl3 = false;
            Integer n = quranVerse.getSurahNumber();
            Map map2 = map;
            boolean bl4 = false;
            Object v = map2.get(n);
            if (v == null) {
                boolean bl5 = false;
                List list = new ArrayList();
                map2.put(n, list);
                object = list;
            } else {
                object = v;
            }
            List list = (List)object;
            list.add(t);
        }
        return map;
    }

    @NotNull
    public final Flow<List<CachedQuranVerse>> getCachedVersesForSurah(int surahNumber) {
        return this.dao.getCachedVersesForSurah(surahNumber);
    }

    @Nullable
    public final Object getCachedVersesForSurahDirect(int surahNumber, @NotNull Continuation<? super List<CachedQuranVerse>> $completion) {
        return this.dao.getCachedVersesForSurahDirect(surahNumber, $completion);
    }

    @Nullable
    public final Object insertCachedVerses(@NotNull List<CachedQuranVerse> verses, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.dao.insertCachedVerses(verses, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Flow<List<CachedQuranVerse>> getAllCachedVerses() {
        return this.dao.getAllCachedVerses();
    }

    @NotNull
    public final Flow<List<QuranBookmark>> getAllBookmarks() {
        return this.allBookmarks;
    }

    @Nullable
    public final Object addBookmark(int surahNumber, int verseNumber, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.dao.addBookmark(new QuranBookmark(0, surahNumber, verseNumber, 0L, 9, null), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object removeBookmark(int surahNumber, int verseNumber, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.dao.deleteBookmark(surahNumber, verseNumber, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Flow<Boolean> isBookmarked(int surahNumber, int verseNumber) {
        return this.dao.isBookmarked(surahNumber, verseNumber);
    }

    @NotNull
    public final List<Dua> getDuas() {
        return this.duas;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<String, List<Dua>> getDuasByCategory() {
        void $this$groupByTo\2;
        Iterable iterable = this.duas;
        boolean bl = false;
        Iterable iterable2 = iterable;
        Map map = new LinkedHashMap();
        boolean bl2 = false;
        for (Object t : $this$groupByTo\2) {
            Object object;
            Dua dua = (Dua)t;
            boolean bl3 = false;
            String string = dua.getCategory();
            Map map2 = map;
            boolean bl4 = false;
            Object v = map2.get(string);
            if (v == null) {
                boolean bl5 = false;
                List list = new ArrayList();
                map2.put(string, list);
                object = list;
            } else {
                object = v;
            }
            List list = (List)object;
            list.add(t);
        }
        return map;
    }

    @NotNull
    public final Flow<List<PrayerLog>> getPrayerLogsForDate(@NotNull String date) {
        Intrinsics.checkNotNullParameter((Object)date, (String)"date");
        return this.dao.getPrayerLogsForDate(date);
    }

    @Nullable
    public final Object logPrayer(@NotNull String date, @NotNull String prayerName, boolean isCompleted, @NotNull Continuation<? super Unit> $completion) {
        if (isCompleted) {
            Object object = this.dao.insertOrUpdatePrayerLog(new PrayerLog(0, date, prayerName, true, 0L, 17, null), $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        Object object = this.dao.deletePrayerLog(date, prayerName, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Flow<List<Tasbih>> getAllTasbihs() {
        return this.allTasbihs;
    }

    @Nullable
    public final Object saveTasbih(@NotNull Tasbih tasbih, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.dao.insertOrUpdateTasbih(tasbih, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object deleteTasbih(int id, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.dao.deleteTasbih(id, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }
}
