/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.DarkThemeKt
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.Icons$Outlined
 *  androidx.compose.material.icons.filled.AccessTimeKt
 *  androidx.compose.material.icons.filled.AutoStoriesKt
 *  androidx.compose.material.icons.filled.ExploreKt
 *  androidx.compose.material.icons.filled.HomeKt
 *  androidx.compose.material.icons.filled.MenuBookKt
 *  androidx.compose.material.icons.filled.SettingsKt
 *  androidx.compose.material.icons.outlined.AccessTimeKt
 *  androidx.compose.material.icons.outlined.AutoStoriesKt
 *  androidx.compose.material.icons.outlined.ExploreKt
 *  androidx.compose.material.icons.outlined.HomeKt
 *  androidx.compose.material.icons.outlined.MenuBookKt
 *  androidx.compose.material.icons.outlined.SettingsKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.NavigationBarKt
 *  androidx.compose.material3.ScaffoldKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.lifecycle.HasDefaultViewModelProviderFactory
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelProvider$Factory
 *  androidx.lifecycle.ViewModelStoreOwner
 *  androidx.lifecycle.viewmodel.CreationExtras
 *  androidx.lifecycle.viewmodel.CreationExtras$Empty
 *  androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
 *  androidx.lifecycle.viewmodel.compose.ViewModelKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 */
package com.example;

import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AccessTimeKt;
import androidx.compose.material.icons.filled.ExploreKt;
import androidx.compose.material.icons.filled.MenuBookKt;
import androidx.compose.material.icons.filled.SettingsKt;
import androidx.compose.material.icons.outlined.AutoStoriesKt;
import androidx.compose.material.icons.outlined.HomeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.NavigationBarKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.example.ui.IslamicViewModel;
import com.example.ui.screens.DuasScreenKt;
import com.example.ui.screens.HomeScreenKt;
import com.example.ui.screens.PrayersScreenKt;
import com.example.ui.screens.QiblaScreenKt;
import com.example.ui.screens.QuranScreenKt;
import com.example.ui.screens.SettingsScreenKt;
import com.example.ui.theme.ThemeKt;
import com.example.ui.translation.IslamicTranslations;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 2, 0}, k=3, xi=48)
@SourceDebugExtension(value={"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/example/ComposableSingletons$MainActivityKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n*L\n1#1,153:1\n81#2:154\n81#2:155\n81#2:156\n107#2,2:157\n1225#3,6:159\n1225#3,6:165\n1225#3,6:171\n1225#3,6:177\n1225#3,6:183\n1225#3,6:189\n1225#3,6:195\n1225#3,6:201\n55#4,11:207\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/example/ComposableSingletons$MainActivityKt\n*L\n27#1:154\n34#1:155\n35#1:156\n35#1:157,2\n44#1:159,6\n57#1:165,6\n70#1:171,6\n83#1:177,6\n96#1:183,6\n109#1:189,6\n124#1:195,6\n35#1:201,6\n26#1:207,11\n*E\n"})
public final class ComposableSingletons$MainActivityKt {
    @NotNull
    public static final ComposableSingletons$MainActivityKt INSTANCE = new ComposableSingletons$MainActivityKt();
    @NotNull
    private static Function2<Composer, Integer, Unit> lambda$-601144069 = (Function2)ComposableLambdaKt.composableLambdaInstance((int)-601144069, (boolean)false, ComposableSingletons$MainActivityKt::lambda__601144069$lambda$35);

    @NotNull
    public final Function2<Composer, Integer, Unit> getLambda$-601144069$app() {
        return lambda$-601144069;
    }

    /*
     * WARNING - void declaration
     */
    private static final String lambda__601144069$lambda$35$lambda$0(State<String> $themeMode$delegate) {
        void $this$getValue\1;
        State<String> state = $themeMode$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (String)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final String lambda__601144069$lambda$35$lambda$34$lambda$1(State<String> $lang$delegate) {
        void $this$getValue\1;
        State<String> state = $lang$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (String)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final int lambda__601144069$lambda$35$lambda$34$lambda$3(MutableState<Integer> $selectedTab$delegate) {
        void $this$getValue\1;
        State state = (State)$selectedTab$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return ((Number)$this$getValue\1.getValue()).intValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void lambda__601144069$lambda$35$lambda$34$lambda$4(MutableState<Integer> $selectedTab$delegate, int n) {
        void $this$setValue\1;
        MutableState<Integer> mutableState = $selectedTab$delegate;
        Object var3_3 = null;
        Object var4_4 = null;
        Integer n2 = n;
        boolean bl = false;
        $this$setValue\1.setValue((Object)n2);
    }

    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$6$lambda$5(MutableState $selectedTab$delegate) {
        ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$4((MutableState<Integer>)$selectedTab$delegate, 0);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$7(MutableState $selectedTab$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C45@1905L232:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1120292822, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:45)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)(ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$3((MutableState<Integer>)$selectedTab$delegate) == 0 ? androidx.compose.material.icons.filled.HomeKt.getHome((Icons.Filled)Icons.INSTANCE.getDefault()) : HomeKt.getHome((Icons.Outlined)Icons.Outlined.INSTANCE)), (String)"Home", null, (long)0L, (Composer)$composer, (int)48, (int)12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$8(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C50@2215L43:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1443087335, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:50)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("home", ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$1((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$10$lambda$9(MutableState $selectedTab$delegate) {
        ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$4((MutableState<Integer>)$selectedTab$delegate, 1);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$11(MutableState $selectedTab$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C58@2593L247:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2118079551, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:58)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)(ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$3((MutableState<Integer>)$selectedTab$delegate) == 1 ? AccessTimeKt.getAccessTime((Icons.Filled)Icons.INSTANCE.getDefault()) : androidx.compose.material.icons.outlined.AccessTimeKt.getAccessTime((Icons.Outlined)Icons.Outlined.INSTANCE)), (String)"Prayers", null, (long)0L, (Composer)$composer, (int)48, (int)12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$12(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C63@2918L51:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-273990718, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:63)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("prayer_times", ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$1((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$14$lambda$13(MutableState $selectedTab$delegate) {
        ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$4((MutableState<Integer>)$selectedTab$delegate, 2);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$15(MutableState $selectedTab$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C71@3299L239:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-975746402, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:71)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)(ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$3((MutableState<Integer>)$selectedTab$delegate) == 2 ? ExploreKt.getExplore((Icons.Filled)Icons.INSTANCE.getDefault()) : androidx.compose.material.icons.outlined.ExploreKt.getExplore((Icons.Outlined)Icons.Outlined.INSTANCE)), (String)"Qibla", null, (long)0L, (Composer)$composer, (int)48, (int)12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$16(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C76@3616L44:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)927150625, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:76)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("qibla", ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$1((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$18$lambda$17(MutableState $selectedTab$delegate) {
        ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$4((MutableState<Integer>)$selectedTab$delegate, 3);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$19(MutableState $selectedTab$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C84@3989L247:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)225394941, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:84)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)(ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$3((MutableState<Integer>)$selectedTab$delegate) == 3 ? androidx.compose.material.icons.filled.AutoStoriesKt.getAutoStories((Icons.Filled)Icons.INSTANCE.getDefault()) : AutoStoriesKt.getAutoStories((Icons.Outlined)Icons.Outlined.INSTANCE)), (String)"Quran", null, (long)0L, (Composer)$composer, (int)48, (int)12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$20(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C89@4314L44:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2128291968, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:89)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("quran", ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$1((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$22$lambda$21(MutableState $selectedTab$delegate) {
        ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$4((MutableState<Integer>)$selectedTab$delegate, 4);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$23(MutableState $selectedTab$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C97@4688L240:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1426536284, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:97)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)(ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$3((MutableState<Integer>)$selectedTab$delegate) == 4 ? MenuBookKt.getMenuBook((Icons.Filled)Icons.INSTANCE.getDefault()) : androidx.compose.material.icons.outlined.MenuBookKt.getMenuBook((Icons.Outlined)Icons.Outlined.INSTANCE)), (String)"Duas", null, (long)0L, (Composer)$composer, (int)48, (int)12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$24(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C102@5006L43:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-965533985, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:102)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("duas", ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$1((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$26$lambda$25(MutableState $selectedTab$delegate) {
        ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$4((MutableState<Integer>)$selectedTab$delegate, 5);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$27(MutableState $selectedTab$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C110@5380L244:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1667289669, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:110)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)(ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$3((MutableState<Integer>)$selectedTab$delegate) == 5 ? SettingsKt.getSettings((Icons.Filled)Icons.INSTANCE.getDefault()) : androidx.compose.material.icons.outlined.SettingsKt.getSettings((Icons.Outlined)Icons.Outlined.INSTANCE)), (String)"Settings", null, (long)0L, (Composer)$composer, (int)48, (int)12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C115@5702L47:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)235607358, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:115)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("settings", ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$1((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29(MutableState $selectedTab$delegate, State $lang$delegate, RowScope $this$NavigationBar, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$NavigationBar, (String)"$this$NavigationBar");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C43@1807L19,44@1867L304,50@2213L47,41@1685L605,56@2495L19,57@2555L319,63@2916L55,54@2373L628,69@3201L19,70@3261L311,76@3614L48,67@3079L613,82@3891L19,83@3951L319,89@4312L48,80@3769L621,95@4590L19,96@4650L312,102@5004L47,93@4468L613,108@5282L19,109@5342L316,115@5700L51,106@5160L621:MainActivity.kt#to5c3");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$NavigationBar) ? 4 : 2;
        }
        if (($dirty & 0x13) != 18 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\16;
            Object object2;
            Composer composer;
            Object object3;
            Composer composer2;
            Object object4;
            Composer composer3;
            Object object5;
            Composer composer4;
            Object object6;
            Function0 function0;
            RowScope rowScope;
            boolean bl;
            Composer composer5;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-89822565, (int)$dirty, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:41)");
            }
            RowScope rowScope2 = $this$NavigationBar;
            boolean bl2 = ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$3((MutableState<Integer>)$selectedTab$delegate) == 0;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-420132914, (String)"CC(remember):MainActivity.kt#9igjgp");
            Composer composer6 = $composer;
            boolean bl3 = false;
            boolean bl4 = false;
            Object object7 = composer5.rememberedValue();
            boolean bl5 = false;
            if (object7 == Composer.Companion.getEmpty()) {
                bl = bl2;
                rowScope = rowScope2;
                boolean bl6 = false;
                function0 = () -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$6$lambda$5($selectedTab$delegate);
                rowScope2 = rowScope;
                bl2 = bl;
                Function0 function02 = function0;
                composer5.updateRememberedValue((Object)function02);
                object6 = function02;
            } else {
                object6 = object7;
            }
            Function0 function03 = (Function0)object6;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            NavigationBarKt.NavigationBarItem((RowScope)rowScope2, (boolean)bl2, (Function0)function03, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1120292822, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$7($selectedTab$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (boolean)false, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1443087335, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$8($lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (boolean)false, null, null, (Composer)$composer, (int)(0x180D80 | 0xE & $dirty), (int)472);
            RowScope rowScope3 = $this$NavigationBar;
            boolean bl7 = ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$3((MutableState<Integer>)$selectedTab$delegate) == 1;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-420110898, (String)"CC(remember):MainActivity.kt#9igjgp");
            composer5 = $composer;
            boolean bl8 = false;
            boolean bl9 = false;
            Object object8 = composer4.rememberedValue();
            boolean bl10 = false;
            if (object8 == Composer.Companion.getEmpty()) {
                bl = bl7;
                rowScope = rowScope3;
                boolean bl11 = false;
                function0 = () -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$10$lambda$9($selectedTab$delegate);
                rowScope3 = rowScope;
                bl7 = bl;
                Function0 function04 = function0;
                composer4.updateRememberedValue((Object)function04);
                object5 = function04;
            } else {
                object5 = object8;
            }
            function03 = (Function0)object5;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            NavigationBarKt.NavigationBarItem((RowScope)rowScope3, (boolean)bl7, (Function0)function03, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)2118079551, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$11($selectedTab$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (boolean)false, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-273990718, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$12($lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (boolean)false, null, null, (Composer)$composer, (int)(0x180D80 | 0xE & $dirty), (int)472);
            RowScope rowScope4 = $this$NavigationBar;
            boolean bl12 = ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$3((MutableState<Integer>)$selectedTab$delegate) == 2;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-420088306, (String)"CC(remember):MainActivity.kt#9igjgp");
            composer4 = $composer;
            boolean bl13 = false;
            boolean bl14 = false;
            Object object9 = composer3.rememberedValue();
            boolean bl15 = false;
            if (object9 == Composer.Companion.getEmpty()) {
                bl = bl12;
                rowScope = rowScope4;
                boolean bl16 = false;
                function0 = () -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$14$lambda$13($selectedTab$delegate);
                rowScope4 = rowScope;
                bl12 = bl;
                Function0 function05 = function0;
                composer3.updateRememberedValue((Object)function05);
                object4 = function05;
            } else {
                object4 = object9;
            }
            function03 = (Function0)object4;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            NavigationBarKt.NavigationBarItem((RowScope)rowScope4, (boolean)bl12, (Function0)function03, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-975746402, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$15($selectedTab$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (boolean)false, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)927150625, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$16($lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (boolean)false, null, null, (Composer)$composer, (int)(0x180D80 | 0xE & $dirty), (int)472);
            RowScope rowScope5 = $this$NavigationBar;
            boolean bl17 = ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$3((MutableState<Integer>)$selectedTab$delegate) == 3;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-420066226, (String)"CC(remember):MainActivity.kt#9igjgp");
            composer3 = $composer;
            boolean bl18 = false;
            boolean bl19 = false;
            Object object10 = composer2.rememberedValue();
            boolean bl20 = false;
            if (object10 == Composer.Companion.getEmpty()) {
                bl = bl17;
                rowScope = rowScope5;
                boolean bl21 = false;
                function0 = () -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$18$lambda$17($selectedTab$delegate);
                rowScope5 = rowScope;
                bl17 = bl;
                Function0 function06 = function0;
                composer2.updateRememberedValue((Object)function06);
                object3 = function06;
            } else {
                object3 = object10;
            }
            function03 = (Function0)object3;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            NavigationBarKt.NavigationBarItem((RowScope)rowScope5, (boolean)bl17, (Function0)function03, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)225394941, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$19($selectedTab$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (boolean)false, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)2128291968, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$20($lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (boolean)false, null, null, (Composer)$composer, (int)(0x180D80 | 0xE & $dirty), (int)472);
            RowScope rowScope6 = $this$NavigationBar;
            boolean bl22 = ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$3((MutableState<Integer>)$selectedTab$delegate) == 4;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-420043858, (String)"CC(remember):MainActivity.kt#9igjgp");
            composer2 = $composer;
            boolean bl23 = false;
            boolean bl24 = false;
            Object object11 = composer.rememberedValue();
            boolean bl25 = false;
            if (object11 == Composer.Companion.getEmpty()) {
                bl = bl22;
                rowScope = rowScope6;
                boolean bl26 = false;
                function0 = () -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$22$lambda$21($selectedTab$delegate);
                rowScope6 = rowScope;
                bl22 = bl;
                Function0 function07 = function0;
                composer.updateRememberedValue((Object)function07);
                object2 = function07;
            } else {
                object2 = object11;
            }
            function03 = (Function0)object2;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            NavigationBarKt.NavigationBarItem((RowScope)rowScope6, (boolean)bl22, (Function0)function03, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1426536284, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$23($selectedTab$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (boolean)false, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-965533985, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$24($lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (boolean)false, null, null, (Composer)$composer, (int)(0x180D80 | 0xE & $dirty), (int)472);
            RowScope rowScope7 = $this$NavigationBar;
            boolean bl27 = ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$3((MutableState<Integer>)$selectedTab$delegate) == 5;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-420021714, (String)"CC(remember):MainActivity.kt#9igjgp");
            composer = $composer;
            boolean bl28 = false;
            boolean bl29 = false;
            Object object12 = $this$cache\16.rememberedValue();
            boolean bl30 = false;
            if (object12 == Composer.Companion.getEmpty()) {
                bl = bl27;
                rowScope = rowScope7;
                boolean bl31 = false;
                function0 = () -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$26$lambda$25($selectedTab$delegate);
                rowScope7 = rowScope;
                bl27 = bl;
                Function0 function08 = function0;
                $this$cache\16.updateRememberedValue((Object)function08);
                object = function08;
            } else {
                object = object12;
            }
            function03 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            NavigationBarKt.NavigationBarItem((RowScope)rowScope7, (boolean)bl27, (Function0)function03, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1667289669, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$27($selectedTab$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (boolean)false, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)235607358, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29$lambda$28($lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (boolean)false, null, null, (Composer)$composer, (int)(0x180D80 | 0xE & $dirty), (int)472);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$30(MutableState $selectedTab$delegate, State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C39@1616L4191,39@1602L4205:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1807400606, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:39)");
            }
            NavigationBarKt.NavigationBar-HsRjFd4(null, (long)0L, (long)0L, (float)0.0f, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-89822565, (boolean)true, (arg_0, arg_1, arg_2) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30$lambda$29($selectedTab$delegate, $lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196608, (int)31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(MutableState $selectedTab$delegate, int it) {
        ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$4((MutableState<Integer>)$selectedTab$delegate, it);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34$lambda$33(IslamicViewModel $viewModel, MutableState $selectedTab$delegate, PaddingValues innerPadding, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)innerPadding, (String)"innerPadding");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C:MainActivity.kt#to5c3");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)innerPadding) ? 4 : 2;
        }
        if (($dirty & 0x13) != 18 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-804983976, (int)$dirty, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:120)");
            }
            switch (ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$3((MutableState<Integer>)$selectedTab$delegate)) {
                case 0: {
                    Object object;
                    void $this$cache\1;
                    $composer.startReplaceGroup(-495484614);
                    ComposerKt.sourceInformation((Composer)$composer, (String)"123@6045L20,121@5936L226");
                    IslamicViewModel islamicViewModel = $viewModel;
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-495481332, (String)"CC(remember):MainActivity.kt#9igjgp");
                    Composer composer = $composer;
                    boolean bl = false;
                    boolean bl2 = false;
                    Object object2 = $this$cache\1.rememberedValue();
                    boolean bl3 = false;
                    if (object2 == Composer.Companion.getEmpty()) {
                        IslamicViewModel islamicViewModel2 = islamicViewModel;
                        boolean bl4 = false;
                        islamicViewModel = islamicViewModel2;
                        Function1 function1 = arg_0 -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31($selectedTab$delegate, arg_0);
                        $this$cache\1.updateRememberedValue((Object)function1);
                        object = function1;
                    } else {
                        object = object2;
                    }
                    Function1 function1 = (Function1)object;
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                    HomeScreenKt.HomeScreen(islamicViewModel, (Function1<? super Integer, Unit>)function1, PaddingKt.padding((Modifier)((Modifier)Modifier.Companion), (PaddingValues)innerPadding), $composer, 48, 0);
                    $composer.endReplaceGroup();
                    break;
                }
                case 1: {
                    $composer.startReplaceGroup(-495476487);
                    ComposerKt.sourceInformation((Composer)$composer, (String)"126@6192L161");
                    PrayersScreenKt.PrayersScreen($viewModel, PaddingKt.padding((Modifier)((Modifier)Modifier.Companion), (PaddingValues)innerPadding), $composer, 0, 0);
                    $composer.endReplaceGroup();
                    break;
                }
                case 2: {
                    $composer.startReplaceGroup(-495470377);
                    ComposerKt.sourceInformation((Composer)$composer, (String)"130@6383L159");
                    QiblaScreenKt.QiblaScreen($viewModel, PaddingKt.padding((Modifier)((Modifier)Modifier.Companion), (PaddingValues)innerPadding), $composer, 0, 0);
                    $composer.endReplaceGroup();
                    break;
                }
                case 3: {
                    $composer.startReplaceGroup(-495464329);
                    ComposerKt.sourceInformation((Composer)$composer, (String)"134@6572L159");
                    QuranScreenKt.QuranScreen($viewModel, PaddingKt.padding((Modifier)((Modifier)Modifier.Companion), (PaddingValues)innerPadding), $composer, 0, 0);
                    $composer.endReplaceGroup();
                    break;
                }
                case 4: {
                    $composer.startReplaceGroup(-495458282);
                    ComposerKt.sourceInformation((Composer)$composer, (String)"138@6761L158");
                    DuasScreenKt.DuasScreen($viewModel, PaddingKt.padding((Modifier)((Modifier)Modifier.Companion), (PaddingValues)innerPadding), $composer, 0, 0);
                    $composer.endReplaceGroup();
                    break;
                }
                case 5: {
                    $composer.startReplaceGroup(-495452262);
                    ComposerKt.sourceInformation((Composer)$composer, (String)"142@6949L162");
                    SettingsScreenKt.SettingsScreen($viewModel, PaddingKt.padding((Modifier)((Modifier)Modifier.Companion), (PaddingValues)innerPadding), $composer, 0, 0);
                    $composer.endReplaceGroup();
                    break;
                }
                default: {
                    $composer.startReplaceGroup(1813949642);
                    $composer.endReplaceGroup();
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35$lambda$34(IslamicViewModel $viewModel, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C33@1379L16,34@1431L30,38@1576L4253,119@5848L1303,36@1479L5672:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)434770631, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous>.<anonymous> (MainActivity.kt:33)");
            }
            State lang$delegate = SnapshotStateKt.collectAsState($viewModel.getAppLanguage(), null, (Composer)$composer, (int)0, (int)1);
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1202752037, (String)"CC(remember):MainActivity.kt#9igjgp");
            Composer composer = $composer;
            boolean bl = false;
            boolean bl2 = false;
            Object object2 = $this$cache\1.rememberedValue();
            boolean bl3 = false;
            if (object2 == Composer.Companion.getEmpty()) {
                boolean bl4 = false;
                MutableState mutableState = SnapshotStateKt.mutableStateOf$default((Object)0, null, (int)2, null);
                $this$cache\1.updateRememberedValue((Object)mutableState);
                object = mutableState;
            } else {
                object = object2;
            }
            MutableState mutableState = (MutableState)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            MutableState selectedTab$delegate = mutableState;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1807400606, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$30(selectedTab$delegate, lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, null, (int)0, (long)0L, (long)0L, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-804983976, (boolean)true, (arg_0, arg_1, arg_2) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34$lambda$33($viewModel, selectedTab$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)805306758, (int)506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit lambda__601144069$lambda$35(Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C25@992L11,26@1053L16,32@1327L5838,32@1283L5882:MainActivity.kt#to5c3");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            boolean bl;
            void $changed\1;
            void $composer\1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-601144069, (int)$changed, (int)-1, (String)"com.example.ComposableSingletons$MainActivityKt.lambda$-601144069.<anonymous> (MainActivity.kt:25)");
            }
            Composer composer = $composer;
            boolean bl2 = false;
            boolean bl3 = false;
            $composer\1.startReplaceableGroup(1729797275);
            ComposerKt.sourceInformation((Composer)$composer\1, (String)"CC(viewModel)P(3,2,1)*54@2502L7,64@2877L63:ViewModel.kt#3tja67");
            ViewModelStoreOwner viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent((Composer)$composer\1, 6);
            if (viewModelStoreOwner == null) {
                boolean bl4 = false;
                String string = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner";
                throw new IllegalStateException(string.toString());
            }
            ViewModelStoreOwner viewModelStoreOwner2 = viewModelStoreOwner;
            String string = null;
            ViewModelProvider.Factory factory = null;
            CreationExtras creationExtras = viewModelStoreOwner2 instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory)viewModelStoreOwner2).getDefaultViewModelCreationExtras() : (CreationExtras)CreationExtras.Empty.INSTANCE;
            ViewModel viewModel = ViewModelKt.viewModel((KClass)Reflection.getOrCreateKotlinClass(IslamicViewModel.class), (ViewModelStoreOwner)viewModelStoreOwner2, string, factory, (CreationExtras)creationExtras, (Composer)$composer\1, (int)(0x70 & $changed\1 << 3 | 0x380 & $changed\1 << 3 | 0x1C00 & $changed\1 << 3 | 0xE000 & $changed\1 << 3), (int)0);
            $composer\1.endReplaceableGroup();
            IslamicViewModel viewModel2 = (IslamicViewModel)viewModel;
            State themeMode$delegate = SnapshotStateKt.collectAsState(viewModel2.getThemeMode(), null, (Composer)$composer, (int)0, (int)1);
            String string2 = ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$0((State<String>)themeMode$delegate);
            if (Intrinsics.areEqual((Object)string2, (Object)"light")) {
                $composer.startReplaceGroup(1330866517);
                $composer.endReplaceGroup();
                bl = false;
            } else if (Intrinsics.areEqual((Object)string2, (Object)"dark")) {
                $composer.startReplaceGroup(1330898224);
                $composer.endReplaceGroup();
                bl = true;
            } else {
                $composer.startReplaceGroup(2121143984);
                ComposerKt.sourceInformation((Composer)$composer, (String)"30@1235L21");
                boolean bl5 = DarkThemeKt.isSystemInDarkTheme((Composer)$composer, (int)0);
                $composer.endReplaceGroup();
                bl = bl5;
            }
            boolean isDarkTheme = bl;
            ThemeKt.MyApplicationTheme(isDarkTheme, false, (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)434770631, (boolean)true, (arg_0, arg_1) -> ComposableSingletons$MainActivityKt.lambda__601144069$lambda$35$lambda$34(viewModel2, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
