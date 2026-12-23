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

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\tH\u00c6\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0005H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001f"}, d2={"Lcom/example/data/Tasbih;", "", "id", "", "name", "", "count", "target", "timestamp", "", "<init>", "(ILjava/lang/String;IIJ)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getCount", "getTarget", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app"})
@Entity(tableName="tasbihs")
@StabilityInferred(parameters=1)
public final class Tasbih {
    @PrimaryKey(autoGenerate=true)
    private final int id;
    @NotNull
    private final String name;
    private final int count;
    private final int target;
    private final long timestamp;
    public static final int $stable;

    public Tasbih(int id, @NotNull String name, int count, int target, long timestamp) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.id = id;
        this.name = name;
        this.count = count;
        this.target = target;
        this.timestamp = timestamp;
    }

    public /* synthetic */ Tasbih(int n, String string, int n2, int n3, long l, int n4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n4 & 1) != 0) {
            n = 0;
        }
        if ((n4 & 4) != 0) {
            n2 = 0;
        }
        if ((n4 & 8) != 0) {
            n3 = 33;
        }
        if ((n4 & 0x10) != 0) {
            l = System.currentTimeMillis();
        }
        this(n, string, n2, n3, l);
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getTarget() {
        return this.target;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final int component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.count;
    }

    public final int component4() {
        return this.target;
    }

    public final long component5() {
        return this.timestamp;
    }

    @NotNull
    public final Tasbih copy(int id, @NotNull String name, int count, int target, long timestamp) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return new Tasbih(id, name, count, target, timestamp);
    }

    public static /* synthetic */ Tasbih copy$default(Tasbih tasbih, int n, String string, int n2, int n3, long l, int n4, Object object) {
        if ((n4 & 1) != 0) {
            n = tasbih.id;
        }
        if ((n4 & 2) != 0) {
            string = tasbih.name;
        }
        if ((n4 & 4) != 0) {
            n2 = tasbih.count;
        }
        if ((n4 & 8) != 0) {
            n3 = tasbih.target;
        }
        if ((n4 & 0x10) != 0) {
            l = tasbih.timestamp;
        }
        return tasbih.copy(n, string, n2, n3, l);
    }

    @NotNull
    public String toString() {
        return "Tasbih(id=" + this.id + ", name=" + this.name + ", count=" + this.count + ", target=" + this.target + ", timestamp=" + this.timestamp + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.id);
        result = result * 31 + this.name.hashCode();
        result = result * 31 + Integer.hashCode(this.count);
        result = result * 31 + Integer.hashCode(this.target);
        result = result * 31 + Long.hashCode(this.timestamp);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tasbih)) {
            return false;
        }
        Tasbih tasbih = (Tasbih)other;
        if (this.id != tasbih.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)tasbih.name)) {
            return false;
        }
        if (this.count != tasbih.count) {
            return false;
        }
        if (this.target != tasbih.target) {
            return false;
        }
        return this.timestamp == tasbih.timestamp;
    }
}
