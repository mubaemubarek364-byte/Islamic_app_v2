/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build$VERSION
 *  androidx.compose.foundation.DarkThemeKt
 *  androidx.compose.material3.ColorScheme
 *  androidx.compose.material3.ColorSchemeKt
 *  androidx.compose.material3.DynamicTonalPaletteKt
 *  androidx.compose.material3.MaterialThemeKt
 *  androidx.compose.material3.Typography
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.platform.AndroidCompositionLocals_androidKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.ui.theme;

import android.content.Context;
import android.os.Build;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.DynamicTonalPaletteKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.example.ui.theme.ColorKt;
import com.example.ui.theme.TypeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=2, xi=48, d1={"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a4\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00040\t\u00a2\u0006\u0002\b\nH\u0007\u00a2\u0006\u0002\u0010\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"DarkColorScheme", "Landroidx/compose/material3/ColorScheme;", "LightColorScheme", "MyApplicationTheme", "", "darkTheme", "", "dynamicColor", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app"})
@SourceDebugExtension(value={"SMAP\nTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Theme.kt\ncom/example/ui/theme/ThemeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,58:1\n77#2:59\n*S KotlinDebug\n*F\n+ 1 Theme.kt\ncom/example/ui/theme/ThemeKt\n*L\n45#1:59\n*E\n"})
public final class ThemeKt {
    @NotNull
    private static final ColorScheme DarkColorScheme;
    @NotNull
    private static final ColorScheme LightColorScheme;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[0[0]]")
    public static final void MyApplicationTheme(boolean darkTheme, boolean dynamicColor, @NotNull Function2<? super Composer, ? super Integer, Unit> content, @Nullable Composer $composer, int $changed, int n) {
        block18: {
            Intrinsics.checkNotNullParameter(content, (String)"content");
            $composer = $composer.startRestartGroup(548420513);
            ComposerKt.sourceInformation((Composer)$composer, (String)"C(MyApplicationTheme)P(1,2)51@1927L114:Theme.kt#75kw8w");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= (n & 1) == 0 && $composer.changed(darkTheme) ? 4 : 2;
            }
            if ((n & 2) != 0) {
                $dirty |= 0x30;
            } else if (($changed & 0x30) == 0) {
                $dirty |= $composer.changed(dynamicColor) ? 32 : 16;
            }
            if (($changed & 0x180) == 0) {
                $dirty |= $composer.changedInstance(content) ? 256 : 128;
            }
            if (($dirty & 0x93) != 146 || !$composer.getSkipping()) {
                ColorScheme colorScheme;
                $composer.startDefaults();
                ComposerKt.sourceInformation((Composer)$composer, (String)"38@1435L21");
                if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                    if ((n & 1) != 0) {
                        darkTheme = DarkThemeKt.isSystemInDarkTheme((Composer)$composer, (int)0);
                        $dirty &= 0xFFFFFFF1;
                    }
                    if ((n & 2) != 0) {
                        dynamicColor = false;
                    }
                } else {
                    $composer.skipToGroupEnd();
                    if ((n & 1) != 0) {
                        $dirty &= 0xFFFFFFF1;
                    }
                }
                $composer.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)548420513, (int)$dirty, (int)-1, (String)"com.example.ui.theme.MyApplicationTheme (Theme.kt:41)");
                }
                if (dynamicColor && Build.VERSION.SDK_INT >= 31) {
                    void this_\1;
                    void $composer\1;
                    $composer.startReplaceGroup(-59772922);
                    ComposerKt.sourceInformation((Composer)$composer, (String)"44@1731L7");
                    CompositionLocal compositionLocal = (CompositionLocal)AndroidCompositionLocals_androidKt.getLocalContext();
                    Composer composer = $composer;
                    boolean bl = false;
                    boolean bl2 = false;
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\1, (int)2023513938, (String)"CC:CompositionLocal.kt#9igjgp");
                    Object object = $composer\1.consume((CompositionLocal)this_\1);
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\1);
                    Context context = (Context)object;
                    ColorScheme colorScheme2 = darkTheme ? DynamicTonalPaletteKt.dynamicDarkColorScheme((Context)context) : DynamicTonalPaletteKt.dynamicLightColorScheme((Context)context);
                    $composer.endReplaceGroup();
                    colorScheme = colorScheme2;
                } else if (darkTheme) {
                    $composer.startReplaceGroup(-1248848624);
                    $composer.endReplaceGroup();
                    colorScheme = DarkColorScheme;
                } else {
                    $composer.startReplaceGroup(-1248847599);
                    $composer.endReplaceGroup();
                    colorScheme = LightColorScheme;
                }
                ColorScheme colorScheme3 = colorScheme;
                MaterialThemeKt.MaterialTheme((ColorScheme)colorScheme3, null, (Typography)TypeKt.getTypography(), content, (Composer)$composer, (int)(0x180 | 0x1C00 & $dirty << 3), (int)2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
            if (scopeUpdateScope == null) break block18;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ThemeKt.MyApplicationTheme$lambda$0(darkTheme, dynamicColor, content, $changed, n, arg_0, arg_1));
        }
    }

    private static final Unit MyApplicationTheme$lambda$0(boolean $darkTheme, boolean $dynamicColor, Function2 $content, int $$changed, int $$default, Composer $composer, int $force) {
        ThemeKt.MyApplicationTheme($darkTheme, $dynamicColor, (Function2<? super Composer, ? super Integer, Unit>)$content, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    static {
        long l = ColorKt.getEmeraldPrimaryDark();
        long l2 = ColorKt.getEmeraldSecondaryDark();
        long l3 = ColorKt.getGoldAccent();
        long l4 = ColorKt.getDarkBackground();
        long l5 = ColorKt.getCardBackgroundDark();
        long l6 = Color.Companion.getWhite-0d7_KjU();
        long l7 = ColorKt.getDarkBackground();
        long l8 = androidx.compose.ui.graphics.ColorKt.Color((long)4293061605L);
        long l9 = androidx.compose.ui.graphics.ColorKt.Color((long)4293061605L);
        DarkColorScheme = ColorSchemeKt.darkColorScheme-C-Xl9yA$default((long)l, (long)l6, (long)0L, (long)0L, (long)0L, (long)l2, (long)l7, (long)0L, (long)0L, (long)l3, (long)0L, (long)0L, (long)0L, (long)l4, (long)l8, (long)l5, (long)l9, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (int)-123492, (int)15, null);
        l = ColorKt.getEmeraldPrimaryLight();
        l2 = ColorKt.getEmeraldSecondaryLight();
        l3 = ColorKt.getGoldAccent();
        l4 = ColorKt.getCreamBackground();
        l5 = ColorKt.getCardBackgroundLight();
        l6 = Color.Companion.getWhite-0d7_KjU();
        l7 = Color.Companion.getWhite-0d7_KjU();
        l8 = androidx.compose.ui.graphics.ColorKt.Color((long)4279510043L);
        l9 = androidx.compose.ui.graphics.ColorKt.Color((long)4279510043L);
        LightColorScheme = ColorSchemeKt.lightColorScheme-C-Xl9yA$default((long)l, (long)l6, (long)0L, (long)0L, (long)0L, (long)l2, (long)l7, (long)0L, (long)0L, (long)l3, (long)0L, (long)0L, (long)0L, (long)l4, (long)l8, (long)l5, (long)l9, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (int)-123492, (int)15, null);
    }
}
