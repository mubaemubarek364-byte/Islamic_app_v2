/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.room.Database
 *  androidx.room.Room
 *  androidx.room.RoomDatabase
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.data;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.data.CachedQuranVerse;
import com.example.data.IslamicDao;
import com.example.data.PrayerLog;
import com.example.data.QuranBookmark;
import com.example.data.Tasbih;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0007"}, d2={"Lcom/example/data/IslamicDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "dao", "Lcom/example/data/IslamicDao;", "Companion", "app"})
@Database(entities={PrayerLog.class, QuranBookmark.class, Tasbih.class, CachedQuranVerse.class}, version=2, exportSchema=false)
@StabilityInferred(parameters=0)
public abstract class IslamicDatabase
extends RoomDatabase {
    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    @Nullable
    private static volatile IslamicDatabase INSTANCE;

    @NotNull
    public abstract IslamicDao dao();

    @Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/example/data/IslamicDatabase$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/example/data/IslamicDatabase;", "getDatabase", "context", "Landroid/content/Context;", "app"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @NotNull
        public final IslamicDatabase getDatabase(@NotNull Context context) {
            Intrinsics.checkNotNullParameter((Object)context, (String)"context");
            IslamicDatabase islamicDatabase = INSTANCE;
            if (islamicDatabase == null) {
                Companion companion = this;
                synchronized (companion) {
                    boolean bl = false;
                    Context context2 = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue((Object)context2, (String)"getApplicationContext(...)");
                    IslamicDatabase islamicDatabase2 = (IslamicDatabase)Room.databaseBuilder((Context)context2, IslamicDatabase.class, (String)"islamic_database").fallbackToDestructiveMigration().build();
                    INSTANCE = islamicDatabase2;
                    IslamicDatabase islamicDatabase3 = islamicDatabase2;
                    // MONITOREXIT @DISABLED, blocks:[0, 1, 3] lbl15 : MonitorExitStatement: MONITOREXIT : var2_2
                    islamicDatabase = islamicDatabase3;
                }
            }
            return islamicDatabase;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}
