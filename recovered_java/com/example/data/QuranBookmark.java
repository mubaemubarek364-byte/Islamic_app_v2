/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.room.Entity
 *  androidx.room.PrimaryKey
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.data;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0007H\u00c6\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001b"}, d2={"Lcom/example/data/QuranBookmark;", "", "id", "", "surahNumber", "verseNumber", "timestamp", "", "<init>", "(IIIJ)V", "getId", "()I", "getSurahNumber", "getVerseNumber", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app"})
@Entity(tableName="quran_bookmarks")
@StabilityInferred(parameters=1)
public final class QuranBookmark {
    @PrimaryKey(autoGenerate=true)
    private final int id;
    private final int surahNumber;
    private final int verseNumber;
    private final long timestamp;
    public static final int $stable;

    public QuranBookmark(int id, int surahNumber, int verseNumber, long timestamp) {
        this.id = id;
        this.surahNumber = surahNumber;
        this.verseNumber = verseNumber;
        this.timestamp = timestamp;
    }

    public /* synthetic */ QuranBookmark(int n, int n2, int n3, long l, int n4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n4 & 1) != 0) {
            n = 0;
        }
        if ((n4 & 8) != 0) {
            l = System.currentTimeMillis();
        }
        this(n, n2, n3, l);
    }

    public final int getId() {
        return this.id;
    }

    public final int getSurahNumber() {
        return this.surahNumber;
    }

    public final int getVerseNumber() {
        return this.verseNumber;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final int component1() {
        return this.id;
    }

    public final int component2() {
        return this.surahNumber;
    }

    public final int component3() {
        return this.verseNumber;
    }

    public final long component4() {
        return this.timestamp;
    }

    @NotNull
    public final QuranBookmark copy(int id, int surahNumber, int verseNumber, long timestamp) {
        return new QuranBookmark(id, surahNumber, verseNumber, timestamp);
    }

    public static /* synthetic */ QuranBookmark copy$default(QuranBookmark quranBookmark, int n, int n2, int n3, long l, int n4, Object object) {
        if ((n4 & 1) != 0) {
            n = quranBookmark.id;
        }
        if ((n4 & 2) != 0) {
            n2 = quranBookmark.surahNumber;
        }
        if ((n4 & 4) != 0) {
            n3 = quranBookmark.verseNumber;
        }
        if ((n4 & 8) != 0) {
            l = quranBookmark.timestamp;
        }
        return quranBookmark.copy(n, n2, n3, l);
    }

    @NotNull
    public String toString() {
        return "QuranBookmark(id=" + this.id + ", surahNumber=" + this.surahNumber + ", verseNumber=" + this.verseNumber + ", timestamp=" + this.timestamp + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.id);
        result = result * 31 + Integer.hashCode(this.surahNumber);
        result = result * 31 + Integer.hashCode(this.verseNumber);
        result = result * 31 + Long.hashCode(this.timestamp);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuranBookmark)) {
            return false;
        }
        QuranBookmark quranBookmark = (QuranBookmark)other;
        if (this.id != quranBookmark.id) {
            return false;
        }
        if (this.surahNumber != quranBookmark.surahNumber) {
            return false;
        }
        if (this.verseNumber != quranBookmark.verseNumber) {
            return false;
        }
        return this.timestamp == quranBookmark.timestamp;
    }
}
