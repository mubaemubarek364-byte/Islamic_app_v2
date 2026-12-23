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
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f\u00a8\u0006\u001d"}, d2={"Lcom/example/data/SurahMetadata;", "", "number", "", "nameEnglish", "", "nameArabic", "nameAmharic", "verseCount", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getNumber", "()I", "getNameEnglish", "()Ljava/lang/String;", "getNameArabic", "getNameAmharic", "getVerseCount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app"})
@StabilityInferred(parameters=1)
public final class SurahMetadata {
    private final int number;
    @NotNull
    private final String nameEnglish;
    @NotNull
    private final String nameArabic;
    @NotNull
    private final String nameAmharic;
    private final int verseCount;
    public static final int $stable;

    public SurahMetadata(int number, @NotNull String nameEnglish, @NotNull String nameArabic, @NotNull String nameAmharic, int verseCount) {
        Intrinsics.checkNotNullParameter((Object)nameEnglish, (String)"nameEnglish");
        Intrinsics.checkNotNullParameter((Object)nameArabic, (String)"nameArabic");
        Intrinsics.checkNotNullParameter((Object)nameAmharic, (String)"nameAmharic");
        this.number = number;
        this.nameEnglish = nameEnglish;
        this.nameArabic = nameArabic;
        this.nameAmharic = nameAmharic;
        this.verseCount = verseCount;
    }

    public final int getNumber() {
        return this.number;
    }

    @NotNull
    public final String getNameEnglish() {
        return this.nameEnglish;
    }

    @NotNull
    public final String getNameArabic() {
        return this.nameArabic;
    }

    @NotNull
    public final String getNameAmharic() {
        return this.nameAmharic;
    }

    public final int getVerseCount() {
        return this.verseCount;
    }

    public final int component1() {
        return this.number;
    }

    @NotNull
    public final String component2() {
        return this.nameEnglish;
    }

    @NotNull
    public final String component3() {
        return this.nameArabic;
    }

    @NotNull
    public final String component4() {
        return this.nameAmharic;
    }

    public final int component5() {
        return this.verseCount;
    }

    @NotNull
    public final SurahMetadata copy(int number, @NotNull String nameEnglish, @NotNull String nameArabic, @NotNull String nameAmharic, int verseCount) {
        Intrinsics.checkNotNullParameter((Object)nameEnglish, (String)"nameEnglish");
        Intrinsics.checkNotNullParameter((Object)nameArabic, (String)"nameArabic");
        Intrinsics.checkNotNullParameter((Object)nameAmharic, (String)"nameAmharic");
        return new SurahMetadata(number, nameEnglish, nameArabic, nameAmharic, verseCount);
    }

    public static /* synthetic */ SurahMetadata copy$default(SurahMetadata surahMetadata, int n, String string, String string2, String string3, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = surahMetadata.number;
        }
        if ((n3 & 2) != 0) {
            string = surahMetadata.nameEnglish;
        }
        if ((n3 & 4) != 0) {
            string2 = surahMetadata.nameArabic;
        }
        if ((n3 & 8) != 0) {
            string3 = surahMetadata.nameAmharic;
        }
        if ((n3 & 0x10) != 0) {
            n2 = surahMetadata.verseCount;
        }
        return surahMetadata.copy(n, string, string2, string3, n2);
    }

    @NotNull
    public String toString() {
        return "SurahMetadata(number=" + this.number + ", nameEnglish=" + this.nameEnglish + ", nameArabic=" + this.nameArabic + ", nameAmharic=" + this.nameAmharic + ", verseCount=" + this.verseCount + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.number);
        result = result * 31 + this.nameEnglish.hashCode();
        result = result * 31 + this.nameArabic.hashCode();
        result = result * 31 + this.nameAmharic.hashCode();
        result = result * 31 + Integer.hashCode(this.verseCount);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurahMetadata)) {
            return false;
        }
        SurahMetadata surahMetadata = (SurahMetadata)other;
        if (this.number != surahMetadata.number) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.nameEnglish, (Object)surahMetadata.nameEnglish)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.nameArabic, (Object)surahMetadata.nameArabic)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.nameAmharic, (Object)surahMetadata.nameAmharic)) {
            return false;
        }
        return this.verseCount == surahMetadata.verseCount;
    }
}
