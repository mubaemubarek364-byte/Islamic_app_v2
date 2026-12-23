/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material3.Typography
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontFamily
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.font.SystemFontFamily
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.example.ui.theme;

import androidx.compose.material3.Typography;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.SystemFontFamily;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 2, 0}, k=2, xi=48, d1={"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"Typography", "Landroidx/compose/material3/Typography;", "getTypography", "()Landroidx/compose/material3/Typography;", "app"})
public final class TypeKt {
    @NotNull
    private static final Typography Typography;

    @NotNull
    public static final Typography getTypography() {
        return Typography;
    }

    static {
        SystemFontFamily systemFontFamily = FontFamily.Companion.getDefault();
        FontWeight fontWeight = FontWeight.Companion.getNormal();
        long l = TextUnitKt.getSp((int)16);
        long l2 = TextUnitKt.getSp((int)24);
        long l3 = TextUnitKt.getSp((double)0.5);
        Typography = new Typography(null, null, null, null, null, null, null, null, null, new TextStyle(0L, l, fontWeight, null, null, (FontFamily)systemFontFamily, null, l3, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 16645977, null), null, null, null, null, null, 32255, null);
    }
}
