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

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u00a2\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0006H\u00c6\u0003J\t\u0010!\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0006H\u00c6\u0003Jc\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010'\u001a\u00020\u0003H\u00d6\u0001J\t\u0010(\u001a\u00020\u0006H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013\u00a8\u0006)"}, d2={"Lcom/example/data/CachedQuranVerse;", "", "id", "", "surahNumber", "surahNameEnglish", "", "surahNameArabic", "surahNameAmharic", "verseNumber", "textArabic", "textEnglish", "textAmharic", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getSurahNumber", "getSurahNameEnglish", "()Ljava/lang/String;", "getSurahNameArabic", "getSurahNameAmharic", "getVerseNumber", "getTextArabic", "getTextEnglish", "getTextAmharic", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app"})
@Entity(tableName="cached_quran_verses")
@StabilityInferred(parameters=1)
public final class CachedQuranVerse {
    @PrimaryKey(autoGenerate=true)
    private final int id;
    private final int surahNumber;
    @NotNull
    private final String surahNameEnglish;
    @NotNull
    private final String surahNameArabic;
    @NotNull
    private final String surahNameAmharic;
    private final int verseNumber;
    @NotNull
    private final String textArabic;
    @NotNull
    private final String textEnglish;
    @NotNull
    private final String textAmharic;
    public static final int $stable;

    public CachedQuranVerse(int id, int surahNumber, @NotNull String surahNameEnglish, @NotNull String surahNameArabic, @NotNull String surahNameAmharic, int verseNumber, @NotNull String textArabic, @NotNull String textEnglish, @NotNull String textAmharic) {
        Intrinsics.checkNotNullParameter((Object)surahNameEnglish, (String)"surahNameEnglish");
        Intrinsics.checkNotNullParameter((Object)surahNameArabic, (String)"surahNameArabic");
        Intrinsics.checkNotNullParameter((Object)surahNameAmharic, (String)"surahNameAmharic");
        Intrinsics.checkNotNullParameter((Object)textArabic, (String)"textArabic");
        Intrinsics.checkNotNullParameter((Object)textEnglish, (String)"textEnglish");
        Intrinsics.checkNotNullParameter((Object)textAmharic, (String)"textAmharic");
        this.id = id;
        this.surahNumber = surahNumber;
        this.surahNameEnglish = surahNameEnglish;
        this.surahNameArabic = surahNameArabic;
        this.surahNameAmharic = surahNameAmharic;
        this.verseNumber = verseNumber;
        this.textArabic = textArabic;
        this.textEnglish = textEnglish;
        this.textAmharic = textAmharic;
    }

    public /* synthetic */ CachedQuranVerse(int n, int n2, String string, String string2, String string3, int n3, String string4, String string5, String string6, int n4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n4 & 1) != 0) {
            n = 0;
        }
        this(n, n2, string, string2, string3, n3, string4, string5, string6);
    }

    public final int getId() {
        return this.id;
    }

    public final int getSurahNumber() {
        return this.surahNumber;
    }

    @NotNull
    public final String getSurahNameEnglish() {
        return this.surahNameEnglish;
    }

    @NotNull
    public final String getSurahNameArabic() {
        return this.surahNameArabic;
    }

    @NotNull
    public final String getSurahNameAmharic() {
        return this.surahNameAmharic;
    }

    public final int getVerseNumber() {
        return this.verseNumber;
    }

    @NotNull
    public final String getTextArabic() {
        return this.textArabic;
    }

    @NotNull
    public final String getTextEnglish() {
        return this.textEnglish;
    }

    @NotNull
    public final String getTextAmharic() {
        return this.textAmharic;
    }

    public final int component1() {
        return this.id;
    }

    public final int component2() {
        return this.surahNumber;
    }

    @NotNull
    public final String component3() {
        return this.surahNameEnglish;
    }

    @NotNull
    public final String component4() {
        return this.surahNameArabic;
    }

    @NotNull
    public final String component5() {
        return this.surahNameAmharic;
    }

    public final int component6() {
        return this.verseNumber;
    }

    @NotNull
    public final String component7() {
        return this.textArabic;
    }

    @NotNull
    public final String component8() {
        return this.textEnglish;
    }

    @NotNull
    public final String component9() {
        return this.textAmharic;
    }

    @NotNull
    public final CachedQuranVerse copy(int id, int surahNumber, @NotNull String surahNameEnglish, @NotNull String surahNameArabic, @NotNull String surahNameAmharic, int verseNumber, @NotNull String textArabic, @NotNull String textEnglish, @NotNull String textAmharic) {
        Intrinsics.checkNotNullParameter((Object)surahNameEnglish, (String)"surahNameEnglish");
        Intrinsics.checkNotNullParameter((Object)surahNameArabic, (String)"surahNameArabic");
        Intrinsics.checkNotNullParameter((Object)surahNameAmharic, (String)"surahNameAmharic");
        Intrinsics.checkNotNullParameter((Object)textArabic, (String)"textArabic");
        Intrinsics.checkNotNullParameter((Object)textEnglish, (String)"textEnglish");
        Intrinsics.checkNotNullParameter((Object)textAmharic, (String)"textAmharic");
        return new CachedQuranVerse(id, surahNumber, surahNameEnglish, surahNameArabic, surahNameAmharic, verseNumber, textArabic, textEnglish, textAmharic);
    }

    public static /* synthetic */ CachedQuranVerse copy$default(CachedQuranVerse cachedQuranVerse, int n, int n2, String string, String string2, String string3, int n3, String string4, String string5, String string6, int n4, Object object) {
        if ((n4 & 1) != 0) {
            n = cachedQuranVerse.id;
        }
        if ((n4 & 2) != 0) {
            n2 = cachedQuranVerse.surahNumber;
        }
        if ((n4 & 4) != 0) {
            string = cachedQuranVerse.surahNameEnglish;
        }
        if ((n4 & 8) != 0) {
            string2 = cachedQuranVerse.surahNameArabic;
        }
        if ((n4 & 0x10) != 0) {
            string3 = cachedQuranVerse.surahNameAmharic;
        }
        if ((n4 & 0x20) != 0) {
            n3 = cachedQuranVerse.verseNumber;
        }
        if ((n4 & 0x40) != 0) {
            string4 = cachedQuranVerse.textArabic;
        }
        if ((n4 & 0x80) != 0) {
            string5 = cachedQuranVerse.textEnglish;
        }
        if ((n4 & 0x100) != 0) {
            string6 = cachedQuranVerse.textAmharic;
        }
        return cachedQuranVerse.copy(n, n2, string, string2, string3, n3, string4, string5, string6);
    }

    @NotNull
    public String toString() {
        return "CachedQuranVerse(id=" + this.id + ", surahNumber=" + this.surahNumber + ", surahNameEnglish=" + this.surahNameEnglish + ", surahNameArabic=" + this.surahNameArabic + ", surahNameAmharic=" + this.surahNameAmharic + ", verseNumber=" + this.verseNumber + ", textArabic=" + this.textArabic + ", textEnglish=" + this.textEnglish + ", textAmharic=" + this.textAmharic + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.id);
        result = result * 31 + Integer.hashCode(this.surahNumber);
        result = result * 31 + this.surahNameEnglish.hashCode();
        result = result * 31 + this.surahNameArabic.hashCode();
        result = result * 31 + this.surahNameAmharic.hashCode();
        result = result * 31 + Integer.hashCode(this.verseNumber);
        result = result * 31 + this.textArabic.hashCode();
        result = result * 31 + this.textEnglish.hashCode();
        result = result * 31 + this.textAmharic.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CachedQuranVerse)) {
            return false;
        }
        CachedQuranVerse cachedQuranVerse = (CachedQuranVerse)other;
        if (this.id != cachedQuranVerse.id) {
            return false;
        }
        if (this.surahNumber != cachedQuranVerse.surahNumber) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.surahNameEnglish, (Object)cachedQuranVerse.surahNameEnglish)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.surahNameArabic, (Object)cachedQuranVerse.surahNameArabic)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.surahNameAmharic, (Object)cachedQuranVerse.surahNameAmharic)) {
            return false;
        }
        if (this.verseNumber != cachedQuranVerse.verseNumber) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.textArabic, (Object)cachedQuranVerse.textArabic)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.textEnglish, (Object)cachedQuranVerse.textEnglish)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.textAmharic, (Object)cachedQuranVerse.textAmharic);
    }
}
