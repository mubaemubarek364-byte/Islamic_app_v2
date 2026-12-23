/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.CanvasKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.gestures.FlingBehavior
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.Icons$Outlined
 *  androidx.compose.material.icons.filled.Brightness5Kt
 *  androidx.compose.material.icons.filled.FormatQuoteKt
 *  androidx.compose.material.icons.filled.LocationOnKt
 *  androidx.compose.material.icons.filled.PinInvokeKt
 *  androidx.compose.material.icons.outlined.TimerKt
 *  androidx.compose.material3.CardColors
 *  androidx.compose.material3.CardDefaults
 *  androidx.compose.material3.CardElevation
 *  androidx.compose.material3.CardKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.draw.DrawModifierKt
 *  androidx.compose.ui.geometry.OffsetKt
 *  androidx.compose.ui.geometry.Size
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.drawscope.DrawStyle
 *  androidx.compose.ui.graphics.drawscope.Stroke
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.TestTagKt
 *  androidx.compose.ui.semantics.Role
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.ui.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.Brightness5Kt;
import androidx.compose.material.icons.filled.FormatQuoteKt;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.material.icons.filled.PinInvokeKt;
import androidx.compose.material.icons.outlined.TimerKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.example.data.PrayerLog;
import com.example.data.PrayerTimesCalculator;
import com.example.ui.IslamicViewModel;
import com.example.ui.translation.IslamicTranslations;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=2, xi=48, d1={"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n\u00b2\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002\u00b2\u0006\n\u0010\r\u001a\u00020\fX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u000e\u001a\u00020\fX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u000f\u001a\u00020\fX\u008a\u0084\u0002\u00b2\u0006\f\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u008a\u0084\u0002\u00b2\u0006\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u008a\u0084\u0002"}, d2={"HomeScreen", "", "viewModel", "Lcom/example/ui/IslamicViewModel;", "onNavigateToTab", "Lkotlin/Function1;", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/ui/IslamicViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "lang", "", "locationName", "nextPrayer", "countdown", "prayerTimes", "Lcom/example/data/PrayerTimesCalculator$PrayerTimes;", "todayLogs", "", "Lcom/example/data/PrayerLog;"})
@SourceDebugExtension(value={"SMAP\nHomeScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeScreen.kt\ncom/example/ui/screens/HomeScreenKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,397:1\n1788#2,4:398\n1869#2:792\n1870#2:834\n148#3:402\n148#3:403\n148#3:422\n148#3:496\n148#3:534\n148#3:539\n148#3:540\n148#3:541\n148#3:542\n148#3:543\n148#3:582\n148#3:595\n148#3:596\n148#3:669\n148#3:707\n148#3:712\n148#3:713\n148#3:714\n148#3:715\n148#3:756\n148#3:853\n148#3:854\n148#3:855\n148#3:888\n148#3:926\n148#3:941\n148#3:974\n148#3:975\n148#3:976\n148#3:981\n148#3:1017\n148#3:1024\n148#3:1025\n148#3:1026\n148#3:1033\n148#3:1034\n148#3:1039\n148#3:1076\n148#3:1077\n148#3:1082\n1225#4,6:404\n1225#4,6:416\n1225#4,6:544\n1225#4,6:847\n1225#4,6:927\n1225#4,6:1018\n1225#4,6:1027\n81#5:410\n81#5:411\n81#5:412\n81#5:413\n81#5:414\n81#5:415\n71#6:423\n68#6,6:424\n74#6:458\n78#6:594\n71#6:597\n68#6,6:598\n74#6:632\n71#6:716\n68#6,6:717\n74#6:751\n78#6:755\n78#6:846\n71#6:889\n67#6,7:890\n74#6:925\n78#6:936\n78#7,6:430\n85#7,4:445\n89#7,2:455\n78#7,6:467\n85#7,4:482\n89#7,2:492\n78#7,6:505\n85#7,4:520\n89#7,2:530\n93#7:537\n78#7,6:553\n85#7,4:568\n89#7,2:578\n93#7:585\n93#7:589\n93#7:593\n78#7,6:604\n85#7,4:619\n89#7,2:629\n78#7,6:640\n85#7,4:655\n89#7,2:665\n78#7,6:678\n85#7,4:693\n89#7,2:703\n93#7:710\n78#7,6:723\n85#7,4:738\n89#7,2:748\n93#7:754\n78#7,6:763\n85#7,4:778\n89#7,2:788\n78#7,6:801\n85#7,4:816\n89#7,2:826\n93#7:832\n93#7:837\n93#7:841\n93#7:845\n78#7,6:859\n85#7,4:874\n89#7,2:884\n78#7,6:897\n85#7,4:912\n89#7,2:922\n93#7:935\n93#7:939\n78#7,6:945\n85#7,4:960\n89#7,2:970\n93#7:979\n78#7,6:988\n85#7,4:1003\n89#7,2:1013\n93#7:1037\n78#7,6:1047\n85#7,4:1062\n89#7,2:1072\n93#7:1080\n368#8,9:436\n377#8:457\n368#8,9:473\n377#8:494\n368#8,9:511\n377#8:532\n378#8,2:535\n368#8,9:559\n377#8:580\n378#8,2:583\n378#8,2:587\n378#8,2:591\n368#8,9:610\n377#8:631\n368#8,9:646\n377#8:667\n368#8,9:684\n377#8:705\n378#8,2:708\n368#8,9:729\n377#8:750\n378#8,2:752\n368#8,9:769\n377#8:790\n368#8,9:807\n377#8:828\n378#8,2:830\n378#8,2:835\n378#8,2:839\n378#8,2:843\n368#8,9:865\n377#8:886\n368#8,9:903\n377#8:924\n378#8,2:933\n378#8,2:937\n368#8,9:951\n377#8:972\n378#8,2:977\n368#8,9:994\n377#8:1015\n378#8,2:1035\n368#8,9:1053\n377#8:1074\n378#8,2:1078\n4032#9,6:449\n4032#9,6:486\n4032#9,6:524\n4032#9,6:572\n4032#9,6:623\n4032#9,6:659\n4032#9,6:697\n4032#9,6:742\n4032#9,6:782\n4032#9,6:820\n4032#9,6:878\n4032#9,6:916\n4032#9,6:964\n4032#9,6:1007\n4032#9,6:1066\n85#10:459\n81#10,7:460\n88#10:495\n92#10:590\n85#10:633\n82#10,6:634\n88#10:668\n85#10:793\n81#10,7:794\n88#10:829\n92#10:833\n92#10:842\n85#10,3:856\n88#10:887\n92#10:940\n85#10,3:942\n88#10:973\n92#10:980\n85#10:1040\n82#10,6:1041\n88#10:1075\n92#10:1081\n98#11:497\n94#11,7:498\n101#11:533\n105#11:538\n98#11,3:550\n101#11:581\n105#11:586\n98#11:670\n94#11,7:671\n101#11:706\n105#11:711\n98#11:757\n96#11,5:758\n101#11:791\n105#11:838\n98#11:982\n96#11,5:983\n101#11:1016\n105#11:1038\n*S KotlinDebug\n*F\n+ 1 HomeScreen.kt\ncom/example/ui/screens/HomeScreenKt\n*L\n46#1:398,4\n231#1:792\n231#1:834\n53#1:402\n54#1:403\n92#1:422\n97#1:496\n103#1:534\n112#1:539\n119#1:540\n122#1:541\n124#1:542\n126#1:543\n133#1:582\n62#1:595\n172#1:596\n177#1:669\n183#1:707\n192#1:712\n200#1:713\n204#1:714\n206#1:715\n217#1:756\n164#1:853\n166#1:854\n273#1:855\n284#1:888\n288#1:926\n328#1:941\n336#1:974\n338#1:975\n346#1:976\n257#1:981\n263#1:1017\n266#1:1024\n268#1:1025\n318#1:1026\n321#1:1033\n323#1:1034\n369#1:1039\n376#1:1076\n378#1:1077\n365#1:1082\n55#1:404,6\n77#1:416,6\n127#1:544,6\n149#1:847,6\n288#1:927,6\n265#1:1018,6\n320#1:1027,6\n39#1:410\n40#1:411\n41#1:412\n42#1:413\n43#1:414\n44#1:415\n65#1:423\n65#1:424,6\n65#1:458\n65#1:594\n168#1:597\n168#1:598,6\n168#1:632\n202#1:716\n202#1:717,6\n202#1:751\n202#1:755\n168#1:846\n285#1:889\n285#1:890,7\n285#1:925\n285#1:936\n65#1:430,6\n65#1:445,4\n65#1:455,2\n94#1:467,6\n94#1:482,4\n94#1:492,2\n95#1:505,6\n95#1:520,4\n95#1:530,2\n95#1:537\n120#1:553,6\n120#1:568,4\n120#1:578,2\n120#1:585\n94#1:589\n65#1:593\n168#1:604,6\n168#1:619,4\n168#1:629,2\n174#1:640,6\n174#1:655,4\n174#1:665,2\n175#1:678,6\n175#1:693,4\n175#1:703,2\n175#1:710\n202#1:723,6\n202#1:738,4\n202#1:748,2\n202#1:754\n220#1:763,6\n220#1:778,4\n220#1:788,2\n232#1:801,6\n232#1:816,4\n232#1:826,2\n232#1:832\n220#1:837\n174#1:841\n168#1:845\n270#1:859,6\n270#1:874,4\n270#1:884,2\n285#1:897,6\n285#1:912,4\n285#1:922,2\n285#1:935\n270#1:939\n325#1:945,6\n325#1:960,4\n325#1:970,2\n325#1:979\n255#1:988,6\n255#1:1003,4\n255#1:1013,2\n255#1:1037\n368#1:1047,6\n368#1:1062,4\n368#1:1072,2\n368#1:1080\n65#1:436,9\n65#1:457\n94#1:473,9\n94#1:494\n95#1:511,9\n95#1:532\n95#1:535,2\n120#1:559,9\n120#1:580\n120#1:583,2\n94#1:587,2\n65#1:591,2\n168#1:610,9\n168#1:631\n174#1:646,9\n174#1:667\n175#1:684,9\n175#1:705\n175#1:708,2\n202#1:729,9\n202#1:750\n202#1:752,2\n220#1:769,9\n220#1:790\n232#1:807,9\n232#1:828\n232#1:830,2\n220#1:835,2\n174#1:839,2\n168#1:843,2\n270#1:865,9\n270#1:886\n285#1:903,9\n285#1:924\n285#1:933,2\n270#1:937,2\n325#1:951,9\n325#1:972\n325#1:977,2\n255#1:994,9\n255#1:1015\n255#1:1035,2\n368#1:1053,9\n368#1:1074\n368#1:1078,2\n65#1:449,6\n94#1:486,6\n95#1:524,6\n120#1:572,6\n168#1:623,6\n174#1:659,6\n175#1:697,6\n202#1:742,6\n220#1:782,6\n232#1:820,6\n270#1:878,6\n285#1:916,6\n325#1:964,6\n255#1:1007,6\n368#1:1066,6\n94#1:459\n94#1:460,7\n94#1:495\n94#1:590\n174#1:633\n174#1:634,6\n174#1:668\n232#1:793\n232#1:794,7\n232#1:829\n232#1:833\n174#1:842\n270#1:856,3\n270#1:887\n270#1:940\n325#1:942,3\n325#1:973\n325#1:980\n368#1:1040\n368#1:1041,6\n368#1:1075\n368#1:1081\n95#1:497\n95#1:498,7\n95#1:533\n95#1:538\n120#1:550,3\n120#1:581\n120#1:586\n175#1:670\n175#1:671,7\n175#1:706\n175#1:711\n220#1:757\n220#1:758,5\n220#1:791\n220#1:838\n255#1:982\n255#1:983,5\n255#1:1016\n255#1:1038\n*E\n"})
public final class HomeScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    public static final void HomeScreen(@NotNull IslamicViewModel viewModel, @NotNull Function1<? super Integer, Unit> onNavigateToTab, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int n) {
        block15: {
            Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
            Intrinsics.checkNotNullParameter(onNavigateToTab, (String)"onNavigateToTab");
            $composer = $composer.startRestartGroup(222043582);
            ComposerKt.sourceInformation((Composer)$composer, (String)"C(HomeScreen)P(2,1)38@1476L16,39@1540L16,40@1604L16,41@1672L16,42@1734L16,43@1798L16,54@2181L17808,48@1959L18030:HomeScreen.kt#2thlc2");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changedInstance((Object)viewModel) ? 4 : 2;
            }
            if (($changed & 0x30) == 0) {
                $dirty |= $composer.changedInstance(onNavigateToTab) ? 32 : 16;
            }
            if ((n & 4) != 0) {
                $dirty |= 0x180;
            } else if (($changed & 0x180) == 0) {
                $dirty |= $composer.changed((Object)modifier) ? 256 : 128;
            }
            if (($dirty & 0x93) != 146 || !$composer.getSkipping()) {
                Object object;
                void $this$cache\5;
                int n2;
                if ((n & 4) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)222043582, (int)$dirty, (int)-1, (String)"com.example.ui.screens.HomeScreen (HomeScreen.kt:37)");
                }
                State lang$delegate = SnapshotStateKt.collectAsState(viewModel.getAppLanguage(), null, (Composer)$composer, (int)0, (int)1);
                State locationName$delegate = SnapshotStateKt.collectAsState(viewModel.getLocationName(), null, (Composer)$composer, (int)0, (int)1);
                State nextPrayer$delegate = SnapshotStateKt.collectAsState(viewModel.getNextPrayerName(), null, (Composer)$composer, (int)0, (int)1);
                State countdown$delegate = SnapshotStateKt.collectAsState(viewModel.getNextPrayerCountdown(), null, (Composer)$composer, (int)0, (int)1);
                State prayerTimes$delegate = SnapshotStateKt.collectAsState(viewModel.getPrayerTimes(), null, (Composer)$composer, (int)0, (int)1);
                State todayLogs$delegate = SnapshotStateKt.collectAsState(viewModel.getTodayPrayerLogs(), null, (Composer)$composer, (int)0, (int)1);
                Iterable iterable = HomeScreenKt.HomeScreen$lambda$5((State<? extends List<PrayerLog>>)todayLogs$delegate);
                boolean bl = false;
                if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                    n2 = 0;
                } else {
                    int n3 = 0;
                    for (Object t : iterable) {
                        PrayerLog prayerLog = (PrayerLog)t;
                        boolean bl2 = false;
                        if (!prayerLog.isCompleted() || ++n3 >= 0) continue;
                        CollectionsKt.throwCountOverflow();
                    }
                    n2 = n3;
                }
                int completedCount = n2;
                float progressPercent = completedCount > 0 ? (float)completedCount / 5.0f : 0.0f;
                Modifier modifier2 = TestTagKt.testTag((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (String)"home_screen_scroll");
                LazyListState lazyListState = null;
                int n4 = 16;
                boolean bl3 = false;
                PaddingValues paddingValues = PaddingKt.PaddingValues-0680j_4((float)Dp.constructor-impl((float)n4));
                boolean bl4 = false;
                int n5 = 16;
                boolean $i$f$getDp\4\552 = false;
                Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n5));
                Alignment.Horizontal horizontal = null;
                FlingBehavior flingBehavior = null;
                boolean bl5 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-1364435314, (String)"CC(remember):HomeScreen.kt#9igjgp");
                Composer $i$f$getDp\4\552 = $composer;
                boolean bl6 = $composer.changed((Object)lang$delegate) | ($dirty & 0x70) == 32 | $composer.changed((Object)locationName$delegate) | $composer.changed((Object)nextPrayer$delegate) | $composer.changed((Object)countdown$delegate) | $composer.changed((Object)prayerTimes$delegate) | $composer.changed(progressPercent) | $composer.changed(completedCount);
                boolean bl7 = false;
                Object object2 = $this$cache\5.rememberedValue();
                boolean bl8 = false;
                if (bl6 || object2 == Composer.Companion.getEmpty()) {
                    boolean bl9 = bl5;
                    FlingBehavior flingBehavior2 = flingBehavior;
                    Alignment.Horizontal horizontal2 = horizontal;
                    Arrangement.Vertical vertical2 = vertical;
                    boolean bl10 = bl4;
                    PaddingValues paddingValues2 = paddingValues;
                    LazyListState lazyListState2 = lazyListState;
                    Modifier modifier3 = modifier2;
                    boolean bl11 = false;
                    Function1 function1 = arg_0 -> HomeScreenKt.HomeScreen$lambda$45$lambda$44(onNavigateToTab, lang$delegate, locationName$delegate, nextPrayer$delegate, countdown$delegate, prayerTimes$delegate, progressPercent, completedCount, arg_0);
                    modifier2 = modifier3;
                    lazyListState = lazyListState2;
                    paddingValues = paddingValues2;
                    bl4 = bl10;
                    vertical = vertical2;
                    horizontal = horizontal2;
                    flingBehavior = flingBehavior2;
                    bl5 = bl9;
                    Function1 function12 = function1;
                    $this$cache\5.updateRememberedValue((Object)function12);
                    object = function12;
                } else {
                    object = object2;
                }
                Function1 function1 = (Function1)object;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                LazyDslKt.LazyColumn((Modifier)modifier2, lazyListState, (PaddingValues)paddingValues, (boolean)bl4, (Arrangement.Vertical)vertical, horizontal, flingBehavior, (boolean)bl5, (Function1)function1, (Composer)$composer, (int)24960, (int)234);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
            if (scopeUpdateScope == null) break block15;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> HomeScreenKt.HomeScreen$lambda$46(viewModel, onNavigateToTab, modifier, $changed, n, arg_0, arg_1));
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final String HomeScreen$lambda$0(State<String> $lang$delegate) {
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
    private static final String HomeScreen$lambda$1(State<String> $locationName$delegate) {
        void $this$getValue\1;
        State<String> state = $locationName$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (String)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final String HomeScreen$lambda$2(State<String> $nextPrayer$delegate) {
        void $this$getValue\1;
        State<String> state = $nextPrayer$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (String)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final String HomeScreen$lambda$3(State<String> $countdown$delegate) {
        void $this$getValue\1;
        State<String> state = $countdown$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (String)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final PrayerTimesCalculator.PrayerTimes HomeScreen$lambda$4(State<PrayerTimesCalculator.PrayerTimes> $prayerTimes$delegate) {
        void $this$getValue\1;
        State<PrayerTimesCalculator.PrayerTimes> state = $prayerTimes$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (PrayerTimesCalculator.PrayerTimes)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final List<PrayerLog> HomeScreen$lambda$5(State<? extends List<PrayerLog>> $todayLogs$delegate) {
        void $this$getValue\1;
        State<? extends List<PrayerLog>> state = $todayLogs$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (List)$this$getValue\1.getValue();
    }

    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$16$lambda$15$lambda$8$lambda$7(DrawScope $this$drawBehind) {
        Intrinsics.checkNotNullParameter((Object)$this$drawBehind, (String)"$this$drawBehind");
        float canvasWidth = Size.getWidth-impl((long)$this$drawBehind.getSize-NH-jbRc());
        float canvasHeight = Size.getHeight-impl((long)$this$drawBehind.getSize-NH-jbRc());
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$drawBehind, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.04f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(canvasWidth * 0.4f), (long)OffsetKt.Offset((float)(canvasWidth * 0.9f), (float)(canvasHeight * 0.2f)), (float)0.0f, null, null, (int)0, (int)120, null);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$drawBehind, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.02f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(canvasWidth * 0.6f), (long)OffsetKt.Offset((float)(canvasWidth * 0.9f), (float)(canvasHeight * 0.2f)), (float)0.0f, null, null, (int)0, (int)120, null);
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$16$lambda$15$lambda$14$lambda$13$lambda$11$lambda$10(Function1 $onNavigateToTab) {
        $onNavigateToTab.invoke((Object)5);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$16$lambda$15(Function1 $onNavigateToTab, State $lang$delegate, State $locationName$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C76@3145L790,64@2575L4269:HomeScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\47;
            void $changed\42;
            void $changed\41;
            void modifier\40;
            void $changed\40;
            void verticalAlignment\40;
            void horizontalArrangement\40;
            void $composer\40;
            Object object;
            Arrangement.Horizontal horizontal;
            void $composer\312;
            void $changed\252;
            void $changed\23;
            void $changed\22;
            FontWeight fontWeight;
            TextStyle textStyle;
            void $composer\22;
            void $composer\20;
            void $changed\15;
            void $changed\14;
            void $composer\13;
            void $composer\12;
            void $changed\7;
            void $changed\6;
            void modifier\5;
            void $changed\5;
            void $composer\5;
            Object object2;
            void $this$cache\1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)270309700, (int)$changed, (int)-1, (String)"com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:64)");
            }
            Color[] colorArray = new Color[]{Color.box-impl((long)ColorKt.Color((long)4279194164L)), Color.box-impl((long)ColorKt.Color((long)4281240158L)), Color.box-impl((long)ColorKt.Color((long)4292064115L))};
            Modifier modifier = BackgroundKt.background$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.horizontalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])colorArray), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null);
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)2069603546, (String)"CC(remember):HomeScreen.kt#9igjgp");
            Composer composer = $composer;
            boolean bl = false;
            boolean $i$f$cache\1\782 = false;
            Object it\22 = $this$cache\1.rememberedValue();
            boolean bl2 = false;
            if (it\22 == Composer.Companion.getEmpty()) {
                Modifier modifier2 = modifier;
                boolean bl3 = false;
                modifier = modifier2;
                Function1 function1 = HomeScreenKt::HomeScreen$lambda$45$lambda$44$lambda$16$lambda$15$lambda$8$lambda$7;
                $this$cache\1.updateRememberedValue((Object)function1);
                object2 = function1;
            } else {
                object2 = it\22;
            }
            colorArray = (Color[])object2;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            int $this$dp\52 = 24;
            boolean bl4 = false;
            Modifier $this$dp\52 = PaddingKt.padding-3ABfNKs((Modifier)DrawModifierKt.drawBehind((Modifier)modifier, (Function1)colorArray), (float)Dp.constructor-impl((float)$this$dp\52));
            Composer $i$f$cache\1\782 = $composer;
            boolean it\22 = false;
            boolean bl5 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\5, (int)733328855, (String)"CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment alignment = Alignment.Companion.getTopStart();
            boolean bl6 = false;
            MeasurePolicy measurePolicy = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)bl6);
            int n = 0x70 & $changed\5 << 3;
            boolean bl7 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\5, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n2 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\5, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\5.getCurrentCompositionLocalMap();
            Modifier modifier3 = ComposedModifierKt.materializeModifier((Composer)$composer\5, (Modifier)modifier\5);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            int n3 = 6 | 0x380 & $changed\6 << 6;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\5, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\5.startReusableNode();
            if ($composer\5.getInserting()) {
                void factory\7;
                $composer\5.createNode((Function0)factory\7);
            } else {
                $composer\5.useNode();
            }
            Composer composer2 = Updater.constructor-impl((Composer)$composer\5);
            boolean bl9 = false;
            Updater.set-impl((Composer)composer2, (Object)measurePolicy, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer2, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl10 = false;
            Composer composer3 = composer2;
            boolean bl11 = false;
            if (composer3.getInserting() || !Intrinsics.areEqual((Object)composer3.rememberedValue(), (Object)n2)) {
                composer3.updateRememberedValue((Object)n2);
                composer2.apply((Object)n2, function2);
            }
            Updater.set-impl((Composer)composer2, (Object)modifier3, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n4 = 0xE & $changed\7 >> 6;
            void $composer\11 = $composer\5;
            boolean bl12 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\11, (int)-2146769399, (String)"C73@3429L9:Box.kt#2w3rfo");
            int n5 = 6 | 0x70 & $changed\5 >> 6;
            void var31_39 = $composer\11;
            BoxScope boxScope = (BoxScope)BoxScopeInstance.INSTANCE;
            boolean bl13 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\12, (int)1243572223, (String)"C93@4016L2810:HomeScreen.kt#2thlc2");
            void var34_42 = $composer\12;
            int n6 = 0;
            boolean bl14 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\13, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier4 = (Modifier)Modifier.Companion;
            Arrangement.Vertical vertical = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontal2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical, (Alignment.Horizontal)horizontal2, (Composer)$composer\13, (int)(0xE & n6 >> 3 | 0x70 & n6 >> 3));
            int n7 = 0x70 & n6 << 3;
            boolean bl15 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\13, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n8 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\13, (int)0);
            CompositionLocalMap compositionLocalMap2 = $composer\13.getCurrentCompositionLocalMap();
            Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\13, (Modifier)modifier4);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            int n9 = 6 | 0x380 & $changed\14 << 6;
            boolean bl16 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\13, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\13.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\13.startReusableNode();
            if ($composer\13.getInserting()) {
                void factory\15;
                $composer\13.createNode((Function0)factory\15);
            } else {
                $composer\13.useNode();
            }
            Composer composer4 = Updater.constructor-impl((Composer)$composer\13);
            boolean bl17 = false;
            Updater.set-impl((Composer)composer4, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl18 = false;
            Composer composer5 = composer4;
            boolean bl19 = false;
            if (composer5.getInserting() || !Intrinsics.areEqual((Object)composer5.rememberedValue(), (Object)n8)) {
                composer5.updateRememberedValue((Object)n8);
                composer4.apply((Object)n8, function22);
            }
            Updater.set-impl((Composer)composer4, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n10 = 0xE & $changed\15 >> 6;
            void $composer\19 = $composer\13;
            boolean bl20 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n11 = 6 | 0x70 & n6 >> 6;
            void var59_67 = $composer\19;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl21 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\20, (int)-241454304, (String)"C94@4049L964,111@5038L40,115@5368L10,112@5103L378,118@5506L41,126@6044L22,119@5572L1232:HomeScreen.kt#2thlc2");
            Alignment.Vertical vertical2 = Alignment.Companion.getCenterVertically();
            int n12 = 8;
            boolean $i$f$getDp\21\982 = false;
            Arrangement.Horizontal $i$f$getDp\21\982 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n12));
            Alignment.Vertical vertical3 = vertical2;
            void var66_85 = $composer\20;
            int n13 = 432;
            boolean bl22 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\22, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier6 = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)textStyle, (Alignment.Vertical)fontWeight, (Composer)$composer\22, (int)(0xE & $changed\22 >> 3 | 0x70 & $changed\22 >> 3));
            int n14 = 0x70 & $changed\22 << 3;
            boolean bl23 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\22, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n15 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\22, (int)0);
            CompositionLocalMap compositionLocalMap3 = $composer\22.getCurrentCompositionLocalMap();
            Modifier modifier7 = ComposedModifierKt.materializeModifier((Composer)$composer\22, (Modifier)modifier6);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            int n16 = 6 | 0x380 & $changed\23 << 6;
            int n17 = 0;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\22, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\22.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\22.startReusableNode();
            if ($composer\22.getInserting()) {
                void factory\24;
                $composer\22.createNode((Function0)factory\24);
            } else {
                $composer\22.useNode();
            }
            Composer composer6 = Updater.constructor-impl((Composer)$composer\22);
            boolean bl24 = false;
            Updater.set-impl((Composer)composer6, (Object)measurePolicy3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer6, (Object)compositionLocalMap3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl25 = false;
            Composer composer7 = composer6;
            boolean bl26 = false;
            if (composer7.getInserting() || !Intrinsics.areEqual((Object)composer7.rememberedValue(), (Object)n15)) {
                composer7.updateRememberedValue((Object)n15);
                composer6.apply((Object)n15, function23);
            }
            Updater.set-impl((Composer)composer6, (Object)modifier7, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n18 = 0xE & $changed\252 >> 6;
            void $composer\302 = $composer\22;
            boolean bl27 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\302, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
            int n19 = 6 | 0x70 & $changed\22 >> 6;
            void var88_126 = $composer\302;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl28 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\312, (int)-1781360499, (String)"C101@4461L11,98@4265L311,107@4873L10,104@4605L382:HomeScreen.kt#2thlc2");
            Object object3 = Brightness5Kt.getBrightness5((Icons.Filled)Icons.INSTANCE.getDefault());
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\312, MaterialTheme.$stable).getTertiary-0d7_KjU();
            int n20 = 24;
            boolean bl29 = false;
            Modifier modifier8 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n20));
            IconKt.Icon-ww6aTOc((ImageVector)object3, (String)"Morning", (Modifier)modifier8, (long)l, (Composer)$composer\312, (int)432, (int)0);
            object3 = Intrinsics.areEqual((Object)HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate), (Object)"ar") ? "\u0627\u0644\u0633\u0644\u0627\u0645 \u0639\u0644\u064a\u0643\u0645" : (Intrinsics.areEqual((Object)HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate), (Object)"am") ? "\u1230\u120b\u121d \u1208\u12a5\u1293\u1295\u1270 \u12ed\u1201\u1295" : "Assalamu Alaikum");
            l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.9f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            modifier8 = MaterialTheme.INSTANCE.getTypography((Composer)$composer\312, MaterialTheme.$stable).getTitleMedium();
            FontWeight fontWeight2 = FontWeight.Companion.getBold();
            TextKt.Text--4IGK_g((String)object3, null, (long)l, (long)0L, null, (FontWeight)fontWeight2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)modifier8, (Composer)$composer\312, (int)196992, (int)0, (int)65498);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\312);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\302);
            $composer\22.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\22);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\22);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\22);
            int $this$dp\372 = 8;
            boolean bl30 = false;
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)$this$dp\372)), (Composer)$composer\20, (int)6);
            String $this$dp\372 = Intrinsics.areEqual((Object)HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate), (Object)"ar") ? "\u0645\u0631\u062d\u0628\u0627\u064b \u0628\u0643 \u0641\u064a \u062a\u0637\u0628\u064a\u0642 \u0627\u0644\u0625\u064a\u0645\u0627\u0646" : (Intrinsics.areEqual((Object)HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate), (Object)"am") ? "\u12c8\u12f0 \u12a0\u120d-\u12a2\u121b\u1295 \u12a5\u1295\u12b3\u1295 \u12f0\u1205\u1293 \u1218\u1321" : "Welcome to Islamic App");
            long l2 = Color.Companion.getWhite-0d7_KjU();
            textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\20, MaterialTheme.$stable).getHeadlineSmall();
            fontWeight = FontWeight.Companion.getExtraBold();
            TextKt.Text--4IGK_g((String)$this$dp\372, null, (long)l2, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\20, (int)196992, (int)0, (int)65498);
            int n21 = 12;
            boolean bl31 = false;
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n21)), (Composer)$composer\20, (int)6);
            Alignment.Vertical vertical4 = Alignment.Companion.getCenterVertically();
            int n22 = 4;
            boolean bl32 = false;
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n22));
            int n23 = 12;
            boolean bl33 = false;
            int n24 = 10;
            boolean bl34 = false;
            int $this$dp\382 = 6;
            boolean $i$f$getDp\36\1272 = false;
            Modifier modifier9 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n23)))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.15f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)n24), (float)Dp.constructor-impl((float)$this$dp\382));
            boolean bl35 = false;
            String string = null;
            Role role = null;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\20, (int)-423369738, (String)"CC(remember):HomeScreen.kt#9igjgp");
            void $i$f$getDp\36\1272 = $composer\20;
            boolean invalid\382 = $composer\20.changed((Object)$onNavigateToTab);
            boolean $i$f$cache\37\1282 = false;
            Object it\382 = horizontal.rememberedValue();
            boolean bl36 = false;
            if (invalid\382 || it\382 == Composer.Companion.getEmpty()) {
                Role role2 = role;
                String string2 = string;
                boolean bl37 = bl35;
                Modifier modifier10 = modifier9;
                boolean bl38 = false;
                Function0 function04 = () -> HomeScreenKt.HomeScreen$lambda$45$lambda$44$lambda$16$lambda$15$lambda$14$lambda$13$lambda$11$lambda$10($onNavigateToTab);
                modifier9 = modifier10;
                bl35 = bl37;
                string = string2;
                role = role2;
                Function0 function05 = function04;
                horizontal.updateRememberedValue((Object)function05);
                object = function05;
            } else {
                object = it\382;
            }
            Function0 $this$dp\382 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\20);
            $this$dp\382 = ClickableKt.clickable-XHw0xAI$default((Modifier)modifier9, (boolean)bl35, string, role, (Function0)$this$dp\382, (int)7, null);
            horizontal = (Arrangement.Horizontal)horizontalOrVertical;
            Alignment.Vertical invalid\382 = vertical4;
            void $i$f$cache\37\1282 = $composer\20;
            int it\382 = 432;
            boolean bl39 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\40, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy4 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\40, (Alignment.Vertical)verticalAlignment\40, (Composer)$composer\40, (int)(0xE & $changed\40 >> 3 | 0x70 & $changed\40 >> 3));
            int function05 = 0x70 & $changed\40 << 3;
            boolean bl40 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\40, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n25 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\40, (int)0);
            CompositionLocalMap compositionLocalMap4 = $composer\40.getCurrentCompositionLocalMap();
            Modifier modifier11 = ComposedModifierKt.materializeModifier((Composer)$composer\40, (Modifier)modifier\40);
            Function0 $changed\252 = ComposeUiNode.Companion.getConstructor();
            n17 = 6 | 0x380 & $changed\41 << 6;
            boolean bl41 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\40, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\40.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\40.startReusableNode();
            if ($composer\40.getInserting()) {
                void factory\42;
                $composer\40.createNode((Function0)factory\42);
            } else {
                $composer\40.useNode();
            }
            Composer composer8 = Updater.constructor-impl((Composer)$composer\40);
            boolean bl42 = false;
            Updater.set-impl((Composer)composer8, (Object)measurePolicy4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer8, (Object)compositionLocalMap4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function24 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl43 = false;
            Composer composer9 = composer8;
            boolean bl44 = false;
            if (composer9.getInserting() || !Intrinsics.areEqual((Object)composer9.rememberedValue(), (Object)n25)) {
                composer9.updateRememberedValue((Object)n25);
                composer8.apply((Object)n25, function24);
            }
            Updater.set-impl((Composer)composer8, (Object)modifier11, (Function2)ComposeUiNode.Companion.getSetModifier());
            int $composer\302 = 0xE & $changed\42 >> 6;
            void $composer\46 = $composer\40;
            boolean bl45 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\46, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
            int $composer\312 = 6 | 0x70 & $changed\40 >> 6;
            rowScope = $composer\46;
            RowScope rowScope2 = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl46 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\47, (int)-357635686, (String)"C131@6352L11,128@6156L311,137@6662L10,134@6496L282:HomeScreen.kt#2thlc2");
            Object object4 = LocationOnKt.getLocationOn((Icons.Filled)Icons.INSTANCE.getDefault());
            long l3 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\47, MaterialTheme.$stable).getTertiary-0d7_KjU();
            int n26 = 16;
            boolean bl47 = false;
            Modifier modifier12 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n26));
            IconKt.Icon-ww6aTOc((ImageVector)object4, (String)"Location", (Modifier)modifier12, (long)l3, (Composer)$composer\47, (int)432, (int)0);
            object4 = HomeScreenKt.HomeScreen$lambda$1((State<String>)$locationName$delegate);
            l3 = Color.Companion.getWhite-0d7_KjU();
            modifier12 = MaterialTheme.INSTANCE.getTypography((Composer)$composer\47, MaterialTheme.$stable).getLabelMedium();
            FontWeight fontWeight3 = FontWeight.Companion.getMedium();
            TextKt.Text--4IGK_g((String)object4, null, (long)l3, (long)0L, null, (FontWeight)fontWeight3, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)modifier12, (Composer)$composer\47, (int)196992, (int)0, (int)65498);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\47);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\46);
            $composer\40.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\40);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\40);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\40);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\20);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            $composer\13.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\13);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\13);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\13);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\12);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            $composer\5.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\5);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\5);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\5);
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
    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$16(Function1 $onNavigateToTab, State $lang$delegate, State $locationName$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C62@2496L46,63@2557L4301,57@2282L4576:HomeScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-657364910, (int)$changed, (int)-1, (String)"com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:57)");
            }
            int n = 24;
            boolean bl = false;
            CardKt.Card((Modifier)TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"greeting_card"), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, $composer, 6 | CardDefaults.$stable << 12, 14), null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)270309700, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$45$lambda$44$lambda$16$lambda$15($onNavigateToTab, $lang$delegate, $locationName$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196614, (int)24);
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
    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$27$lambda$26(List $prayerGradient, State $lang$delegate, State $nextPrayer$delegate, State $countdown$delegate, State $prayerTimes$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C167@8154L4715:HomeScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            Unit unit;
            void n27;
            void $changed\35;
            int n;
            void modifier\33;
            void modifier7;
            void $composer\33;
            void $composer\26;
            void $changed\21;
            void $changed\20;
            void $changed\19;
            FontWeight verticalAlignment\202;
            void horizontalArrangement\19;
            void $composer\202;
            void $composer\17;
            void $changed\12;
            void $changed\11;
            void modifier\10;
            void horizontalAlignment\10;
            void $composer\10;
            void $composer\9;
            void $changed\4;
            void $changed\3;
            void modifier\2;
            void $changed\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)502772731, (int)$changed, (int)-1, (String)"com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:167)");
            }
            int $this$dp\22 = 24;
            boolean bl = false;
            Modifier $this$dp\22 = PaddingKt.padding-3ABfNKs((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)$prayerGradient, (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)$this$dp\22));
            Composer composer = $composer;
            boolean bl2 = false;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)733328855, (String)"CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment alignment = Alignment.Companion.getTopStart();
            boolean bl4 = false;
            MeasurePolicy measurePolicy = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)bl4);
            int n2 = 0x70 & $changed\2 << 3;
            boolean bl5 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n3 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\2, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\2.getCurrentCompositionLocalMap();
            Modifier modifier = ComposedModifierKt.materializeModifier((Composer)$composer\2, (Modifier)modifier\2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            int n4 = 6 | 0x380 & $changed\3 << 6;
            boolean bl6 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\2.startReusableNode();
            if ($composer\2.getInserting()) {
                void factory\4;
                $composer\2.createNode((Function0)factory\4);
            } else {
                $composer\2.useNode();
            }
            Composer composer2 = Updater.constructor-impl((Composer)$composer\2);
            boolean bl7 = false;
            Updater.set-impl((Composer)composer2, (Object)measurePolicy, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer2, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl8 = false;
            Composer composer3 = composer2;
            boolean bl9 = false;
            if (composer3.getInserting() || !Intrinsics.areEqual((Object)composer3.rememberedValue(), (Object)n3)) {
                composer3.updateRememberedValue((Object)n3);
                composer2.apply((Object)n3, function2);
            }
            Updater.set-impl((Composer)composer2, (Object)modifier, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n5 = 0xE & $changed\4 >> 6;
            void $composer\8 = $composer\2;
            boolean bl10 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-2146769399, (String)"C73@3429L9:Box.kt#2w3rfo");
            int n6 = 6 | 0x70 & $changed\2 >> 6;
            void var33_35 = $composer\8;
            BoxScope boxScope = (BoxScope)BoxScopeInstance.INSTANCE;
            boolean bl11 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)1799314851, (String)"C173@8404L4447:HomeScreen.kt#2thlc2");
            Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
            Modifier modifier2 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Alignment.Horizontal horizontal2 = horizontal;
            void var39_41 = $composer\9;
            int n7 = 390;
            boolean bl12 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\10, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical vertical = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical, (Alignment.Horizontal)horizontalAlignment\10, (Composer)$composer\10, (int)(0xE & n7 >> 3 | 0x70 & n7 >> 3));
            int n8 = 0x70 & n7 << 3;
            boolean bl13 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\10, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n9 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\10, (int)0);
            CompositionLocalMap compositionLocalMap2 = $composer\10.getCurrentCompositionLocalMap();
            Modifier modifier3 = ComposedModifierKt.materializeModifier((Composer)$composer\10, (Modifier)modifier\10);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            int n10 = 6 | 0x380 & $changed\11 << 6;
            boolean bl14 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\10, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\10.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\10.startReusableNode();
            if ($composer\10.getInserting()) {
                void factory\12;
                $composer\10.createNode((Function0)factory\12);
            } else {
                $composer\10.useNode();
            }
            Composer composer4 = Updater.constructor-impl((Composer)$composer\10);
            boolean bl15 = false;
            Updater.set-impl((Composer)composer4, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl16 = false;
            Composer composer5 = composer4;
            boolean bl17 = false;
            if (composer5.getInserting() || !Intrinsics.areEqual((Object)composer5.rememberedValue(), (Object)n9)) {
                composer5.updateRememberedValue((Object)n9);
                composer4.apply((Object)n9, function22);
            }
            Updater.set-impl((Composer)composer4, (Object)modifier3, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n11 = 0xE & $changed\12 >> 6;
            void $composer\16 = $composer\10;
            boolean bl18 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n12 = 6 | 0x70 & n7 >> 6;
            void var62_64 = $composer\16;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl19 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\17, (int)615789468, (String)"C174@8525L920,191@9470L40,194@9681L10,195@9757L11,192@9535L384,199@9944L41,204@10245L11,201@10069L815,216@10909L41:HomeScreen.kt#2thlc2");
            Alignment.Vertical vertical2 = Alignment.Companion.getCenterVertically();
            int n13 = 8;
            boolean $i$f$getDp\18\1782 = false;
            Arrangement.Horizontal $i$f$getDp\18\1782 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n13));
            Alignment.Vertical vertical3 = vertical2;
            void var69_84 = $composer\17;
            int n14 = 432;
            int n15 = 0;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\202, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier4 = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\19, (Alignment.Vertical)verticalAlignment\202, (Composer)$composer\202, (int)(0xE & $changed\19 >> 3 | 0x70 & $changed\19 >> 3));
            int n16 = 0x70 & $changed\19 << 3;
            boolean bl20 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\202, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n17 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\202, (int)0);
            CompositionLocalMap compositionLocalMap3 = $composer\202.getCurrentCompositionLocalMap();
            Modifier materialized\212 = ComposedModifierKt.materializeModifier((Composer)$composer\202, (Modifier)modifier4);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            int n18 = 6 | 0x380 & $changed\20 << 6;
            boolean bl21 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\202, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\202.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\202.startReusableNode();
            if ($composer\202.getInserting()) {
                void factory\21;
                $composer\202.createNode((Function0)factory\21);
            } else {
                $composer\202.useNode();
            }
            Composer composer6 = Updater.constructor-impl((Composer)$composer\202);
            boolean bl22 = false;
            Updater.set-impl((Composer)composer6, (Object)measurePolicy3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer6, (Object)compositionLocalMap3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl23 = false;
            Composer $this$set_impl_u24lambda_u240\242 = composer6;
            boolean bl24 = false;
            if ($this$set_impl_u24lambda_u240\242.getInserting() || !Intrinsics.areEqual((Object)$this$set_impl_u24lambda_u240\242.rememberedValue(), (Object)n17)) {
                $this$set_impl_u24lambda_u240\242.updateRememberedValue((Object)n17);
                composer6.apply((Object)n17, function23);
            }
            Updater.set-impl((Composer)composer6, (Object)materialized\212, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n19 = 0xE & $changed\21 >> 6;
            void $composer\272 = $composer\202;
            boolean $i$a$-Layout-RowKt$Row$1\25\705\202 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\272, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
            int n20 = 6 | 0x70 & $changed\19 >> 6;
            void var91_130 = $composer\272;
            Object object3 = (RowScope)RowScopeInstance.INSTANCE;
            boolean $i$a$-Row-HomeScreenKt$HomeScreen$1$1$2$1$1$1$1\26\706\182 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\26, (int)-1708670686, (String)"C181@8930L11,178@8741L303,186@9218L10,187@9295L11,184@9073L346:HomeScreen.kt#2thlc2");
            Object object2 = TimerKt.getTimer((Icons.Outlined)Icons.Outlined.INSTANCE);
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getPrimary-0d7_KjU();
            int $this$dp\3622 = 20;
            boolean bl25 = false;
            Modifier modifier5 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)$this$dp\3622));
            IconKt.Icon-ww6aTOc((ImageVector)object2, (String)"Timer", (Modifier)modifier5, (long)l, (Composer)$composer\26, (int)432, (int)0);
            object2 = IslamicTranslations.INSTANCE.get("next_prayer", HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate));
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\26, MaterialTheme.$stable).getTitleSmall();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
            FontWeight $this$dp\3622 = FontWeight.Companion.getSemiBold();
            TextKt.Text--4IGK_g((String)object2, null, (long)l2, (long)0L, null, (FontWeight)$this$dp\3622, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\26, (int)196608, (int)0, (int)65498);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\26);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\272);
            $composer\202.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\202);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\202);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\202);
            int $this$dp\342 = 8;
            boolean $i$f$getDp\28\1932 = false;
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)$this$dp\342)), (Composer)$composer\17, (int)6);
            String string = HomeScreenKt.HomeScreen$lambda$2((State<String>)$nextPrayer$delegate).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toLowerCase(...)");
            String $this$dp\342 = IslamicTranslations.INSTANCE.get(string, HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate));
            TextStyle $i$f$getDp\28\1932 = MaterialTheme.INSTANCE.getTypography((Composer)$composer\17, MaterialTheme.$stable).getHeadlineLarge();
            long l3 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\17, MaterialTheme.$stable).getPrimary-0d7_KjU();
            verticalAlignment\202 = FontWeight.Companion.getBlack();
            int $composer\202 = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text--4IGK_g((String)$this$dp\342, null, (long)l3, (long)0L, null, (FontWeight)verticalAlignment\202, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)$composer\202), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)$i$f$getDp\28\1932, (Composer)$composer\17, (int)196608, (int)0, (int)64986);
            int n21 = 12;
            boolean bl26 = false;
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n21)), (Composer)$composer\17, (int)6);
            int n22 = 16;
            boolean bl27 = false;
            int n23 = 24;
            boolean bl28 = false;
            int $this$dp\352 = 12;
            boolean bl29 = false;
            Modifier $this$dp\352 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n22)))), (long)Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\17, MaterialTheme.$stable).getPrimaryContainer-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)n23), (float)Dp.constructor-impl((float)$this$dp\352));
            horizontalArrangement\19 = $composer\17;
            boolean verticalAlignment\202 = false;
            boolean bl302 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\33, (int)733328855, (String)"CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment alignment2 = Alignment.Companion.getTopStart();
            boolean bl31 = false;
            MeasurePolicy measurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment2, (boolean)bl31);
            n15 = 0x70 & modifier7 << 3;
            boolean bl32 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\33, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n24 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\33, (int)0);
            CompositionLocalMap compositionLocalMap4 = $composer\33.getCurrentCompositionLocalMap();
            Modifier modifier62 = ComposedModifierKt.materializeModifier((Composer)$composer\33, (Modifier)modifier\33);
            compositionLocalMap3 = ComposeUiNode.Companion.getConstructor();
            int materialized\212 = 6 | 0x380 & n << 6;
            boolean bl33 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\33, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\33.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\33.startReusableNode();
            if ($composer\33.getInserting()) {
                void factory\35;
                $composer\33.createNode((Function0)factory\35);
            } else {
                $composer\33.useNode();
            }
            Composer composer7 = Updater.constructor-impl((Composer)$composer\33);
            boolean bl342 = false;
            Updater.set-impl((Composer)composer7, (Object)measurePolicy4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer7, (Object)compositionLocalMap4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function242 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl35 = false;
            Composer composer8 = composer7;
            boolean bl36 = false;
            if (composer8.getInserting() || !Intrinsics.areEqual((Object)composer8.rememberedValue(), (Object)n24)) {
                composer8.updateRememberedValue((Object)n24);
                composer7.apply((Object)n24, function242);
            }
            Updater.set-impl((Composer)composer7, (Object)modifier62, (Function2)ComposeUiNode.Companion.getSetModifier());
            int $this$set_impl_u24lambda_u240\242 = 0xE & $changed\35 >> 6;
            void $composer\39 = $composer\33;
            boolean bl37 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\39, (int)-2146769399, (String)"C73@3429L9:Box.kt#2w3rfo");
            int $composer\272 = 6 | 0x70 & modifier7 >> 6;
            void $i$a$-Layout-RowKt$Row$1\25\705\202 = $composer\39;
            BoxScope boxScope2 = (BoxScope)BoxScopeInstance.INSTANCE;
            boolean bl38 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)n27, (int)1785763609, (String)"C209@10539L10,210@10620L11,207@10429L429:HomeScreen.kt#2thlc2");
            object3 = HomeScreenKt.HomeScreen$lambda$3((State<String>)$countdown$delegate);
            TextStyle $i$a$-Row-HomeScreenKt$HomeScreen$1$1$2$1$1$1$1\26\706\182 = MaterialTheme.INSTANCE.getTypography((Composer)n27, MaterialTheme.$stable).getHeadlineMedium();
            long l4 = MaterialTheme.INSTANCE.getColorScheme((Composer)n27, MaterialTheme.$stable).getOnPrimaryContainer-0d7_KjU();
            Object[] objectArray = FontWeight.Companion.getBold();
            int $this$dp\3622 = TextAlign.Companion.getCenter-e0LSkKk();
            long l5 = TextUnitKt.getSp((int)2);
            TextKt.Text--4IGK_g((String)object3, null, (long)l4, (long)0L, null, (FontWeight)objectArray, null, (long)l5, null, (TextAlign)TextAlign.box-impl((int)$this$dp\3622), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)$i$a$-Row-HomeScreenKt$HomeScreen$1$1$2$1$1$1$1\26\706\182, (Composer)n27, (int)0xC30000, (int)0, (int)64858);
            ComposerKt.sourceInformationMarkerEnd((Composer)n27);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\39);
            $composer\33.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\33);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\33);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\33);
            int n25 = 16;
            boolean bl39 = false;
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n25)), (Composer)$composer\17, (int)6);
            PrayerTimesCalculator.PrayerTimes prayerTimes = HomeScreenKt.HomeScreen$lambda$4((State<PrayerTimesCalculator.PrayerTimes>)$prayerTimes$delegate);
            if (prayerTimes == null) {
                $composer\17.startReplaceGroup(618220796);
                $composer\17.endReplaceGroup();
                unit = null;
            } else {
                void $composer\50;
                void $changed\45;
                void $changed\44;
                void modifier\43;
                void $changed\43;
                void horizontalArrangement\43;
                void $composer\43;
                $composer\17.startReplaceGroup(618220797);
                ComposerKt.sourceInformation((Composer)$composer\17, (String)"*219@11098L1705");
                PrayerTimesCalculator.PrayerTimes prayerTimes2 = prayerTimes;
                boolean bl40 = false;
                Modifier modifier7 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                Arrangement.Horizontal bl302 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceEvenly();
                measurePolicy4 = $composer\17;
                n = 54;
                boolean bl41 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\43, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Alignment.Vertical vertical4 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy5 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\43, (Alignment.Vertical)vertical4, (Composer)$composer\43, (int)(0xE & $changed\43 >> 3 | 0x70 & $changed\43 >> 3));
                int modifier62 = 0x70 & $changed\43 << 3;
                boolean bl42 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\43, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int n26 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\43, (int)0);
                CompositionLocalMap compositionLocalMap5 = $composer\43.getCurrentCompositionLocalMap();
                Modifier modifier8 = ComposedModifierKt.materializeModifier((Composer)$composer\43, (Modifier)modifier\43);
                Function0 bl342 = ComposeUiNode.Companion.getConstructor();
                int function242 = 6 | 0x380 & $changed\44 << 6;
                boolean bl43 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\43, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer\43.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer\43.startReusableNode();
                if ($composer\43.getInserting()) {
                    void factory\45;
                    $composer\43.createNode((Function0)factory\45);
                } else {
                    $composer\43.useNode();
                }
                Composer composer9 = Updater.constructor-impl((Composer)$composer\43);
                boolean bl44 = false;
                Updater.set-impl((Composer)composer9, (Object)measurePolicy5, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)composer9, (Object)compositionLocalMap5, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 function25 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                boolean bl45 = false;
                Composer composer10 = composer9;
                boolean bl46 = false;
                if (composer10.getInserting() || !Intrinsics.areEqual((Object)composer10.rememberedValue(), (Object)n26)) {
                    composer10.updateRememberedValue((Object)n26);
                    composer9.apply((Object)n26, function25);
                }
                Updater.set-impl((Composer)composer9, (Object)modifier8, (Function2)ComposeUiNode.Companion.getSetModifier());
                int n27 = 0xE & $changed\45 >> 6;
                void $composer\49 = $composer\43;
                boolean bl47 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\49, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
                int object3 = 6 | 0x70 & $changed\43 >> 6;
                $i$a$-Row-HomeScreenKt$HomeScreen$1$1$2$1$1$1$1\26\706\182 = $composer\49;
                RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
                boolean bl48 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\50, (int)-689298596, (String)"C:HomeScreen.kt#2thlc2");
                objectArray = new Pair[]{TuplesKt.to((Object)IslamicTranslations.INSTANCE.get("fajr", HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate)), (Object)prayerTimes2.getFajr()), TuplesKt.to((Object)IslamicTranslations.INSTANCE.get("dhuhr", HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate)), (Object)prayerTimes2.getDhuhr()), TuplesKt.to((Object)IslamicTranslations.INSTANCE.get("asr", HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate)), (Object)prayerTimes2.getAsr()), TuplesKt.to((Object)IslamicTranslations.INSTANCE.get("maghrib", HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate)), (Object)prayerTimes2.getMaghrib()), TuplesKt.to((Object)IslamicTranslations.INSTANCE.get("isha", HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate)), (Object)prayerTimes2.getIsha())};
                List list = CollectionsKt.listOf((Object[])objectArray);
                $composer\50.startReplaceGroup(1778896681);
                ComposerKt.sourceInformation((Composer)$composer\50, (String)"*231@11919L820");
                Iterable iterable = list;
                boolean bl49 = false;
                for (Object e : iterable) {
                    void $composer\60;
                    void $changed\55;
                    void $changed\54;
                    void horizontalAlignment\53;
                    void $composer\53;
                    Pair pair = (Pair)e;
                    boolean bl50 = false;
                    String string2 = (String)pair.component1();
                    String string3 = (String)pair.component2();
                    Alignment.Horizontal horizontal3 = Alignment.Companion.getCenterHorizontally();
                    void var117_161 = $composer\50;
                    int n28 = 384;
                    boolean bl51 = false;
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\53, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Modifier modifier9 = (Modifier)Modifier.Companion;
                    Arrangement.Vertical vertical5 = Arrangement.INSTANCE.getTop();
                    MeasurePolicy measurePolicy6 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical5, (Alignment.Horizontal)horizontalAlignment\53, (Composer)$composer\53, (int)(0xE & n28 >> 3 | 0x70 & n28 >> 3));
                    int n29 = 0x70 & n28 << 3;
                    boolean bl52 = false;
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\53, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    int n30 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\53, (int)0);
                    CompositionLocalMap compositionLocalMap6 = $composer\53.getCurrentCompositionLocalMap();
                    Modifier modifier10 = ComposedModifierKt.materializeModifier((Composer)$composer\53, (Modifier)modifier9);
                    Function0 function04 = ComposeUiNode.Companion.getConstructor();
                    int n31 = 6 | 0x380 & $changed\54 << 6;
                    boolean bl53 = false;
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\53, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer\53.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer\53.startReusableNode();
                    if ($composer\53.getInserting()) {
                        void factory\55;
                        $composer\53.createNode((Function0)factory\55);
                    } else {
                        $composer\53.useNode();
                    }
                    Composer composer11 = Updater.constructor-impl((Composer)$composer\53);
                    boolean bl54 = false;
                    Updater.set-impl((Composer)composer11, (Object)measurePolicy6, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)composer11, (Object)compositionLocalMap6, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 function26 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    boolean bl55 = false;
                    Composer composer12 = composer11;
                    boolean bl56 = false;
                    if (composer12.getInserting() || !Intrinsics.areEqual((Object)composer12.rememberedValue(), (Object)n30)) {
                        composer12.updateRememberedValue((Object)n30);
                        composer11.apply((Object)n30, function26);
                    }
                    Updater.set-impl((Composer)composer11, (Object)modifier10, (Function2)ComposeUiNode.Companion.getSetModifier());
                    int n32 = 0xE & $changed\55 >> 6;
                    void $composer\59 = $composer\53;
                    boolean bl57 = false;
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\59, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
                    int n33 = 6 | 0x70 & n28 >> 6;
                    void var141_185 = $composer\59;
                    ColumnScope columnScope2 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                    boolean bl58 = false;
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\60, (int)1280748162, (String)"C234@12149L10,235@12238L11,232@12020L288,239@12478L10,241@12640L11,237@12349L352:HomeScreen.kt#2thlc2");
                    TextStyle textStyle2 = MaterialTheme.INSTANCE.getTypography((Composer)$composer\60, MaterialTheme.$stable).getLabelSmall();
                    long l6 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\60, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                    TextKt.Text--4IGK_g((String)string2, null, (long)l6, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle2, (Composer)$composer\60, (int)0, (int)0, (int)65530);
                    textStyle2 = MaterialTheme.INSTANCE.getTypography((Composer)$composer\60, MaterialTheme.$stable).getBodySmall();
                    FontWeight fontWeight = FontWeight.Companion.getBold();
                    long l7 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\60, MaterialTheme.$stable).getPrimary-0d7_KjU();
                    TextKt.Text--4IGK_g((String)string3, null, (long)l7, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle2, (Composer)$composer\60, (int)196608, (int)0, (int)65498);
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\60);
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\59);
                    $composer\53.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\53);
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\53);
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\53);
                }
                $composer\50.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\50);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\49);
                $composer\43.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\43);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\43);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\43);
                $composer\17.endReplaceGroup();
                unit = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\17);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
            $composer\10.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\10);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\10);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\10);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\9);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\8);
            $composer\2.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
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
    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$27(State $nextPrayer$delegate, State $lang$delegate, State $countdown$delegate, State $prayerTimes$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        block25: {
            block21: {
                Object object;
                block24: {
                    Object object2;
                    block22: {
                        List list;
                        void $this$cache\1;
                        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
                        ComposerKt.sourceInformation((Composer)$composer, (String)"C148@6956L793,164@8020L11,164@7978L62,165@8083L38,166@8136L4747,159@7763L5120:HomeScreen.kt#2thlc2");
                        if (($changed & 0x11) == 16 && $composer.getSkipping()) break block21;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart((int)-1934297207, (int)$changed, (int)-1, (String)"com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:148)");
                        }
                        String string = HomeScreenKt.HomeScreen$lambda$2((State<String>)$nextPrayer$delegate);
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)861225154, (String)"CC(remember):HomeScreen.kt#9igjgp");
                        Composer composer = $composer;
                        boolean bl = $composer.changed((Object)string);
                        boolean bl2 = false;
                        object2 = $this$cache\1.rememberedValue();
                        boolean bl3 = false;
                        if (!bl && object2 != Composer.Companion.getEmpty()) break block22;
                        boolean bl4 = false;
                        String string2 = HomeScreenKt.HomeScreen$lambda$2((State<String>)$nextPrayer$delegate).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
                        switch (string2) {
                            case "fajr": {
                                Object[] objectArray = new Color[]{Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4280171634L), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4280963736L), (float)0.03f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))};
                                list = CollectionsKt.listOf((Object[])objectArray);
                                break;
                            }
                            case "dhuhr": {
                                Object[] objectArray = new Color[]{Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4278241023L), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4278219519L), (float)0.03f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))};
                                list = CollectionsKt.listOf((Object[])objectArray);
                                break;
                            }
                            case "asr": {
                                Object[] objectArray = new Color[]{Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4290077981L), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4287317267L), (float)0.03f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))};
                                list = CollectionsKt.listOf((Object[])objectArray);
                                break;
                            }
                            case "maghrib": {
                                Object[] objectArray = new Color[]{Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4293467747L), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294924066L), (float)0.03f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))};
                                list = CollectionsKt.listOf((Object[])objectArray);
                                break;
                            }
                            case "isha": {
                                Object[] objectArray = new Color[]{Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4280493350L), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4282467141L), (float)0.03f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))};
                                list = CollectionsKt.listOf((Object[])objectArray);
                                break;
                            }
                            default: {
                                Object[] objectArray = new Color[]{Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4281240158L), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4292064115L), (float)0.03f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))};
                                list = CollectionsKt.listOf((Object[])objectArray);
                            }
                        }
                        List list2 = list;
                        $this$cache\1.updateRememberedValue((Object)list2);
                        object = list2;
                        break block24;
                    }
                    object = object2;
                }
                List list = (List)object;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                List prayerGradient = list;
                int n = 24;
                boolean bl = false;
                int n2 = 2;
                boolean bl5 = false;
                CardKt.Card((Modifier)TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"countdown_card"), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), (CardElevation)CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl((float)n2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, 6 | CardDefaults.$stable << 18, 62), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)502772731, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$45$lambda$44$lambda$27$lambda$26(prayerGradient, $lang$delegate, $nextPrayer$delegate, $countdown$delegate, $prayerTimes$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196614, (int)16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break block25;
            }
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$40$lambda$39$lambda$29$lambda$28(Function1 $onNavigateToTab) {
        $onNavigateToTab.invoke((Object)1);
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$40$lambda$39$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30(long $secondaryColor, long $primaryColor, float $progressPercent, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter((Object)$this$Canvas, (String)"$this$Canvas");
        DrawScope.drawArc-yD3GUKo$default((DrawScope)$this$Canvas, (long)$secondaryColor, (float)-90.0f, (float)360.0f, (boolean)false, (long)0L, (long)0L, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(16.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)880, null);
        DrawScope.drawArc-yD3GUKo$default((DrawScope)$this$Canvas, (long)$primaryColor, (float)-90.0f, (float)($progressPercent * 360.0f), (boolean)false, (long)0L, (long)0L, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(16.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)880, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$40$lambda$39$lambda$34(State $lang$delegate, float $progressPercent, int $completedCount, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C269@13717L2244:HomeScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\20;
            void $composer\18;
            void $changed\13;
            void $changed\12;
            void contentAlignment\11;
            void $composer\11;
            void $composer\9;
            void $changed\4;
            void $changed\3;
            void modifier\2;
            void $changed\2;
            void horizontalAlignment\2;
            void verticalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1410728672, (int)$changed, (int)-1, (String)"com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:269)");
            }
            int n = 16;
            boolean bl = false;
            Modifier modifier = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)n));
            Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.getCenter();
            Modifier modifier2 = modifier;
            Arrangement.Vertical vertical = (Arrangement.Vertical)horizontalOrVertical;
            Alignment.Horizontal horizontal2 = horizontal;
            Composer composer = $composer;
            int n2 = 438;
            boolean bl2 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement\2, (Alignment.Horizontal)horizontalAlignment\2, (Composer)$composer\2, (int)(0xE & $changed\2 >> 3 | 0x70 & $changed\2 >> 3));
            int n3 = 0x70 & $changed\2 << 3;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n4 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\2, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\2.getCurrentCompositionLocalMap();
            Modifier modifier3 = ComposedModifierKt.materializeModifier((Composer)$composer\2, (Modifier)modifier\2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            int n5 = 6 | 0x380 & $changed\3 << 6;
            boolean bl4 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\2.startReusableNode();
            if ($composer\2.getInserting()) {
                void factory\4;
                $composer\2.createNode((Function0)factory\4);
            } else {
                $composer\2.useNode();
            }
            Composer composer2 = Updater.constructor-impl((Composer)$composer\2);
            boolean bl5 = false;
            Updater.set-impl((Composer)composer2, (Object)measurePolicy, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer2, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl6 = false;
            Composer composer3 = composer2;
            boolean bl7 = false;
            if (composer3.getInserting() || !Intrinsics.areEqual((Object)composer3.rememberedValue(), (Object)n4)) {
                composer3.updateRememberedValue((Object)n4);
                composer2.apply((Object)n4, function2);
            }
            Updater.set-impl((Composer)composer2, (Object)modifier3, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n6 = 0xE & $changed\4 >> 6;
            void $composer\8 = $composer\2;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n7 = 6 | 0x70 & $changed\2 >> 6;
            void var34_36 = $composer\8;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-420564248, (String)"C278@14189L10,281@14378L11,276@14046L379,283@14450L41,284@14516L1423:HomeScreen.kt#2thlc2");
            String string = IslamicTranslations.INSTANCE.get("prayer_percentage", HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate));
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\9, MaterialTheme.$stable).getTitleSmall();
            FontWeight fontWeight = FontWeight.Companion.getBold();
            int n8 = TextAlign.Companion.getCenter-e0LSkKk();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getOnSurface-0d7_KjU();
            TextKt.Text--4IGK_g((String)string, null, (long)l, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n8), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\9, (int)196608, (int)0, (int)64986);
            int n9 = 16;
            boolean $i$f$getDp\10\2852 = false;
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n9)), (Composer)$composer\9, (int)6);
            Alignment $i$f$getDp\10\2852 = Alignment.Companion.getCenter();
            void var40_48 = $composer\9;
            int n10 = 48;
            boolean bl10 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\11, (int)733328855, (String)"CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Modifier modifier4 = (Modifier)Modifier.Companion;
            boolean bl11 = false;
            MeasurePolicy measurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment\11, (boolean)bl11);
            int n11 = 0x70 & n10 << 3;
            boolean bl12 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\11, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n12 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\11, (int)0);
            CompositionLocalMap compositionLocalMap2 = $composer\11.getCurrentCompositionLocalMap();
            Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\11, (Modifier)modifier4);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            int n13 = 6 | 0x380 & $changed\12 << 6;
            boolean bl13 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\11, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\11.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\11.startReusableNode();
            if ($composer\11.getInserting()) {
                void factory\13;
                $composer\11.createNode((Function0)factory\13);
            } else {
                $composer\11.useNode();
            }
            Composer composer4 = Updater.constructor-impl((Composer)$composer\11);
            boolean bl14 = false;
            Updater.set-impl((Composer)composer4, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl15 = false;
            Composer composer5 = composer4;
            boolean bl16 = false;
            if (composer5.getInserting() || !Intrinsics.areEqual((Object)composer5.rememberedValue(), (Object)n12)) {
                composer5.updateRememberedValue((Object)n12);
                composer4.apply((Object)n12, function22);
            }
            Updater.set-impl((Composer)composer4, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n14 = 0xE & $changed\13 >> 6;
            void $composer\17 = $composer\11;
            boolean bl17 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\17, (int)-2146769399, (String)"C73@3429L9:Box.kt#2w3rfo");
            int n15 = 6 | 0x70 & n10 >> 6;
            void var64_71 = $composer\17;
            BoxScope boxScope = (BoxScope)BoxScopeInstance.INSTANCE;
            boolean bl18 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\18, (int)749512441, (String)"C285@14620L11,286@14703L11,287@14800L775,287@14760L815,305@15724L10,307@15864L11,303@15604L309:HomeScreen.kt#2thlc2");
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\18, MaterialTheme.$stable).getPrimary-0d7_KjU();
            long l3 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\18, MaterialTheme.$stable).getPrimaryContainer-0d7_KjU();
            int n16 = 80;
            boolean $i$f$getDp\19\2892 = false;
            Modifier modifier6 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n16));
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\18, (int)1548204739, (String)"CC(remember):HomeScreen.kt#9igjgp");
            void $i$f$getDp\19\2892 = $composer\18;
            boolean bl19 = $composer\18.changed(l3) | $composer\18.changed(l2) | $composer\18.changed($progressPercent);
            boolean bl20 = false;
            Object object2 = $this$cache\20.rememberedValue();
            boolean bl21 = false;
            if (bl19 || object2 == Composer.Companion.getEmpty()) {
                Modifier modifier7 = modifier6;
                boolean bl22 = false;
                modifier6 = modifier7;
                Function1 function1 = arg_0 -> HomeScreenKt.HomeScreen$lambda$45$lambda$44$lambda$40$lambda$39$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30(l3, l2, $progressPercent, arg_0);
                $this$cache\20.updateRememberedValue((Object)function1);
                object = function1;
            } else {
                object = object2;
            }
            Object object3 = (Function1)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\18);
            CanvasKt.Canvas((Modifier)modifier6, (Function1)object3, (Composer)$composer\18, (int)6);
            object3 = $completedCount + "/5";
            TextStyle textStyle2 = MaterialTheme.INSTANCE.getTypography((Composer)$composer\18, MaterialTheme.$stable).getTitleMedium();
            FontWeight fontWeight2 = FontWeight.Companion.getBold();
            long l4 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\18, MaterialTheme.$stable).getPrimary-0d7_KjU();
            TextKt.Text--4IGK_g((String)object3, null, (long)l4, (long)0L, null, (FontWeight)fontWeight2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle2, (Composer)$composer\18, (int)196608, (int)0, (int)65498);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\18);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\17);
            $composer\11.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\9);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\8);
            $composer\2.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$40$lambda$39$lambda$36$lambda$35(Function1 $onNavigateToTab) {
        $onNavigateToTab.invoke((Object)4);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$40$lambda$39$lambda$38(State $lang$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C324@16585L1619:HomeScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\9;
            void $changed\4;
            void $changed\3;
            void modifier\2;
            void $changed\2;
            void horizontalAlignment\2;
            void verticalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1424434601, (int)$changed, (int)-1, (String)"com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:324)");
            }
            int n = 16;
            boolean bl = false;
            Modifier modifier = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)n));
            Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.getCenter();
            Modifier modifier2 = modifier;
            Arrangement.Vertical vertical = (Arrangement.Vertical)horizontalOrVertical;
            Alignment.Horizontal horizontal2 = horizontal;
            Composer composer = $composer;
            int n2 = 438;
            boolean bl2 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement\2, (Alignment.Horizontal)horizontalAlignment\2, (Composer)$composer\2, (int)(0xE & $changed\2 >> 3 | 0x70 & $changed\2 >> 3));
            int n3 = 0x70 & $changed\2 << 3;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n4 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\2, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\2.getCurrentCompositionLocalMap();
            Modifier modifier3 = ComposedModifierKt.materializeModifier((Composer)$composer\2, (Modifier)modifier\2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            int n5 = 6 | 0x380 & $changed\3 << 6;
            boolean bl4 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\2.startReusableNode();
            if ($composer\2.getInserting()) {
                void factory\4;
                $composer\2.createNode((Function0)factory\4);
            } else {
                $composer\2.useNode();
            }
            Composer composer2 = Updater.constructor-impl((Composer)$composer\2);
            boolean bl5 = false;
            Updater.set-impl((Composer)composer2, (Object)measurePolicy, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer2, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl6 = false;
            Composer composer3 = composer2;
            boolean bl7 = false;
            if (composer3.getInserting() || !Intrinsics.areEqual((Object)composer3.rememberedValue(), (Object)n4)) {
                composer3.updateRememberedValue((Object)n4);
                composer2.apply((Object)n4, function2);
            }
            Updater.set-impl((Composer)composer2, (Object)modifier3, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n6 = 0xE & $changed\4 >> 6;
            void $composer\8 = $composer\2;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n7 = 6 | 0x70 & $changed\2 >> 6;
            void var32_34 = $composer\8;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-255361566, (String)"C334@17095L11,331@16914L289,337@17228L41,340@17434L10,343@17624L11,338@17294L377,345@17696L40,348@17947L10,349@18019L11,346@17761L421:HomeScreen.kt#2thlc2");
            ImageVector imageVector = PinInvokeKt.getPinInvoke((Icons.Filled)Icons.INSTANCE.getDefault());
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getSecondary-0d7_KjU();
            int n8 = 36;
            boolean bl10 = false;
            Modifier modifier4 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n8));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)"Tasbih", (Modifier)modifier4, (long)l, (Composer)$composer\9, (int)432, (int)0);
            int $this$dp\132 = 12;
            boolean $i$f$getDp\11\3392 = false;
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)$this$dp\132)), (Composer)$composer\9, (int)6);
            String $this$dp\132 = IslamicTranslations.INSTANCE.get("digital_tasbih", HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate));
            TextStyle $i$f$getDp\11\3392 = MaterialTheme.INSTANCE.getTypography((Composer)$composer\9, MaterialTheme.$stable).getTitleMedium();
            FontWeight fontWeight = FontWeight.Companion.getBold();
            int n9 = TextAlign.Companion.getCenter-e0LSkKk();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getOnSurface-0d7_KjU();
            TextKt.Text--4IGK_g((String)$this$dp\132, null, (long)l2, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n9), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)$i$f$getDp\11\3392, (Composer)$composer\9, (int)196608, (int)0, (int)64986);
            int n10 = 8;
            boolean bl11 = false;
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n10)), (Composer)$composer\9, (int)6);
            String string = Intrinsics.areEqual((Object)HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate), (Object)"ar") ? "\u0627\u0641\u062a\u062d \u0627\u0644\u0645\u0633\u0628\u062d\u0629" : (Intrinsics.areEqual((Object)HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate), (Object)"am") ? "\u1270\u1235\u1262\u1205 \u12ad\u1348\u1275" : "Open Tasbih Counter");
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\9, MaterialTheme.$stable).getBodySmall();
            long l3 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getSecondary-0d7_KjU();
            FontWeight fontWeight2 = FontWeight.Companion.getBold();
            int n11 = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text--4IGK_g((String)string, null, (long)l3, (long)0L, null, (FontWeight)fontWeight2, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n11), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\9, (int)196608, (int)0, (int)64986);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\9);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\8);
            $composer\2.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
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
    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$40(Function1 $onNavigateToTab, State $lang$delegate, float $progressPercent, int $completedCount, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C254@12977L5259:HomeScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\17;
            Object object2;
            Function0 function0;
            Modifier modifier;
            boolean bl;
            String string;
            Role role;
            void $this$cache\11;
            void $composer\9;
            void $changed\4;
            void $changed\3;
            void modifier\2;
            void $changed\2;
            void horizontalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1232362614, (int)$changed, (int)-1, (String)"com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:254)");
            }
            Modifier modifier2 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            int $this$dp\22 = 16;
            boolean bl2 = false;
            Arrangement.Horizontal $this$dp\22 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp\22));
            Composer composer = $composer;
            int n = 54;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Alignment.Vertical vertical = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\2, (Alignment.Vertical)vertical, (Composer)$composer\2, (int)(0xE & $changed\2 >> 3 | 0x70 & $changed\2 >> 3));
            int n2 = 0x70 & $changed\2 << 3;
            boolean bl4 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n3 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\2, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\2.getCurrentCompositionLocalMap();
            Modifier modifier3 = ComposedModifierKt.materializeModifier((Composer)$composer\2, (Modifier)modifier\2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            int n4 = 6 | 0x380 & $changed\3 << 6;
            boolean bl5 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\2.startReusableNode();
            if ($composer\2.getInserting()) {
                void factory\4;
                $composer\2.createNode((Function0)factory\4);
            } else {
                $composer\2.useNode();
            }
            Composer composer2 = Updater.constructor-impl((Composer)$composer\2);
            boolean bl6 = false;
            Updater.set-impl((Composer)composer2, (Object)measurePolicy, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer2, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl7 = false;
            Composer composer3 = composer2;
            boolean bl8 = false;
            if (composer3.getInserting() || !Intrinsics.areEqual((Object)composer3.rememberedValue(), (Object)n3)) {
                composer3.updateRememberedValue((Object)n3);
                composer2.apply((Object)n3, function2);
            }
            Updater.set-impl((Composer)composer2, (Object)modifier3, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n5 = 0xE & $changed\4 >> 6;
            void $composer\8 = $composer\2;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
            int n6 = 6 | 0x70 & $changed\2 >> 6;
            void var32_34 = $composer\8;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl10 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-1762453667, (String)"C264@13381L22,266@13571L11,266@13529L62,267@13638L38,268@13695L2284,259@13174L2805,319@16245L22,321@16439L11,321@16397L62,322@16506L38,323@16563L1659,314@16034L2188:HomeScreen.kt#2thlc2");
            int $this$dp\112 = 200;
            boolean $i$f$getDp\10\2642 = false;
            Modifier modifier4 = TestTagKt.testTag((Modifier)SizeKt.height-3ABfNKs((Modifier)RowScope.weight$default((RowScope)rowScope, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)Dp.constructor-impl((float)$this$dp\112)), (String)"progress_card");
            boolean bl11 = false;
            String string2 = null;
            Role role2 = null;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-1996514396, (String)"CC(remember):HomeScreen.kt#9igjgp");
            void $i$f$getDp\10\2642 = $composer\9;
            boolean bl12 = $composer\9.changed((Object)$onNavigateToTab);
            boolean bl13 = false;
            Object object3 = $this$cache\11.rememberedValue();
            boolean bl14 = false;
            if (bl12 || object3 == Composer.Companion.getEmpty()) {
                role = role2;
                string = string2;
                bl = bl11;
                modifier = modifier4;
                boolean bl15 = false;
                function0 = () -> HomeScreenKt.HomeScreen$lambda$45$lambda$44$lambda$40$lambda$39$lambda$29$lambda$28($onNavigateToTab);
                modifier4 = modifier;
                bl11 = bl;
                string2 = string;
                role2 = role;
                Function0 function03 = function0;
                $this$cache\11.updateRememberedValue((Object)function03);
                object2 = function03;
            } else {
                object2 = object3;
            }
            Function0 $this$dp\112 = (Function0)object2;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\9);
            int n7 = 20;
            boolean bl16 = false;
            int n8 = 2;
            boolean bl17 = false;
            CardKt.Card((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier4, (boolean)bl11, string2, role2, (Function0)$this$dp\112, (int)7, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n7))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, (Composer)$composer\9, CardDefaults.$stable << 12, 14), (CardElevation)CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl((float)n8), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (Composer)$composer\9, 6 | CardDefaults.$stable << 18, 62), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1410728672, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$45$lambda$44$lambda$40$lambda$39$lambda$34($lang$delegate, $progressPercent, $completedCount, arg_0, arg_1, arg_2), (Composer)$composer\9, (int)54)), (Composer)$composer\9, (int)196608, (int)16);
            int $this$dp\172 = 200;
            boolean $i$f$getDp\16\3192 = false;
            Modifier modifier5 = TestTagKt.testTag((Modifier)SizeKt.height-3ABfNKs((Modifier)RowScope.weight$default((RowScope)rowScope, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)Dp.constructor-impl((float)$this$dp\172)), (String)"quick_tasbih_card");
            boolean bl18 = false;
            String string3 = null;
            Role role3 = null;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-1996422748, (String)"CC(remember):HomeScreen.kt#9igjgp");
            void $i$f$getDp\16\3192 = $composer\9;
            boolean bl19 = $composer\9.changed((Object)$onNavigateToTab);
            boolean bl20 = false;
            Object object4 = $this$cache\17.rememberedValue();
            boolean bl21 = false;
            if (bl19 || object4 == Composer.Companion.getEmpty()) {
                role = role3;
                string = string3;
                bl = bl18;
                modifier = modifier5;
                boolean bl22 = false;
                function0 = () -> HomeScreenKt.HomeScreen$lambda$45$lambda$44$lambda$40$lambda$39$lambda$36$lambda$35($onNavigateToTab);
                modifier5 = modifier;
                bl18 = bl;
                string3 = string;
                role3 = role;
                Function0 function04 = function0;
                $this$cache\17.updateRememberedValue((Object)function04);
                object = function04;
            } else {
                object = object4;
            }
            Function0 $this$dp\172 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\9);
            int n9 = 20;
            boolean bl23 = false;
            int n10 = 2;
            boolean bl24 = false;
            CardKt.Card((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier5, (boolean)bl18, string3, role3, (Function0)$this$dp\172, (int)7, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n9))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, (Composer)$composer\9, CardDefaults.$stable << 12, 14), (CardElevation)CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl((float)n10), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (Composer)$composer\9, 6 | CardDefaults.$stable << 18, 62), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1424434601, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$45$lambda$44$lambda$40$lambda$39$lambda$38($lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer\9, (int)54)), (Composer)$composer\9, (int)196608, (int)16);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\9);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\8);
            $composer\2.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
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
    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$43$lambda$42(State $lang$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C367@18654L1305:HomeScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\9;
            void $changed\4;
            void $changed\3;
            void modifier\2;
            void $changed\2;
            void horizontalAlignment\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1906641917, (int)$changed, (int)-1, (String)"com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:367)");
            }
            int $this$dp\22 = 20;
            boolean bl = false;
            Modifier $this$dp\22 = PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)$this$dp\22));
            Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
            Composer composer = $composer;
            int n = 390;
            boolean bl2 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Arrangement.Vertical vertical = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical, (Alignment.Horizontal)horizontalAlignment\2, (Composer)$composer\2, (int)(0xE & $changed\2 >> 3 | 0x70 & $changed\2 >> 3));
            int n2 = 0x70 & $changed\2 << 3;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n3 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\2, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\2.getCurrentCompositionLocalMap();
            Modifier modifier = ComposedModifierKt.materializeModifier((Composer)$composer\2, (Modifier)modifier\2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            int n4 = 6 | 0x380 & $changed\3 << 6;
            boolean bl4 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\2.startReusableNode();
            if ($composer\2.getInserting()) {
                void factory\4;
                $composer\2.createNode((Function0)factory\4);
            } else {
                $composer\2.useNode();
            }
            Composer composer2 = Updater.constructor-impl((Composer)$composer\2);
            boolean bl5 = false;
            Updater.set-impl((Composer)composer2, (Object)measurePolicy, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer2, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl6 = false;
            Composer composer3 = composer2;
            boolean bl7 = false;
            if (composer3.getInserting() || !Intrinsics.areEqual((Object)composer3.rememberedValue(), (Object)n3)) {
                composer3.updateRememberedValue((Object)n3);
                composer2.apply((Object)n3, function2);
            }
            Updater.set-impl((Composer)composer2, (Object)modifier, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n5 = 0xE & $changed\4 >> 6;
            void $composer\8 = $composer\2;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n6 = 6 | 0x70 & $changed\2 >> 6;
            void var29_31 = $composer\8;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)303856664, (String)"C374@18999L11,371@18829L268,377@19118L40,386@19721L10,389@19900L11,378@19179L762:HomeScreen.kt#2thlc2");
            ImageVector imageVector = FormatQuoteKt.getFormatQuote((Icons.Filled)Icons.INSTANCE.getDefault());
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getPrimary-0d7_KjU();
            int n7 = 24;
            boolean bl10 = false;
            Modifier modifier2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n7));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)"Quote", (Modifier)modifier2, (long)l, (Composer)$composer\9, (int)432, (int)0);
            int n8 = 8;
            boolean bl11 = false;
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n8)), (Composer)$composer\9, (int)6);
            String string = Intrinsics.areEqual((Object)HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate), (Object)"ar") ? "\"\u0625\u0650\u0646\u064e\u0651 \u0627\u0644\u0635\u064e\u0651\u0644\u064e\u0627\u0629\u064e \u0643\u064e\u0627\u0646\u064e\u062a\u0652 \u0639\u064e\u0644\u064e\u0649 \u0627\u0644\u0652\u0645\u064f\u0624\u0652\u0645\u0650\u0646\u0650\u064a\u0646\u064e \u0643\u0650\u062a\u064e\u0627\u0628\u064b\u0627 \u0645\u064e\u0651\u0648\u0652\u0642\u064f\u0648\u062a\u064b\u0627\" (\u0627\u0644\u0646\u0633\u0627\u0621: 103)" : (Intrinsics.areEqual((Object)HomeScreenKt.HomeScreen$lambda$0((State<String>)$lang$delegate), (Object)"am") ? "\"\u1236\u120b\u1275 \u1260\u121d\u12a5\u1218\u1293\u1295 \u120b\u12ed \u1260\u130a\u12dc\u12eb\u1275 \u12e8\u1270\u12c8\u1230\u1290\u127d \u130d\u12f4\u1273 \u1293\u1275\u1293\u1362\" (\u12a0\u1295-\u1292\u1233\u12a5: 103)" : "\"Indeed, prayer has been decreed upon the believers a decree of specified times.\" (An-Nisa: 103)");
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\9, MaterialTheme.$stable).getBodyMedium();
            FontWeight fontWeight = FontWeight.Companion.getMedium();
            int n9 = TextAlign.Companion.getCenter-e0LSkKk();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getPrimary-0d7_KjU();
            TextKt.Text--4IGK_g((String)string, null, (long)l2, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n9), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\9, (int)196608, (int)0, (int)64986);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\9);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\8);
            $composer\2.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\2);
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
    private static final Unit HomeScreen$lambda$45$lambda$44$lambda$43(State $lang$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C365@18571L11,365@18529L92,366@18636L1337,360@18318L1655:HomeScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-530428021, (int)$changed, (int)-1, (String)"com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:360)");
            }
            int n = 20;
            boolean bl = false;
            CardKt.Card((Modifier)TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"quote_card"), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSecondaryContainer-0d7_KjU(), (float)0.3f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1906641917, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$45$lambda$44$lambda$43$lambda$42($lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196614, (int)24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$45$lambda$44(Function1 $onNavigateToTab, State $lang$delegate, State $locationName$delegate, State $nextPrayer$delegate, State $countdown$delegate, State $prayerTimes$delegate, float $progressPercent, int $completedCount, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter((Object)$this$LazyColumn, (String)"$this$LazyColumn");
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-657364910, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$45$lambda$44$lambda$16($onNavigateToTab, $lang$delegate, $locationName$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-1934297207, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$45$lambda$44$lambda$27($nextPrayer$delegate, $lang$delegate, $countdown$delegate, $prayerTimes$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-1232362614, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$45$lambda$44$lambda$40($onNavigateToTab, $lang$delegate, $progressPercent, $completedCount, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-530428021, (boolean)true, (arg_0, arg_1, arg_2) -> HomeScreenKt.HomeScreen$lambda$45$lambda$44$lambda$43($lang$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        return Unit.INSTANCE;
    }

    private static final Unit HomeScreen$lambda$46(IslamicViewModel $viewModel, Function1 $onNavigateToTab, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        HomeScreenKt.HomeScreen($viewModel, (Function1<? super Integer, Unit>)$onNavigateToTab, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}
