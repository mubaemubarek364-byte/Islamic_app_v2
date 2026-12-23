/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.room.Entity
 *  androidx.room.PrimaryKey
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.data;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0019\u001a\u00020\nH\u00c6\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0005H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001f"}, d2={"Lcom/example/data/PrayerLog;", "", "id", "", "date", "", "prayerName", "isCompleted", "", "timestamp", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZJ)V", "getId", "()I", "getDate", "()Ljava/lang/String;", "getPrayerName", "()Z", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app"})
@Entity(tableName="prayer_logs")
@StabilityInferred(parameters=1)
public final class PrayerLog {
    @PrimaryKey(autoGenerate=true)
    private final int id;
    @NotNull
    private final String date;
    @NotNull
    private final String prayerName;
    private final boolean isCompleted;
    private final long timestamp;
    public static final int $stable;

    public PrayerLog(int id, @NotNull String date, @NotNull String prayerName, boolean isCompleted, long timestamp) {
        Intrinsics.checkNotNullParameter((Object)date, (String)"date");
        Intrinsics.checkNotNullParameter((Object)prayerName, (String)"prayerName");
        this.id = id;
        this.date = date;
        this.prayerName = prayerName;
        this.isCompleted = isCompleted;
        this.timestamp = timestamp;
    }

    public /* synthetic */ PrayerLog(int n, String string, String string2, boolean bl, long l, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            n = 0;
        }
        if ((n2 & 8) != 0) {
            bl = false;
        }
        if ((n2 & 0x10) != 0) {
            l = System.currentTimeMillis();
        }
        this(n, string, string2, bl, l);
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final String getPrayerName() {
        return this.prayerName;
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final int component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.date;
    }

    @NotNull
    public final String component3() {
        return this.prayerName;
    }

    public final boolean component4() {
        return this.isCompleted;
    }

    public final long component5() {
        return this.timestamp;
    }

    @NotNull
    public final PrayerLog copy(int id, @NotNull String date, @NotNull String prayerName, boolean isCompleted, long timestamp) {
        Intrinsics.checkNotNullParameter((Object)date, (String)"date");
        Intrinsics.checkNotNullParameter((Object)prayerName, (String)"prayerName");
        return new PrayerLog(id, date, prayerName, isCompleted, timestamp);
    }

    public static /* synthetic */ PrayerLog copy$default(PrayerLog prayerLog, int n, String string, String string2, boolean bl, long l, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = prayerLog.id;
        }
        if ((n2 & 2) != 0) {
            string = prayerLog.date;
        }
        if ((n2 & 4) != 0) {
            string2 = prayerLog.prayerName;
        }
        if ((n2 & 8) != 0) {
            bl = prayerLog.isCompleted;
        }
        if ((n2 & 0x10) != 0) {
            l = prayerLog.timestamp;
        }
        return prayerLog.copy(n, string, string2, bl, l);
    }

    @NotNull
    public String toString() {
        return "PrayerLog(id=" + this.id + ", date=" + this.date + ", prayerName=" + this.prayerName + ", isCompleted=" + this.isCompleted + ", timestamp=" + this.timestamp + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.id);
        result = result * 31 + this.date.hashCode();
        result = result * 31 + this.prayerName.hashCode();
        result = result * 31 + Boolean.hashCode(this.isCompleted);
        result = result * 31 + Long.hashCode(this.timestamp);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrayerLog)) {
            return false;
        }
        PrayerLog prayerLog = (PrayerLog)other;
        if (this.id != prayerLog.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.date, (Object)prayerLog.date)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.prayerName, (Object)prayerLog.prayerName)) {
            return false;
        }
        if (this.isCompleted != prayerLog.isCompleted) {
            return false;
        }
        return this.timestamp == prayerLog.timestamp;
    }
}
