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
package com.example.data;

import androidx.compose.runtime.internal.StabilityInferred;
import com.example.data.AudioPaddingType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\bH\u00c6\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001e"}, d2={"Lcom/example/data/Reciter;", "", "id", "", "name", "arabicName", "baseUrl", "paddingType", "Lcom/example/data/AudioPaddingType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/AudioPaddingType;)V", "getId", "()Ljava/lang/String;", "getName", "getArabicName", "getBaseUrl", "getPaddingType", "()Lcom/example/data/AudioPaddingType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app"})
@StabilityInferred(parameters=1)
public final class Reciter {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final String arabicName;
    @NotNull
    private final String baseUrl;
    @NotNull
    private final AudioPaddingType paddingType;
    public static final int $stable;

    public Reciter(@NotNull String id, @NotNull String name, @NotNull String arabicName, @NotNull String baseUrl, @NotNull AudioPaddingType paddingType) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)arabicName, (String)"arabicName");
        Intrinsics.checkNotNullParameter((Object)baseUrl, (String)"baseUrl");
        Intrinsics.checkNotNullParameter((Object)((Object)paddingType), (String)"paddingType");
        this.id = id;
        this.name = name;
        this.arabicName = arabicName;
        this.baseUrl = baseUrl;
        this.paddingType = paddingType;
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
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    @NotNull
    public final AudioPaddingType getPaddingType() {
        return this.paddingType;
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
        return this.baseUrl;
    }

    @NotNull
    public final AudioPaddingType component5() {
        return this.paddingType;
    }

    @NotNull
    public final Reciter copy(@NotNull String id, @NotNull String name, @NotNull String arabicName, @NotNull String baseUrl, @NotNull AudioPaddingType paddingType) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)arabicName, (String)"arabicName");
        Intrinsics.checkNotNullParameter((Object)baseUrl, (String)"baseUrl");
        Intrinsics.checkNotNullParameter((Object)((Object)paddingType), (String)"paddingType");
        return new Reciter(id, name, arabicName, baseUrl, paddingType);
    }

    public static /* synthetic */ Reciter copy$default(Reciter reciter, String string, String string2, String string3, String string4, AudioPaddingType audioPaddingType, int n, Object object) {
        if ((n & 1) != 0) {
            string = reciter.id;
        }
        if ((n & 2) != 0) {
            string2 = reciter.name;
        }
        if ((n & 4) != 0) {
            string3 = reciter.arabicName;
        }
        if ((n & 8) != 0) {
            string4 = reciter.baseUrl;
        }
        if ((n & 0x10) != 0) {
            audioPaddingType = reciter.paddingType;
        }
        return reciter.copy(string, string2, string3, string4, audioPaddingType);
    }

    @NotNull
    public String toString() {
        return "Reciter(id=" + this.id + ", name=" + this.name + ", arabicName=" + this.arabicName + ", baseUrl=" + this.baseUrl + ", paddingType=" + this.paddingType + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.arabicName.hashCode();
        result = result * 31 + this.baseUrl.hashCode();
        result = result * 31 + this.paddingType.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Reciter)) {
            return false;
        }
        Reciter reciter = (Reciter)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)reciter.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)reciter.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.arabicName, (Object)reciter.arabicName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.baseUrl, (Object)reciter.baseUrl)) {
            return false;
        }
        return this.paddingType == reciter.paddingType;
    }
}
