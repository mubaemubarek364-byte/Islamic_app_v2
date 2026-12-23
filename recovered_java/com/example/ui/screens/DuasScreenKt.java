/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build$VERSION
 *  android.os.VibrationEffect
 *  android.os.Vibrator
 *  androidx.compose.foundation.BackgroundKt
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
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.ChevronRightKt
 *  androidx.compose.material.icons.filled.DeleteKt
 *  androidx.compose.material.icons.filled.FolderKt
 *  androidx.compose.material.icons.filled.RefreshKt
 *  androidx.compose.material3.ButtonColors
 *  androidx.compose.material3.ButtonDefaults
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.CardColors
 *  androidx.compose.material3.CardDefaults
 *  androidx.compose.material3.CardElevation
 *  androidx.compose.material3.CardKt
 *  androidx.compose.material3.DividerKt
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.OutlinedTextFieldKt
 *  androidx.compose.material3.TabKt
 *  androidx.compose.material3.TabRowKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.MutableState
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
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.AndroidCompositionLocals_androidKt
 *  androidx.compose.ui.platform.TestTagKt
 *  androidx.compose.ui.semantics.Role
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.text.style.TextDirection
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.ui.screens;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ChevronRightKt;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.FolderKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TabKt;
import androidx.compose.material3.TabRowKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.example.data.Dua;
import com.example.data.IslamicData;
import com.example.data.QuranVerse;
import com.example.data.Tasbih;
import com.example.ui.IslamicViewModel;
import com.example.ui.screens.ComposableSingletons$DuasScreenKt;
import com.example.ui.screens.DuasScreenKt$DuasScreen$lambda$77$lambda$23$lambda$22$;
import com.example.ui.screens.DuasScreenKt$DuasScreen$lambda$77$lambda$32$lambda$31$lambda$30$;
import com.example.ui.translation.IslamicTranslations;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=2, xi=48, d1={"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007\u00b2\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002\u00b2\u0006\u0010\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u008a\u0084\u0002\u00b2\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002\u00b2\u0006\f\u0010\u000f\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0010\u001a\u00020\tX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0011\u001a\u00020\tX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0012\u001a\u00020\u000eX\u008a\u008e\u0002"}, d2={"DuasScreen", "", "viewModel", "Lcom/example/ui/IslamicViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/ui/IslamicViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "lang", "", "tasbihs", "", "Lcom/example/data/Tasbih;", "activeSubTab", "", "selectedCategory", "customDhikrName", "customDhikrTarget", "selectedTasbihIndex"})
@SourceDebugExtension(value={"SMAP\nDuasScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DuasScreen.kt\ncom/example/ui/screens/DuasScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 13 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,480:1\n77#2:481\n1225#3,6:482\n1225#3,6:488\n1225#3,6:494\n1225#3,6:500\n1225#3,3:542\n1228#3,3:549\n1225#3,6:554\n1225#3,3:560\n1228#3,3:566\n1225#3,6:642\n1225#3,6:654\n1225#3,6:664\n1225#3,6:670\n1225#3,6:676\n1225#3,6:682\n1225#3,6:690\n1225#3,6:708\n1225#3,6:714\n1225#3,6:755\n1225#3,6:764\n1225#3,6:891\n1225#3,6:898\n1225#3,6:946\n1225#3,6:986\n1225#3,6:992\n85#4:506\n82#4,6:507\n88#4:541\n85#4:569\n82#4,6:570\n88#4:604\n92#4:663\n92#4:699\n85#4:805\n81#4,7:806\n88#4:841\n92#4:848\n85#4:910\n83#4,5:911\n88#4:944\n92#4:1007\n78#5,6:513\n85#5,4:528\n89#5,2:538\n78#5,6:576\n85#5,4:591\n89#5,2:601\n78#5,6:613\n85#5,4:628\n89#5,2:638\n93#5:650\n93#5:662\n93#5:698\n78#5,6:776\n85#5,4:791\n89#5,2:801\n78#5,6:813\n85#5,4:828\n89#5,2:838\n93#5:847\n93#5:851\n78#5,6:861\n85#5,4:876\n89#5,2:886\n93#5:906\n78#5,6:916\n85#5,4:931\n89#5,2:941\n78#5,6:956\n85#5,4:971\n89#5,2:981\n93#5:1002\n93#5:1006\n368#6,9:519\n377#6:540\n368#6,9:582\n377#6:603\n368#6,9:619\n377#6:640\n378#6,2:648\n378#6,2:660\n378#6,2:696\n368#6,9:782\n377#6:803\n368#6,9:819\n377#6:840\n378#6,2:845\n378#6,2:849\n368#6,9:867\n377#6:888\n378#6,2:904\n368#6,9:922\n377#6:943\n368#6,9:962\n377#6:983\n378#6,2:1000\n378#6,2:1004\n4032#7,6:532\n4032#7,6:595\n4032#7,6:632\n4032#7,6:795\n4032#7,6:832\n4032#7,6:880\n4032#7,6:935\n4032#7,6:975\n1563#8:545\n1634#8,3:546\n774#8:563\n865#8,2:564\n1878#8,2:753\n1880#8:761\n148#9:552\n148#9:553\n148#9:605\n148#9:652\n148#9:653\n148#9:688\n148#9:689\n148#9:762\n148#9:763\n148#9:842\n148#9:843\n148#9:844\n148#9:853\n148#9:854\n148#9:890\n148#9:897\n148#9:908\n148#9:909\n148#9:945\n148#9:952\n148#9:985\n148#9:998\n148#9:999\n148#9:1008\n98#10:606\n95#10,6:607\n101#10:641\n105#10:651\n98#10:855\n96#10,5:856\n101#10:889\n105#10:907\n98#10,3:953\n101#10:984\n105#10:1003\n81#11:700\n81#11:701\n81#11:702\n107#11,2:703\n81#11:705\n107#11,2:706\n81#11:744\n107#11,2:745\n81#11:747\n107#11,2:748\n81#11:750\n107#11,2:751\n143#12,12:720\n143#12,12:732\n71#13:770\n69#13,5:771\n74#13:804\n78#13:852\n*S KotlinDebug\n*F\n+ 1 DuasScreen.kt\ncom/example/ui/screens/DuasScreenKt\n*L\n43#1:481\n48#1:482,6\n49#1:488,6\n51#1:494,6\n53#1:500,6\n93#1:542,3\n93#1:549,3\n101#1:554,6\n146#1:560,3\n146#1:566,3\n156#1:642,6\n173#1:654,6\n274#1:664,6\n275#1:670,6\n287#1:676,6\n288#1:682,6\n299#1:690,6\n78#1:708,6\n84#1:714,6\n320#1:755,6\n339#1:764,6\n385#1:891,6\n397#1:898,6\n434#1:946,6\n449#1:986,6\n458#1:992,6\n68#1:506\n68#1:507,6\n68#1:541\n148#1:569\n148#1:570,6\n148#1:604\n148#1:663\n68#1:699\n346#1:805\n346#1:806,7\n346#1:841\n346#1:848\n421#1:910\n421#1:911,5\n421#1:944\n421#1:1007\n68#1:513,6\n68#1:528,4\n68#1:538,2\n148#1:576,6\n148#1:591,4\n148#1:601,2\n149#1:613,6\n149#1:628,4\n149#1:638,2\n149#1:650\n148#1:662\n68#1:698\n334#1:776,6\n334#1:791,4\n334#1:801,2\n346#1:813,6\n346#1:828,4\n346#1:838,2\n346#1:847\n334#1:851\n380#1:861,6\n380#1:876,4\n380#1:886,2\n380#1:906\n421#1:916,6\n421#1:931,4\n421#1:941,2\n442#1:956,6\n442#1:971,4\n442#1:981,2\n442#1:1002\n421#1:1006\n68#1:519,9\n68#1:540\n148#1:582,9\n148#1:603\n149#1:619,9\n149#1:640\n149#1:648,2\n148#1:660,2\n68#1:696,2\n334#1:782,9\n334#1:803\n346#1:819,9\n346#1:840\n346#1:845,2\n334#1:849,2\n380#1:867,9\n380#1:888\n380#1:904,2\n421#1:922,9\n421#1:943\n442#1:962,9\n442#1:983\n442#1:1000,2\n421#1:1004,2\n68#1:532,6\n148#1:595,6\n149#1:632,6\n334#1:795,6\n346#1:832,6\n380#1:880,6\n421#1:935,6\n442#1:975,6\n93#1:545\n93#1:546,3\n146#1:563\n146#1:564,2\n317#1:753,2\n317#1:761\n99#1:552\n100#1:553\n153#1:605\n171#1:652\n172#1:653\n296#1:688\n298#1:689\n315#1:762\n336#1:763\n353#1:842\n361#1:843\n368#1:844\n391#1:853\n405#1:854\n387#1:890\n402#1:897\n422#1:908\n423#1:909\n439#1:945\n444#1:952\n454#1:985\n466#1:998\n468#1:999\n418#1:1008\n149#1:606\n149#1:607,6\n149#1:641\n149#1:651\n380#1:855\n380#1:856,5\n380#1:889\n380#1:907\n442#1:953,3\n442#1:984\n442#1:1003\n44#1:700\n46#1:701\n48#1:702\n48#1:703,2\n49#1:705\n49#1:706,2\n274#1:744\n274#1:745,2\n275#1:747\n275#1:748,2\n287#1:750\n287#1:751,2\n102#1:720,12\n174#1:732,12\n334#1:770\n334#1:771,5\n334#1:804\n334#1:852\n*E\n"})
public final class DuasScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    public static final void DuasScreen(@NotNull IslamicViewModel viewModel, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int n) {
        block58: {
            Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
            $composer = $composer.startRestartGroup(975994665);
            ComposerKt.sourceInformation((Composer)$composer, (String)"C(DuasScreen)P(1)42@1583L7,43@1629L16,45@1738L16,47@1780L30,48@1879L42,50@1942L76,52@2045L472,67@2523L21319:DuasScreen.kt#2thlc2");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changedInstance((Object)viewModel) ? 4 : 2;
            }
            if ((n & 2) != 0) {
                $dirty |= 0x30;
            } else if (($changed & 0x30) == 0) {
                $dirty |= $composer.changed((Object)modifier) ? 32 : 16;
            }
            if (($dirty & 0x13) != 18 || !$composer.getSkipping()) {
                void $composer\21;
                void $changed\16;
                void $changed\15;
                void modifier\14;
                void $composer\14;
                Object object;
                void $this$cache\11;
                Object object2;
                Function0 function0;
                Object object3;
                Vibrator vibrator;
                Object object4;
                MutableState mutableState;
                void this_\1;
                void $composer\1;
                if ((n & 2) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)975994665, (int)$dirty, (int)-1, (String)"com.example.ui.screens.DuasScreen (DuasScreen.kt:41)");
                }
                CompositionLocal compositionLocal = (CompositionLocal)AndroidCompositionLocals_androidKt.getLocalContext();
                Composer composer = $composer;
                boolean bl = false;
                boolean bl2 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\1, (int)2023513938, (String)"CC:CompositionLocal.kt#9igjgp");
                Object object5 = $composer\1.consume((CompositionLocal)this_\1);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\1);
                Context context = (Context)object5;
                State lang$delegate = SnapshotStateKt.collectAsState(viewModel.getAppLanguage(), null, (Composer)$composer, (int)0, (int)1);
                List<Dua> rawDuas = IslamicData.INSTANCE.getDuas();
                State tasbihs$delegate = SnapshotStateKt.collectAsState(viewModel.getTasbihList(), null, (Composer)$composer, (int)0, (int)1);
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1628014311, (String)"CC(remember):DuasScreen.kt#9igjgp");
                Composer composer2 = $composer;
                boolean invalid\32 = false;
                boolean bl3 = false;
                Object object6 = mutableState.rememberedValue();
                boolean bl4 = false;
                if (object6 == Composer.Companion.getEmpty()) {
                    boolean bl5 = false;
                    MutableState mutableState2 = SnapshotStateKt.mutableStateOf$default((Object)0, null, (int)2, null);
                    mutableState.updateRememberedValue((Object)mutableState2);
                    object4 = mutableState2;
                } else {
                    object4 = object6;
                }
                object5 = (MutableState)object4;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                Object activeSubTab$delegate = object5;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1628017491, (String)"CC(remember):DuasScreen.kt#9igjgp");
                Composer invalid\32 = $composer;
                boolean invalid\62 = false;
                boolean bl6 = false;
                Object object7 = vibrator.rememberedValue();
                boolean bl7 = false;
                if (object7 == Composer.Companion.getEmpty()) {
                    boolean bl8 = false;
                    MutableState mutableState3 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                    vibrator.updateRememberedValue((Object)mutableState3);
                    object3 = mutableState3;
                } else {
                    object3 = object7;
                }
                mutableState = (MutableState)object3;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                MutableState selectedCategory$delegate = mutableState;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1628019541, (String)"CC(remember):DuasScreen.kt#9igjgp");
                Composer invalid\62 = $composer;
                boolean invalid\92 = false;
                boolean bl9 = false;
                Object object8 = function0.rememberedValue();
                boolean bl10 = false;
                if (object8 == Composer.Companion.getEmpty()) {
                    boolean bl11 = false;
                    Vibrator vibrator2 = (Vibrator)context.getSystemService("vibrator");
                    function0.updateRememberedValue((Object)vibrator2);
                    object2 = vibrator2;
                } else {
                    object2 = object8;
                }
                vibrator = (Vibrator)object2;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                Vibrator vibrator3 = vibrator;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1628023233, (String)"CC(remember):DuasScreen.kt#9igjgp");
                Composer invalid\92 = $composer;
                boolean bl12 = $composer.changedInstance((Object)vibrator3);
                boolean $i$f$cache\11\542 = false;
                Object object9 = $this$cache\11.rememberedValue();
                boolean bl13 = false;
                if (bl12 || object9 == Composer.Companion.getEmpty()) {
                    boolean bl14 = false;
                    Function0 function02 = () -> DuasScreenKt.DuasScreen$lambda$10$lambda$9(vibrator3);
                    $this$cache\11.updateRememberedValue((Object)function02);
                    object = function02;
                } else {
                    object = object9;
                }
                function0 = (Function0)object;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                Function0 performVibrate = function0;
                function0 = SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null);
                Composer $i$f$cache\11\542 = $composer;
                int n2 = 0;
                boolean bl15 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\14, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Arrangement.Vertical vertical = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontal = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical, (Alignment.Horizontal)horizontal, (Composer)$composer\14, (int)(0xE & n2 >> 3 | 0x70 & n2 >> 3));
                int function02 = 0x70 & n2 << 3;
                boolean bl16 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\14, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int n3 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\14, (int)0);
                CompositionLocalMap compositionLocalMap = $composer\14.getCurrentCompositionLocalMap();
                Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)$composer\14, (Modifier)modifier\14);
                Function0 function03 = ComposeUiNode.Companion.getConstructor();
                int n4 = 6 | 0x380 & $changed\15 << 6;
                boolean bl17 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\14, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer\14.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer\14.startReusableNode();
                if ($composer\14.getInserting()) {
                    void factory\16;
                    $composer\14.createNode((Function0)factory\16);
                } else {
                    $composer\14.useNode();
                }
                Composer composer3 = Updater.constructor-impl((Composer)$composer\14);
                boolean bl18 = false;
                Updater.set-impl((Composer)composer3, (Object)measurePolicy, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)composer3, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 function2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                boolean bl19 = false;
                Composer composer4 = composer3;
                boolean bl20 = false;
                if (composer4.getInserting() || !Intrinsics.areEqual((Object)composer4.rememberedValue(), (Object)n3)) {
                    composer4.updateRememberedValue((Object)n3);
                    composer3.apply((Object)n3, function2);
                }
                Updater.set-impl((Composer)composer3, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
                int n5 = 0xE & $changed\16 >> 6;
                void $composer\20 = $composer\14;
                boolean bl21 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\20, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
                int n6 = 6 | 0x70 & n2 >> 6;
                void var39_60 = $composer\20;
                ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
                boolean bl22 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\21, (int)1453875703, (String)"C71@2703L11,72@2765L11,74@2843L634,69@2607L870:DuasScreen.kt#2thlc2");
                int n7 = DuasScreenKt.DuasScreen$lambda$3((MutableState<Integer>)activeSubTab$delegate);
                long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\21, MaterialTheme.$stable).getSurface-0d7_KjU();
                long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\21, MaterialTheme.$stable).getPrimary-0d7_KjU();
                Modifier modifier3 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                TabRowKt.TabRow-pAZo6Ak((int)n7, (Modifier)modifier3, (long)l, (long)l2, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)412060343, (boolean)true, (arg_0, arg_1) -> DuasScreenKt.DuasScreen$lambda$77$lambda$17((MutableState)activeSubTab$delegate, lang$delegate, arg_0, arg_1), (Composer)$composer\21, (int)54)), (Composer)$composer\21, (int)1572912, (int)48);
                if (DuasScreenKt.DuasScreen$lambda$3((MutableState<Integer>)activeSubTab$delegate) == 0) {
                    $composer\21.startReplaceGroup(1454426851);
                    ComposerKt.sourceInformation((Composer)$composer\21, (String)"");
                    if (DuasScreenKt.DuasScreen$lambda$6((MutableState<String>)selectedCategory$delegate) == null) {
                        Object object10;
                        void list;
                        Object object11;
                        void $this$cache\22;
                        $composer\21.startReplaceGroup(1454283073);
                        ComposerKt.sourceInformation((Composer)$composer\21, (String)"92@3630L60,100@4006L2329,94@3708L2627");
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\21, (int)-91636549, (String)"CC(remember):DuasScreen.kt#9igjgp");
                        void var48_75 = $composer\21;
                        boolean bl23 = $composer\21.changed(rawDuas);
                        boolean bl24 = false;
                        Object object12 = $this$cache\22.rememberedValue();
                        boolean bl25 = false;
                        if (bl23 || object12 == Composer.Companion.getEmpty()) {
                            void $this$mapTo\26;
                            boolean bl26 = false;
                            Iterable iterable = rawDuas;
                            boolean bl27 = false;
                            Iterable iterable2 = iterable;
                            Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
                            boolean bl28 = false;
                            for (Object t : $this$mapTo\26) {
                                void it\27;
                                Dua dua = (Dua)t;
                                Collection collection2 = collection;
                                boolean bl29 = false;
                                collection2.add(it\27.getCategory());
                            }
                            List list = CollectionsKt.distinct((Iterable)((List)collection));
                            $this$cache\22.updateRememberedValue((Object)list);
                            object11 = list;
                        } else {
                            object11 = object12;
                        }
                        List list = (List)object11;
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\21);
                        List list2 = list;
                        Modifier modifier4 = TestTagKt.testTag((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"duas_categories_scroll");
                        LazyListState lazyListState = null;
                        int n8 = 16;
                        boolean bl30 = false;
                        PaddingValues paddingValues = PaddingKt.PaddingValues-0680j_4((float)Dp.constructor-impl((float)n8));
                        boolean bl31 = false;
                        int $this$dp\302 = 12;
                        boolean $i$f$getDp\29\1012 = false;
                        Arrangement.Vertical vertical2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp\302));
                        Alignment.Horizontal horizontal2 = null;
                        FlingBehavior flingBehavior = null;
                        boolean bl32 = false;
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\21, (int)-91622248, (String)"CC(remember):DuasScreen.kt#9igjgp");
                        void $i$f$getDp\29\1012 = $composer\21;
                        boolean bl33 = $composer\21.changedInstance((Object)list2);
                        boolean bl34 = false;
                        Object object13 = list.rememberedValue();
                        boolean bl35 = false;
                        if (bl33 || object13 == Composer.Companion.getEmpty()) {
                            boolean bl36 = bl32;
                            FlingBehavior flingBehavior2 = flingBehavior;
                            Alignment.Horizontal horizontal3 = horizontal2;
                            Arrangement.Vertical vertical3 = vertical2;
                            boolean bl37 = bl31;
                            PaddingValues paddingValues2 = paddingValues;
                            LazyListState lazyListState2 = lazyListState;
                            Modifier modifier5 = modifier4;
                            boolean bl38 = false;
                            Function1 function1 = arg_0 -> DuasScreenKt.DuasScreen$lambda$77$lambda$23$lambda$22(list2, selectedCategory$delegate, arg_0);
                            modifier4 = modifier5;
                            lazyListState = lazyListState2;
                            paddingValues = paddingValues2;
                            bl31 = bl37;
                            vertical2 = vertical3;
                            horizontal2 = horizontal3;
                            flingBehavior = flingBehavior2;
                            bl32 = bl36;
                            Function1 function12 = function1;
                            list.updateRememberedValue((Object)function12);
                            object10 = function12;
                        } else {
                            object10 = object13;
                        }
                        Function1 $this$dp\302 = (Function1)object10;
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\21);
                        LazyDslKt.LazyColumn((Modifier)modifier4, lazyListState, (PaddingValues)paddingValues, (boolean)bl31, (Arrangement.Vertical)vertical2, horizontal2, flingBehavior, (boolean)bl32, (Function1)$this$dp\302, (Composer)$composer\21, (int)24966, (int)234);
                        $composer\21.endReplaceGroup();
                    } else {
                        Object object14;
                        void $this$cache\61;
                        Object object15;
                        void $this$cache\56;
                        void $composer\55;
                        void $changed\50;
                        void $changed\49;
                        void modifier\48;
                        void $changed\48;
                        void verticalAlignment\48;
                        void $composer\48;
                        void $composer\46;
                        void $changed\41;
                        void $changed\40;
                        void mutableState6;
                        void $composer\39;
                        Object object16;
                        int n9;
                        void $this$cache\33;
                        $composer\21.startReplaceGroup(1457160586);
                        ComposerKt.sourceInformation((Composer)$composer\21, (String)"145@6439L81,147@6538L7060");
                        String $this$dp\302 = DuasScreenKt.DuasScreen$lambda$6((MutableState<String>)selectedCategory$delegate);
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\21, (int)-91546640, (String)"CC(remember):DuasScreen.kt#9igjgp");
                        void bl33 = $composer\21;
                        boolean invalid\342 = $composer\21.changed((Object)$this$dp\302);
                        boolean bl39 = false;
                        Object object17 = $this$cache\33.rememberedValue();
                        boolean bl40 = false;
                        if (invalid\342 || object17 == Composer.Companion.getEmpty()) {
                            void $this$filterTo\37;
                            n9 = 0;
                            Iterable iterable = rawDuas;
                            boolean bl41 = false;
                            Iterable collection = iterable;
                            Collection collection3 = new ArrayList();
                            boolean bl42 = false;
                            for (Object t : $this$filterTo\37) {
                                Dua dua = (Dua)t;
                                boolean bl43 = false;
                                if (!Intrinsics.areEqual((Object)dua.getCategory(), (Object)DuasScreenKt.DuasScreen$lambda$6((MutableState<String>)selectedCategory$delegate))) continue;
                                collection3.add(t);
                            }
                            List list = (List)collection3;
                            $this$cache\33.updateRememberedValue((Object)list);
                            object16 = list;
                        } else {
                            object16 = object17;
                        }
                        List list = (List)object16;
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\21);
                        List list3 = list;
                        $this$dp\302 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                        void invalid\342 = $composer\21;
                        int n10 = 6;
                        boolean bl44 = false;
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\39, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                        Arrangement.Vertical vertical4 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontal4 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical4, (Alignment.Horizontal)horizontal4, (Composer)$composer\39, (int)(0xE & n10 >> 3 | 0x70 & n10 >> 3));
                        n9 = 0x70 & n10 << 3;
                        boolean bl45 = false;
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\39, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        int n11 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\39, (int)0);
                        CompositionLocalMap compositionLocalMap2 = $composer\39.getCurrentCompositionLocalMap();
                        Modifier modifier6 = ComposedModifierKt.materializeModifier((Composer)$composer\39, (Modifier)mutableState6);
                        Function0 bl42 = ComposeUiNode.Companion.getConstructor();
                        int t = 6 | 0x380 & $changed\40 << 6;
                        boolean bl46 = false;
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\39, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer\39.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer\39.startReusableNode();
                        if ($composer\39.getInserting()) {
                            void factory\41;
                            $composer\39.createNode((Function0)factory\41);
                        } else {
                            $composer\39.useNode();
                        }
                        Composer composer5 = Updater.constructor-impl((Composer)$composer\39);
                        boolean bl47 = false;
                        Updater.set-impl((Composer)composer5, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl((Composer)composer5, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        boolean bl48 = false;
                        Composer composer6 = composer5;
                        boolean bl49 = false;
                        if (composer6.getInserting() || !Intrinsics.areEqual((Object)composer6.rememberedValue(), (Object)n11)) {
                            composer6.updateRememberedValue((Object)n11);
                            composer5.apply((Object)n11, function22);
                        }
                        Updater.set-impl((Composer)composer5, (Object)modifier6, (Function2)ComposeUiNode.Companion.getSetModifier());
                        int n12 = 0xE & $changed\41 >> 6;
                        void $composer\45 = $composer\39;
                        boolean bl50 = false;
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\45, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
                        int n13 = 6 | 0x70 & n10 >> 6;
                        void var81_177 = $composer\45;
                        ColumnScope columnScope2 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                        boolean bl51 = false;
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\46, (int)1035686893, (String)"C151@6749L11,148@6602L864,172@7801L5779,166@7488L6092:DuasScreen.kt#2thlc2");
                        int $this$dp\482 = 8;
                        boolean bl52 = false;
                        Modifier $this$dp\482 = PaddingKt.padding-3ABfNKs((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\46, MaterialTheme.$stable).getPrimaryContainer-0d7_KjU(), null, (int)2, null), (float)Dp.constructor-impl((float)$this$dp\482));
                        Alignment.Vertical vertical5 = Alignment.Companion.getCenterVertically();
                        void var87_190 = $composer\46;
                        int n14 = 384;
                        boolean bl53 = false;
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\48, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontal5 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal5, (Alignment.Vertical)verticalAlignment\48, (Composer)$composer\48, (int)(0xE & $changed\48 >> 3 | 0x70 & $changed\48 >> 3));
                        int n15 = 0x70 & $changed\48 << 3;
                        boolean bl54 = false;
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\48, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        int n16 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\48, (int)0);
                        CompositionLocalMap compositionLocalMap3 = $composer\48.getCurrentCompositionLocalMap();
                        Modifier modifier7 = ComposedModifierKt.materializeModifier((Composer)$composer\48, (Modifier)modifier\48);
                        Function0 function04 = ComposeUiNode.Companion.getConstructor();
                        int n17 = 6 | 0x380 & $changed\49 << 6;
                        boolean bl55 = false;
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\48, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer\48.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer\48.startReusableNode();
                        if ($composer\48.getInserting()) {
                            void factory\50;
                            $composer\48.createNode((Function0)factory\50);
                        } else {
                            $composer\48.useNode();
                        }
                        Composer composer7 = Updater.constructor-impl((Composer)$composer\48);
                        boolean bl56 = false;
                        Updater.set-impl((Composer)composer7, (Object)measurePolicy3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl((Composer)composer7, (Object)compositionLocalMap3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 function23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        boolean bl57 = false;
                        Composer composer8 = composer7;
                        boolean bl58 = false;
                        if (composer8.getInserting() || !Intrinsics.areEqual((Object)composer8.rememberedValue(), (Object)n16)) {
                            composer8.updateRememberedValue((Object)n16);
                            composer7.apply((Object)n16, function23);
                        }
                        Updater.set-impl((Composer)composer7, (Object)modifier7, (Function2)ComposeUiNode.Companion.getSetModifier());
                        int n18 = 0xE & $changed\50 >> 6;
                        void $composer\54 = $composer\48;
                        boolean bl59 = false;
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\54, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
                        int n19 = 6 | 0x70 & $changed\48 >> 6;
                        void var109_216 = $composer\54;
                        RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
                        boolean bl60 = false;
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\55, (int)-792990123, (String)"C155@6963L27,155@6942L185,160@7267L10,162@7399L11,158@7152L292:DuasScreen.kt#2thlc2");
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\55, (int)667156531, (String)"CC(remember):DuasScreen.kt#9igjgp");
                        TextStyle textStyle = $composer\55;
                        boolean bl61 = false;
                        boolean bl62 = false;
                        Object object18 = $this$cache\56.rememberedValue();
                        boolean bl63 = false;
                        if (object18 == Composer.Companion.getEmpty()) {
                            boolean bl64 = false;
                            Function0 function05 = () -> DuasScreenKt.DuasScreen$lambda$77$lambda$32$lambda$28$lambda$27$lambda$26(selectedCategory$delegate);
                            $this$cache\56.updateRememberedValue((Object)function05);
                            object15 = function05;
                        } else {
                            object15 = object18;
                        }
                        Object object19 = (Function0)object15;
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\55);
                        IconButtonKt.IconButton((Function0)object19, null, (boolean)false, null, null, ComposableSingletons$DuasScreenKt.INSTANCE.getLambda$-598860459$app(), (Composer)$composer\55, (int)196614, (int)30);
                        String string = DuasScreenKt.DuasScreen$lambda$6((MutableState<String>)selectedCategory$delegate);
                        if (string == null) {
                            string = "";
                        }
                        object19 = string;
                        textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\55, MaterialTheme.$stable).getTitleMedium();
                        FontWeight fontWeight = FontWeight.Companion.getBold();
                        long l3 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\55, MaterialTheme.$stable).getPrimary-0d7_KjU();
                        TextKt.Text--4IGK_g((String)object19, null, (long)l3, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\55, (int)196608, (int)0, (int)65498);
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\55);
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\54);
                        $composer\48.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\48);
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\48);
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\48);
                        Modifier modifier8 = TestTagKt.testTag((Modifier)ColumnScope.weight$default((ColumnScope)columnScope2, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (String)"duas_list_scroll");
                        LazyListState lazyListState = null;
                        int n20 = 16;
                        boolean bl65 = false;
                        PaddingValues paddingValues = PaddingKt.PaddingValues-0680j_4((float)Dp.constructor-impl((float)n20));
                        boolean bl66 = false;
                        int n21 = 16;
                        boolean $i$f$getDp\60\1732 = false;
                        Arrangement.Vertical vertical6 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n21));
                        Alignment.Horizontal horizontal6 = null;
                        FlingBehavior flingBehavior = null;
                        boolean bl67 = false;
                        ComposerKt.sourceInformationMarkerStart((Composer)$composer\46, (int)-520742905, (String)"CC(remember):DuasScreen.kt#9igjgp");
                        void $i$f$getDp\60\1732 = $composer\46;
                        boolean bl68 = $composer.changedInstance((Object)list3) | $composer.changed((Object)lang$delegate) | $composer.changedInstance((Object)viewModel);
                        boolean bl69 = false;
                        Object object20 = $this$cache\61.rememberedValue();
                        boolean bl70 = false;
                        if (bl68 || object20 == Composer.Companion.getEmpty()) {
                            boolean bl71 = bl67;
                            FlingBehavior flingBehavior3 = flingBehavior;
                            Alignment.Horizontal horizontal7 = horizontal6;
                            Arrangement.Vertical vertical7 = vertical6;
                            boolean bl72 = bl66;
                            PaddingValues paddingValues3 = paddingValues;
                            LazyListState lazyListState3 = lazyListState;
                            Modifier modifier9 = modifier8;
                            boolean bl73 = false;
                            Function1 function1 = arg_0 -> DuasScreenKt.DuasScreen$lambda$77$lambda$32$lambda$31$lambda$30(list3, viewModel, lang$delegate, arg_0);
                            modifier8 = modifier9;
                            lazyListState = lazyListState3;
                            paddingValues = paddingValues3;
                            bl66 = bl72;
                            vertical6 = vertical7;
                            horizontal6 = horizontal7;
                            flingBehavior = flingBehavior3;
                            bl67 = bl71;
                            Function1 function13 = function1;
                            $this$cache\61.updateRememberedValue((Object)function13);
                            object14 = function13;
                        } else {
                            object14 = object20;
                        }
                        Function1 function1 = (Function1)object14;
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\46);
                        LazyDslKt.LazyColumn((Modifier)modifier8, lazyListState, (PaddingValues)paddingValues, (boolean)bl66, (Arrangement.Vertical)vertical6, horizontal6, flingBehavior, (boolean)bl67, (Function1)function1, (Composer)$composer\46, (int)24960, (int)234);
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\46);
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\45);
                        $composer\39.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\39);
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\39);
                        ComposerKt.sourceInformationMarkerEnd((Composer)$composer\39);
                        $composer\21.endReplaceGroup();
                    }
                    $composer\21.endReplaceGroup();
                } else {
                    Object object21;
                    void $this$cache\78;
                    Object object22;
                    void $this$cache\73;
                    Object object23;
                    void $this$cache\70;
                    List list;
                    Object object24;
                    Object[] objectArray;
                    Object object25;
                    MutableState mutableState4;
                    $composer\21.startReplaceGroup(1464466883);
                    ComposerKt.sourceInformation((Composer)$composer\21, (String)"273@13699L31,274@13768L33,286@14246L30,287@14308L160,298@14823L9003,291@14482L9344");
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\21, (int)-91314370, (String)"CC(remember):DuasScreen.kt#9igjgp");
                    void vertical4 = $composer\21;
                    boolean invalid\652 = false;
                    boolean bl74 = false;
                    Object object26 = mutableState4.rememberedValue();
                    boolean bl75 = false;
                    if (object26 == Composer.Companion.getEmpty()) {
                        boolean bl76 = false;
                        MutableState mutableState5 = SnapshotStateKt.mutableStateOf$default((Object)"", null, (int)2, null);
                        mutableState4.updateRememberedValue((Object)mutableState5);
                        object25 = mutableState5;
                    } else {
                        object25 = object26;
                    }
                    MutableState mutableState6 = (MutableState)object25;
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\21);
                    MutableState mutableState7 = mutableState6;
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\21, (int)-91312160, (String)"CC(remember):DuasScreen.kt#9igjgp");
                    void invalid\652 = $composer\21;
                    boolean invalid\682 = false;
                    boolean $i$f$cache\67\2762 = false;
                    Object object27 = objectArray.rememberedValue();
                    boolean bl77 = false;
                    if (object27 == Composer.Companion.getEmpty()) {
                        boolean bl78 = false;
                        MutableState mutableState8 = SnapshotStateKt.mutableStateOf$default((Object)"33", null, (int)2, null);
                        objectArray.updateRememberedValue((Object)mutableState8);
                        object24 = mutableState8;
                    } else {
                        object24 = object27;
                    }
                    mutableState4 = (MutableState)object24;
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\21);
                    MutableState mutableState9 = mutableState4;
                    if (DuasScreenKt.DuasScreen$lambda$1((State<? extends List<Tasbih>>)tasbihs$delegate).isEmpty()) {
                        objectArray = new Tasbih[]{new Tasbih(-1, "SubhanAllah", 0, 33, 0L, 16, null), new Tasbih(-2, "Alhamdulillah", 0, 33, 0L, 16, null), new Tasbih(-3, "Allahu Akbar", 0, 34, 0L, 16, null)};
                        list = CollectionsKt.listOf((Object[])objectArray);
                    } else {
                        list = DuasScreenKt.DuasScreen$lambda$1((State<? extends List<Tasbih>>)tasbihs$delegate);
                    }
                    List list4 = list;
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\21, (int)-91296867, (String)"CC(remember):DuasScreen.kt#9igjgp");
                    void $i$f$cache\67\2762 = $composer\21;
                    boolean bl79 = false;
                    boolean $i$f$cache\70\2882 = false;
                    Object object28 = $this$cache\70.rememberedValue();
                    boolean bl80 = false;
                    if (object28 == Composer.Companion.getEmpty()) {
                        boolean bl81 = false;
                        MutableState mutableState10 = SnapshotStateKt.mutableStateOf$default((Object)0, null, (int)2, null);
                        $this$cache\70.updateRememberedValue((Object)mutableState10);
                        object23 = mutableState10;
                    } else {
                        object23 = object28;
                    }
                    MutableState invalid\682 = (MutableState)object23;
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\21);
                    MutableState mutableState11 = invalid\682;
                    int n22 = DuasScreenKt.DuasScreen$lambda$77$lambda$40((MutableState<Integer>)mutableState11);
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\21, (int)-91294753, (String)"CC(remember):DuasScreen.kt#9igjgp");
                    void $i$f$cache\70\2882 = $composer\21;
                    boolean bl82 = $composer\21.changed((Object)list4) | $composer\21.changed(n22);
                    boolean bl83 = false;
                    Object object29 = $this$cache\73.rememberedValue();
                    boolean bl84 = false;
                    if (bl82 || object29 == Composer.Companion.getEmpty()) {
                        boolean bl85 = false;
                        Tasbih tasbih = DuasScreenKt.DuasScreen$lambda$77$lambda$40((MutableState<Integer>)mutableState11) < list4.size() ? (Tasbih)list4.get(DuasScreenKt.DuasScreen$lambda$77$lambda$40((MutableState<Integer>)mutableState11)) : (Tasbih)CollectionsKt.first((List)list4);
                        $this$cache\73.updateRememberedValue((Object)tasbih);
                        object22 = tasbih;
                    } else {
                        object22 = object29;
                    }
                    Tasbih tasbih = (Tasbih)object22;
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\21);
                    Tasbih tasbih2 = tasbih;
                    Modifier modifier10 = TestTagKt.testTag((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"tasbih_counter_scroll");
                    int n23 = 16;
                    boolean bl86 = false;
                    tasbih = PaddingKt.PaddingValues-0680j_4((float)Dp.constructor-impl((float)n23));
                    Alignment.Horizontal horizontal8 = Alignment.Companion.getCenterHorizontally();
                    int n24 = 16;
                    boolean $i$f$getDp\77\2992 = false;
                    Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n24));
                    Modifier modifier11 = modifier10;
                    LazyListState lazyListState = null;
                    Tasbih tasbih3 = tasbih;
                    boolean bl87 = false;
                    Arrangement.Vertical vertical8 = (Arrangement.Vertical)horizontalOrVertical;
                    Alignment.Horizontal horizontal9 = horizontal8;
                    FlingBehavior flingBehavior = null;
                    boolean bl88 = false;
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\21, (int)-91269430, (String)"CC(remember):DuasScreen.kt#9igjgp");
                    void $i$f$getDp\77\2992 = $composer\21;
                    boolean bl89 = $composer.changed((Object)lang$delegate) | $composer.changedInstance((Object)list4) | $composer.changed((Object)performVibrate) | $composer.changedInstance((Object)viewModel) | $composer.changed((Object)tasbih2);
                    boolean bl90 = false;
                    Object object30 = $this$cache\78.rememberedValue();
                    boolean bl91 = false;
                    if (bl89 || object30 == Composer.Companion.getEmpty()) {
                        boolean bl92 = bl88;
                        FlingBehavior flingBehavior4 = flingBehavior;
                        Alignment.Horizontal horizontal10 = horizontal9;
                        Arrangement.Vertical vertical9 = vertical8;
                        boolean bl93 = bl87;
                        Tasbih tasbih4 = tasbih3;
                        LazyListState lazyListState4 = lazyListState;
                        Modifier modifier12 = modifier11;
                        boolean bl94 = false;
                        Function1 function1 = arg_0 -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75(lang$delegate, mutableState11, list4, performVibrate, viewModel, tasbih2, mutableState7, mutableState9, arg_0);
                        modifier11 = modifier12;
                        lazyListState = lazyListState4;
                        tasbih3 = tasbih4;
                        bl87 = bl93;
                        vertical8 = vertical9;
                        horizontal9 = horizontal10;
                        flingBehavior = flingBehavior4;
                        bl88 = bl92;
                        Function1 function14 = function1;
                        $this$cache\78.updateRememberedValue((Object)function14);
                        object21 = function14;
                    } else {
                        object21 = object30;
                    }
                    Function1 function1 = (Function1)object21;
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\21);
                    LazyDslKt.LazyColumn((Modifier)modifier11, lazyListState, (PaddingValues)tasbih3, (boolean)bl87, (Arrangement.Vertical)vertical8, (Alignment.Horizontal)horizontal9, flingBehavior, (boolean)bl88, (Function1)function1, (Composer)$composer\21, (int)221574, (int)202);
                    $composer\21.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\21);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\20);
                $composer\14.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\14);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\14);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\14);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
            if (scopeUpdateScope == null) break block58;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DuasScreenKt.DuasScreen$lambda$78(viewModel, modifier, $changed, n, arg_0, arg_1));
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final String DuasScreen$lambda$0(State<String> $lang$delegate) {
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
    private static final List<Tasbih> DuasScreen$lambda$1(State<? extends List<Tasbih>> $tasbihs$delegate) {
        void $this$getValue\1;
        State<? extends List<Tasbih>> state = $tasbihs$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (List)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final int DuasScreen$lambda$3(MutableState<Integer> $activeSubTab$delegate) {
        void $this$getValue\1;
        State state = (State)$activeSubTab$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return ((Number)$this$getValue\1.getValue()).intValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DuasScreen$lambda$4(MutableState<Integer> $activeSubTab$delegate, int n) {
        void $this$setValue\1;
        MutableState<Integer> mutableState = $activeSubTab$delegate;
        Object var3_3 = null;
        Object var4_4 = null;
        Integer n2 = n;
        boolean bl = false;
        $this$setValue\1.setValue((Object)n2);
    }

    /*
     * WARNING - void declaration
     */
    private static final String DuasScreen$lambda$6(MutableState<String> $selectedCategory$delegate) {
        void $this$getValue\1;
        State state = (State)$selectedCategory$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (String)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DuasScreen$lambda$7(MutableState<String> $selectedCategory$delegate, String string) {
        void $this$setValue\1;
        MutableState<String> mutableState = $selectedCategory$delegate;
        Object var3_3 = null;
        Object var4_4 = null;
        String string2 = string;
        boolean bl = false;
        $this$setValue\1.setValue((Object)string2);
    }

    private static final Unit DuasScreen$lambda$10$lambda$9(Vibrator $vibrator) {
        try {
            if ($vibrator != null && $vibrator.hasVibrator()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    $vibrator.vibrate(VibrationEffect.createOneShot((long)50L, (int)-1));
                } else {
                    $vibrator.vibrate(50L);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return Unit.INSTANCE;
    }

    private static final Unit DuasScreen$lambda$77$lambda$17$lambda$12$lambda$11(MutableState $activeSubTab$delegate) {
        DuasScreenKt.DuasScreen$lambda$4((MutableState<Integer>)$activeSubTab$delegate, 0);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit DuasScreen$lambda$77$lambda$17$lambda$13(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C78@2981L73:DuasScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1467036573, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:78)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("duas", DuasScreenKt.DuasScreen$lambda$0((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)196608, (int)0, (int)131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit DuasScreen$lambda$77$lambda$17$lambda$15$lambda$14(MutableState $activeSubTab$delegate) {
        DuasScreenKt.DuasScreen$lambda$4((MutableState<Integer>)$activeSubTab$delegate, 1);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit DuasScreen$lambda$77$lambda$17$lambda$16(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C84@3291L75:DuasScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)520818836, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:84)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("tasbih", DuasScreenKt.DuasScreen$lambda$0((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)196608, (int)0, (int)131038);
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
    private static final Unit DuasScreen$lambda$77$lambda$17(MutableState $activeSubTab$delegate, State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C77@2934L20,78@2979L77,75@2857L297,83@3244L20,84@3289L79,81@3167L300:DuasScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\4;
            Object object2;
            Function0 function0;
            boolean bl;
            Composer composer;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)412060343, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous> (DuasScreen.kt:75)");
            }
            boolean bl2 = DuasScreenKt.DuasScreen$lambda$3((MutableState<Integer>)$activeSubTab$delegate) == 0;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)853001323, (String)"CC(remember):DuasScreen.kt#9igjgp");
            Composer composer2 = $composer;
            boolean bl3 = false;
            boolean bl4 = false;
            Object object3 = composer.rememberedValue();
            boolean bl5 = false;
            if (object3 == Composer.Companion.getEmpty()) {
                bl = bl2;
                boolean bl6 = false;
                function0 = () -> DuasScreenKt.DuasScreen$lambda$77$lambda$17$lambda$12$lambda$11($activeSubTab$delegate);
                bl2 = bl;
                Function0 function02 = function0;
                composer.updateRememberedValue((Object)function02);
                object2 = function02;
            } else {
                object2 = object3;
            }
            Function0 function03 = (Function0)object2;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            TabKt.Tab-wqdebIU((boolean)bl2, (Function0)function03, null, (boolean)false, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1467036573, (boolean)true, (arg_0, arg_1) -> DuasScreenKt.DuasScreen$lambda$77$lambda$17$lambda$13($lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), ComposableSingletons$DuasScreenKt.INSTANCE.getLambda$-717239364$app(), (long)0L, (long)0L, null, (Composer)$composer, (int)221232, (int)460);
            boolean bl7 = DuasScreenKt.DuasScreen$lambda$3((MutableState<Integer>)$activeSubTab$delegate) == 1;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)853011243, (String)"CC(remember):DuasScreen.kt#9igjgp");
            composer = $composer;
            boolean bl8 = false;
            boolean bl9 = false;
            Object object4 = $this$cache\4.rememberedValue();
            boolean bl10 = false;
            if (object4 == Composer.Companion.getEmpty()) {
                bl = bl7;
                boolean bl11 = false;
                function0 = () -> DuasScreenKt.DuasScreen$lambda$77$lambda$17$lambda$15$lambda$14($activeSubTab$delegate);
                bl7 = bl;
                Function0 function04 = function0;
                $this$cache\4.updateRememberedValue((Object)function04);
                object = function04;
            } else {
                object = object4;
            }
            function03 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            TabKt.Tab-wqdebIU((boolean)bl7, (Function0)function03, null, (boolean)false, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)520818836, (boolean)true, (arg_0, arg_1) -> DuasScreenKt.DuasScreen$lambda$77$lambda$17$lambda$16($lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), ComposableSingletons$DuasScreenKt.INSTANCE.getLambda$1670651123$app(), (long)0L, (long)0L, null, (Composer)$composer, (int)221232, (int)460);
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
    private static final Unit DuasScreen$lambda$77$lambda$23$lambda$22(List $categories, MutableState $selectedCategory$delegate, LazyListScope $this$LazyColumn) {
        void $this$items_u24default\1;
        Intrinsics.checkNotNullParameter((Object)$this$LazyColumn, (String)"$this$LazyColumn");
        LazyListScope lazyListScope = $this$LazyColumn;
        List list = $categories;
        Object key\1 = null;
        Function1 function1 = DuasScreen$lambda$77$lambda$23$lambda$22$$inlined$items$default$1.INSTANCE;
        boolean bl = false;
        $this$items_u24default\1.items(list.size(), null, (Function1)new Function1<Integer, Object>(function1, list){
            final /* synthetic */ Function1 $contentType;
            final /* synthetic */ List $items;
            {
                this.$contentType = $contentType;
                this.$items = $items;
                super(1);
            }

            @Nullable
            public final Object invoke(int index) {
                return this.$contentType.invoke(this.$items.get(index));
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)-632812321, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>(list, $selectedCategory$delegate){
            final /* synthetic */ List $items;
            final /* synthetic */ MutableState $selectedCategory$delegate$inlined;
            {
                this.$items = $items;
                this.$selectedCategory$delegate$inlined = mutableState;
                super(4);
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            public final void invoke(@NotNull LazyItemScope $this$items, int it, @Nullable Composer $composer, int $changed) {
                ComposerKt.sourceInformation((Composer)$composer, (String)"C152@7074L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 0x93) != 146 || !$composer.getSkipping()) {
                    Object object;
                    void $this$cache\2;
                    void $changed\1;
                    void cat\1;
                    void $composer\1;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)-632812321, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                    }
                    int n = 0xE & $dirty;
                    Composer composer = $composer;
                    String string = (String)this.$items.get(it);
                    LazyItemScope lazyItemScope = $this$items;
                    boolean bl = false;
                    $composer\1.startReplaceGroup(-54914321);
                    ComposerKt.sourceInformation((Composer)$composer\1, (String)"C*106@4281L26,108@4464L11,108@4422L62,109@4539L38,110@4604L1691,102@4079L2216:DuasScreen.kt#2thlc2");
                    Modifier modifier = TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)("dua_cat_" + (String)cat\1));
                    boolean bl2 = false;
                    String string2 = null;
                    Role role = null;
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\1, (int)1937895494, (String)"CC(remember):DuasScreen.kt#9igjgp");
                    void var11_11 = $composer\1;
                    boolean bl3 = ($changed\1 & 0x70 ^ 0x30) > 32 && $composer\1.changed((Object)cat\1) || ($changed\1 & 0x30) == 32;
                    boolean bl4 = false;
                    Object object2 = $this$cache\2.rememberedValue();
                    boolean bl5 = false;
                    if (bl3 || object2 == Composer.Companion.getEmpty()) {
                        Role role2 = role;
                        String string3 = string2;
                        boolean bl6 = bl2;
                        Modifier modifier2 = modifier;
                        boolean bl7 = false;
                        Function0 function0 = (Function0)new Function0<Unit>((String)cat\1, (MutableState<String>)this.$selectedCategory$delegate$inlined){
                            final /* synthetic */ String $cat;
                            final /* synthetic */ MutableState<String> $selectedCategory$delegate;
                            {
                                this.$cat = $cat;
                                this.$selectedCategory$delegate = $selectedCategory$delegate;
                            }

                            public final void invoke() {
                                DuasScreenKt.access$DuasScreen$lambda$7(this.$selectedCategory$delegate, this.$cat);
                            }
                        };
                        modifier = modifier2;
                        bl2 = bl6;
                        string2 = string3;
                        role = role2;
                        Function0 function02 = function0;
                        $this$cache\2.updateRememberedValue((Object)function02);
                        object = function02;
                    } else {
                        object = object2;
                    }
                    Function0 function0 = (Function0)object;
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\1);
                    int n2 = 16;
                    boolean bl8 = false;
                    boolean bl9 = true;
                    boolean bl10 = false;
                    CardKt.Card((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier, (boolean)bl2, string2, role, (Function0)function0, (int)7, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n2))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\1, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, (Composer)$composer\1, CardDefaults.$stable << 12, 14), (CardElevation)CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl((float)((float)bl9)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (Composer)$composer\1, 6 | CardDefaults.$stable << 18, 62), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-855753702, (boolean)true, (Object)new Function3<ColumnScope, Composer, Integer, Unit>((String)cat\1){
                        final /* synthetic */ String $cat;
                        {
                            this.$cat = $cat;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        @Composable
                        @ComposableTarget(applier="androidx.compose.ui.UiComposable")
                        public final void invoke(ColumnScope $this$Card, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
                            ComposerKt.sourceInformation((Composer)$composer, (String)"C111@4634L1635:DuasScreen.kt#2thlc2");
                            if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
                                void $composer\18;
                                void $changed\13;
                                void $changed\12;
                                void $changed\11;
                                void verticalAlignment\11;
                                void horizontalArrangement\11;
                                void $composer\11;
                                void $composer\9;
                                void $changed\4;
                                void $changed\3;
                                void modifier\2;
                                void verticalAlignment\2;
                                void horizontalArrangement\2;
                                void $composer\2;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart((int)-855753702, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:111)");
                                }
                                int $this$dp\22 = 20;
                                boolean $i$f$getDp\1\1162 = false;
                                Modifier $this$dp\22 = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)$this$dp\22));
                                Arrangement.Horizontal $i$f$getDp\1\1162 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                                Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
                                String string = this.$cat;
                                Composer composer = $composer;
                                int n = 438;
                                boolean bl = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\2, (Alignment.Vertical)verticalAlignment\2, (Composer)$composer\2, (int)(0xE & n >> 3 | 0x70 & n >> 3));
                                int n2 = 0x70 & n << 3;
                                boolean bl2 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                                int n3 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\2, (int)0);
                                CompositionLocalMap compositionLocalMap = $composer\2.getCurrentCompositionLocalMap();
                                Modifier modifier = ComposedModifierKt.materializeModifier((Composer)$composer\2, (Modifier)modifier\2);
                                Function0 function0 = ComposeUiNode.Companion.getConstructor();
                                int n4 = 6 | 0x380 & $changed\3 << 6;
                                boolean bl3 = false;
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
                                boolean bl4 = false;
                                Updater.set-impl((Composer)composer2, (Object)measurePolicy, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl((Composer)composer2, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 function2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                boolean bl5 = false;
                                Composer composer3 = composer2;
                                boolean bl6 = false;
                                if (composer3.getInserting() || !Intrinsics.areEqual((Object)composer3.rememberedValue(), (Object)n3)) {
                                    composer3.updateRememberedValue((Object)n3);
                                    composer2.apply((Object)n3, function2);
                                }
                                Updater.set-impl((Composer)composer2, (Object)modifier, (Function2)ComposeUiNode.Companion.getSetModifier());
                                int n5 = 0xE & $changed\4 >> 6;
                                void $composer\8 = $composer\2;
                                boolean bl7 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
                                int n6 = 6 | 0x70 & n >> 6;
                                void var30_32 = $composer\8;
                                RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
                                boolean bl8 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-1778832565, (String)"C118@5021L926,137@6186L11,134@5980L259:DuasScreen.kt#2thlc2");
                                Alignment.Vertical vertical2 = Alignment.Companion.getCenterVertically();
                                int n7 = 16;
                                boolean $i$f$getDp\10\1222 = false;
                                Arrangement.Horizontal $i$f$getDp\10\1222 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n7));
                                Alignment.Vertical vertical3 = vertical2;
                                void var37_41 = $composer\9;
                                int n8 = 432;
                                boolean bl9 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\11, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                                Modifier modifier2 = (Modifier)Modifier.Companion;
                                MeasurePolicy measurePolicy2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\11, (Alignment.Vertical)verticalAlignment\11, (Composer)$composer\11, (int)(0xE & $changed\11 >> 3 | 0x70 & $changed\11 >> 3));
                                int n9 = 0x70 & $changed\11 << 3;
                                boolean bl10 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\11, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                                int n10 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\11, (int)0);
                                CompositionLocalMap compositionLocalMap2 = $composer\11.getCurrentCompositionLocalMap();
                                Modifier modifier3 = ComposedModifierKt.materializeModifier((Composer)$composer\11, (Modifier)modifier2);
                                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                                int n11 = 6 | 0x380 & $changed\12 << 6;
                                boolean bl11 = false;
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
                                boolean bl12 = false;
                                Updater.set-impl((Composer)composer4, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                boolean bl13 = false;
                                Composer composer5 = composer4;
                                boolean bl14 = false;
                                if (composer5.getInserting() || !Intrinsics.areEqual((Object)composer5.rememberedValue(), (Object)n10)) {
                                    composer5.updateRememberedValue((Object)n10);
                                    composer4.apply((Object)n10, function22);
                                }
                                Updater.set-impl((Composer)composer4, (Object)modifier3, (Function2)ComposeUiNode.Companion.getSetModifier());
                                int n12 = 0xE & $changed\13 >> 6;
                                void $composer\17 = $composer\11;
                                boolean bl15 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\17, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
                                int n13 = 6 | 0x70 & $changed\11 >> 6;
                                void var59_63 = $composer\17;
                                RowScope rowScope2 = (RowScope)RowScopeInstance.INSTANCE;
                                boolean bl16 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\18, (int)-960011122, (String)"C125@5484L11,122@5270L271,129@5698L10,131@5854L11,127@5578L335:DuasScreen.kt#2thlc2");
                                IconKt.Icon-ww6aTOc((ImageVector)FolderKt.getFolder((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Folder", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\18, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Composer)$composer\18, (int)48, (int)4);
                                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\18, MaterialTheme.$stable).getTitleMedium();
                                FontWeight fontWeight = FontWeight.Companion.getBold();
                                long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\18, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                                TextKt.Text--4IGK_g((String)string, null, (long)l, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\18, (int)196608, (int)0, (int)65498);
                                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\18);
                                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\17);
                                $composer\11.endNode();
                                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
                                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
                                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
                                IconKt.Icon-ww6aTOc((ImageVector)ChevronRightKt.getChevronRight((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Open", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Composer)$composer\9, (int)48, (int)4);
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
                        }
                    }, (Composer)$composer\1, (int)54)), (Composer)$composer\1, (int)196608, (int)16);
                    $composer\1.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    $composer.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    private static final Unit DuasScreen$lambda$77$lambda$32$lambda$28$lambda$27$lambda$26(MutableState $selectedCategory$delegate) {
        DuasScreenKt.DuasScreen$lambda$7((MutableState<String>)$selectedCategory$delegate, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DuasScreen$lambda$77$lambda$32$lambda$31$lambda$30(List $filteredDuas, IslamicViewModel $viewModel, State $lang$delegate, LazyListScope $this$LazyColumn) {
        void $this$items_u24default\1;
        Intrinsics.checkNotNullParameter((Object)$this$LazyColumn, (String)"$this$LazyColumn");
        LazyListScope lazyListScope = $this$LazyColumn;
        List list = $filteredDuas;
        Object key\1 = null;
        Function1 function1 = DuasScreen$lambda$77$lambda$32$lambda$31$lambda$30$$inlined$items$default$1.INSTANCE;
        boolean bl = false;
        $this$items_u24default\1.items(list.size(), null, (Function1)new Function1<Integer, Object>(function1, list){
            final /* synthetic */ Function1 $contentType;
            final /* synthetic */ List $items;
            {
                this.$contentType = $contentType;
                this.$items = $items;
                super(1);
            }

            @Nullable
            public final Object invoke(int index) {
                return this.$contentType.invoke(this.$items.get(index));
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)-632812321, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>(list, $viewModel, $lang$delegate){
            final /* synthetic */ List $items;
            final /* synthetic */ IslamicViewModel $viewModel$inlined;
            final /* synthetic */ State $lang$delegate$inlined;
            {
                this.$items = $items;
                this.$viewModel$inlined = islamicViewModel;
                this.$lang$delegate$inlined = state;
                super(4);
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            public final void invoke(@NotNull LazyItemScope $this$items, int it, @Nullable Composer $composer, int $changed) {
                ComposerKt.sourceInformation((Composer)$composer, (String)"C152@7074L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 0x93) != 146 || !$composer.getSkipping()) {
                    void dua\1;
                    void $composer\1;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)-632812321, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                    }
                    int n = 0xE & $dirty;
                    Composer composer = $composer;
                    Dua dua = (Dua)this.$items.get(it);
                    LazyItemScope lazyItemScope = $this$items;
                    boolean bl = false;
                    $composer\1.startReplaceGroup(742876705);
                    ComposerKt.sourceInformation((Composer)$composer\1, (String)"C*179@8225L11,179@8183L62,180@8304L38,181@8373L5159,174@7884L5648:DuasScreen.kt#2thlc2");
                    int n2 = 20;
                    boolean bl2 = false;
                    boolean bl3 = true;
                    boolean bl4 = false;
                    CardKt.Card((Modifier)TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)("dua_item_" + dua\1.getId())), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n2))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\1, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, (Composer)$composer\1, CardDefaults.$stable << 12, 14), (CardElevation)CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl((float)((float)bl3)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (Composer)$composer\1, 6 | CardDefaults.$stable << 18, 62), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)389604324, (boolean)true, (Object)new Function3<ColumnScope, Composer, Integer, Unit>((Dua)dua\1, this.$viewModel$inlined, (State<String>)this.$lang$delegate$inlined){
                        final /* synthetic */ Dua $dua;
                        final /* synthetic */ IslamicViewModel $viewModel;
                        final /* synthetic */ State<String> $lang$delegate;
                        {
                            this.$dua = $dua;
                            this.$viewModel = $viewModel;
                            this.$lang$delegate = $lang$delegate;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        @Composable
                        @ComposableTarget(applier="androidx.compose.ui.UiComposable")
                        public final void invoke(ColumnScope $this$Card, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
                            ComposerKt.sourceInformation((Composer)$composer, (String)"C182@8407L5095:DuasScreen.kt#2thlc2");
                            if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
                                Object object;
                                void $this$cache\18;
                                void $composer\17;
                                int n;
                                Function0 function0;
                                int n2;
                                void modifier\10;
                                void $changed\1322;
                                Modifier modifier;
                                void horizontalArrangement\10;
                                void $composer\1122;
                                void $composer\9;
                                void $changed\4;
                                void $changed\3;
                                void modifier\2;
                                void $composer\2;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart((int)389604324, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:182)");
                                }
                                int $this$dp\22 = 16;
                                boolean bl = false;
                                Modifier $this$dp\22 = PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)$this$dp\22));
                                Dua dua = this.$dua;
                                IslamicViewModel islamicViewModel = this.$viewModel;
                                State<String> state = this.$lang$delegate;
                                Composer composer = $composer;
                                int n3 = 6;
                                boolean bl2 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                                Arrangement.Vertical vertical = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontal = Alignment.Companion.getStart();
                                MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical, (Alignment.Horizontal)horizontal, (Composer)$composer\2, (int)(0xE & n3 >> 3 | 0x70 & n3 >> 3));
                                int n4 = 0x70 & n3 << 3;
                                boolean bl3 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                                int n5 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\2, (int)0);
                                CompositionLocalMap compositionLocalMap = $composer\2.getCurrentCompositionLocalMap();
                                Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)$composer\2, (Modifier)modifier\2);
                                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                                int n6 = 6 | 0x380 & $changed\3 << 6;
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
                                if (composer3.getInserting() || !Intrinsics.areEqual((Object)composer3.rememberedValue(), (Object)n5)) {
                                    composer3.updateRememberedValue((Object)n5);
                                    composer2.apply((Object)n5, function2);
                                }
                                Updater.set-impl((Composer)composer2, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
                                int n7 = 0xE & $changed\4 >> 6;
                                void $composer\8 = $composer\2;
                                boolean bl8 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
                                int n8 = 6 | 0x70 & n3 >> 6;
                                void var32_34 = $composer\8;
                                ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
                                boolean bl9 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-1900584267, (String)"C183@8488L1804,212@10330L41,217@10591L10,215@10460L506,226@11172L11,224@11004L253,232@11479L10,233@11564L11,230@11347L336,237@11721L40,242@11983L10,243@12068L11,240@11851L406:DuasScreen.kt#2thlc2");
                                Modifier modifier3 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                                Arrangement.Horizontal horizontal2 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                                Alignment.Vertical vertical2 = Alignment.Companion.getCenterVertically();
                                void var38_57 = $composer\9;
                                int n9 = 438;
                                boolean bl10 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\1122, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicy2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\10, (Alignment.Vertical)modifier, (Composer)$composer\1122, (int)(0xE & $changed\1322 >> 3 | 0x70 & $changed\1322 >> 3));
                                int n10 = 0x70 & $changed\1322 << 3;
                                boolean bl11 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\1122, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                                int n11 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\1122, (int)0);
                                CompositionLocalMap compositionLocalMap2 = $composer\1122.getCurrentCompositionLocalMap();
                                Modifier modifier4 = ComposedModifierKt.materializeModifier((Composer)$composer\1122, (Modifier)modifier\10);
                                Function0 function03 = ComposeUiNode.Companion.getConstructor();
                                int n12 = 6 | 0x380 & n2 << 6;
                                boolean bl12 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\1122, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!($composer\1122.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer\1122.startReusableNode();
                                if ($composer\1122.getInserting()) {
                                    $composer\1122.createNode(function0);
                                } else {
                                    $composer\1122.useNode();
                                }
                                Composer composer4 = Updater.constructor-impl((Composer)$composer\1122);
                                boolean bl13 = false;
                                Updater.set-impl((Composer)composer4, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                boolean bl14 = false;
                                Composer composer5 = composer4;
                                boolean bl15 = false;
                                if (composer5.getInserting() || !Intrinsics.areEqual((Object)composer5.rememberedValue(), (Object)n11)) {
                                    composer5.updateRememberedValue((Object)n11);
                                    composer4.apply((Object)n11, function22);
                                }
                                Updater.set-impl((Composer)composer4, (Object)modifier4, (Function2)ComposeUiNode.Companion.getSetModifier());
                                int n13 = 0xE & n >> 6;
                                void $composer\16 = $composer\1122;
                                boolean bl16 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
                                int n14 = 6 | 0x70 & $changed\1322 >> 6;
                                void var60_83 = $composer\16;
                                RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
                                boolean bl17 = false;
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\17, (int)1632381745, (String)"C191@9120L10,192@9210L11,188@8826L445,196@9397L458,196@9376L878:DuasScreen.kt#2thlc2");
                                String string = Intrinsics.areEqual((Object)DuasScreenKt.access$DuasScreen$lambda$0(state), (Object)"ar") ? dua.getTitleArabic() : (Intrinsics.areEqual((Object)DuasScreenKt.access$DuasScreen$lambda$0(state), (Object)"am") ? dua.getTitleAmharic() : dua.getTitleEnglish());
                                FontWeight fontWeight = FontWeight.Companion.getBold();
                                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\17, MaterialTheme.$stable).getTitleMedium();
                                long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\17, MaterialTheme.$stable).getPrimary-0d7_KjU();
                                TextKt.Text--4IGK_g((String)string, null, (long)l, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\17, (int)196608, (int)0, (int)65498);
                                ComposerKt.sourceInformationMarkerStart((Composer)$composer\17, (int)-1609893208, (String)"CC(remember):DuasScreen.kt#9igjgp");
                                fontWeight = $composer\17;
                                boolean bl18 = $composer\17.changedInstance((Object)((Object)islamicViewModel)) | $composer\17.changed((Object)dua);
                                boolean bl19 = false;
                                Object object2 = $this$cache\18.rememberedValue();
                                boolean bl20 = false;
                                if (bl18 || object2 == Composer.Companion.getEmpty()) {
                                    boolean bl21 = false;
                                    Function0 function04 = (Function0)new Function0<Unit>(islamicViewModel, dua){
                                        final /* synthetic */ IslamicViewModel $viewModel;
                                        final /* synthetic */ Dua $dua;
                                        {
                                            this.$viewModel = $viewModel;
                                            this.$dua = $dua;
                                        }

                                        public final void invoke() {
                                            this.$viewModel.speakVerse(new QuranVerse(0, "", "", "", this.$dua.getId(), this.$dua.getTextArabic(), this.$dua.getTextEnglish(), this.$dua.getTextAmharic()));
                                        }
                                    };
                                    $this$cache\18.updateRememberedValue((Object)function04);
                                    object = function04;
                                } else {
                                    object = object2;
                                }
                                string = (Function0)object;
                                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\17);
                                IconButtonKt.IconButton((Function0)string, null, (boolean)false, null, null, ComposableSingletons$DuasScreenKt.INSTANCE.getLambda$204544475$app(), (Composer)$composer\17, (int)196608, (int)30);
                                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\17);
                                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
                                $composer\1122.endNode();
                                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\1122);
                                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\1122);
                                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\1122);
                                int $this$dp\272 = 12;
                                boolean $i$f$getDp\21\2142 = false;
                                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)$this$dp\272)), (Composer)$composer\9, (int)6);
                                String $this$dp\272 = dua.getTextArabic();
                                TextStyle $i$f$getDp\21\2142 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer\9, MaterialTheme.$stable).getTitleMedium(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)TextDirection.Companion.getRtl-s_7X-co(), (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFEFFFF, null);
                                modifier = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                                int $composer\1122 = TextAlign.Companion.getRight-e0LSkKk();
                                FontWeight $changed\1322 = FontWeight.Companion.getBold();
                                long l2 = TextUnitKt.getSp((int)28);
                                TextKt.Text--4IGK_g((String)$this$dp\272, (Modifier)modifier, (long)0L, (long)0L, null, (FontWeight)$changed\1322, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)$composer\1122), (long)l2, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)$i$f$getDp\21\2142, (Composer)$composer\9, (int)196656, (int)6, (int)63964);
                                int $this$dp\282 = 12;
                                boolean $i$f$getDp\22\2272 = false;
                                DividerKt.HorizontalDivider-9IZ8Weo((Modifier)PaddingKt.padding-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)$this$dp\282), (int)1, null), (float)0.0f, (long)Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Composer)$composer\9, (int)6, (int)2);
                                String $this$dp\282 = dua.getTextEnglish();
                                TextStyle $i$f$getDp\22\2272 = MaterialTheme.INSTANCE.getTypography((Composer)$composer\9, MaterialTheme.$stable).getBodyMedium();
                                long l3 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                                long l4 = TextUnitKt.getSp((int)20);
                                TextKt.Text--4IGK_g((String)$this$dp\282, null, (long)l3, (long)0L, null, null, null, (long)0L, null, null, (long)l4, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)$i$f$getDp\22\2272, (Composer)$composer\9, (int)0, (int)6, (int)64506);
                                int $this$dp\292 = 8;
                                boolean $i$f$getDp\23\2392 = false;
                                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)$this$dp\292)), (Composer)$composer\9, (int)6);
                                String $this$dp\292 = dua.getTextAmharic();
                                TextStyle $i$f$getDp\23\2392 = MaterialTheme.INSTANCE.getTypography((Composer)$composer\9, MaterialTheme.$stable).getBodyMedium();
                                l3 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getPrimary-0d7_KjU();
                                $changed\1322 = FontWeight.Companion.getMedium();
                                l2 = TextUnitKt.getSp((int)20);
                                TextKt.Text--4IGK_g((String)$this$dp\292, null, (long)l3, (long)0L, null, (FontWeight)$changed\1322, null, (long)0L, null, null, (long)l2, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)$i$f$getDp\23\2392, (Composer)$composer\9, (int)196608, (int)6, (int)64474);
                                if (((CharSequence)dua.getBenefitEnglish()).length() > 0) {
                                    void $composer\34;
                                    void $changed\29;
                                    void $changed\28;
                                    void modifier\27;
                                    void $changed\27;
                                    void $composer\27;
                                    $composer\9.startReplaceGroup(-1896890184);
                                    ComposerKt.sourceInformation((Composer)$composer\9, (String)"249@12374L41,254@12744L11,250@12456L974");
                                    int n15 = 12;
                                    boolean bl22 = false;
                                    SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n15)), (Composer)$composer\9, (int)6);
                                    int n16 = 10;
                                    boolean bl23 = false;
                                    int $this$dp\302 = 12;
                                    boolean bl24 = false;
                                    Modifier $this$dp\302 = PaddingKt.padding-3ABfNKs((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n16)))), (long)Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getSecondaryContainer-0d7_KjU(), (float)0.3f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)$this$dp\302));
                                    void $composer\1122 = $composer\9;
                                    boolean $changed\1322 = false;
                                    boolean bl25 = false;
                                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\27, (int)733328855, (String)"CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                    Alignment alignment = Alignment.Companion.getTopStart();
                                    boolean bl26 = false;
                                    MeasurePolicy measurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)bl26);
                                    n2 = 0x70 & $changed\27 << 3;
                                    boolean bl27 = false;
                                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\27, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                                    int n17 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\27, (int)0);
                                    CompositionLocalMap compositionLocalMap3 = $composer\27.getCurrentCompositionLocalMap();
                                    Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\27, (Modifier)modifier\27);
                                    function0 = ComposeUiNode.Companion.getConstructor();
                                    n = 6 | 0x380 & $changed\28 << 6;
                                    boolean bl28 = false;
                                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\27, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!($composer\27.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer\27.startReusableNode();
                                    if ($composer\27.getInserting()) {
                                        void factory\29;
                                        $composer\27.createNode((Function0)factory\29);
                                    } else {
                                        $composer\27.useNode();
                                    }
                                    Composer composer6 = Updater.constructor-impl((Composer)$composer\27);
                                    boolean bl29 = false;
                                    Updater.set-impl((Composer)composer6, (Object)measurePolicy3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                                    Updater.set-impl((Composer)composer6, (Object)compositionLocalMap3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                    Function2 function23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                    boolean bl30 = false;
                                    Composer composer7 = composer6;
                                    boolean bl31 = false;
                                    if (composer7.getInserting() || !Intrinsics.areEqual((Object)composer7.rememberedValue(), (Object)n17)) {
                                        composer7.updateRememberedValue((Object)n17);
                                        composer6.apply((Object)n17, function23);
                                    }
                                    Updater.set-impl((Composer)composer6, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
                                    int n18 = 0xE & $changed\29 >> 6;
                                    void $composer\33 = $composer\27;
                                    boolean bl32 = false;
                                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\33, (int)-2146769399, (String)"C73@3429L9:Box.kt#2w3rfo");
                                    int n19 = 6 | 0x70 & $changed\27 >> 6;
                                    $composer\17 = $composer\33;
                                    BoxScope boxScope = (BoxScope)BoxScopeInstance.INSTANCE;
                                    boolean bl33 = false;
                                    ComposerKt.sourceInformationMarkerStart((Composer)$composer\34, (int)-2063002993, (String)"C259@13140L10,260@13232L11,257@12947L441:DuasScreen.kt#2thlc2");
                                    string = Intrinsics.areEqual((Object)DuasScreenKt.access$DuasScreen$lambda$0(state), (Object)"am") ? dua.getBenefitAmharic() : dua.getBenefitEnglish();
                                    fontWeight = MaterialTheme.INSTANCE.getTypography((Composer)$composer\34, MaterialTheme.$stable).getBodySmall();
                                    long l5 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\34, MaterialTheme.$stable).getOnSecondaryContainer-0d7_KjU();
                                    FontWeight fontWeight2 = FontWeight.Companion.getBold();
                                    TextKt.Text--4IGK_g((String)string, null, (long)l5, (long)0L, null, (FontWeight)fontWeight2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)fontWeight, (Composer)$composer\34, (int)196608, (int)0, (int)65498);
                                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\34);
                                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\33);
                                    $composer\27.endNode();
                                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\27);
                                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\27);
                                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer\27);
                                    $composer\9.endReplaceGroup();
                                } else {
                                    $composer\9.startReplaceGroup(-1909159736);
                                    $composer\9.endReplaceGroup();
                                }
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
                        }
                    }, (Composer)$composer\1, (int)54)), (Composer)$composer\1, (int)196608, (int)16);
                    $composer\1.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    $composer.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final String DuasScreen$lambda$77$lambda$34(MutableState<String> $customDhikrName$delegate) {
        void $this$getValue\1;
        State state = (State)$customDhikrName$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (String)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DuasScreen$lambda$77$lambda$35(MutableState<String> $customDhikrName$delegate, String string) {
        void $this$setValue\1;
        MutableState<String> mutableState = $customDhikrName$delegate;
        Object var3_3 = null;
        Object var4_4 = null;
        String string2 = string;
        boolean bl = false;
        $this$setValue\1.setValue((Object)string2);
    }

    /*
     * WARNING - void declaration
     */
    private static final String DuasScreen$lambda$77$lambda$37(MutableState<String> $customDhikrTarget$delegate) {
        void $this$getValue\1;
        State state = (State)$customDhikrTarget$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (String)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DuasScreen$lambda$77$lambda$38(MutableState<String> $customDhikrTarget$delegate, String string) {
        void $this$setValue\1;
        MutableState<String> mutableState = $customDhikrTarget$delegate;
        Object var3_3 = null;
        Object var4_4 = null;
        String string2 = string;
        boolean bl = false;
        $this$setValue\1.setValue((Object)string2);
    }

    /*
     * WARNING - void declaration
     */
    private static final int DuasScreen$lambda$77$lambda$40(MutableState<Integer> $selectedTasbihIndex$delegate) {
        void $this$getValue\1;
        State state = (State)$selectedTasbihIndex$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return ((Number)$this$getValue\1.getValue()).intValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DuasScreen$lambda$77$lambda$41(MutableState<Integer> $selectedTasbihIndex$delegate, int n) {
        void $this$setValue\1;
        MutableState<Integer> mutableState = $selectedTasbihIndex$delegate;
        Object var3_3 = null;
        Object var4_4 = null;
        Integer n2 = n;
        boolean bl = false;
        $this$setValue\1.setValue((Object)n2);
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$43(State $lang$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C303@15091L10,305@15215L11,301@14914L402:DuasScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1421553751, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:301)");
            }
            String string = Intrinsics.areEqual((Object)DuasScreenKt.DuasScreen$lambda$0((State<String>)$lang$delegate), (Object)"ar") ? "\u0627\u062e\u062a\u0631 \u0627\u0644\u0630\u0643\u0631" : (Intrinsics.areEqual((Object)DuasScreenKt.DuasScreen$lambda$0((State<String>)$lang$delegate), (Object)"am") ? "\u12da\u12ad\u122d \u12ed\u121d\u1228\u1321" : "Select Dhikr Presets");
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
            FontWeight fontWeight = FontWeight.Companion.getBold();
            long l = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU();
            Modifier modifier = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            TextKt.Text--4IGK_g((String)string, (Modifier)modifier, (long)l, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer, (int)196656, (int)0, (int)65496);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$49$lambda$48$lambda$47$lambda$45$lambda$44(int $idx, MutableState $selectedTasbihIndex$delegate) {
        DuasScreenKt.DuasScreen$lambda$77$lambda$41((MutableState<Integer>)$selectedTasbihIndex$delegate, $idx);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$49$lambda$48$lambda$47$lambda$46(Tasbih $tasbih, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C321@15906L172:DuasScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)852581296, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:321)");
            }
            TextKt.Text--4IGK_g((String)$tasbih.getName(), null, (long)0L, (long)0L, null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)196608, (int)0, (int)131038);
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
    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$49$lambda$48(List $presets, MutableState $selectedTasbihIndex$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C*319@15798L29,320@15868L244,317@15680L462:DuasScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1194110290, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:316)");
            }
            Iterable iterable = $presets;
            boolean bl = false;
            int n = 0;
            for (Object t : iterable) {
                void tasbih\2;
                Object object;
                void $this$cache\3;
                int n2;
                if ((n2 = n++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Tasbih tasbih = (Tasbih)t;
                int n3 = n2;
                boolean bl2 = false;
                boolean bl3 = DuasScreenKt.DuasScreen$lambda$77$lambda$40((MutableState<Integer>)$selectedTasbihIndex$delegate) == n3;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-895931961, (String)"CC(remember):DuasScreen.kt#9igjgp");
                Composer composer = $composer;
                boolean bl4 = $composer.changed(n3);
                boolean bl5 = false;
                Object object2 = $this$cache\3.rememberedValue();
                boolean bl6 = false;
                if (bl4 || object2 == Composer.Companion.getEmpty()) {
                    boolean bl7 = bl3;
                    boolean bl8 = false;
                    Function0 function0 = () -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$49$lambda$48$lambda$47$lambda$45$lambda$44(n3, $selectedTasbihIndex$delegate);
                    bl3 = bl7;
                    Function0 function02 = function0;
                    $this$cache\3.updateRememberedValue((Object)function02);
                    object = function02;
                } else {
                    object = object2;
                }
                Function0 function0 = (Function0)object;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                TabKt.Tab-wqdebIU((boolean)bl3, (Function0)function0, null, (boolean)false, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)852581296, (boolean)true, (arg_0, arg_1) -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$49$lambda$48$lambda$47$lambda$46((Tasbih)tasbih\2, arg_0, arg_1), (Composer)$composer, (int)54)), null, (long)0L, (long)0L, null, (Composer)$composer, (int)24576, (int)492);
            }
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
    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$49(MutableState $selectedTasbihIndex$delegate, List $presets, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C315@15586L604,311@15379L811:DuasScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-496999474, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:311)");
            }
            boolean bl = false;
            boolean bl2 = false;
            TabRowKt.ScrollableTabRow-sKfQg0A((int)DuasScreenKt.DuasScreen$lambda$77$lambda$40((MutableState<Integer>)$selectedTasbihIndex$delegate), null, (long)Color.Companion.getTransparent-0d7_KjU(), (long)0L, (float)Dp.constructor-impl((float)((float)bl)), null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1194110290, (boolean)true, (arg_0, arg_1) -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$49$lambda$48($presets, $selectedTasbihIndex$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)12607872, (int)106);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$54$lambda$51$lambda$50(Function0 $performVibrate, IslamicViewModel $viewModel, Tasbih $activeTasbih) {
        $performVibrate.invoke();
        $viewModel.incrementTasbih($activeTasbih);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$54(Function0 $performVibrate, IslamicViewModel $viewModel, Tasbih $activeTasbih, State $lang$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C337@16493L11,338@16553L152,333@16301L2290:DuasScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\20;
            void $changed\15;
            void $changed\14;
            void horizontalAlignment\13;
            void $composer\13;
            void $composer\12;
            void $changed\7;
            void $changed\6;
            void modifier\5;
            void $changed\5;
            void contentAlignment\5;
            void $composer\5;
            Object object;
            Alignment alignment;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1715416463, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:333)");
            }
            int $this$dp\22 = 240;
            boolean $i$f$getDp\1\3372 = false;
            Modifier modifier = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)$this$dp\22)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), null, (int)2, null);
            boolean bl = false;
            String string = null;
            Role role = null;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-752211801, (String)"CC(remember):DuasScreen.kt#9igjgp");
            Composer $i$f$getDp\1\3372 = $composer;
            boolean bl2 = $composer.changed((Object)$performVibrate) | $composer.changedInstance((Object)$viewModel) | $composer.changed((Object)$activeTasbih);
            boolean $i$f$cache\2\3402 = false;
            Object it\32 = alignment.rememberedValue();
            boolean bl3 = false;
            if (bl2 || it\32 == Composer.Companion.getEmpty()) {
                Role role2 = role;
                String string2 = string;
                boolean bl4 = bl;
                Modifier modifier2 = modifier;
                boolean bl5 = false;
                Function0 function0 = () -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$54$lambda$51$lambda$50($performVibrate, $viewModel, $activeTasbih);
                modifier = modifier2;
                bl = bl4;
                string = string2;
                role = role2;
                Function0 function02 = function0;
                alignment.updateRememberedValue((Object)function02);
                object = function02;
            } else {
                object = it\32;
            }
            Function0 $this$dp\22 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            $this$dp\22 = TestTagKt.testTag((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier, (boolean)bl, string, role, (Function0)$this$dp\22, (int)7, null), (String)"tasbih_main_button");
            alignment = Alignment.Companion.getCenter();
            Composer $i$f$cache\2\3402 = $composer;
            int it\32 = 48;
            boolean bl6 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\5, (int)733328855, (String)"CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            boolean bl7 = false;
            MeasurePolicy measurePolicy = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment\5, (boolean)bl7);
            int function02 = 0x70 & $changed\5 << 3;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\5, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\5, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\5.getCurrentCompositionLocalMap();
            Modifier modifier3 = ComposedModifierKt.materializeModifier((Composer)$composer\5, (Modifier)modifier\5);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            int n2 = 6 | 0x380 & $changed\6 << 6;
            boolean bl9 = false;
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
            Composer composer = Updater.constructor-impl((Composer)$composer\5);
            boolean bl10 = false;
            Updater.set-impl((Composer)composer, (Object)measurePolicy, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl11 = false;
            Composer composer2 = composer;
            boolean bl12 = false;
            if (composer2.getInserting() || !Intrinsics.areEqual((Object)composer2.rememberedValue(), (Object)n)) {
                composer2.updateRememberedValue((Object)n);
                composer.apply((Object)n, function2);
            }
            Updater.set-impl((Composer)composer, (Object)modifier3, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n3 = 0xE & $changed\7 >> 6;
            void $composer\11 = $composer\5;
            boolean bl13 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\11, (int)-2146769399, (String)"C73@3429L9:Box.kt#2w3rfo");
            int n4 = 6 | 0x70 & $changed\5 >> 6;
            void var32_43 = $composer\11;
            BoxScope boxScope = (BoxScope)BoxScopeInstance.INSTANCE;
            boolean bl14 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\12, (int)-1596240433, (String)"C345@16874L1695:DuasScreen.kt#2thlc2");
            Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
            void var36_47 = $composer\12;
            int n5 = 384;
            boolean bl15 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\13, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier4 = (Modifier)Modifier.Companion;
            Arrangement.Vertical vertical = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical, (Alignment.Horizontal)horizontalAlignment\13, (Composer)$composer\13, (int)(0xE & n5 >> 3 | 0x70 & n5 >> 3));
            int n6 = 0x70 & n5 << 3;
            boolean bl16 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\13, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n7 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\13, (int)0);
            CompositionLocalMap compositionLocalMap2 = $composer\13.getCurrentCompositionLocalMap();
            Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\13, (Modifier)modifier4);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            int n8 = 6 | 0x380 & $changed\14 << 6;
            boolean bl17 = false;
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
            Composer composer3 = Updater.constructor-impl((Composer)$composer\13);
            boolean bl18 = false;
            Updater.set-impl((Composer)composer3, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer3, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl19 = false;
            Composer composer4 = composer3;
            boolean bl20 = false;
            if (composer4.getInserting() || !Intrinsics.areEqual((Object)composer4.rememberedValue(), (Object)n7)) {
                composer4.updateRememberedValue((Object)n7);
                composer3.apply((Object)n7, function22);
            }
            Updater.set-impl((Composer)composer3, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n9 = 0xE & $changed\15 >> 6;
            void $composer\19 = $composer\13;
            boolean bl21 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n10 = 6 | 0x70 & n5 >> 6;
            void var60_71 = $composer\19;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl22 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\20, (int)1515202348, (String)"C349@17153L10,346@16963L304,352@17296L40,356@17548L10,353@17365L354,360@17748L40,363@17986L11,364@18062L10,361@17817L359,367@18205L40,371@18492L10,368@18274L269:DuasScreen.kt#2thlc2");
            String string3 = $activeTasbih.getName();
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\20, MaterialTheme.$stable).getTitleMedium();
            FontWeight fontWeight = FontWeight.Companion.getBold();
            TextKt.Text--4IGK_g((String)string3, null, (long)l, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\20, (int)196992, (int)0, (int)65498);
            int $this$dp\242 = 8;
            boolean bl23 = false;
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)$this$dp\242)), (Composer)$composer\20, (int)6);
            String $this$dp\242 = String.valueOf($activeTasbih.getCount());
            l = Color.Companion.getWhite-0d7_KjU();
            textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\20, MaterialTheme.$stable).getHeadlineLarge();
            long l2 = TextUnitKt.getSp((int)56);
            FontWeight fontWeight2 = FontWeight.Companion.getExtraBold();
            TextKt.Text--4IGK_g((String)$this$dp\242, null, (long)l, (long)l2, null, (FontWeight)fontWeight2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\20, (int)200064, (int)0, (int)65490);
            int $this$dp\252 = 8;
            boolean bl24 = false;
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)$this$dp\252)), (Composer)$composer\20, (int)6);
            String $this$dp\252 = IslamicTranslations.INSTANCE.get("target", DuasScreenKt.DuasScreen$lambda$0((State<String>)$lang$delegate)) + ": " + $activeTasbih.getTarget();
            l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\20, MaterialTheme.$stable).getTertiary-0d7_KjU();
            textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\20, MaterialTheme.$stable).getLabelMedium();
            fontWeight = FontWeight.Companion.getBold();
            TextKt.Text--4IGK_g((String)$this$dp\252, null, (long)l, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\20, (int)196608, (int)0, (int)65498);
            int n11 = 4;
            boolean bl25 = false;
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n11)), (Composer)$composer\20, (int)6);
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("tap_to_count", DuasScreenKt.DuasScreen$lambda$0((State<String>)$lang$delegate)), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer\20, MaterialTheme.$stable).getLabelSmall(), (Composer)$composer\20, (int)384, (int)0, (int)65530);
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

    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$62$lambda$61$lambda$56$lambda$55(IslamicViewModel $viewModel, Tasbih $activeTasbih) {
        $viewModel.resetTasbih($activeTasbih);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$62$lambda$61$lambda$57(State $lang$delegate, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C389@19294L54,390@19377L39,391@19445L44:DuasScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-323850076, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:389)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)RefreshKt.getRefresh((Icons.Filled)Icons.INSTANCE.getDefault()), null, null, (long)0L, (Composer)$composer, (int)48, (int)12);
            int n = 4;
            boolean bl = false;
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n)), (Composer)$composer, (int)6);
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("reset", DuasScreenKt.DuasScreen$lambda$0((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$62$lambda$61$lambda$59$lambda$58(IslamicViewModel $viewModel, Tasbih $activeTasbih, MutableState $selectedTasbihIndex$delegate) {
        $viewModel.removeTasbih($activeTasbih.getId());
        DuasScreenKt.DuasScreen$lambda$77$lambda$41((MutableState<Integer>)$selectedTasbihIndex$delegate, 0);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$62$lambda$61$lambda$60(State $lang$delegate, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C403@20069L53,404@20155L39,405@20227L45:DuasScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1809654529, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:403)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)DeleteKt.getDelete((Icons.Filled)Icons.INSTANCE.getDefault()), null, null, (long)0L, (Composer)$composer, (int)48, (int)12);
            int n = 4;
            boolean bl = false;
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n)), (Composer)$composer, (int)6);
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("delete", DuasScreenKt.DuasScreen$lambda$0((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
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
    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$62(IslamicViewModel $viewModel, Tasbih $activeTasbih, State $lang$delegate, MutableState $selectedTasbihIndex$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C379@18704L1646:DuasScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\10;
            void $composer\8;
            void $changed\3;
            void $changed\2;
            void modifier\1;
            void $changed\1;
            void horizontalArrangement\1;
            void $composer\1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-367134896, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:379)");
            }
            Modifier modifier = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceEvenly();
            Composer composer = $composer;
            int n = 54;
            boolean bl = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\1, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Alignment.Vertical vertical = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\1, (Alignment.Vertical)vertical, (Composer)$composer\1, (int)(0xE & $changed\1 >> 3 | 0x70 & $changed\1 >> 3));
            int n2 = 0x70 & $changed\1 << 3;
            boolean bl2 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\1, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n3 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\1, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\1.getCurrentCompositionLocalMap();
            Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)$composer\1, (Modifier)modifier\1);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            int n4 = 6 | 0x380 & $changed\2 << 6;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\1, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\1.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\1.startReusableNode();
            if ($composer\1.getInserting()) {
                void factory\3;
                $composer\1.createNode((Function0)factory\3);
            } else {
                $composer\1.useNode();
            }
            Composer composer2 = Updater.constructor-impl((Composer)$composer\1);
            boolean bl4 = false;
            Updater.set-impl((Composer)composer2, (Object)measurePolicy, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer2, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl5 = false;
            Composer composer3 = composer2;
            boolean bl6 = false;
            if (composer3.getInserting() || !Intrinsics.areEqual((Object)composer3.rememberedValue(), (Object)n3)) {
                composer3.updateRememberedValue((Object)n3);
                composer2.apply((Object)n3, function2);
            }
            Updater.set-impl((Composer)composer2, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n5 = 0xE & $changed\3 >> 6;
            void $composer\7 = $composer\1;
            boolean bl7 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\7, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
            int n6 = 6 | 0x70 & $changed\1 >> 6;
            void var32_32 = $composer\7;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)1068381648, (String)"C385@19072L11,385@19028L66,384@18935L39,388@19264L251,383@18889L626:DuasScreen.kt#2thlc2");
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\8, MaterialTheme.$stable).getSecondary-0d7_KjU(), 0L, 0L, 0L, (Composer)$composer\8, ButtonDefaults.$stable << 12, 14);
            int $this$dp\102 = 12;
            boolean $i$f$getDp\9\3882 = false;
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)$this$dp\102));
            Modifier $this$dp\102 = TestTagKt.testTag((Modifier)((Modifier)Modifier.Companion), (String)"reset_tasbih_button");
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-1073914661, (String)"CC(remember):DuasScreen.kt#9igjgp");
            void var39_45 = $composer\8;
            boolean bl9 = $composer\8.changedInstance((Object)$viewModel) | $composer\8.changed((Object)$activeTasbih);
            boolean bl10 = false;
            Object object2 = $this$cache\10.rememberedValue();
            boolean bl11 = false;
            if (bl9 || object2 == Composer.Companion.getEmpty()) {
                boolean bl12 = false;
                Function0 function02 = () -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$62$lambda$61$lambda$56$lambda$55($viewModel, $activeTasbih);
                $this$cache\10.updateRememberedValue((Object)function02);
                object = function02;
            } else {
                object = object2;
            }
            Function0 $i$f$getDp\9\3882 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\8);
            ButtonKt.Button((Function0)$i$f$getDp\9\3882, (Modifier)$this$dp\102, (boolean)false, (Shape)((Shape)roundedCornerShape), (ButtonColors)buttonColors, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-323850076, (boolean)true, (arg_0, arg_1, arg_2) -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$62$lambda$61$lambda$57($lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer\8, (int)54)), (Composer)$composer\8, (int)0x30000030, (int)484);
            if ($activeTasbih.getId() > 0) {
                Object object3;
                void $this$cache\14;
                $composer\8.startReplaceGroup(1069032244);
                ComposerKt.sourceInformation((Composer)$composer\8, (String)"400@19919L11,400@19875L62,396@19646L171,402@20035L267,395@19596L706");
                buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\8, MaterialTheme.$stable).getError-0d7_KjU(), 0L, 0L, 0L, (Composer)$composer\8, ButtonDefaults.$stable << 12, 14);
                int n7 = 12;
                boolean $i$f$getDp\13\4032 = false;
                roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n7));
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-1073891777, (String)"CC(remember):DuasScreen.kt#9igjgp");
                void $i$f$getDp\13\4032 = $composer\8;
                boolean bl13 = $composer\8.changedInstance((Object)$viewModel) | $composer\8.changed((Object)$activeTasbih);
                boolean bl14 = false;
                Object object4 = $this$cache\14.rememberedValue();
                boolean bl15 = false;
                if (bl13 || object4 == Composer.Companion.getEmpty()) {
                    boolean bl16 = false;
                    Function0 function03 = () -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$62$lambda$61$lambda$59$lambda$58($viewModel, $activeTasbih, $selectedTasbihIndex$delegate);
                    $this$cache\14.updateRememberedValue((Object)function03);
                    object3 = function03;
                } else {
                    object3 = object4;
                }
                Function0 function04 = (Function0)object3;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\8);
                ButtonKt.Button((Function0)function04, null, (boolean)false, (Shape)((Shape)roundedCornerShape), (ButtonColors)buttonColors, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1809654529, (boolean)true, (arg_0, arg_1, arg_2) -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$62$lambda$61$lambda$60($lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer\8, (int)54)), (Composer)$composer\8, (int)0x30000000, (int)486);
                $composer\8.endReplaceGroup();
            } else {
                $composer\8.startReplaceGroup(1049598158);
                $composer\8.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\8);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\7);
            $composer\1.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\1);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\1);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73$lambda$72$lambda$64$lambda$63(MutableState $customDhikrName$delegate, String it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        DuasScreenKt.DuasScreen$lambda$77$lambda$35((MutableState<String>)$customDhikrName$delegate, it);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73$lambda$72$lambda$65(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C434@21623L49:DuasScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-418852814, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:434)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("dhikr_name", DuasScreenKt.DuasScreen$lambda$0((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73$lambda$72$lambda$71$lambda$67$lambda$66(MutableState $customDhikrTarget$delegate, String it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        DuasScreenKt.DuasScreen$lambda$77$lambda$38((MutableState<String>)$customDhikrTarget$delegate, it);
        return Unit.INSTANCE;
    }

    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73$lambda$72$lambda$71$lambda$69$lambda$68(IslamicViewModel $viewModel, MutableState $customDhikrTarget$delegate, MutableState $customDhikrName$delegate) {
        Integer n = StringsKt.toIntOrNull((String)DuasScreenKt.DuasScreen$lambda$77$lambda$37((MutableState<String>)$customDhikrTarget$delegate));
        int targetInt = n != null ? n : 33;
        if (((CharSequence)DuasScreenKt.DuasScreen$lambda$77$lambda$34((MutableState<String>)$customDhikrName$delegate)).length() > 0) {
            $viewModel.addCustomTasbih(DuasScreenKt.DuasScreen$lambda$77$lambda$34((MutableState<String>)$customDhikrName$delegate), targetInt);
            DuasScreenKt.DuasScreen$lambda$77$lambda$35((MutableState<String>)$customDhikrName$delegate, "");
        }
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70(State $lang$delegate, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C469@23639L43:DuasScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2037913805, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:469)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("save", DuasScreenKt.DuasScreen$lambda$0((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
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
    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73(State $lang$delegate, MutableState $customDhikrName$delegate, IslamicViewModel $viewModel, MutableState $customDhikrTarget$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C420@20855L2917:DuasScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\28;
            Object object2;
            void $this$cache\25;
            void $composer\23;
            void $changed\18;
            void $changed\17;
            void modifier\16;
            void $changed\16;
            void verticalAlignment\16;
            void horizontalArrangement\16;
            void $composer\16;
            Object object3;
            void $this$cache\132;
            void $composer\10;
            void $changed\5;
            void $changed\4;
            void modifier\3;
            void $changed\3;
            void verticalArrangement\3;
            void $composer\3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1467237117, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:420)");
            }
            int $this$dp\32 = 16;
            boolean bl = false;
            Modifier $this$dp\32 = PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)$this$dp\32));
            int $this$dp\42 = 12;
            boolean bl2 = false;
            Arrangement.Vertical $this$dp\42 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp\42));
            Composer composer = $composer;
            int n = 54;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\3, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Alignment.Horizontal horizontal = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement\3, (Alignment.Horizontal)horizontal, (Composer)$composer\3, (int)(0xE & $changed\3 >> 3 | 0x70 & $changed\3 >> 3));
            int n2 = 0x70 & $changed\3 << 3;
            boolean bl4 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\3, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n3 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\3, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\3.getCurrentCompositionLocalMap();
            Modifier modifier = ComposedModifierKt.materializeModifier((Composer)$composer\3, (Modifier)modifier\3);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            int n4 = 6 | 0x380 & $changed\4 << 6;
            boolean bl5 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\3, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\3.startReusableNode();
            if ($composer\3.getInserting()) {
                void factory\5;
                $composer\3.createNode((Function0)factory\5);
            } else {
                $composer\3.useNode();
            }
            Composer composer2 = Updater.constructor-impl((Composer)$composer\3);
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
            Updater.set-impl((Composer)composer2, (Object)modifier, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n5 = 0xE & $changed\5 >> 6;
            void $composer\9 = $composer\3;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n6 = 6 | 0x70 & $changed\3 >> 6;
            void var32_35 = $composer\9;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl10 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\10, (int)-1647174579, (String)"C426@21206L10,428@21346L11,424@21061L334,433@21549L24,434@21621L53,431@21425L523,441@21978L1768:DuasScreen.kt#2thlc2");
            String string = IslamicTranslations.INSTANCE.get("save_preset", DuasScreenKt.DuasScreen$lambda$0((State<String>)$lang$delegate));
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\10, MaterialTheme.$stable).getTitleMedium();
            FontWeight fontWeight = FontWeight.Companion.getBold();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\10, MaterialTheme.$stable).getPrimary-0d7_KjU();
            TextKt.Text--4IGK_g((String)string, null, (long)l, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\10, (int)196608, (int)0, (int)65498);
            string = DuasScreenKt.DuasScreen$lambda$77$lambda$34((MutableState<String>)$customDhikrName$delegate);
            textStyle = TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"custom_dhikr_name_input");
            int $this$dp\122 = 12;
            boolean $i$f$getDp\11\4402 = false;
            fontWeight = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)$this$dp\122));
            String string2 = string;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\10, (int)2025088273, (String)"CC(remember):DuasScreen.kt#9igjgp");
            void $i$f$getDp\11\4402 = $composer\10;
            boolean bl11 = false;
            boolean bl12 = false;
            Object it\132 = $this$cache\132.rememberedValue();
            boolean bl13 = false;
            if (it\132 == Composer.Companion.getEmpty()) {
                String string3 = string2;
                boolean bl14 = false;
                string2 = string3;
                Function1 function1 = arg_0 -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73$lambda$72$lambda$64$lambda$63($customDhikrName$delegate, arg_0);
                $this$cache\132.updateRememberedValue((Object)function1);
                object3 = function1;
            } else {
                object3 = it\132;
            }
            Function1 $this$dp\122 = (Function1)object3;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\10);
            OutlinedTextFieldKt.OutlinedTextField((String)string2, (Function1)$this$dp\122, (Modifier)textStyle, (boolean)false, (boolean)false, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-418852814, (boolean)true, (arg_0, arg_1) -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73$lambda$72$lambda$65($lang$delegate, arg_0, arg_1), (Composer)$composer\10, (int)54)), null, null, null, null, null, (boolean)false, null, null, null, (boolean)false, (int)0, (int)0, null, (Shape)((Shape)fontWeight), null, (Composer)$composer\10, (int)12583344, (int)0, (int)0, (int)6291320);
            string = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            int $this$dp\162 = 16;
            boolean $i$f$getDp\15\4452 = false;
            Arrangement.Horizontal $this$dp\162 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp\162));
            Alignment.Vertical $i$f$getDp\15\4452 = Alignment.Companion.getCenterVertically();
            $this$dp\122 = $composer\10;
            int $this$cache\132 = 438;
            boolean bl15 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\16, (Alignment.Vertical)verticalAlignment\16, (Composer)$composer\16, (int)(0xE & $changed\16 >> 3 | 0x70 & $changed\16 >> 3));
            int it\132 = 0x70 & $changed\16 << 3;
            boolean bl16 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n7 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\16, (int)0);
            CompositionLocalMap compositionLocalMap2 = $composer\16.getCurrentCompositionLocalMap();
            Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)$composer\16, (Modifier)modifier\16);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            int n8 = 6 | 0x380 & $changed\17 << 6;
            boolean bl17 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\16.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\16.startReusableNode();
            if ($composer\16.getInserting()) {
                void factory\18;
                $composer\16.createNode((Function0)factory\18);
            } else {
                $composer\16.useNode();
            }
            Composer composer4 = Updater.constructor-impl((Composer)$composer\16);
            boolean bl18 = false;
            Updater.set-impl((Composer)composer4, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl19 = false;
            Composer composer5 = composer4;
            boolean bl20 = false;
            if (composer5.getInserting() || !Intrinsics.areEqual((Object)composer5.rememberedValue(), (Object)n7)) {
                composer5.updateRememberedValue((Object)n7);
                composer4.apply((Object)n7, function22);
            }
            Updater.set-impl((Composer)composer4, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n9 = 0xE & $changed\18 >> 6;
            void $composer\22 = $composer\16;
            boolean bl21 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\22, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
            int n10 = 6 | 0x70 & $changed\16 >> 6;
            void var63_74 = $composer\22;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl22 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\23, (int)1026481097, (String)"C448@22413L26,446@22279L525,457@22892L414,468@23601L115,456@22838L878:DuasScreen.kt#2thlc2");
            String string4 = DuasScreenKt.DuasScreen$lambda$77$lambda$37((MutableState<String>)$customDhikrTarget$delegate);
            Modifier modifier3 = TestTagKt.testTag((Modifier)RowScope.weight$default((RowScope)rowScope, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (String)"custom_dhikr_target_input");
            int $this$dp\252 = 12;
            boolean $i$f$getDp\24\4552 = false;
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)$this$dp\252));
            String string5 = string4;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\23, (int)725851831, (String)"CC(remember):DuasScreen.kt#9igjgp");
            void $i$f$getDp\24\4552 = $composer\23;
            boolean bl23 = false;
            boolean bl24 = false;
            Object object4 = $this$cache\25.rememberedValue();
            boolean bl25 = false;
            if (object4 == Composer.Companion.getEmpty()) {
                String string6 = string5;
                boolean bl26 = false;
                string5 = string6;
                Function1 function1 = arg_0 -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73$lambda$72$lambda$71$lambda$67$lambda$66($customDhikrTarget$delegate, arg_0);
                $this$cache\25.updateRememberedValue((Object)function1);
                object2 = function1;
            } else {
                object2 = object4;
            }
            Function1 $this$dp\252 = (Function1)object2;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\23);
            OutlinedTextFieldKt.OutlinedTextField((String)string5, (Function1)$this$dp\252, (Modifier)modifier3, (boolean)false, (boolean)false, null, null, ComposableSingletons$DuasScreenKt.INSTANCE.getLambda$486679254$app(), null, null, null, null, null, (boolean)false, null, null, null, (boolean)false, (int)0, (int)0, null, (Shape)((Shape)roundedCornerShape), null, (Composer)$composer\23, (int)0xC00030, (int)0, (int)0, (int)6291320);
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\23, (int)725867547, (String)"CC(remember):DuasScreen.kt#9igjgp");
            modifier3 = $composer\23;
            boolean bl27 = $composer\23.changedInstance((Object)$viewModel);
            boolean bl28 = false;
            Object object5 = $this$cache\28.rememberedValue();
            boolean bl29 = false;
            if (bl27 || object5 == Composer.Companion.getEmpty()) {
                boolean bl30 = false;
                Function0 function03 = () -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73$lambda$72$lambda$71$lambda$69$lambda$68($viewModel, $customDhikrTarget$delegate, $customDhikrName$delegate);
                $this$cache\28.updateRememberedValue((Object)function03);
                object = function03;
            } else {
                object = object5;
            }
            string4 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\23);
            int n11 = 56;
            boolean bl31 = false;
            int n12 = 12;
            boolean bl32 = false;
            ButtonKt.Button((Function0)string4, (Modifier)TestTagKt.testTag((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n11)), (String)"save_custom_dhikr_button"), (boolean)false, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n12))), null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)2037913805, (boolean)true, (arg_0, arg_1, arg_2) -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70($lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer\23, (int)54)), (Composer)$composer\23, (int)0x30000030, (int)500);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\23);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\22);
            $composer\16.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\10);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\9);
            $composer\3.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\3);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\3);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\3);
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
    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74(State $lang$delegate, MutableState $customDhikrName$delegate, IslamicViewModel $viewModel, MutableState $customDhikrTarget$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C418@20760L11,418@20718L88,419@20829L2965,413@20455L3339:DuasScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1845281041, (int)$changed, (int)-1, (String)"com.example.ui.screens.DuasScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DuasScreen.kt:413)");
            }
            int n = 20;
            boolean bl = false;
            CardKt.Card((Modifier)TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"custom_dhikr_form_card"), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), (float)0.4f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1467237117, (boolean)true, (arg_0, arg_1, arg_2) -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73($lang$delegate, $customDhikrName$delegate, $viewModel, $customDhikrTarget$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196614, (int)24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit DuasScreen$lambda$77$lambda$76$lambda$75(State $lang$delegate, MutableState $selectedTasbihIndex$delegate, List $presets, Function0 $performVibrate, IslamicViewModel $viewModel, Tasbih $activeTasbih, MutableState $customDhikrName$delegate, MutableState $customDhikrTarget$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter((Object)$this$LazyColumn, (String)"$this$LazyColumn");
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)1421553751, (boolean)true, (arg_0, arg_1, arg_2) -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$43($lang$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-496999474, (boolean)true, (arg_0, arg_1, arg_2) -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$49($selectedTasbihIndex$delegate, $presets, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)1715416463, (boolean)true, (arg_0, arg_1, arg_2) -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$54($performVibrate, $viewModel, $activeTasbih, $lang$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-367134896, (boolean)true, (arg_0, arg_1, arg_2) -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$62($viewModel, $activeTasbih, $lang$delegate, $selectedTasbihIndex$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)1845281041, (boolean)true, (arg_0, arg_1, arg_2) -> DuasScreenKt.DuasScreen$lambda$77$lambda$76$lambda$75$lambda$74($lang$delegate, $customDhikrName$delegate, $viewModel, $customDhikrTarget$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        return Unit.INSTANCE;
    }

    private static final Unit DuasScreen$lambda$78(IslamicViewModel $viewModel, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        DuasScreenKt.DuasScreen($viewModel, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$DuasScreen$lambda$7(MutableState $selectedCategory$delegate, String string) {
        DuasScreenKt.DuasScreen$lambda$7((MutableState<String>)$selectedCategory$delegate, string);
    }

    public static final /* synthetic */ String access$DuasScreen$lambda$0(State $lang$delegate) {
        return DuasScreenKt.DuasScreen$lambda$0((State<String>)$lang$delegate);
    }
}
