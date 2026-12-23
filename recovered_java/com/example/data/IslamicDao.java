/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.room.Dao
 *  androidx.room.Insert
 *  androidx.room.Query
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlinx.coroutines.flow.Flow
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.data.CachedQuranVerse;
import com.example.data.PrayerLog;
import com.example.data.QuranBookmark;
import com.example.data.Tasbih;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H'J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u00a7@\u00a2\u0006\u0002\u0010\rJ\u0014\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u0012H'J\u0016\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u00a7@\u00a2\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00040\u0003H'J\u0016\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001aH\u00a7@\u00a2\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010 J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H'J\u0014\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00040\u0003H'J\u0016\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020$H\u00a7@\u00a2\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\t\u00a8\u0006*\u00c0\u0006\u0003"}, d2={"Lcom/example/data/IslamicDao;", "", "getCachedVersesForSurah", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/CachedQuranVerse;", "surahNumber", "", "getCachedVersesForSurahDirect", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertCachedVerses", "", "verses", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCachedVerses", "getPrayerLogsForDate", "Lcom/example/data/PrayerLog;", "date", "", "insertOrUpdatePrayerLog", "log", "(Lcom/example/data/PrayerLog;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePrayerLog", "prayerName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllBookmarks", "Lcom/example/data/QuranBookmark;", "addBookmark", "bookmark", "(Lcom/example/data/QuranBookmark;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBookmark", "verseNumber", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBookmarked", "", "getAllTasbihs", "Lcom/example/data/Tasbih;", "insertOrUpdateTasbih", "tasbih", "(Lcom/example/data/Tasbih;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTasbih", "id", "app"})
@Dao
public interface IslamicDao {
    @Query(value="SELECT * FROM cached_quran_verses WHERE surahNumber = :surahNumber ORDER BY verseNumber ASC")
    @NotNull
    public Flow<List<CachedQuranVerse>> getCachedVersesForSurah(int var1);

    @Query(value="SELECT * FROM cached_quran_verses WHERE surahNumber = :surahNumber ORDER BY verseNumber ASC")
    @Nullable
    public Object getCachedVersesForSurahDirect(int var1, @NotNull Continuation<? super List<CachedQuranVerse>> var2);

    @Insert(onConflict=1)
    @Nullable
    public Object insertCachedVerses(@NotNull List<CachedQuranVerse> var1, @NotNull Continuation<? super Unit> var2);

    @Query(value="SELECT * FROM cached_quran_verses")
    @NotNull
    public Flow<List<CachedQuranVerse>> getAllCachedVerses();

    @Query(value="SELECT * FROM prayer_logs WHERE date = :date")
    @NotNull
    public Flow<List<PrayerLog>> getPrayerLogsForDate(@NotNull String var1);

    @Insert(onConflict=1)
    @Nullable
    public Object insertOrUpdatePrayerLog(@NotNull PrayerLog var1, @NotNull Continuation<? super Unit> var2);

    @Query(value="DELETE FROM prayer_logs WHERE date = :date AND prayerName = :prayerName")
    @Nullable
    public Object deletePrayerLog(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Unit> var3);

    @Query(value="SELECT * FROM quran_bookmarks ORDER BY timestamp DESC")
    @NotNull
    public Flow<List<QuranBookmark>> getAllBookmarks();

    @Insert(onConflict=1)
    @Nullable
    public Object addBookmark(@NotNull QuranBookmark var1, @NotNull Continuation<? super Unit> var2);

    @Query(value="DELETE FROM quran_bookmarks WHERE surahNumber = :surahNumber AND verseNumber = :verseNumber")
    @Nullable
    public Object deleteBookmark(int var1, int var2, @NotNull Continuation<? super Unit> var3);

    @Query(value="SELECT EXISTS(SELECT 1 FROM quran_bookmarks WHERE surahNumber = :surahNumber AND verseNumber = :verseNumber)")
    @NotNull
    public Flow<Boolean> isBookmarked(int var1, int var2);

    @Query(value="SELECT * FROM tasbihs ORDER BY timestamp DESC")
    @NotNull
    public Flow<List<Tasbih>> getAllTasbihs();

    @Insert(onConflict=1)
    @Nullable
    public Object insertOrUpdateTasbih(@NotNull Tasbih var1, @NotNull Continuation<? super Unit> var2);

    @Query(value="DELETE FROM tasbihs WHERE id = :id")
    @Nullable
    public Object deleteTasbih(int var1, @NotNull Continuation<? super Unit> var2);
}
