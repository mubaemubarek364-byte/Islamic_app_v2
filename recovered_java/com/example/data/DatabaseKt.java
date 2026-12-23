/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.example.data;

import com.example.data.CachedQuranVerse;
import com.example.data.QuranVerse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 2, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0001\u00a8\u0006\u0004"}, d2={"toQuranVerse", "Lcom/example/data/QuranVerse;", "Lcom/example/data/CachedQuranVerse;", "toCachedQuranVerse", "app"})
public final class DatabaseKt {
    @NotNull
    public static final QuranVerse toQuranVerse(@NotNull CachedQuranVerse $this$toQuranVerse) {
        Intrinsics.checkNotNullParameter((Object)$this$toQuranVerse, (String)"<this>");
        return new QuranVerse($this$toQuranVerse.getSurahNumber(), $this$toQuranVerse.getSurahNameEnglish(), $this$toQuranVerse.getSurahNameArabic(), $this$toQuranVerse.getSurahNameAmharic(), $this$toQuranVerse.getVerseNumber(), $this$toQuranVerse.getTextArabic(), $this$toQuranVerse.getTextEnglish(), $this$toQuranVerse.getTextAmharic());
    }

    @NotNull
    public static final CachedQuranVerse toCachedQuranVerse(@NotNull QuranVerse $this$toCachedQuranVerse) {
        Intrinsics.checkNotNullParameter((Object)$this$toCachedQuranVerse, (String)"<this>");
        return new CachedQuranVerse(0, $this$toCachedQuranVerse.getSurahNumber(), $this$toCachedQuranVerse.getSurahNameEnglish(), $this$toCachedQuranVerse.getSurahNameArabic(), $this$toCachedQuranVerse.getSurahNameAmharic(), $this$toCachedQuranVerse.getVerseNumber(), $this$toCachedQuranVerse.getTextArabic(), $this$toCachedQuranVerse.getTextEnglish(), $this$toCachedQuranVerse.getTextAmharic(), 1, null);
    }
}
