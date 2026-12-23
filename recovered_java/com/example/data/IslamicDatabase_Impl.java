/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.room.InvalidationTracker
 *  androidx.room.RoomDatabase
 *  androidx.room.RoomOpenDelegate
 *  androidx.room.RoomOpenDelegate$ValidationResult
 *  androidx.room.migration.AutoMigrationSpec
 *  androidx.room.migration.Migration
 *  androidx.room.util.DBUtil
 *  androidx.room.util.TableInfo
 *  androidx.room.util.TableInfo$Column
 *  androidx.sqlite.SQLite
 *  androidx.sqlite.SQLiteConnection
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 */
package com.example.data;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.example.data.IslamicDao;
import com.example.data.IslamicDao_Impl;
import com.example.data.IslamicDatabase;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0016J\"\u0010\r\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u00100\u000eH\u0014J\u0016\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u000f0\u0012H\u0016J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\u001a\u0010\u0016\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u000f\u0012\u0004\u0012\u00020\u00130\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/example/data/IslamicDatabase_Impl;", "Lcom/example/data/IslamicDatabase;", "<init>", "()V", "_islamicDao", "Lkotlin/Lazy;", "Lcom/example/data/IslamicDao;", "createOpenDelegate", "Landroidx/room/RoomOpenDelegate;", "createInvalidationTracker", "Landroidx/room/InvalidationTracker;", "clearAllTables", "", "getRequiredTypeConverterClasses", "", "Lkotlin/reflect/KClass;", "", "getRequiredAutoMigrationSpecClasses", "", "Landroidx/room/migration/AutoMigrationSpec;", "createAutoMigrations", "Landroidx/room/migration/Migration;", "autoMigrationSpecs", "dao", "app"})
@StabilityInferred(parameters=0)
public final class IslamicDatabase_Impl
extends IslamicDatabase {
    @NotNull
    private final Lazy<IslamicDao> _islamicDao = LazyKt.lazy(() -> IslamicDatabase_Impl._islamicDao$lambda$0(this));
    public static final int $stable = 8;

    @NotNull
    protected RoomOpenDelegate createOpenDelegate() {
        RoomOpenDelegate _openDelegate2 = new RoomOpenDelegate(this){
            final /* synthetic */ IslamicDatabase_Impl this$0;
            {
                this.this$0 = $receiver;
                super(2, "f261ce6aa81e3ec26e633e7da11feda7", "569bcc962ad1a0fa1b28f4a0b87cc7e6");
            }

            public void createAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter((Object)connection, (String)"connection");
                SQLite.execSQL((SQLiteConnection)connection, (String)"CREATE TABLE IF NOT EXISTS `prayer_logs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL, `prayerName` TEXT NOT NULL, `isCompleted` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL)");
                SQLite.execSQL((SQLiteConnection)connection, (String)"CREATE TABLE IF NOT EXISTS `quran_bookmarks` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `surahNumber` INTEGER NOT NULL, `verseNumber` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL)");
                SQLite.execSQL((SQLiteConnection)connection, (String)"CREATE TABLE IF NOT EXISTS `tasbihs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `count` INTEGER NOT NULL, `target` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL)");
                SQLite.execSQL((SQLiteConnection)connection, (String)"CREATE TABLE IF NOT EXISTS `cached_quran_verses` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `surahNumber` INTEGER NOT NULL, `surahNameEnglish` TEXT NOT NULL, `surahNameArabic` TEXT NOT NULL, `surahNameAmharic` TEXT NOT NULL, `verseNumber` INTEGER NOT NULL, `textArabic` TEXT NOT NULL, `textEnglish` TEXT NOT NULL, `textAmharic` TEXT NOT NULL)");
                SQLite.execSQL((SQLiteConnection)connection, (String)"CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                SQLite.execSQL((SQLiteConnection)connection, (String)"INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f261ce6aa81e3ec26e633e7da11feda7')");
            }

            public void dropAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter((Object)connection, (String)"connection");
                SQLite.execSQL((SQLiteConnection)connection, (String)"DROP TABLE IF EXISTS `prayer_logs`");
                SQLite.execSQL((SQLiteConnection)connection, (String)"DROP TABLE IF EXISTS `quran_bookmarks`");
                SQLite.execSQL((SQLiteConnection)connection, (String)"DROP TABLE IF EXISTS `tasbihs`");
                SQLite.execSQL((SQLiteConnection)connection, (String)"DROP TABLE IF EXISTS `cached_quran_verses`");
            }

            public void onCreate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter((Object)connection, (String)"connection");
            }

            public void onOpen(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter((Object)connection, (String)"connection");
                IslamicDatabase_Impl.access$internalInitInvalidationTracker(this.this$0, connection);
            }

            public void onPreMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter((Object)connection, (String)"connection");
                DBUtil.dropFtsSyncTriggers((SQLiteConnection)connection);
            }

            public void onPostMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter((Object)connection, (String)"connection");
            }

            public RoomOpenDelegate.ValidationResult onValidateSchema(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter((Object)connection, (String)"connection");
                Map _columnsPrayerLogs = new LinkedHashMap<K, V>();
                _columnsPrayerLogs.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsPrayerLogs.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, 1));
                _columnsPrayerLogs.put("prayerName", new TableInfo.Column("prayerName", "TEXT", true, 0, null, 1));
                _columnsPrayerLogs.put("isCompleted", new TableInfo.Column("isCompleted", "INTEGER", true, 0, null, 1));
                _columnsPrayerLogs.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                Set _foreignKeysPrayerLogs = new LinkedHashSet<E>();
                Set _indicesPrayerLogs = new LinkedHashSet<E>();
                TableInfo _infoPrayerLogs = new TableInfo("prayer_logs", _columnsPrayerLogs, _foreignKeysPrayerLogs, _indicesPrayerLogs);
                TableInfo _existingPrayerLogs = TableInfo.Companion.read(connection, "prayer_logs");
                if (!_infoPrayerLogs.equals((Object)_existingPrayerLogs)) {
                    return new RoomOpenDelegate.ValidationResult(false, "prayer_logs(com.example.data.PrayerLog).\n Expected:\n" + _infoPrayerLogs + "\n Found:\n" + _existingPrayerLogs);
                }
                Map _columnsQuranBookmarks = new LinkedHashMap<K, V>();
                _columnsQuranBookmarks.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsQuranBookmarks.put("surahNumber", new TableInfo.Column("surahNumber", "INTEGER", true, 0, null, 1));
                _columnsQuranBookmarks.put("verseNumber", new TableInfo.Column("verseNumber", "INTEGER", true, 0, null, 1));
                _columnsQuranBookmarks.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                Set _foreignKeysQuranBookmarks = new LinkedHashSet<E>();
                Set _indicesQuranBookmarks = new LinkedHashSet<E>();
                TableInfo _infoQuranBookmarks = new TableInfo("quran_bookmarks", _columnsQuranBookmarks, _foreignKeysQuranBookmarks, _indicesQuranBookmarks);
                TableInfo _existingQuranBookmarks = TableInfo.Companion.read(connection, "quran_bookmarks");
                if (!_infoQuranBookmarks.equals((Object)_existingQuranBookmarks)) {
                    return new RoomOpenDelegate.ValidationResult(false, "quran_bookmarks(com.example.data.QuranBookmark).\n Expected:\n" + _infoQuranBookmarks + "\n Found:\n" + _existingQuranBookmarks);
                }
                Map _columnsTasbihs = new LinkedHashMap<K, V>();
                _columnsTasbihs.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsTasbihs.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                _columnsTasbihs.put("count", new TableInfo.Column("count", "INTEGER", true, 0, null, 1));
                _columnsTasbihs.put("target", new TableInfo.Column("target", "INTEGER", true, 0, null, 1));
                _columnsTasbihs.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                Set _foreignKeysTasbihs = new LinkedHashSet<E>();
                Set _indicesTasbihs = new LinkedHashSet<E>();
                TableInfo _infoTasbihs = new TableInfo("tasbihs", _columnsTasbihs, _foreignKeysTasbihs, _indicesTasbihs);
                TableInfo _existingTasbihs = TableInfo.Companion.read(connection, "tasbihs");
                if (!_infoTasbihs.equals((Object)_existingTasbihs)) {
                    return new RoomOpenDelegate.ValidationResult(false, "tasbihs(com.example.data.Tasbih).\n Expected:\n" + _infoTasbihs + "\n Found:\n" + _existingTasbihs);
                }
                Map _columnsCachedQuranVerses = new LinkedHashMap<K, V>();
                _columnsCachedQuranVerses.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsCachedQuranVerses.put("surahNumber", new TableInfo.Column("surahNumber", "INTEGER", true, 0, null, 1));
                _columnsCachedQuranVerses.put("surahNameEnglish", new TableInfo.Column("surahNameEnglish", "TEXT", true, 0, null, 1));
                _columnsCachedQuranVerses.put("surahNameArabic", new TableInfo.Column("surahNameArabic", "TEXT", true, 0, null, 1));
                _columnsCachedQuranVerses.put("surahNameAmharic", new TableInfo.Column("surahNameAmharic", "TEXT", true, 0, null, 1));
                _columnsCachedQuranVerses.put("verseNumber", new TableInfo.Column("verseNumber", "INTEGER", true, 0, null, 1));
                _columnsCachedQuranVerses.put("textArabic", new TableInfo.Column("textArabic", "TEXT", true, 0, null, 1));
                _columnsCachedQuranVerses.put("textEnglish", new TableInfo.Column("textEnglish", "TEXT", true, 0, null, 1));
                _columnsCachedQuranVerses.put("textAmharic", new TableInfo.Column("textAmharic", "TEXT", true, 0, null, 1));
                Set _foreignKeysCachedQuranVerses = new LinkedHashSet<E>();
                Set _indicesCachedQuranVerses = new LinkedHashSet<E>();
                TableInfo _infoCachedQuranVerses = new TableInfo("cached_quran_verses", _columnsCachedQuranVerses, _foreignKeysCachedQuranVerses, _indicesCachedQuranVerses);
                TableInfo _existingCachedQuranVerses = TableInfo.Companion.read(connection, "cached_quran_verses");
                if (!_infoCachedQuranVerses.equals((Object)_existingCachedQuranVerses)) {
                    return new RoomOpenDelegate.ValidationResult(false, "cached_quran_verses(com.example.data.CachedQuranVerse).\n Expected:\n" + _infoCachedQuranVerses + "\n Found:\n" + _existingCachedQuranVerses);
                }
                return new RoomOpenDelegate.ValidationResult(true, null);
            }
        };
        return _openDelegate2;
    }

    @NotNull
    protected InvalidationTracker createInvalidationTracker() {
        Map _shadowTablesMap = new LinkedHashMap();
        Map _viewTables = new LinkedHashMap();
        String[] stringArray = new String[]{"prayer_logs", "quran_bookmarks", "tasbihs", "cached_quran_verses"};
        return new InvalidationTracker((RoomDatabase)this, _shadowTablesMap, _viewTables, stringArray);
    }

    public void clearAllTables() {
        String[] stringArray = new String[]{"prayer_logs", "quran_bookmarks", "tasbihs", "cached_quran_verses"};
        super.performClear(false, stringArray);
    }

    @NotNull
    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        Map _typeConvertersMap = new LinkedHashMap();
        _typeConvertersMap.put(Reflection.getOrCreateKotlinClass(IslamicDao.class), IslamicDao_Impl.Companion.getRequiredConverters());
        return _typeConvertersMap;
    }

    @NotNull
    public Set<KClass<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecClasses() {
        Set _autoMigrationSpecsSet = new LinkedHashSet();
        return _autoMigrationSpecsSet;
    }

    @NotNull
    public List<Migration> createAutoMigrations(@NotNull Map<KClass<? extends AutoMigrationSpec>, ? extends AutoMigrationSpec> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, (String)"autoMigrationSpecs");
        List _autoMigrations = new ArrayList();
        return _autoMigrations;
    }

    @Override
    @NotNull
    public IslamicDao dao() {
        return (IslamicDao)this._islamicDao.getValue();
    }

    private static final IslamicDao_Impl _islamicDao$lambda$0(IslamicDatabase_Impl this$0) {
        return new IslamicDao_Impl(this$0);
    }

    public static final /* synthetic */ void access$internalInitInvalidationTracker(IslamicDatabase_Impl $this, SQLiteConnection connection) {
        $this.internalInitInvalidationTracker(connection);
    }
}
