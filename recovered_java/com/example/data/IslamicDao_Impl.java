/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.room.EntityInsertAdapter
 *  androidx.room.RoomDatabase
 *  androidx.room.coroutines.FlowUtil
 *  androidx.room.util.DBUtil
 *  androidx.room.util.SQLiteStatementUtil
 *  androidx.sqlite.SQLiteConnection
 *  androidx.sqlite.SQLiteStatement
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.reflect.KClass
 *  kotlinx.coroutines.flow.Flow
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.data;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.example.data.CachedQuranVerse;
import com.example.data.IslamicDao;
import com.example.data.PrayerLog;
import com.example.data.QuranBookmark;
import com.example.data.Tasbih;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u001cJ\u001c\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00120\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u001f\u001a\u00020 H\u0096@\u00a2\u0006\u0002\u0010\"J\u0014\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00120\u001eH\u0016J\u001c\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00120\u001e2\u0006\u0010%\u001a\u00020&H\u0016J\u0014\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00120\u001eH\u0016J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010*\u001a\u00020 H\u0016J\u0014\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00120\u001eH\u0016J\u001e\u0010,\u001a\u00020\u00102\u0006\u0010%\u001a\u00020&2\u0006\u0010-\u001a\u00020&H\u0096@\u00a2\u0006\u0002\u0010.J\u001e\u0010/\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010*\u001a\u00020 H\u0096@\u00a2\u0006\u0002\u00100J\u0016\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020 H\u0096@\u00a2\u0006\u0002\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00064"}, d2={"Lcom/example/data/IslamicDao_Impl;", "Lcom/example/data/IslamicDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfCachedQuranVerse", "Landroidx/room/EntityInsertAdapter;", "Lcom/example/data/CachedQuranVerse;", "__insertAdapterOfPrayerLog", "Lcom/example/data/PrayerLog;", "__insertAdapterOfQuranBookmark", "Lcom/example/data/QuranBookmark;", "__insertAdapterOfTasbih", "Lcom/example/data/Tasbih;", "insertCachedVerses", "", "verses", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertOrUpdatePrayerLog", "log", "(Lcom/example/data/PrayerLog;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addBookmark", "bookmark", "(Lcom/example/data/QuranBookmark;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertOrUpdateTasbih", "tasbih", "(Lcom/example/data/Tasbih;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedVersesForSurah", "Lkotlinx/coroutines/flow/Flow;", "surahNumber", "", "getCachedVersesForSurahDirect", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCachedVerses", "getPrayerLogsForDate", "date", "", "getAllBookmarks", "isBookmarked", "", "verseNumber", "getAllTasbihs", "deletePrayerLog", "prayerName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBookmark", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTasbih", "id", "Companion", "app"})
@StabilityInferred(parameters=0)
public final class IslamicDao_Impl
implements IslamicDao {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final RoomDatabase __db;
    @NotNull
    private final EntityInsertAdapter<CachedQuranVerse> __insertAdapterOfCachedQuranVerse;
    @NotNull
    private final EntityInsertAdapter<PrayerLog> __insertAdapterOfPrayerLog;
    @NotNull
    private final EntityInsertAdapter<QuranBookmark> __insertAdapterOfQuranBookmark;
    @NotNull
    private final EntityInsertAdapter<Tasbih> __insertAdapterOfTasbih;
    public static final int $stable = 8;

    public IslamicDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter((Object)__db, (String)"__db");
        this.__db = __db;
        this.__insertAdapterOfCachedQuranVerse = (EntityInsertAdapter)new EntityInsertAdapter<CachedQuranVerse>(){

            protected String createQuery() {
                return "INSERT OR REPLACE INTO `cached_quran_verses` (`id`,`surahNumber`,`surahNameEnglish`,`surahNameArabic`,`surahNameAmharic`,`verseNumber`,`textArabic`,`textEnglish`,`textAmharic`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
            }

            protected void bind(SQLiteStatement statement, CachedQuranVerse entity) {
                Intrinsics.checkNotNullParameter((Object)statement, (String)"statement");
                Intrinsics.checkNotNullParameter((Object)entity, (String)"entity");
                statement.bindLong(1, (long)entity.getId());
                statement.bindLong(2, (long)entity.getSurahNumber());
                statement.bindText(3, entity.getSurahNameEnglish());
                statement.bindText(4, entity.getSurahNameArabic());
                statement.bindText(5, entity.getSurahNameAmharic());
                statement.bindLong(6, (long)entity.getVerseNumber());
                statement.bindText(7, entity.getTextArabic());
                statement.bindText(8, entity.getTextEnglish());
                statement.bindText(9, entity.getTextAmharic());
            }
        };
        this.__insertAdapterOfPrayerLog = (EntityInsertAdapter)new EntityInsertAdapter<PrayerLog>(){

            protected String createQuery() {
                return "INSERT OR REPLACE INTO `prayer_logs` (`id`,`date`,`prayerName`,`isCompleted`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?)";
            }

            protected void bind(SQLiteStatement statement, PrayerLog entity) {
                Intrinsics.checkNotNullParameter((Object)statement, (String)"statement");
                Intrinsics.checkNotNullParameter((Object)entity, (String)"entity");
                statement.bindLong(1, (long)entity.getId());
                statement.bindText(2, entity.getDate());
                statement.bindText(3, entity.getPrayerName());
                int _tmp = entity.isCompleted() ? 1 : 0;
                statement.bindLong(4, (long)_tmp);
                statement.bindLong(5, entity.getTimestamp());
            }
        };
        this.__insertAdapterOfQuranBookmark = (EntityInsertAdapter)new EntityInsertAdapter<QuranBookmark>(){

            protected String createQuery() {
                return "INSERT OR REPLACE INTO `quran_bookmarks` (`id`,`surahNumber`,`verseNumber`,`timestamp`) VALUES (nullif(?, 0),?,?,?)";
            }

            protected void bind(SQLiteStatement statement, QuranBookmark entity) {
                Intrinsics.checkNotNullParameter((Object)statement, (String)"statement");
                Intrinsics.checkNotNullParameter((Object)entity, (String)"entity");
                statement.bindLong(1, (long)entity.getId());
                statement.bindLong(2, (long)entity.getSurahNumber());
                statement.bindLong(3, (long)entity.getVerseNumber());
                statement.bindLong(4, entity.getTimestamp());
            }
        };
        this.__insertAdapterOfTasbih = (EntityInsertAdapter)new EntityInsertAdapter<Tasbih>(){

            protected String createQuery() {
                return "INSERT OR REPLACE INTO `tasbihs` (`id`,`name`,`count`,`target`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?)";
            }

            protected void bind(SQLiteStatement statement, Tasbih entity) {
                Intrinsics.checkNotNullParameter((Object)statement, (String)"statement");
                Intrinsics.checkNotNullParameter((Object)entity, (String)"entity");
                statement.bindLong(1, (long)entity.getId());
                statement.bindText(2, entity.getName());
                statement.bindLong(3, (long)entity.getCount());
                statement.bindLong(4, (long)entity.getTarget());
                statement.bindLong(5, entity.getTimestamp());
            }
        };
    }

    @Override
    @Nullable
    public Object insertCachedVerses(@NotNull List<CachedQuranVerse> verses, @NotNull Continuation<? super Unit> $completion) {
        Object object = DBUtil.performSuspending((RoomDatabase)this.__db, (boolean)false, (boolean)true, arg_0 -> IslamicDao_Impl.insertCachedVerses$lambda$0(this, verses, arg_0), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object insertOrUpdatePrayerLog(@NotNull PrayerLog log, @NotNull Continuation<? super Unit> $completion) {
        Object object = DBUtil.performSuspending((RoomDatabase)this.__db, (boolean)false, (boolean)true, arg_0 -> IslamicDao_Impl.insertOrUpdatePrayerLog$lambda$1(this, log, arg_0), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object addBookmark(@NotNull QuranBookmark bookmark, @NotNull Continuation<? super Unit> $completion) {
        Object object = DBUtil.performSuspending((RoomDatabase)this.__db, (boolean)false, (boolean)true, arg_0 -> IslamicDao_Impl.addBookmark$lambda$2(this, bookmark, arg_0), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object insertOrUpdateTasbih(@NotNull Tasbih tasbih, @NotNull Continuation<? super Unit> $completion) {
        Object object = DBUtil.performSuspending((RoomDatabase)this.__db, (boolean)false, (boolean)true, arg_0 -> IslamicDao_Impl.insertOrUpdateTasbih$lambda$3(this, tasbih, arg_0), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Override
    @NotNull
    public Flow<List<CachedQuranVerse>> getCachedVersesForSurah(int surahNumber) {
        String _sql = "SELECT * FROM cached_quran_verses WHERE surahNumber = ? ORDER BY verseNumber ASC";
        String[] stringArray = new String[]{"cached_quran_verses"};
        return FlowUtil.createFlow((RoomDatabase)this.__db, (boolean)false, (String[])stringArray, arg_0 -> IslamicDao_Impl.getCachedVersesForSurah$lambda$4(_sql, surahNumber, arg_0));
    }

    @Override
    @Nullable
    public Object getCachedVersesForSurahDirect(int surahNumber, @NotNull Continuation<? super List<CachedQuranVerse>> $completion) {
        String _sql = "SELECT * FROM cached_quran_verses WHERE surahNumber = ? ORDER BY verseNumber ASC";
        return DBUtil.performSuspending((RoomDatabase)this.__db, (boolean)true, (boolean)false, arg_0 -> IslamicDao_Impl.getCachedVersesForSurahDirect$lambda$5(_sql, surahNumber, arg_0), $completion);
    }

    @Override
    @NotNull
    public Flow<List<CachedQuranVerse>> getAllCachedVerses() {
        String _sql = "SELECT * FROM cached_quran_verses";
        String[] stringArray = new String[]{"cached_quran_verses"};
        return FlowUtil.createFlow((RoomDatabase)this.__db, (boolean)false, (String[])stringArray, arg_0 -> IslamicDao_Impl.getAllCachedVerses$lambda$6(_sql, arg_0));
    }

    @Override
    @NotNull
    public Flow<List<PrayerLog>> getPrayerLogsForDate(@NotNull String date) {
        Intrinsics.checkNotNullParameter((Object)date, (String)"date");
        String _sql = "SELECT * FROM prayer_logs WHERE date = ?";
        String[] stringArray = new String[]{"prayer_logs"};
        return FlowUtil.createFlow((RoomDatabase)this.__db, (boolean)false, (String[])stringArray, arg_0 -> IslamicDao_Impl.getPrayerLogsForDate$lambda$7(_sql, date, arg_0));
    }

    @Override
    @NotNull
    public Flow<List<QuranBookmark>> getAllBookmarks() {
        String _sql = "SELECT * FROM quran_bookmarks ORDER BY timestamp DESC";
        String[] stringArray = new String[]{"quran_bookmarks"};
        return FlowUtil.createFlow((RoomDatabase)this.__db, (boolean)false, (String[])stringArray, arg_0 -> IslamicDao_Impl.getAllBookmarks$lambda$8(_sql, arg_0));
    }

    @Override
    @NotNull
    public Flow<Boolean> isBookmarked(int surahNumber, int verseNumber) {
        String _sql = "SELECT EXISTS(SELECT 1 FROM quran_bookmarks WHERE surahNumber = ? AND verseNumber = ?)";
        String[] stringArray = new String[]{"quran_bookmarks"};
        return FlowUtil.createFlow((RoomDatabase)this.__db, (boolean)false, (String[])stringArray, arg_0 -> IslamicDao_Impl.isBookmarked$lambda$9(_sql, surahNumber, verseNumber, arg_0));
    }

    @Override
    @NotNull
    public Flow<List<Tasbih>> getAllTasbihs() {
        String _sql = "SELECT * FROM tasbihs ORDER BY timestamp DESC";
        String[] stringArray = new String[]{"tasbihs"};
        return FlowUtil.createFlow((RoomDatabase)this.__db, (boolean)false, (String[])stringArray, arg_0 -> IslamicDao_Impl.getAllTasbihs$lambda$10(_sql, arg_0));
    }

    @Override
    @Nullable
    public Object deletePrayerLog(@NotNull String date, @NotNull String prayerName, @NotNull Continuation<? super Unit> $completion) {
        String _sql = "DELETE FROM prayer_logs WHERE date = ? AND prayerName = ?";
        Object object = DBUtil.performSuspending((RoomDatabase)this.__db, (boolean)false, (boolean)true, arg_0 -> IslamicDao_Impl.deletePrayerLog$lambda$11(_sql, date, prayerName, arg_0), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object deleteBookmark(int surahNumber, int verseNumber, @NotNull Continuation<? super Unit> $completion) {
        String _sql = "DELETE FROM quran_bookmarks WHERE surahNumber = ? AND verseNumber = ?";
        Object object = DBUtil.performSuspending((RoomDatabase)this.__db, (boolean)false, (boolean)true, arg_0 -> IslamicDao_Impl.deleteBookmark$lambda$12(_sql, surahNumber, verseNumber, arg_0), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object deleteTasbih(int id, @NotNull Continuation<? super Unit> $completion) {
        String _sql = "DELETE FROM tasbihs WHERE id = ?";
        Object object = DBUtil.performSuspending((RoomDatabase)this.__db, (boolean)false, (boolean)true, arg_0 -> IslamicDao_Impl.deleteTasbih$lambda$13(_sql, id, arg_0), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private static final Unit insertCachedVerses$lambda$0(IslamicDao_Impl this$0, List $verses, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        this$0.__insertAdapterOfCachedQuranVerse.insert(_connection, (Iterable)$verses);
        return Unit.INSTANCE;
    }

    private static final Unit insertOrUpdatePrayerLog$lambda$1(IslamicDao_Impl this$0, PrayerLog $log, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        this$0.__insertAdapterOfPrayerLog.insert(_connection, (Object)$log);
        return Unit.INSTANCE;
    }

    private static final Unit addBookmark$lambda$2(IslamicDao_Impl this$0, QuranBookmark $bookmark, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        this$0.__insertAdapterOfQuranBookmark.insert(_connection, (Object)$bookmark);
        return Unit.INSTANCE;
    }

    private static final Unit insertOrUpdateTasbih$lambda$3(IslamicDao_Impl this$0, Tasbih $tasbih, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        this$0.__insertAdapterOfTasbih.insert(_connection, (Object)$tasbih);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final List getCachedVersesForSurah$lambda$4(String $_sql, int $surahNumber, SQLiteConnection _connection) {
        List list;
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        try (SQLiteStatement _stmt = _connection.prepare($_sql);){
            int _argIndex = 1;
            _stmt.bindLong(_argIndex, (long)$surahNumber);
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"id");
            int _columnIndexOfSurahNumber = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"surahNumber");
            int _columnIndexOfSurahNameEnglish = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"surahNameEnglish");
            int _columnIndexOfSurahNameArabic = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"surahNameArabic");
            int _columnIndexOfSurahNameAmharic = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"surahNameAmharic");
            int _columnIndexOfVerseNumber = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"verseNumber");
            int _columnIndexOfTextArabic = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"textArabic");
            int _columnIndexOfTextEnglish = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"textEnglish");
            int _columnIndexOfTextAmharic = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"textAmharic");
            List _result = new ArrayList();
            while (_stmt.step()) {
                CachedQuranVerse _item = null;
                int _tmpId = 0;
                _tmpId = (int)_stmt.getLong(_columnIndexOfId);
                int _tmpSurahNumber = 0;
                _tmpSurahNumber = (int)_stmt.getLong(_columnIndexOfSurahNumber);
                String _tmpSurahNameEnglish = null;
                _tmpSurahNameEnglish = _stmt.getText(_columnIndexOfSurahNameEnglish);
                String _tmpSurahNameArabic = null;
                _tmpSurahNameArabic = _stmt.getText(_columnIndexOfSurahNameArabic);
                String _tmpSurahNameAmharic = null;
                _tmpSurahNameAmharic = _stmt.getText(_columnIndexOfSurahNameAmharic);
                int _tmpVerseNumber = 0;
                _tmpVerseNumber = (int)_stmt.getLong(_columnIndexOfVerseNumber);
                String _tmpTextArabic = null;
                _tmpTextArabic = _stmt.getText(_columnIndexOfTextArabic);
                String _tmpTextEnglish = null;
                _tmpTextEnglish = _stmt.getText(_columnIndexOfTextEnglish);
                String _tmpTextAmharic = null;
                _tmpTextAmharic = _stmt.getText(_columnIndexOfTextAmharic);
                _item = new CachedQuranVerse(_tmpId, _tmpSurahNumber, _tmpSurahNameEnglish, _tmpSurahNameArabic, _tmpSurahNameAmharic, _tmpVerseNumber, _tmpTextArabic, _tmpTextEnglish, _tmpTextAmharic);
                _result.add(_item);
            }
            list = _result;
        }
        return list;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final List getCachedVersesForSurahDirect$lambda$5(String $_sql, int $surahNumber, SQLiteConnection _connection) {
        List list;
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        try (SQLiteStatement _stmt = _connection.prepare($_sql);){
            int _argIndex = 1;
            _stmt.bindLong(_argIndex, (long)$surahNumber);
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"id");
            int _columnIndexOfSurahNumber = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"surahNumber");
            int _columnIndexOfSurahNameEnglish = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"surahNameEnglish");
            int _columnIndexOfSurahNameArabic = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"surahNameArabic");
            int _columnIndexOfSurahNameAmharic = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"surahNameAmharic");
            int _columnIndexOfVerseNumber = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"verseNumber");
            int _columnIndexOfTextArabic = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"textArabic");
            int _columnIndexOfTextEnglish = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"textEnglish");
            int _columnIndexOfTextAmharic = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"textAmharic");
            List _result = new ArrayList();
            while (_stmt.step()) {
                CachedQuranVerse _item = null;
                int _tmpId = 0;
                _tmpId = (int)_stmt.getLong(_columnIndexOfId);
                int _tmpSurahNumber = 0;
                _tmpSurahNumber = (int)_stmt.getLong(_columnIndexOfSurahNumber);
                String _tmpSurahNameEnglish = null;
                _tmpSurahNameEnglish = _stmt.getText(_columnIndexOfSurahNameEnglish);
                String _tmpSurahNameArabic = null;
                _tmpSurahNameArabic = _stmt.getText(_columnIndexOfSurahNameArabic);
                String _tmpSurahNameAmharic = null;
                _tmpSurahNameAmharic = _stmt.getText(_columnIndexOfSurahNameAmharic);
                int _tmpVerseNumber = 0;
                _tmpVerseNumber = (int)_stmt.getLong(_columnIndexOfVerseNumber);
                String _tmpTextArabic = null;
                _tmpTextArabic = _stmt.getText(_columnIndexOfTextArabic);
                String _tmpTextEnglish = null;
                _tmpTextEnglish = _stmt.getText(_columnIndexOfTextEnglish);
                String _tmpTextAmharic = null;
                _tmpTextAmharic = _stmt.getText(_columnIndexOfTextAmharic);
                _item = new CachedQuranVerse(_tmpId, _tmpSurahNumber, _tmpSurahNameEnglish, _tmpSurahNameArabic, _tmpSurahNameAmharic, _tmpVerseNumber, _tmpTextArabic, _tmpTextEnglish, _tmpTextAmharic);
                _result.add(_item);
            }
            list = _result;
        }
        return list;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final List getAllCachedVerses$lambda$6(String $_sql, SQLiteConnection _connection) {
        List list;
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        try (SQLiteStatement _stmt = _connection.prepare($_sql);){
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"id");
            int _columnIndexOfSurahNumber = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"surahNumber");
            int _columnIndexOfSurahNameEnglish = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"surahNameEnglish");
            int _columnIndexOfSurahNameArabic = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"surahNameArabic");
            int _columnIndexOfSurahNameAmharic = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"surahNameAmharic");
            int _columnIndexOfVerseNumber = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"verseNumber");
            int _columnIndexOfTextArabic = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"textArabic");
            int _columnIndexOfTextEnglish = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"textEnglish");
            int _columnIndexOfTextAmharic = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"textAmharic");
            List _result = new ArrayList();
            while (_stmt.step()) {
                CachedQuranVerse _item = null;
                int _tmpId = 0;
                _tmpId = (int)_stmt.getLong(_columnIndexOfId);
                int _tmpSurahNumber = 0;
                _tmpSurahNumber = (int)_stmt.getLong(_columnIndexOfSurahNumber);
                String _tmpSurahNameEnglish = null;
                _tmpSurahNameEnglish = _stmt.getText(_columnIndexOfSurahNameEnglish);
                String _tmpSurahNameArabic = null;
                _tmpSurahNameArabic = _stmt.getText(_columnIndexOfSurahNameArabic);
                String _tmpSurahNameAmharic = null;
                _tmpSurahNameAmharic = _stmt.getText(_columnIndexOfSurahNameAmharic);
                int _tmpVerseNumber = 0;
                _tmpVerseNumber = (int)_stmt.getLong(_columnIndexOfVerseNumber);
                String _tmpTextArabic = null;
                _tmpTextArabic = _stmt.getText(_columnIndexOfTextArabic);
                String _tmpTextEnglish = null;
                _tmpTextEnglish = _stmt.getText(_columnIndexOfTextEnglish);
                String _tmpTextAmharic = null;
                _tmpTextAmharic = _stmt.getText(_columnIndexOfTextAmharic);
                _item = new CachedQuranVerse(_tmpId, _tmpSurahNumber, _tmpSurahNameEnglish, _tmpSurahNameArabic, _tmpSurahNameAmharic, _tmpVerseNumber, _tmpTextArabic, _tmpTextEnglish, _tmpTextAmharic);
                _result.add(_item);
            }
            list = _result;
        }
        return list;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final List getPrayerLogsForDate$lambda$7(String $_sql, String $date, SQLiteConnection _connection) {
        List list;
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        try (SQLiteStatement _stmt = _connection.prepare($_sql);){
            int _argIndex = 1;
            _stmt.bindText(_argIndex, $date);
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"id");
            int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"date");
            int _columnIndexOfPrayerName = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"prayerName");
            int _columnIndexOfIsCompleted = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"isCompleted");
            int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"timestamp");
            List _result = new ArrayList();
            while (_stmt.step()) {
                PrayerLog _item = null;
                int _tmpId = 0;
                _tmpId = (int)_stmt.getLong(_columnIndexOfId);
                String _tmpDate = null;
                _tmpDate = _stmt.getText(_columnIndexOfDate);
                String _tmpPrayerName = null;
                _tmpPrayerName = _stmt.getText(_columnIndexOfPrayerName);
                boolean _tmpIsCompleted = false;
                int _tmp = 0;
                _tmp = (int)_stmt.getLong(_columnIndexOfIsCompleted);
                _tmpIsCompleted = _tmp != 0;
                long _tmpTimestamp = 0L;
                _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
                _item = new PrayerLog(_tmpId, _tmpDate, _tmpPrayerName, _tmpIsCompleted, _tmpTimestamp);
                _result.add(_item);
            }
            list = _result;
        }
        return list;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final List getAllBookmarks$lambda$8(String $_sql, SQLiteConnection _connection) {
        List list;
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        try (SQLiteStatement _stmt = _connection.prepare($_sql);){
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"id");
            int _columnIndexOfSurahNumber = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"surahNumber");
            int _columnIndexOfVerseNumber = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"verseNumber");
            int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"timestamp");
            List _result = new ArrayList();
            while (_stmt.step()) {
                QuranBookmark _item = null;
                int _tmpId = 0;
                _tmpId = (int)_stmt.getLong(_columnIndexOfId);
                int _tmpSurahNumber = 0;
                _tmpSurahNumber = (int)_stmt.getLong(_columnIndexOfSurahNumber);
                int _tmpVerseNumber = 0;
                _tmpVerseNumber = (int)_stmt.getLong(_columnIndexOfVerseNumber);
                long _tmpTimestamp = 0L;
                _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
                _item = new QuranBookmark(_tmpId, _tmpSurahNumber, _tmpVerseNumber, _tmpTimestamp);
                _result.add(_item);
            }
            list = _result;
        }
        return list;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final boolean isBookmarked$lambda$9(String $_sql, int $surahNumber, int $verseNumber, SQLiteConnection _connection) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        try (SQLiteStatement _stmt = _connection.prepare($_sql);){
            int _argIndex = 1;
            _stmt.bindLong(_argIndex, (long)$surahNumber);
            _argIndex = 2;
            _stmt.bindLong(_argIndex, (long)$verseNumber);
            boolean _result = false;
            if (_stmt.step()) {
                int _tmp = 0;
                _tmp = (int)_stmt.getLong(0);
                _result = _tmp != 0;
            } else {
                _result = false;
            }
            bl = _result;
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final List getAllTasbihs$lambda$10(String $_sql, SQLiteConnection _connection) {
        List list;
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        try (SQLiteStatement _stmt = _connection.prepare($_sql);){
            int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"id");
            int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"name");
            int _columnIndexOfCount = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"count");
            int _columnIndexOfTarget = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"target");
            int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow((SQLiteStatement)_stmt, (String)"timestamp");
            List _result = new ArrayList();
            while (_stmt.step()) {
                Tasbih _item = null;
                int _tmpId = 0;
                _tmpId = (int)_stmt.getLong(_columnIndexOfId);
                String _tmpName = null;
                _tmpName = _stmt.getText(_columnIndexOfName);
                int _tmpCount = 0;
                _tmpCount = (int)_stmt.getLong(_columnIndexOfCount);
                int _tmpTarget = 0;
                _tmpTarget = (int)_stmt.getLong(_columnIndexOfTarget);
                long _tmpTimestamp = 0L;
                _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
                _item = new Tasbih(_tmpId, _tmpName, _tmpCount, _tmpTarget, _tmpTimestamp);
                _result.add(_item);
            }
            list = _result;
        }
        return list;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit deletePrayerLog$lambda$11(String $_sql, String $date, String $prayerName, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        try (SQLiteStatement _stmt = _connection.prepare($_sql);){
            int _argIndex = 1;
            _stmt.bindText(_argIndex, $date);
            _argIndex = 2;
            _stmt.bindText(_argIndex, $prayerName);
            _stmt.step();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit deleteBookmark$lambda$12(String $_sql, int $surahNumber, int $verseNumber, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        try (SQLiteStatement _stmt = _connection.prepare($_sql);){
            int _argIndex = 1;
            _stmt.bindLong(_argIndex, (long)$surahNumber);
            _argIndex = 2;
            _stmt.bindLong(_argIndex, (long)$verseNumber);
            _stmt.step();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit deleteTasbih$lambda$13(String $_sql, int $id, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter((Object)_connection, (String)"_connection");
        try (SQLiteStatement _stmt = _connection.prepare($_sql);){
            int _argIndex = 1;
            _stmt.bindLong(_argIndex, (long)$id);
            _stmt.step();
        }
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/example/data/IslamicDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "app"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final List<KClass<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}
