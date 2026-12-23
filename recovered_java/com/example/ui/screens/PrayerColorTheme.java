/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.ui.screens;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003\u00a2\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003\u00a2\u0006\u0004\b\u0014\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0006H\u00c6\u0003J\u0010\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003\u00a2\u0006\u0004\b\u0017\u0010\u000bJ8\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020!H\u00d6\u0001R\u0013\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\""}, d2={"Lcom/example/ui/screens/PrayerColorTheme;", "", "startColor", "Landroidx/compose/ui/graphics/Color;", "endColor", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "tagColor", "<init>", "(JJLandroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStartColor-0d7_KjU", "()J", "J", "getEndColor-0d7_KjU", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getTagColor-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component4", "component4-0d7_KjU", "copy", "copy-JLJoQG0", "(JJLandroidx/compose/ui/graphics/vector/ImageVector;J)Lcom/example/ui/screens/PrayerColorTheme;", "equals", "", "other", "hashCode", "", "toString", "", "app"})
@StabilityInferred(parameters=1)
public final class PrayerColorTheme {
    private final long startColor;
    private final long endColor;
    @NotNull
    private final ImageVector icon;
    private final long tagColor;
    public static final int $stable;

    private PrayerColorTheme(long startColor, long endColor, ImageVector icon, long tagColor) {
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        this.startColor = startColor;
        this.endColor = endColor;
        this.icon = icon;
        this.tagColor = tagColor;
    }

    public final long getStartColor-0d7_KjU() {
        return this.startColor;
    }

    public final long getEndColor-0d7_KjU() {
        return this.endColor;
    }

    @NotNull
    public final ImageVector getIcon() {
        return this.icon;
    }

    public final long getTagColor-0d7_KjU() {
        return this.tagColor;
    }

    public final long component1-0d7_KjU() {
        return this.startColor;
    }

    public final long component2-0d7_KjU() {
        return this.endColor;
    }

    @NotNull
    public final ImageVector component3() {
        return this.icon;
    }

    public final long component4-0d7_KjU() {
        return this.tagColor;
    }

    @NotNull
    public final PrayerColorTheme copy-JLJoQG0(long startColor, long endColor, @NotNull ImageVector icon, long tagColor) {
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        return new PrayerColorTheme(startColor, endColor, icon, tagColor, null);
    }

    public static /* synthetic */ PrayerColorTheme copy-JLJoQG0$default(PrayerColorTheme prayerColorTheme, long l, long l2, ImageVector imageVector, long l3, int n, Object object) {
        if ((n & 1) != 0) {
            l = prayerColorTheme.startColor;
        }
        if ((n & 2) != 0) {
            l2 = prayerColorTheme.endColor;
        }
        if ((n & 4) != 0) {
            imageVector = prayerColorTheme.icon;
        }
        if ((n & 8) != 0) {
            l3 = prayerColorTheme.tagColor;
        }
        return prayerColorTheme.copy-JLJoQG0(l, l2, imageVector, l3);
    }

    @NotNull
    public String toString() {
        return "PrayerColorTheme(startColor=" + Color.toString-impl((long)this.startColor) + ", endColor=" + Color.toString-impl((long)this.endColor) + ", icon=" + this.icon + ", tagColor=" + Color.toString-impl((long)this.tagColor) + ")";
    }

    public int hashCode() {
        int result = Color.hashCode-impl((long)this.startColor);
        result = result * 31 + Color.hashCode-impl((long)this.endColor);
        result = result * 31 + this.icon.hashCode();
        result = result * 31 + Color.hashCode-impl((long)this.tagColor);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrayerColorTheme)) {
            return false;
        }
        PrayerColorTheme prayerColorTheme = (PrayerColorTheme)other;
        if (!Color.equals-impl0((long)this.startColor, (long)prayerColorTheme.startColor)) {
            return false;
        }
        if (!Color.equals-impl0((long)this.endColor, (long)prayerColorTheme.endColor)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.icon, (Object)prayerColorTheme.icon)) {
            return false;
        }
        return Color.equals-impl0((long)this.tagColor, (long)prayerColorTheme.tagColor);
    }

    public /* synthetic */ PrayerColorTheme(long startColor, long endColor, ImageVector icon, long tagColor, DefaultConstructorMarker $constructor_marker) {
        this(startColor, endColor, icon, tagColor);
    }
}
