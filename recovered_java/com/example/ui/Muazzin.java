/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u00a8\u0006\u001c"}, d2={"Lcom/example/ui/Muazzin;", "", "id", "", "name", "arabicName", "amharicName", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getArabicName", "getAmharicName", "getUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app"})
@StabilityInferred(parameters=1)
public final class Muazzin {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final String arabicName;
    @NotNull
    private final String amharicName;
    @NotNull
    private final String url;
    public static final int $stable;

    public Muazzin(@NotNull String id, @NotNull String name, @NotNull String arabicName, @NotNull String amharicName, @NotNull String url) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)arabicName, (String)"arabicName");
        Intrinsics.checkNotNullParameter((Object)amharicName, (String)"amharicName");
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        this.id = id;
        this.name = name;
        this.arabicName = arabicName;
        this.amharicName = amharicName;
        this.url = url;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getArabicName() {
        return this.arabicName;
    }

    @NotNull
    public final String getAmharicName() {
        return this.amharicName;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.arabicName;
    }

    @NotNull
    public final String component4() {
        return this.amharicName;
    }

    @NotNull
    public final String component5() {
        return this.url;
    }

    @NotNull
    public final Muazzin copy(@NotNull String id, @NotNull String name, @NotNull String arabicName, @NotNull String amharicName, @NotNull String url) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)arabicName, (String)"arabicName");
        Intrinsics.checkNotNullParameter((Object)amharicName, (String)"amharicName");
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        return new Muazzin(id, name, arabicName, amharicName, url);
    }

    public static /* synthetic */ Muazzin copy$default(Muazzin muazzin, String string, String string2, String string3, String string4, String string5, int n, Object object) {
        if ((n & 1) != 0) {
            string = muazzin.id;
        }
        if ((n & 2) != 0) {
            string2 = muazzin.name;
        }
        if ((n & 4) != 0) {
            string3 = muazzin.arabicName;
        }
        if ((n & 8) != 0) {
            string4 = muazzin.amharicName;
        }
        if ((n & 0x10) != 0) {
            string5 = muazzin.url;
        }
        return muazzin.copy(string, string2, string3, string4, string5);
    }

    @NotNull
    public String toString() {
        return "Muazzin(id=" + this.id + ", name=" + this.name + ", arabicName=" + this.arabicName + ", amharicName=" + this.amharicName + ", url=" + this.url + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.arabicName.hashCode();
        result = result * 31 + this.amharicName.hashCode();
        result = result * 31 + this.url.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Muazzin)) {
            return false;
        }
        Muazzin muazzin = (Muazzin)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)muazzin.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)muazzin.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.arabicName, (Object)muazzin.arabicName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.amharicName, (Object)muazzin.amharicName)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.url, (Object)muazzin.url);
    }
}
