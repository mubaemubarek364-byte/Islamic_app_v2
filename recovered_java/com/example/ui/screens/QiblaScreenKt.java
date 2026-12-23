/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.CanvasKt
 *  androidx.compose.foundation.gestures.DragGestureDetectorKt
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
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.CompassCalibrationKt
 *  androidx.compose.material.icons.filled.InfoKt
 *  androidx.compose.material.icons.filled.LocationOnKt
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
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.DisposableEffectResult
 *  androidx.compose.runtime.DisposableEffectScope
 *  androidx.compose.runtime.EffectsKt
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
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.geometry.OffsetKt
 *  androidx.compose.ui.geometry.Size
 *  androidx.compose.ui.graphics.AndroidPath_androidKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Path
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.drawscope.DrawContext
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.drawscope.DrawStyle
 *  androidx.compose.ui.graphics.drawscope.DrawTransform
 *  androidx.compose.ui.graphics.drawscope.Stroke
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.input.pointer.PointerInputChange
 *  androidx.compose.ui.input.pointer.PointerInputScope
 *  androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.AndroidCompositionLocals_androidKt
 *  androidx.compose.ui.platform.TestTagKt
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.math.MathKt
 *  kotlin.ranges.IntProgression
 *  kotlin.ranges.RangesKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.ui.screens;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CompassCalibrationKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.LocationOnKt;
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
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import com.example.data.QiblaCalculator;
import com.example.sensor.QiblaSensorManager;
import com.example.ui.IslamicViewModel;
import com.example.ui.screens.QiblaScreenKt;
import com.example.ui.translation.IslamicTranslations;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=2, xi=48, d1={"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007\u00b2\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002\u00b2\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002\u00b2\u0006\n\u0010\f\u001a\u00020\u000bX\u008a\u0084\u0002\u00b2\u0006\n\u0010\r\u001a\u00020\tX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0012\u001a\u00020\u000fX\u008a\u008e\u0002"}, d2={"QiblaScreen", "", "viewModel", "Lcom/example/ui/IslamicViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/ui/IslamicViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "lang", "", "latitude", "", "longitude", "locationName", "azimuth", "", "isSensorAvailable", "", "manualOffset"})
@SourceDebugExtension(value={"SMAP\nQiblaScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QiblaScreen.kt\ncom/example/ui/screens/QiblaScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 13 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,309:1\n77#2:310\n1225#3,6:311\n1225#3,6:317\n1225#3,6:323\n1225#3,6:329\n1225#3,6:337\n1225#3,6:592\n1225#3,6:633\n148#4:335\n148#4:336\n148#4:357\n148#4:358\n148#4:391\n148#4:437\n148#4:438\n148#4:439\n148#4:480\n148#4:521\n148#4:591\n148#4:643\n148#4:644\n148#4:677\n148#4:682\n81#5:343\n81#5:344\n81#5:345\n81#5:346\n81#5:347\n81#5:348\n81#5:349\n107#5,2:350\n64#6,5:352\n98#7,3:359\n101#7:390\n105#7:436\n98#7:522\n96#7,5:523\n101#7:556\n105#7:560\n98#7,3:645\n101#7:676\n105#7:681\n78#8,6:362\n85#8,4:377\n89#8,2:387\n78#8,6:400\n85#8,4:415\n89#8,2:425\n93#8:431\n93#8:435\n78#8,6:447\n85#8,4:462\n89#8,2:472\n93#8:478\n78#8,6:488\n85#8,4:503\n89#8,2:513\n93#8:519\n78#8,6:528\n85#8,4:543\n89#8,2:553\n93#8:559\n78#8,6:604\n85#8,4:619\n89#8,2:629\n93#8:641\n78#8,6:648\n85#8,4:663\n89#8,2:673\n93#8:680\n368#9,9:368\n377#9:389\n368#9,9:406\n377#9:427\n378#9,2:429\n378#9,2:433\n368#9,9:453\n377#9:474\n378#9,2:476\n368#9,9:494\n377#9:515\n378#9,2:517\n368#9,9:534\n377#9:555\n378#9,2:557\n368#9,9:610\n377#9:631\n378#9,2:639\n368#9,9:654\n377#9:675\n378#9,2:678\n4032#10,6:381\n4032#10,6:419\n4032#10,6:466\n4032#10,6:507\n4032#10,6:547\n4032#10,6:623\n4032#10,6:667\n85#11:392\n81#11,7:393\n88#11:428\n92#11:432\n85#11:440\n82#11,6:441\n88#11:475\n92#11:479\n85#11:481\n82#11,6:482\n88#11:516\n92#11:520\n151#12:561\n272#12,14:562\n151#12:576\n272#12,14:577\n71#13:598\n69#13,5:599\n74#13:632\n78#13:642\n*S KotlinDebug\n*F\n+ 1 QiblaScreen.kt\ncom/example/ui/screens/QiblaScreenKt\n*L\n47#1:310\n54#1:311,6\n59#1:317,6\n64#1:323,6\n66#1:329,6\n83#1:337,6\n191#1:592,6\n207#1:633,6\n80#1:335\n82#1:336\n97#1:357\n99#1:358\n105#1:391\n90#1:437\n92#1:438\n135#1:439\n157#1:480\n128#1:521\n180#1:591\n285#1:643\n287#1:644\n293#1:677\n281#1:682\n48#1:343\n49#1:344\n50#1:345\n51#1:346\n60#1:347\n61#1:348\n64#1:349\n64#1:350,2\n68#1:352,5\n94#1:359,3\n94#1:390\n94#1:436\n126#1:522\n126#1:523,5\n126#1:556\n126#1:560\n284#1:645,3\n284#1:676\n284#1:681\n94#1:362,6\n94#1:377,4\n94#1:387,2\n107#1:400,6\n107#1:415,4\n107#1:425,2\n107#1:431\n94#1:435\n134#1:447,6\n134#1:462,4\n134#1:472,2\n134#1:478\n156#1:488,6\n156#1:503,4\n156#1:513,2\n156#1:519\n126#1:528,6\n126#1:543,4\n126#1:553,2\n126#1:559\n178#1:604,6\n178#1:619,4\n178#1:629,2\n178#1:641\n284#1:648,6\n284#1:663,4\n284#1:673,2\n284#1:680\n94#1:368,9\n94#1:389\n107#1:406,9\n107#1:427\n107#1:429,2\n94#1:433,2\n134#1:453,9\n134#1:474\n134#1:476,2\n156#1:494,9\n156#1:515\n156#1:517,2\n126#1:534,9\n126#1:555\n126#1:557,2\n178#1:610,9\n178#1:631\n178#1:639,2\n284#1:654,9\n284#1:675\n284#1:678,2\n94#1:381,6\n107#1:419,6\n134#1:466,6\n156#1:507,6\n126#1:547,6\n178#1:623,6\n284#1:667,6\n107#1:392\n107#1:393,7\n107#1:428\n107#1:432\n134#1:440\n134#1:441,6\n134#1:475\n134#1:479\n156#1:481\n156#1:482,6\n156#1:516\n156#1:520\n219#1:561\n219#1:562,14\n241#1:576\n241#1:577,14\n178#1:598\n178#1:599,5\n178#1:632\n178#1:642\n*E\n"})
public final class QiblaScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    public static final void QiblaScreen(@NotNull IslamicViewModel viewModel, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int n) {
        block19: {
            Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
            $composer = $composer.startRestartGroup(-1450255189);
            ComposerKt.sourceInformation((Composer)$composer, (String)"C(QiblaScreen)P(1)46@1849L7,47@1895L16,48@1951L16,49@2009L16,50@2073L16,53@2162L106,58@2326L40,59@2408L16,60@2486L16,63@2577L31,65@2637L100,65@2614L123,82@3167L10316,75@2884L10599:QiblaScreen.kt#2thlc2");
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
                Object object;
                void $this$cache\16;
                Object object2;
                Unit unit;
                void $this$cache\11;
                Object object3;
                Composer composer;
                Object object4;
                void $this$cache\5;
                Object object5;
                void $this$cache\2;
                void this_\1;
                void $composer\1;
                if ((n & 2) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-1450255189, (int)$dirty, (int)-1, (String)"com.example.ui.screens.QiblaScreen (QiblaScreen.kt:45)");
                }
                CompositionLocal compositionLocal = (CompositionLocal)AndroidCompositionLocals_androidKt.getLocalContext();
                Composer composer2 = $composer;
                boolean bl = false;
                boolean bl2 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\1, (int)2023513938, (String)"CC:CompositionLocal.kt#9igjgp");
                Object object6 = $composer\1.consume((CompositionLocal)this_\1);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\1);
                Context context = (Context)object6;
                State lang$delegate = SnapshotStateKt.collectAsState(viewModel.getAppLanguage(), null, (Composer)$composer, (int)0, (int)1);
                State latitude$delegate = SnapshotStateKt.collectAsState(viewModel.getLatitude(), null, (Composer)$composer, (int)0, (int)1);
                State longitude$delegate = SnapshotStateKt.collectAsState(viewModel.getLongitude(), null, (Composer)$composer, (int)0, (int)1);
                State locationName$delegate = SnapshotStateKt.collectAsState(viewModel.getLocationName(), null, (Composer)$composer, (int)0, (int)1);
                double d = QiblaScreenKt.QiblaScreen$lambda$1((State<Double>)latitude$delegate);
                double d2 = QiblaScreenKt.QiblaScreen$lambda$2((State<Double>)longitude$delegate);
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-2125818411, (String)"CC(remember):QiblaScreen.kt#9igjgp");
                Composer composer3 = $composer;
                boolean bl3 = $composer.changed(d) | $composer.changed(d2);
                boolean bl4 = false;
                Object object7 = $this$cache\2.rememberedValue();
                boolean bl5 = false;
                if (bl3 || object7 == Composer.Companion.getEmpty()) {
                    boolean bl6 = false;
                    Double d3 = QiblaCalculator.INSTANCE.calculateQiblaDirection(QiblaScreenKt.QiblaScreen$lambda$1((State<Double>)latitude$delegate), QiblaScreenKt.QiblaScreen$lambda$2((State<Double>)longitude$delegate));
                    $this$cache\2.updateRememberedValue((Object)d3);
                    object5 = d3;
                } else {
                    object5 = object7;
                }
                double d4 = ((Number)object5).doubleValue();
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                double qiblaBearing = d4;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-2125813229, (String)"CC(remember):QiblaScreen.kt#9igjgp");
                Composer composer4 = $composer;
                boolean bl7 = false;
                boolean $i$f$cache\5\602 = false;
                Object object8 = $this$cache\5.rememberedValue();
                boolean bl8 = false;
                if (object8 == Composer.Companion.getEmpty()) {
                    boolean bl9 = false;
                    QiblaSensorManager qiblaSensorManager = new QiblaSensorManager(context);
                    $this$cache\5.updateRememberedValue((Object)qiblaSensorManager);
                    object4 = qiblaSensorManager;
                } else {
                    object4 = object8;
                }
                QiblaSensorManager qiblaSensorManager = (QiblaSensorManager)object4;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                QiblaSensorManager sensorManager = qiblaSensorManager;
                State azimuth$delegate = SnapshotStateKt.collectAsState(sensorManager.getAzimuth(), null, (Composer)$composer, (int)0, (int)1);
                State isSensorAvailable$delegate = SnapshotStateKt.collectAsState(sensorManager.isSensorAvailable(), null, (Composer)$composer, (int)0, (int)1);
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-2125805206, (String)"CC(remember):QiblaScreen.kt#9igjgp");
                object8 = $composer;
                boolean bl10 = false;
                boolean bl11 = false;
                Object object9 = composer.rememberedValue();
                boolean bl12 = false;
                if (object9 == Composer.Companion.getEmpty()) {
                    boolean bl13 = false;
                    MutableState mutableState = SnapshotStateKt.mutableStateOf$default((Object)Float.valueOf(0.0f), null, (int)2, null);
                    composer.updateRememberedValue((Object)mutableState);
                    object3 = mutableState;
                } else {
                    object3 = object9;
                }
                MutableState $i$f$cache\5\602 = (MutableState)object3;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                MutableState manualOffset$delegate = $i$f$cache\5\602;
                Unit unit2 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-2125803217, (String)"CC(remember):QiblaScreen.kt#9igjgp");
                composer = $composer;
                boolean bl14 = $composer.changedInstance((Object)sensorManager);
                boolean bl15 = false;
                Object object10 = $this$cache\11.rememberedValue();
                boolean bl16 = false;
                if (bl14 || object10 == Composer.Companion.getEmpty()) {
                    unit = unit2;
                    boolean bl17 = false;
                    unit2 = unit;
                    Function1 function1 = arg_0 -> QiblaScreenKt.QiblaScreen$lambda$13$lambda$12(sensorManager, arg_0);
                    $this$cache\11.updateRememberedValue((Object)function1);
                    object2 = function1;
                } else {
                    object2 = object10;
                }
                $i$f$cache\5\602 = (Function1)object2;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                EffectsKt.DisposableEffect((Object)unit2, (Function1)$i$f$cache\5\602, (Composer)$composer, (int)6);
                float currentHeading = QiblaScreenKt.QiblaScreen$lambda$7((State<Boolean>)isSensorAvailable$delegate) ? QiblaScreenKt.QiblaScreen$lambda$6((State<Float>)azimuth$delegate) : QiblaScreenKt.QiblaScreen$lambda$9((MutableState<Float>)manualOffset$delegate);
                double needleAngle = (qiblaBearing - (double)currentHeading + (double)360) % (double)360;
                Modifier modifier2 = TestTagKt.testTag((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (String)"qibla_screen_scroll");
                int n2 = 16;
                boolean bl18 = false;
                PaddingValues paddingValues = PaddingKt.PaddingValues-0680j_4((float)Dp.constructor-impl((float)n2));
                Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
                int n3 = 16;
                boolean $i$f$getDp\15\832 = false;
                Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n3));
                Modifier modifier3 = modifier2;
                LazyListState lazyListState = null;
                PaddingValues paddingValues2 = paddingValues;
                boolean bl19 = false;
                Arrangement.Vertical vertical = (Arrangement.Vertical)horizontalOrVertical;
                Alignment.Horizontal horizontal2 = horizontal;
                FlingBehavior flingBehavior = null;
                boolean bl20 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-2125776041, (String)"CC(remember):QiblaScreen.kt#9igjgp");
                Composer $i$f$getDp\15\832 = $composer;
                boolean bl21 = $composer.changed((Object)locationName$delegate) | $composer.changed((Object)latitude$delegate) | $composer.changed((Object)longitude$delegate) | $composer.changed((Object)lang$delegate) | $composer.changed(qiblaBearing) | $composer.changed(currentHeading) | $composer.changed((Object)isSensorAvailable$delegate) | $composer.changed(needleAngle);
                boolean bl22 = false;
                Object object11 = $this$cache\16.rememberedValue();
                boolean bl23 = false;
                if (bl21 || object11 == Composer.Companion.getEmpty()) {
                    boolean bl24 = bl20;
                    FlingBehavior flingBehavior2 = flingBehavior;
                    Alignment.Horizontal horizontal3 = horizontal2;
                    Arrangement.Vertical vertical2 = vertical;
                    boolean bl25 = bl19;
                    PaddingValues paddingValues3 = paddingValues2;
                    LazyListState lazyListState2 = lazyListState;
                    unit = modifier3;
                    boolean bl26 = false;
                    Function1 function1 = arg_0 -> QiblaScreenKt.QiblaScreen$lambda$37$lambda$36(locationName$delegate, latitude$delegate, longitude$delegate, qiblaBearing, lang$delegate, currentHeading, isSensorAvailable$delegate, manualOffset$delegate, needleAngle, arg_0);
                    modifier3 = unit;
                    lazyListState = lazyListState2;
                    paddingValues2 = paddingValues3;
                    bl19 = bl25;
                    vertical = vertical2;
                    horizontal2 = horizontal3;
                    flingBehavior = flingBehavior2;
                    bl20 = bl24;
                    Function1 function12 = function1;
                    $this$cache\16.updateRememberedValue((Object)function12);
                    object = function12;
                } else {
                    object = object11;
                }
                Function1 function1 = (Function1)object;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                LazyDslKt.LazyColumn((Modifier)modifier3, lazyListState, (PaddingValues)paddingValues2, (boolean)bl19, (Arrangement.Vertical)vertical, (Alignment.Horizontal)horizontal2, flingBehavior, (boolean)bl20, (Function1)function1, (Composer)$composer, (int)221568, (int)202);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
            if (scopeUpdateScope == null) break block19;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> QiblaScreenKt.QiblaScreen$lambda$38(viewModel, modifier, $changed, n, arg_0, arg_1));
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final String QiblaScreen$lambda$0(State<String> $lang$delegate) {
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
    private static final double QiblaScreen$lambda$1(State<Double> $latitude$delegate) {
        void $this$getValue\1;
        State<Double> state = $latitude$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return ((Number)$this$getValue\1.getValue()).doubleValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final double QiblaScreen$lambda$2(State<Double> $longitude$delegate) {
        void $this$getValue\1;
        State<Double> state = $longitude$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return ((Number)$this$getValue\1.getValue()).doubleValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final String QiblaScreen$lambda$3(State<String> $locationName$delegate) {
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
    private static final float QiblaScreen$lambda$6(State<Float> $azimuth$delegate) {
        void $this$getValue\1;
        State<Float> state = $azimuth$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return ((Number)$this$getValue\1.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean QiblaScreen$lambda$7(State<Boolean> $isSensorAvailable$delegate) {
        void $this$getValue\1;
        State<Boolean> state = $isSensorAvailable$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (Boolean)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final float QiblaScreen$lambda$9(MutableState<Float> $manualOffset$delegate) {
        void $this$getValue\1;
        State state = (State)$manualOffset$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return ((Number)$this$getValue\1.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void QiblaScreen$lambda$10(MutableState<Float> $manualOffset$delegate, float f) {
        void $this$setValue\1;
        MutableState<Float> mutableState = $manualOffset$delegate;
        Object var3_3 = null;
        Object var4_4 = null;
        Float f2 = Float.valueOf(f);
        boolean bl = false;
        $this$setValue\1.setValue((Object)f2);
    }

    private static final DisposableEffectResult QiblaScreen$lambda$13$lambda$12(QiblaSensorManager $sensorManager, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
        $sensorManager.start();
        DisposableEffectScope disposableEffectScope = $this$DisposableEffect;
        boolean bl = false;
        return new DisposableEffectResult($sensorManager){
            final /* synthetic */ QiblaSensorManager $sensorManager$inlined;
            {
                this.$sensorManager$inlined = qiblaSensorManager;
            }

            public void dispose() {
                boolean bl = false;
                this.$sensorManager$inlined.stop();
            }
        };
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit QiblaScreen$lambda$37$lambda$36$lambda$17$lambda$16(State $locationName$delegate, State $latitude$delegate, State $longitude$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C93@3619L1256:QiblaScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\19;
            void $changed\14;
            void $changed\13;
            void $changed\12;
            void $composer\12;
            void $composer\10;
            void $changed\5;
            void $changed\4;
            void modifier\3;
            void $changed\3;
            void verticalAlignment\3;
            void horizontalArrangement\3;
            void $composer\3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1852948943, (int)$changed, (int)-1, (String)"com.example.ui.screens.QiblaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QiblaScreen.kt:93)");
            }
            int n = 16;
            boolean bl = false;
            Modifier modifier = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)n));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            int $this$dp\32 = 12;
            boolean $i$f$getDp\2\1002 = false;
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp\32));
            Modifier $this$dp\32 = modifier;
            Arrangement.Horizontal $i$f$getDp\2\1002 = (Arrangement.Horizontal)horizontalOrVertical;
            Alignment.Vertical vertical2 = vertical;
            Composer composer = $composer;
            int n2 = 438;
            boolean bl2 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\3, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\3, (Alignment.Vertical)verticalAlignment\3, (Composer)$composer\3, (int)(0xE & $changed\3 >> 3 | 0x70 & $changed\3 >> 3));
            int n3 = 0x70 & $changed\3 << 3;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\3, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n4 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\3, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\3.getCurrentCompositionLocalMap();
            Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)$composer\3, (Modifier)modifier\3);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            int n5 = 6 | 0x380 & $changed\4 << 6;
            boolean bl4 = false;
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
            Updater.set-impl((Composer)composer2, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n6 = 0xE & $changed\5 >> 6;
            void $composer\9 = $composer\3;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
            int n7 = 6 | 0x70 & $changed\3 >> 6;
            void var34_38 = $composer\9;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\10, (int)-410428054, (String)"C103@4097L11,100@3925L270,106@4216L641:QiblaScreen.kt#2thlc2");
            ImageVector imageVector = LocationOnKt.getLocationOn((Icons.Filled)Icons.INSTANCE.getDefault());
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\10, MaterialTheme.$stable).getPrimary-0d7_KjU();
            int n8 = 24;
            boolean bl10 = false;
            Modifier modifier3 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n8));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)"Location", (Modifier)modifier3, (long)l, (Composer)$composer\10, (int)432, (int)0);
            modifier3 = $composer\10;
            n8 = 0;
            boolean bl11 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\12, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier4 = (Modifier)Modifier.Companion;
            Arrangement.Vertical vertical3 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontal = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical3, (Alignment.Horizontal)horizontal, (Composer)$composer\12, (int)(0xE & $changed\12 >> 3 | 0x70 & $changed\12 >> 3));
            int n9 = 0x70 & $changed\12 << 3;
            boolean bl12 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\12, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n10 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\12, (int)0);
            CompositionLocalMap compositionLocalMap2 = $composer\12.getCurrentCompositionLocalMap();
            Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\12, (Modifier)modifier4);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            int n11 = 6 | 0x380 & $changed\13 << 6;
            boolean bl13 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\12, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\12.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\12.startReusableNode();
            if ($composer\12.getInserting()) {
                void factory\14;
                $composer\12.createNode((Function0)factory\14);
            } else {
                $composer\12.useNode();
            }
            Composer composer4 = Updater.constructor-impl((Composer)$composer\12);
            boolean bl14 = false;
            Updater.set-impl((Composer)composer4, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl15 = false;
            Composer composer5 = composer4;
            boolean bl16 = false;
            if (composer5.getInserting() || !Intrinsics.areEqual((Object)composer5.rememberedValue(), (Object)n10)) {
                composer5.updateRememberedValue((Object)n10);
                composer4.apply((Object)n10, function22);
            }
            Updater.set-impl((Composer)composer4, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n12 = 0xE & $changed\14 >> 6;
            void $composer\18 = $composer\12;
            boolean bl17 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\18, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n13 = 6 | 0x70 & $changed\12 >> 6;
            void var64_67 = $composer\18;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl18 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-1876332722, (String)"C109@4354L10,111@4486L11,107@4249L282,115@4709L10,116@4781L11,113@4556L279:QiblaScreen.kt#2thlc2");
            String string = QiblaScreenKt.QiblaScreen$lambda$3((State<String>)$locationName$delegate);
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\19, MaterialTheme.$stable).getTitleMedium();
            Object object = FontWeight.Companion.getBold();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\19, MaterialTheme.$stable).getPrimary-0d7_KjU();
            TextKt.Text--4IGK_g((String)string, null, (long)l2, (long)0L, null, (FontWeight)object, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\19, (int)196608, (int)0, (int)65498);
            object = "Lat: %.4f\u00b0, Lng: %.4f\u00b0";
            Object[] objectArray = new Object[]{QiblaScreenKt.QiblaScreen$lambda$1((State<Double>)$latitude$delegate), QiblaScreenKt.QiblaScreen$lambda$2((State<Double>)$longitude$delegate)};
            String string2 = String.format((String)object, Arrays.copyOf(objectArray, objectArray.length));
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"format(...)");
            string = string2;
            textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\19, MaterialTheme.$stable).getBodySmall();
            long l3 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\19, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
            TextKt.Text--4IGK_g((String)string, null, (long)l3, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\19, (int)0, (int)0, (int)65530);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\18);
            $composer\12.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\12);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\12);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\12);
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
    private static final Unit QiblaScreen$lambda$37$lambda$36$lambda$17(State $locationName$delegate, State $latitude$delegate, State $longitude$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C90@3485L11,90@3443L62,91@3548L38,92@3601L1288,85@3227L1662:QiblaScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1804729151, (int)$changed, (int)-1, (String)"com.example.ui.screens.QiblaScreen.<anonymous>.<anonymous>.<anonymous> (QiblaScreen.kt:85)");
            }
            int n = 20;
            boolean bl = false;
            int n2 = 2;
            boolean bl2 = false;
            CardKt.Card((Modifier)TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"qibla_info_card"), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), (CardElevation)CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl((float)n2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, 6 | CardDefaults.$stable << 18, 62), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1852948943, (boolean)true, (arg_0, arg_1, arg_2) -> QiblaScreenKt.QiblaScreen$lambda$37$lambda$36$lambda$17$lambda$16($locationName$delegate, $latitude$delegate, $longitude$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196614, (int)16);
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
    private static final Unit QiblaScreen$lambda$37$lambda$36$lambda$23$lambda$22$lambda$19(double $qiblaBearing, State $lang$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C133@5345L841:QiblaScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\9;
            void $changed\4;
            void $changed\3;
            void modifier\2;
            void $changed\2;
            void horizontalAlignment\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1984546508, (int)$changed, (int)-1, (String)"com.example.ui.screens.QiblaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QiblaScreen.kt:133)");
            }
            int $this$dp\22 = 16;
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
            void var31_32 = $composer\8;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)1421617229, (String)"C139@5715L10,140@5789L11,137@5536L298,144@5983L10,146@6119L11,142@5859L305:QiblaScreen.kt#2thlc2");
            Object object = Intrinsics.areEqual((Object)QiblaScreenKt.QiblaScreen$lambda$0((State<String>)$lang$delegate), (Object)"ar") ? "\u0627\u062a\u062c\u0627\u0647 \u0627\u0644\u0642\u0628\u0644\u0629" : (Intrinsics.areEqual((Object)QiblaScreenKt.QiblaScreen$lambda$0((State<String>)$lang$delegate), (Object)"am") ? "\u12e8\u1242\u1265\u120b \u12a0\u1245\u1323\u132b" : "Qibla Angle");
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\9, MaterialTheme.$stable).getLabelMedium();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getPrimary-0d7_KjU();
            TextKt.Text--4IGK_g((String)object, null, (long)l, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\9, (int)0, (int)0, (int)65530);
            object = MathKt.roundToInt((double)$qiblaBearing) + "\u00b0";
            textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\9, MaterialTheme.$stable).getHeadlineMedium();
            FontWeight fontWeight = FontWeight.Companion.getBlack();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getPrimary-0d7_KjU();
            TextKt.Text--4IGK_g((String)object, null, (long)l2, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\9, (int)196608, (int)0, (int)65498);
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
    private static final Unit QiblaScreen$lambda$37$lambda$36$lambda$23$lambda$22$lambda$21(float $currentHeading, State $lang$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C155@6436L872:QiblaScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\9;
            void $changed\4;
            void $changed\3;
            void modifier\2;
            void $changed\2;
            void horizontalAlignment\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)798688579, (int)$changed, (int)-1, (String)"com.example.ui.screens.QiblaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QiblaScreen.kt:155)");
            }
            int $this$dp\22 = 16;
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
            void var30_32 = $composer\8;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-1314456649, (String)"C161@6809L10,162@6883L11,159@6627L314,166@7092L10,168@7228L11,164@6966L320:QiblaScreen.kt#2thlc2");
            Object object = Intrinsics.areEqual((Object)QiblaScreenKt.QiblaScreen$lambda$0((State<String>)$lang$delegate), (Object)"ar") ? "\u0627\u062a\u062c\u0627\u0647 \u0627\u0644\u0628\u0648\u0635\u0644\u0629" : (Intrinsics.areEqual((Object)QiblaScreenKt.QiblaScreen$lambda$0((State<String>)$lang$delegate), (Object)"am") ? "\u12e8\u1235\u120d\u12ad \u12a0\u1245\u1323\u132b" : "Phone Heading");
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\9, MaterialTheme.$stable).getLabelMedium();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getOnSecondaryContainer-0d7_KjU();
            TextKt.Text--4IGK_g((String)object, null, (long)l, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\9, (int)0, (int)0, (int)65530);
            object = MathKt.roundToInt((float)$currentHeading) + "\u00b0";
            textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\9, MaterialTheme.$stable).getHeadlineMedium();
            FontWeight fontWeight = FontWeight.Companion.getBlack();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getOnSecondaryContainer-0d7_KjU();
            TextKt.Text--4IGK_g((String)object, null, (long)l2, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\9, (int)196608, (int)0, (int)65498);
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
    private static final Unit QiblaScreen$lambda$37$lambda$36$lambda$23(double $qiblaBearing, State $lang$delegate, float $currentHeading, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C125@4976L2364:QiblaScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\9;
            void $changed\4;
            void $changed\3;
            void modifier\2;
            void $changed\2;
            void horizontalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1294487178, (int)$changed, (int)-1, (String)"com.example.ui.screens.QiblaScreen.<anonymous>.<anonymous>.<anonymous> (QiblaScreen.kt:125)");
            }
            Modifier modifier = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            int $this$dp\22 = 16;
            boolean bl = false;
            Arrangement.Horizontal $this$dp\22 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp\22));
            Composer composer = $composer;
            int n = 54;
            boolean bl2 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Alignment.Vertical vertical = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\2, (Alignment.Vertical)vertical, (Composer)$composer\2, (int)(0xE & $changed\2 >> 3 | 0x70 & $changed\2 >> 3));
            int n2 = 0x70 & $changed\2 << 3;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n3 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\2, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\2.getCurrentCompositionLocalMap();
            Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)$composer\2, (Modifier)modifier\2);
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
            Updater.set-impl((Composer)composer2, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n5 = 0xE & $changed\4 >> 6;
            void $composer\8 = $composer\2;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
            int n6 = 6 | 0x70 & $changed\2 >> 6;
            void var32_33 = $composer\8;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)1952717112, (String)"C131@5275L11,131@5233L71,132@5323L881,129@5133L1071,153@6364L11,153@6322L73,154@6414L912,151@6222L1104:QiblaScreen.kt#2thlc2");
            CardKt.Card((Modifier)RowScope.weight$default((RowScope)rowScope, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), null, (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getPrimaryContainer-0d7_KjU(), 0L, 0L, 0L, (Composer)$composer\9, CardDefaults.$stable << 12, 14), null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1984546508, (boolean)true, (arg_0, arg_1, arg_2) -> QiblaScreenKt.QiblaScreen$lambda$37$lambda$36$lambda$23$lambda$22$lambda$19($qiblaBearing, $lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer\9, (int)54)), (Composer)$composer\9, (int)196608, (int)26);
            CardKt.Card((Modifier)RowScope.weight$default((RowScope)rowScope, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), null, (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getSecondaryContainer-0d7_KjU(), 0L, 0L, 0L, (Composer)$composer\9, CardDefaults.$stable << 12, 14), null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)798688579, (boolean)true, (arg_0, arg_1, arg_2) -> QiblaScreenKt.QiblaScreen$lambda$37$lambda$36$lambda$23$lambda$22$lambda$21($currentHeading, $lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer\9, (int)54)), (Composer)$composer\9, (int)196608, (int)26);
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
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    private static final Unit QiblaScreen$lambda$37$lambda$36$lambda$32$lambda$31$lambda$30$lambda$29(long $primaryColor, float $currentHeading, double $needleAngle, long $goldColor, long $dialColor, DrawScope $this$Canvas) {
        void $this$rotate_u2dRg1IO4c\6;
        IntProgression intProgression;
        float f;
        DrawScope drawScope;
        Intrinsics.checkNotNullParameter((Object)$this$Canvas, (String)"$this$Canvas");
        float radius = Size.getMinDimension-impl((long)$this$Canvas.getSize-NH-jbRc()) / 2.0f;
        long center = OffsetKt.Offset((float)(Size.getWidth-impl((long)$this$Canvas.getSize-NH-jbRc()) / 2.0f), (float)(Size.getHeight-impl((long)$this$Canvas.getSize-NH-jbRc()) / 2.0f));
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$Canvas, (long)$primaryColor, (float)(radius - 8.0f), (long)0L, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(4.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)108, null);
        DrawScope drawScope2 = $this$Canvas;
        float f2 = -$currentHeading;
        long l = center;
        boolean bl = false;
        void $this$withTransform\2 = drawScope;
        boolean bl2 = false;
        DrawContext drawContext = $this$withTransform\2.getDrawContext();
        boolean bl3 = false;
        long l2 = drawContext.getSize-NH-jbRc();
        drawContext.getCanvas().save();
        try {
            DrawTransform drawTransform = drawContext.getTransform();
            boolean bl4 = false;
            drawTransform.rotate-Uv8p0NA(f, l);
            void $this$QiblaScreen_u24lambda_u2437_u24lambda_u2436_u24lambda_u2432_u24lambda_u2431_u24lambda_u2430_u24lambda_u2429_u24lambda_u2425\5 = $this$withTransform\2;
            boolean bl5 = false;
            intProgression = RangesKt.step((IntProgression)((IntProgression)RangesKt.until((int)0, (int)360)), (int)30);
            int n = intProgression.getFirst();
            int n2 = intProgression.getLast();
            int n3 = intProgression.getStep();
            if (n3 > 0 && n <= n2 || n3 < 0 && n2 <= n) {
                while (true) {
                    double d = Math.toRadians(n);
                    long l3 = OffsetKt.Offset((float)(Offset.getX-impl((long)center) + (radius - 20.0f) * (float)Math.sin(d)), (float)(Offset.getY-impl((long)center) - (radius - 20.0f) * (float)Math.cos(d)));
                    long l4 = OffsetKt.Offset((float)(Offset.getX-impl((long)center) + (radius - 8.0f) * (float)Math.sin(d)), (float)(Offset.getY-impl((long)center) - (radius - 8.0f) * (float)Math.cos(d)));
                    DrawScope.drawLine-NGM6Ib0$default((DrawScope)$this$QiblaScreen_u24lambda_u2437_u24lambda_u2436_u24lambda_u2432_u24lambda_u2431_u24lambda_u2430_u24lambda_u2429_u24lambda_u2425\5, (long)$dialColor, (long)l3, (long)l4, (float)3.0f, (int)0, null, (float)0.0f, null, (int)0, (int)496, null);
                    if (n != n2) {
                        n += n3;
                        continue;
                    }
                    break;
                }
            }
        }
        finally {
            drawContext.getCanvas().restore();
            drawContext.setSize-uvyYCjk(l2);
        }
        drawScope = $this$Canvas;
        f = (float)$needleAngle;
        long l5 = center;
        boolean bl6 = false;
        void $this$withTransform\7 = $this$rotate_u2dRg1IO4c\6;
        boolean bl7 = false;
        DrawContext drawContext2 = $this$withTransform\7.getDrawContext();
        boolean bl8 = false;
        long l6 = drawContext2.getSize-NH-jbRc();
        drawContext2.getCanvas().save();
        try {
            Path path;
            void degrees\6;
            DrawTransform drawTransform = drawContext2.getTransform();
            boolean bl9 = false;
            drawTransform.rotate-Uv8p0NA((float)degrees\6, l5);
            void $this$QiblaScreen_u24lambda_u2437_u24lambda_u2436_u24lambda_u2432_u24lambda_u2431_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428\10 = $this$withTransform\7;
            boolean bl10 = false;
            IntProgression intProgression2 = intProgression = AndroidPath_androidKt.Path();
            boolean bl11 = false;
            intProgression2.moveTo(Offset.getX-impl((long)center), Offset.getY-impl((long)center) - radius + 30.0f);
            intProgression2.lineTo(Offset.getX-impl((long)center) - 12.0f, Offset.getY-impl((long)center));
            intProgression2.lineTo(Offset.getX-impl((long)center), Offset.getY-impl((long)center));
            intProgression2.close();
            IntProgression intProgression3 = intProgression;
            Path path2 = path = AndroidPath_androidKt.Path();
            boolean bl12 = false;
            path2.moveTo(Offset.getX-impl((long)center), Offset.getY-impl((long)center) - radius + 30.0f);
            path2.lineTo(Offset.getX-impl((long)center) + 12.0f, Offset.getY-impl((long)center));
            path2.lineTo(Offset.getX-impl((long)center), Offset.getY-impl((long)center));
            path2.close();
            Path path3 = path;
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$QiblaScreen_u24lambda_u2437_u24lambda_u2436_u24lambda_u2432_u24lambda_u2431_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428\10, (Path)intProgression3, (long)$goldColor, (float)0.0f, null, null, (int)0, (int)60, null);
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$QiblaScreen_u24lambda_u2437_u24lambda_u2436_u24lambda_u2432_u24lambda_u2431_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428\10, (Path)path3, (long)$primaryColor, (float)0.0f, null, null, (int)0, (int)60, null);
            DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$QiblaScreen_u24lambda_u2437_u24lambda_u2436_u24lambda_u2432_u24lambda_u2431_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428\10, (long)$goldColor, (float)12.0f, (long)OffsetKt.Offset((float)Offset.getX-impl((long)center), (float)(Offset.getY-impl((long)center) - radius + 25.0f)), (float)0.0f, null, null, (int)0, (int)120, null);
        }
        finally {
            drawContext2.getCanvas().restore();
            drawContext2.setSize-uvyYCjk(l6);
        }
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$Canvas, (long)$primaryColor, (float)14.0f, (long)center, (float)0.0f, null, null, (int)0, (int)120, null);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$Canvas, (long)$goldColor, (float)6.0f, (long)center, (float)0.0f, null, null, (int)0, (int)120, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit QiblaScreen$lambda$37$lambda$36$lambda$32(State $isSensorAvailable$delegate, MutableState $manualOffset$delegate, float $currentHeading, double $needleAngle, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C184@7695L11,185@7762L11,190@7992L485,177@7411L4590:QiblaScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\13;
            void $composer\12;
            void $changed\7;
            void $changed\6;
            void modifier\5;
            void $changed\5;
            void contentAlignment\5;
            void $composer\5;
            Object object2;
            Alignment alignment;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1997083017, (int)$changed, (int)-1, (String)"com.example.ui.screens.QiblaScreen.<anonymous>.<anonymous>.<anonymous> (QiblaScreen.kt:177)");
            }
            int $this$dp\22 = 280;
            boolean $i$f$getDp\1\1812 = false;
            Color[] $this$dp\22 = new Color[]{Color.box-impl((long)MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU()), Color.box-impl((long)Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimaryContainer-0d7_KjU(), (float)0.2f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))};
            Modifier modifier = TestTagKt.testTag((Modifier)BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)$this$dp\22)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])$this$dp\22), (long)0L, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (String)"compass_wheel_area");
            Boolean bl = QiblaScreenKt.QiblaScreen$lambda$7((State<Boolean>)$isSensorAvailable$delegate);
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)653621500, (String)"CC(remember):QiblaScreen.kt#9igjgp");
            Composer $i$f$getDp\1\1812 = $composer;
            boolean bl2 = $composer.changed((Object)$isSensorAvailable$delegate);
            boolean $i$f$cache\2\1922 = false;
            Object it\32 = alignment.rememberedValue();
            boolean bl3 = false;
            if (bl2 || it\32 == Composer.Companion.getEmpty()) {
                Boolean bl4 = bl;
                Modifier modifier2 = modifier;
                boolean bl5 = false;
                Function2 function2 = (Function2)new Function2<PointerInputScope, Continuation<? super Unit>, Object>((State<Boolean>)$isSensorAvailable$delegate, (MutableState<Float>)$manualOffset$delegate, null){
                    int label;
                    private /* synthetic */ Object L$0;
                    final /* synthetic */ State<Boolean> $isSensorAvailable$delegate;
                    final /* synthetic */ MutableState<Float> $manualOffset$delegate;
                    {
                        this.$isSensorAvailable$delegate = $isSensorAvailable$delegate;
                        this.$manualOffset$delegate = $manualOffset$delegate;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object $result) {
                        PointerInputScope pointerInputScope = (PointerInputScope)this.L$0;
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void $this$pointerInput;
                                ResultKt.throwOnFailure((Object)$result);
                                if (QiblaScreenKt.access$QiblaScreen$lambda$7(this.$isSensorAvailable$delegate)) return Unit.INSTANCE;
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$pointerInput);
                                this.label = 1;
                                Object object2 = DragGestureDetectorKt.detectDragGestures$default((PointerInputScope)$this$pointerInput, null, null, null, (arg_0, arg_1) -> QiblaScreen.2.1.3.1.1.invokeSuspend$lambda$0(this.$manualOffset$delegate, arg_0, arg_1), (Continuation)((Continuation)this), (int)7, null);
                                if (object2 != object) return Unit.INSTANCE;
                                return object;
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
                                Object object2 = $result;
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        var var3_3 = new /* invalid duplicate definition of identical inner class */;
                        var3_3.L$0 = value;
                        return (Continuation)var3_3;
                    }

                    public final Object invoke(PointerInputScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }

                    private static final Unit invokeSuspend$lambda$0(MutableState $manualOffset$delegate, PointerInputChange change, Offset dragAmount) {
                        change.consume();
                        float delta = Offset.getX-impl((long)dragAmount.unbox-impl()) * 0.5f;
                        QiblaScreenKt.access$QiblaScreen$lambda$10($manualOffset$delegate, (QiblaScreenKt.access$QiblaScreen$lambda$9($manualOffset$delegate) - delta + 360.0f) % 360.0f);
                        return Unit.INSTANCE;
                    }
                };
                modifier = modifier2;
                bl = bl4;
                Function2 function22 = function2;
                alignment.updateRememberedValue((Object)function22);
                object2 = function22;
            } else {
                object2 = it\32;
            }
            $this$dp\22 = (Color[])object2;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            $this$dp\22 = SuspendingPointerInputFilterKt.pointerInput((Modifier)modifier, (Object)bl, (Function2)$this$dp\22);
            alignment = Alignment.Companion.getCenter();
            Composer $i$f$cache\2\1922 = $composer;
            int it\32 = 48;
            boolean bl6 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\5, (int)733328855, (String)"CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            boolean bl7 = false;
            MeasurePolicy measurePolicy = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment\5, (boolean)bl7);
            int function22 = 0x70 & $changed\5 << 3;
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
            void var33_41 = $composer\11;
            BoxScope boxScope = (BoxScope)BoxScopeInstance.INSTANCE;
            boolean bl14 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\12, (int)-569224506, (String)"C202@8596L11,203@8662L11,204@8729L11,206@8836L3151,206@8794L3193:QiblaScreen.kt#2thlc2");
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\12, MaterialTheme.$stable).getPrimary-0d7_KjU();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\12, MaterialTheme.$stable).getTertiary-0d7_KjU();
            long l3 = Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\12, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), (float)0.3f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            Modifier modifier4 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\12, (int)2059856364, (String)"CC(remember):QiblaScreen.kt#9igjgp");
            void var42_47 = $composer\12;
            boolean bl15 = $composer\12.changed(l) | $composer\12.changed($currentHeading) | $composer\12.changed(l3) | $composer\12.changed($needleAngle) | $composer\12.changed(l2);
            boolean bl16 = false;
            Object object3 = $this$cache\13.rememberedValue();
            boolean bl17 = false;
            if (bl15 || object3 == Composer.Companion.getEmpty()) {
                Modifier modifier5 = modifier4;
                boolean bl18 = false;
                modifier4 = modifier5;
                Function1 function1 = arg_0 -> QiblaScreenKt.QiblaScreen$lambda$37$lambda$36$lambda$32$lambda$31$lambda$30$lambda$29(l, $currentHeading, $needleAngle, l2, l3, arg_0);
                $this$cache\13.updateRememberedValue((Object)function1);
                object = function1;
            } else {
                object = object3;
            }
            Function1 function1 = (Function1)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\12);
            CanvasKt.Canvas((Modifier)modifier4, (Function1)function1, (Composer)$composer\12, (int)6);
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

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit QiblaScreen$lambda$37$lambda$36$lambda$35$lambda$34(State $isSensorAvailable$delegate, State $lang$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C283@12414L1039:QiblaScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\10;
            void $changed\5;
            void $changed\4;
            void modifier\3;
            void $changed\3;
            void verticalAlignment\3;
            void horizontalArrangement\3;
            void $composer\3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-150111766, (int)$changed, (int)-1, (String)"com.example.ui.screens.QiblaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QiblaScreen.kt:283)");
            }
            int n = 16;
            boolean bl = false;
            Modifier modifier = PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n));
            Alignment.Vertical vertical = Alignment.Companion.getTop();
            int $this$dp\32 = 12;
            boolean $i$f$getDp\2\2882 = false;
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp\32));
            Modifier $this$dp\32 = modifier;
            Arrangement.Horizontal $i$f$getDp\2\2882 = (Arrangement.Horizontal)horizontalOrVertical;
            Alignment.Vertical vertical2 = vertical;
            Composer composer = $composer;
            int n2 = 438;
            boolean bl2 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\3, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\3, (Alignment.Vertical)verticalAlignment\3, (Composer)$composer\3, (int)(0xE & $changed\3 >> 3 | 0x70 & $changed\3 >> 3));
            int n3 = 0x70 & $changed\3 << 3;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\3, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n4 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\3, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\3.getCurrentCompositionLocalMap();
            Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)$composer\3, (Modifier)modifier\3);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            int n5 = 6 | 0x380 & $changed\4 << 6;
            boolean bl4 = false;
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
            Updater.set-impl((Composer)composer2, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n6 = 0xE & $changed\5 >> 6;
            void $composer\9 = $composer\3;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
            int n7 = 6 | 0x70 & $changed\3 >> 6;
            void var33_37 = $composer\9;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\10, (int)-1715932356, (String)"C291@12865L11,288@12642L321,300@13316L10,301@13385L11,294@12984L451:QiblaScreen.kt#2thlc2");
            Object object = QiblaScreenKt.QiblaScreen$lambda$7((State<Boolean>)$isSensorAvailable$delegate) ? CompassCalibrationKt.getCompassCalibration((Icons.Filled)Icons.INSTANCE.getDefault()) : InfoKt.getInfo((Icons.Filled)Icons.INSTANCE.getDefault());
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\10, MaterialTheme.$stable).getPrimary-0d7_KjU();
            int n8 = 24;
            boolean bl10 = false;
            Modifier modifier3 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)n8));
            IconKt.Icon-ww6aTOc((ImageVector)object, (String)"Info", (Modifier)modifier3, (long)l, (Composer)$composer\10, (int)432, (int)0);
            object = QiblaScreenKt.QiblaScreen$lambda$7((State<Boolean>)$isSensorAvailable$delegate) ? IslamicTranslations.INSTANCE.get("compass_calibration", QiblaScreenKt.QiblaScreen$lambda$0((State<String>)$lang$delegate)) : IslamicTranslations.INSTANCE.get("compass_not_supported", QiblaScreenKt.QiblaScreen$lambda$0((State<String>)$lang$delegate));
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\10, MaterialTheme.$stable).getBodyMedium();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\10, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
            TextKt.Text--4IGK_g((String)object, null, (long)l2, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\10, (int)0, (int)0, (int)65530);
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
    private static final Unit QiblaScreen$lambda$37$lambda$36$lambda$35(State $isSensorAvailable$delegate, State $lang$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C281@12335L11,281@12293L88,282@12396L1071,276@12068L1399:QiblaScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1595288440, (int)$changed, (int)-1, (String)"com.example.ui.screens.QiblaScreen.<anonymous>.<anonymous>.<anonymous> (QiblaScreen.kt:276)");
            }
            int n = 16;
            boolean bl = false;
            CardKt.Card((Modifier)TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"compass_calibration_card"), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-150111766, (boolean)true, (arg_0, arg_1, arg_2) -> QiblaScreenKt.QiblaScreen$lambda$37$lambda$36$lambda$35$lambda$34($isSensorAvailable$delegate, $lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196614, (int)24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit QiblaScreen$lambda$37$lambda$36(State $locationName$delegate, State $latitude$delegate, State $longitude$delegate, double $qiblaBearing, State $lang$delegate, float $currentHeading, State $isSensorAvailable$delegate, MutableState $manualOffset$delegate, double $needleAngle, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter((Object)$this$LazyColumn, (String)"$this$LazyColumn");
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)1804729151, (boolean)true, (arg_0, arg_1, arg_2) -> QiblaScreenKt.QiblaScreen$lambda$37$lambda$36$lambda$17($locationName$delegate, $latitude$delegate, $longitude$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-1294487178, (boolean)true, (arg_0, arg_1, arg_2) -> QiblaScreenKt.QiblaScreen$lambda$37$lambda$36$lambda$23($qiblaBearing, $lang$delegate, $currentHeading, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-1997083017, (boolean)true, (arg_0, arg_1, arg_2) -> QiblaScreenKt.QiblaScreen$lambda$37$lambda$36$lambda$32($isSensorAvailable$delegate, $manualOffset$delegate, $currentHeading, $needleAngle, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)1595288440, (boolean)true, (arg_0, arg_1, arg_2) -> QiblaScreenKt.QiblaScreen$lambda$37$lambda$36$lambda$35($isSensorAvailable$delegate, $lang$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        return Unit.INSTANCE;
    }

    private static final Unit QiblaScreen$lambda$38(IslamicViewModel $viewModel, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        QiblaScreenKt.QiblaScreen($viewModel, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ boolean access$QiblaScreen$lambda$7(State $isSensorAvailable$delegate) {
        return QiblaScreenKt.QiblaScreen$lambda$7((State<Boolean>)$isSensorAvailable$delegate);
    }

    public static final /* synthetic */ void access$QiblaScreen$lambda$10(MutableState $manualOffset$delegate, float f) {
        QiblaScreenKt.QiblaScreen$lambda$10((MutableState<Float>)$manualOffset$delegate, f);
    }

    public static final /* synthetic */ float access$QiblaScreen$lambda$9(MutableState $manualOffset$delegate) {
        return QiblaScreenKt.QiblaScreen$lambda$9((MutableState<Float>)$manualOffset$delegate);
    }
}
