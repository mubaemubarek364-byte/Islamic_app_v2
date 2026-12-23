/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.gestures.FlingBehavior
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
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
 *  androidx.compose.material.icons.filled.BookKt
 *  androidx.compose.material.icons.filled.CalendarMonthKt
 *  androidx.compose.material.icons.filled.CheckKt
 *  androidx.compose.material.icons.filled.ChevronRightKt
 *  androidx.compose.material.icons.filled.LanguageKt
 *  androidx.compose.material.icons.filled.LocationOnKt
 *  androidx.compose.material.icons.filled.PaletteKt
 *  androidx.compose.material.icons.filled.ShareKt
 *  androidx.compose.material3.AndroidAlertDialog_androidKt
 *  androidx.compose.material3.ButtonKt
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
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.AndroidCompositionLocals_androidKt
 *  androidx.compose.ui.platform.TestTagKt
 *  androidx.compose.ui.semantics.Role
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Triple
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

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.material.icons.filled.BookKt;
import androidx.compose.material.icons.filled.CalendarMonthKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.ChevronRightKt;
import androidx.compose.material.icons.filled.LanguageKt;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.material.icons.filled.PaletteKt;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import com.example.data.PrayerTimesCalculator;
import com.example.ui.IslamicViewModel;
import com.example.ui.screens.ComposableSingletons$SettingsScreenKt;
import com.example.ui.translation.IslamicTranslations;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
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

@Metadata(mv={2, 2, 0}, k=2, xi=48, d1={"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007\u00b2\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002\u00b2\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002\u00b2\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u000e\u001a\u00020\tX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0011\u001a\u00020\u0010X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0012\u001a\u00020\u0010X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0013\u001a\u00020\u0010X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0014\u001a\u00020\u0010X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0015\u001a\u00020\tX\u008a\u0084\u0002"}, d2={"SettingsScreen", "", "viewModel", "Lcom/example/ui/IslamicViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/ui/IslamicViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "lang", "", "calcMethod", "Lcom/example/data/PrayerTimesCalculator$CalculationMethod;", "juristicMethod", "Lcom/example/data/PrayerTimesCalculator$AsrJuristic;", "locationName", "showLanguageDialog", "", "showLocationDialog", "showCalcDialog", "showJuristicDialog", "showThemeDialog", "themeMode"})
@SourceDebugExtension(value={"SMAP\nSettingsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsScreen.kt\ncom/example/ui/screens/SettingsScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 12 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,583:1\n1225#2,6:584\n1225#2,6:590\n1225#2,6:596\n1225#2,6:602\n1225#2,6:610\n1225#2,6:616\n1225#2,6:623\n1225#2,6:630\n1225#2,6:637\n1225#2,6:780\n1225#2,6:908\n1225#2,6:1036\n1225#2,6:1164\n1225#2,6:1296\n1225#2,6:1341\n1225#2,6:1389\n1225#2,6:1395\n1225#2,6:1403\n1225#2,6:1531\n1225#2,6:1539\n1225#2,6:1584\n1225#2,6:1632\n1225#2,6:1677\n1225#2,6:1725\n1225#2,6:1770\n1225#2,6:1859\n1225#2,6:1904\n148#3:608\n148#3:609\n148#3:622\n148#3:629\n148#3:636\n148#3:643\n148#3:660\n148#3:693\n148#3:786\n148#3:787\n148#3:788\n148#3:821\n148#3:914\n148#3:915\n148#3:916\n148#3:949\n148#3:1042\n148#3:1043\n148#3:1044\n148#3:1077\n148#3:1170\n148#3:1171\n148#3:1176\n148#3:1209\n148#3:1302\n148#3:1347\n148#3:1401\n148#3:1402\n148#3:1409\n148#3:1410\n148#3:1443\n148#3:1537\n148#3:1538\n148#3:1545\n148#3:1590\n148#3:1638\n148#3:1683\n148#3:1731\n148#3:1776\n148#3:1865\n148#3:1910\n81#4:644\n81#4:645\n81#4:646\n81#4:647\n81#4:648\n107#4,2:649\n81#4:651\n107#4,2:652\n81#4:654\n107#4,2:655\n81#4:657\n107#4,2:658\n81#4:1172\n107#4,2:1173\n81#4:1175\n98#5,3:661\n101#5:692\n98#5:694\n94#5,7:695\n101#5:730\n105#5:775\n105#5:779\n98#5,3:789\n101#5:820\n98#5:822\n94#5,7:823\n101#5:858\n105#5:903\n105#5:907\n98#5,3:917\n101#5:948\n98#5:950\n94#5,7:951\n101#5:986\n105#5:1031\n105#5:1035\n98#5,3:1045\n101#5:1076\n98#5:1078\n94#5,7:1079\n101#5:1114\n105#5:1159\n105#5:1163\n98#5,3:1177\n101#5:1208\n98#5:1210\n94#5,7:1211\n101#5:1246\n105#5:1291\n105#5:1295\n98#5,3:1348\n101#5:1379\n105#5:1383\n98#5,3:1411\n101#5:1442\n98#5:1444\n94#5,7:1445\n101#5:1480\n105#5:1525\n105#5:1529\n98#5,3:1591\n101#5:1622\n105#5:1626\n98#5,3:1684\n101#5:1715\n105#5:1719\n98#5,3:1777\n101#5:1808\n105#5:1853\n98#5,3:1911\n101#5:1942\n105#5:1946\n78#6,6:664\n85#6,4:679\n89#6,2:689\n78#6,6:702\n85#6,4:717\n89#6,2:727\n78#6,6:739\n85#6,4:754\n89#6,2:764\n93#6:770\n93#6:774\n93#6:778\n78#6,6:792\n85#6,4:807\n89#6,2:817\n78#6,6:830\n85#6,4:845\n89#6,2:855\n78#6,6:867\n85#6,4:882\n89#6,2:892\n93#6:898\n93#6:902\n93#6:906\n78#6,6:920\n85#6,4:935\n89#6,2:945\n78#6,6:958\n85#6,4:973\n89#6,2:983\n78#6,6:995\n85#6,4:1010\n89#6,2:1020\n93#6:1026\n93#6:1030\n93#6:1034\n78#6,6:1048\n85#6,4:1063\n89#6,2:1073\n78#6,6:1086\n85#6,4:1101\n89#6,2:1111\n78#6,6:1123\n85#6,4:1138\n89#6,2:1148\n93#6:1154\n93#6:1158\n93#6:1162\n78#6,6:1180\n85#6,4:1195\n89#6,2:1205\n78#6,6:1218\n85#6,4:1233\n89#6,2:1243\n78#6,6:1255\n85#6,4:1270\n89#6,2:1280\n93#6:1286\n93#6:1290\n93#6:1294\n78#6,6:1311\n85#6,4:1326\n89#6,2:1336\n78#6,6:1351\n85#6,4:1366\n89#6,2:1376\n93#6:1382\n93#6:1387\n78#6,6:1414\n85#6,4:1429\n89#6,2:1439\n78#6,6:1452\n85#6,4:1467\n89#6,2:1477\n78#6,6:1489\n85#6,4:1504\n89#6,2:1514\n93#6:1520\n93#6:1524\n93#6:1528\n78#6,6:1554\n85#6,4:1569\n89#6,2:1579\n78#6,6:1594\n85#6,4:1609\n89#6,2:1619\n93#6:1625\n93#6:1630\n78#6,6:1647\n85#6,4:1662\n89#6,2:1672\n78#6,6:1687\n85#6,4:1702\n89#6,2:1712\n93#6:1718\n93#6:1723\n78#6,6:1740\n85#6,4:1755\n89#6,2:1765\n78#6,6:1780\n85#6,4:1795\n89#6,2:1805\n78#6,6:1817\n85#6,4:1832\n89#6,2:1842\n93#6:1848\n93#6:1852\n93#6:1857\n78#6,6:1874\n85#6,4:1889\n89#6,2:1899\n78#6,6:1914\n85#6,4:1929\n89#6,2:1939\n93#6:1945\n93#6:1950\n368#7,9:670\n377#7:691\n368#7,9:708\n377#7:729\n368#7,9:745\n377#7:766\n378#7,2:768\n378#7,2:772\n378#7,2:776\n368#7,9:798\n377#7:819\n368#7,9:836\n377#7:857\n368#7,9:873\n377#7:894\n378#7,2:896\n378#7,2:900\n378#7,2:904\n368#7,9:926\n377#7:947\n368#7,9:964\n377#7:985\n368#7,9:1001\n377#7:1022\n378#7,2:1024\n378#7,2:1028\n378#7,2:1032\n368#7,9:1054\n377#7:1075\n368#7,9:1092\n377#7:1113\n368#7,9:1129\n377#7:1150\n378#7,2:1152\n378#7,2:1156\n378#7,2:1160\n368#7,9:1186\n377#7:1207\n368#7,9:1224\n377#7:1245\n368#7,9:1261\n377#7:1282\n378#7,2:1284\n378#7,2:1288\n378#7,2:1292\n368#7,9:1317\n377#7:1338\n368#7,9:1357\n377#7:1378\n378#7,2:1380\n378#7,2:1385\n368#7,9:1420\n377#7:1441\n368#7,9:1458\n377#7:1479\n368#7,9:1495\n377#7:1516\n378#7,2:1518\n378#7,2:1522\n378#7,2:1526\n368#7,9:1560\n377#7:1581\n368#7,9:1600\n377#7:1621\n378#7,2:1623\n378#7,2:1628\n368#7,9:1653\n377#7:1674\n368#7,9:1693\n377#7:1714\n378#7,2:1716\n378#7,2:1721\n368#7,9:1746\n377#7:1767\n368#7,9:1786\n377#7:1807\n368#7,9:1823\n377#7:1844\n378#7,2:1846\n378#7,2:1850\n378#7,2:1855\n368#7,9:1880\n377#7:1901\n368#7,9:1920\n377#7:1941\n378#7,2:1943\n378#7,2:1948\n4032#8,6:683\n4032#8,6:721\n4032#8,6:758\n4032#8,6:811\n4032#8,6:849\n4032#8,6:886\n4032#8,6:939\n4032#8,6:977\n4032#8,6:1014\n4032#8,6:1067\n4032#8,6:1105\n4032#8,6:1142\n4032#8,6:1199\n4032#8,6:1237\n4032#8,6:1274\n4032#8,6:1330\n4032#8,6:1370\n4032#8,6:1433\n4032#8,6:1471\n4032#8,6:1508\n4032#8,6:1573\n4032#8,6:1613\n4032#8,6:1666\n4032#8,6:1706\n4032#8,6:1759\n4032#8,6:1799\n4032#8,6:1836\n4032#8,6:1893\n4032#8,6:1933\n85#9:731\n81#9,7:732\n88#9:767\n92#9:771\n85#9:859\n81#9,7:860\n88#9:895\n92#9:899\n85#9:987\n81#9,7:988\n88#9:1023\n92#9:1027\n85#9:1115\n81#9,7:1116\n88#9:1151\n92#9:1155\n85#9:1247\n81#9,7:1248\n88#9:1283\n92#9:1287\n85#9:1303\n81#9,7:1304\n88#9:1339\n92#9:1388\n85#9:1481\n81#9,7:1482\n88#9:1517\n92#9:1521\n85#9:1546\n81#9,7:1547\n88#9:1582\n92#9:1631\n85#9:1639\n81#9,7:1640\n88#9:1675\n92#9:1724\n85#9:1732\n81#9,7:1733\n88#9:1768\n85#9:1809\n81#9,7:1810\n88#9:1845\n92#9:1849\n92#9:1858\n85#9:1866\n81#9,7:1867\n88#9:1902\n92#9:1951\n1869#10:1340\n1870#10:1384\n1869#10:1583\n1870#10:1627\n1869#10:1676\n1870#10:1720\n1869#10:1903\n1870#10:1947\n77#11:1530\n13472#12:1769\n13473#12:1854\n*S KotlinDebug\n*F\n+ 1 SettingsScreen.kt\ncom/example/ui/screens/SettingsScreenKt\n*L\n33#1:584,6\n34#1:590,6\n35#1:596,6\n36#1:602,6\n44#1:610,6\n415#1:616,6\n457#1:623,6\n501#1:630,6\n545#1:637,6\n51#1:780,6\n102#1:908,6\n153#1:1036,6\n204#1:1164,6\n316#1:1296,6\n332#1:1341,6\n255#1:1389,6\n262#1:1395,6\n313#1:1403,6\n360#1:1531,6\n418#1:1539,6\n434#1:1584,6\n460#1:1632,6\n478#1:1677,6\n504#1:1725,6\n515#1:1770,6\n548#1:1859,6\n563#1:1904,6\n42#1:608\n43#1:609\n450#1:622\n494#1:629\n538#1:636\n579#1:643\n59#1:660\n65#1:693\n52#1:786\n54#1:787\n110#1:788\n116#1:821\n103#1:914\n105#1:915\n161#1:916\n167#1:949\n154#1:1042\n156#1:1043\n212#1:1044\n218#1:1077\n205#1:1170\n207#1:1171\n270#1:1176\n276#1:1209\n322#1:1302\n336#1:1347\n263#1:1401\n265#1:1402\n348#1:1409\n375#1:1410\n381#1:1443\n368#1:1537\n370#1:1538\n424#1:1545\n438#1:1590\n466#1:1638\n482#1:1683\n510#1:1731\n519#1:1776\n554#1:1865\n567#1:1910\n28#1:644\n29#1:645\n30#1:646\n31#1:647\n33#1:648\n33#1:649,2\n34#1:651\n34#1:652,2\n35#1:654\n35#1:655,2\n36#1:657\n36#1:658,2\n255#1:1172\n255#1:1173,2\n256#1:1175\n56#1:661,3\n56#1:692\n63#1:694\n63#1:695,7\n63#1:730\n63#1:775\n56#1:779\n107#1:789,3\n107#1:820\n114#1:822\n114#1:823,7\n114#1:858\n114#1:903\n107#1:907\n158#1:917,3\n158#1:948\n165#1:950\n165#1:951,7\n165#1:986\n165#1:1031\n158#1:1035\n209#1:1045,3\n209#1:1076\n216#1:1078\n216#1:1079,7\n216#1:1114\n216#1:1159\n209#1:1163\n267#1:1177,3\n267#1:1208\n274#1:1210\n274#1:1211,7\n274#1:1246\n274#1:1291\n267#1:1295\n329#1:1348,3\n329#1:1379\n329#1:1383\n372#1:1411,3\n372#1:1442\n379#1:1444\n379#1:1445,7\n379#1:1480\n379#1:1525\n372#1:1529\n431#1:1591,3\n431#1:1622\n431#1:1626\n475#1:1684,3\n475#1:1715\n475#1:1719\n512#1:1777,3\n512#1:1808\n512#1:1853\n560#1:1911,3\n560#1:1942\n560#1:1946\n56#1:664,6\n56#1:679,4\n56#1:689,2\n63#1:702,6\n63#1:717,4\n63#1:727,2\n72#1:739,6\n72#1:754,4\n72#1:764,2\n72#1:770\n63#1:774\n56#1:778\n107#1:792,6\n107#1:807,4\n107#1:817,2\n114#1:830,6\n114#1:845,4\n114#1:855,2\n123#1:867,6\n123#1:882,4\n123#1:892,2\n123#1:898\n114#1:902\n107#1:906\n158#1:920,6\n158#1:935,4\n158#1:945,2\n165#1:958,6\n165#1:973,4\n165#1:983,2\n174#1:995,6\n174#1:1010,4\n174#1:1020,2\n174#1:1026\n165#1:1030\n158#1:1034\n209#1:1048,6\n209#1:1063,4\n209#1:1073,2\n216#1:1086,6\n216#1:1101,4\n216#1:1111,2\n225#1:1123,6\n225#1:1138,4\n225#1:1148,2\n225#1:1154\n216#1:1158\n209#1:1162\n267#1:1180,6\n267#1:1195,4\n267#1:1205,2\n274#1:1218,6\n274#1:1233,4\n274#1:1243,2\n283#1:1255,6\n283#1:1270,4\n283#1:1280,2\n283#1:1286\n274#1:1290\n267#1:1294\n322#1:1311,6\n322#1:1326,4\n322#1:1336,2\n329#1:1351,6\n329#1:1366,4\n329#1:1376,2\n329#1:1382\n322#1:1387\n372#1:1414,6\n372#1:1429,4\n372#1:1439,2\n379#1:1452,6\n379#1:1467,4\n379#1:1477,2\n388#1:1489,6\n388#1:1504,4\n388#1:1514,2\n388#1:1520\n379#1:1524\n372#1:1528\n424#1:1554,6\n424#1:1569,4\n424#1:1579,2\n431#1:1594,6\n431#1:1609,4\n431#1:1619,2\n431#1:1625\n424#1:1630\n466#1:1647,6\n466#1:1662,4\n466#1:1672,2\n475#1:1687,6\n475#1:1702,4\n475#1:1712,2\n475#1:1718\n466#1:1723\n510#1:1740,6\n510#1:1755,4\n510#1:1765,2\n512#1:1780,6\n512#1:1795,4\n512#1:1805,2\n523#1:1817,6\n523#1:1832,4\n523#1:1842,2\n523#1:1848\n512#1:1852\n510#1:1857\n554#1:1874,6\n554#1:1889,4\n554#1:1899,2\n560#1:1914,6\n560#1:1929,4\n560#1:1939,2\n560#1:1945\n554#1:1950\n56#1:670,9\n56#1:691\n63#1:708,9\n63#1:729\n72#1:745,9\n72#1:766\n72#1:768,2\n63#1:772,2\n56#1:776,2\n107#1:798,9\n107#1:819\n114#1:836,9\n114#1:857\n123#1:873,9\n123#1:894\n123#1:896,2\n114#1:900,2\n107#1:904,2\n158#1:926,9\n158#1:947\n165#1:964,9\n165#1:985\n174#1:1001,9\n174#1:1022\n174#1:1024,2\n165#1:1028,2\n158#1:1032,2\n209#1:1054,9\n209#1:1075\n216#1:1092,9\n216#1:1113\n225#1:1129,9\n225#1:1150\n225#1:1152,2\n216#1:1156,2\n209#1:1160,2\n267#1:1186,9\n267#1:1207\n274#1:1224,9\n274#1:1245\n283#1:1261,9\n283#1:1282\n283#1:1284,2\n274#1:1288,2\n267#1:1292,2\n322#1:1317,9\n322#1:1338\n329#1:1357,9\n329#1:1378\n329#1:1380,2\n322#1:1385,2\n372#1:1420,9\n372#1:1441\n379#1:1458,9\n379#1:1479\n388#1:1495,9\n388#1:1516\n388#1:1518,2\n379#1:1522,2\n372#1:1526,2\n424#1:1560,9\n424#1:1581\n431#1:1600,9\n431#1:1621\n431#1:1623,2\n424#1:1628,2\n466#1:1653,9\n466#1:1674\n475#1:1693,9\n475#1:1714\n475#1:1716,2\n466#1:1721,2\n510#1:1746,9\n510#1:1767\n512#1:1786,9\n512#1:1807\n523#1:1823,9\n523#1:1844\n523#1:1846,2\n512#1:1850,2\n510#1:1855,2\n554#1:1880,9\n554#1:1901\n560#1:1920,9\n560#1:1941\n560#1:1943,2\n554#1:1948,2\n56#1:683,6\n63#1:721,6\n72#1:758,6\n107#1:811,6\n114#1:849,6\n123#1:886,6\n158#1:939,6\n165#1:977,6\n174#1:1014,6\n209#1:1067,6\n216#1:1105,6\n225#1:1142,6\n267#1:1199,6\n274#1:1237,6\n283#1:1274,6\n322#1:1330,6\n329#1:1370,6\n372#1:1433,6\n379#1:1471,6\n388#1:1508,6\n424#1:1573,6\n431#1:1613,6\n466#1:1666,6\n475#1:1706,6\n510#1:1759,6\n512#1:1799,6\n523#1:1836,6\n554#1:1893,6\n560#1:1933,6\n72#1:731\n72#1:732,7\n72#1:767\n72#1:771\n123#1:859\n123#1:860,7\n123#1:895\n123#1:899\n174#1:987\n174#1:988,7\n174#1:1023\n174#1:1027\n225#1:1115\n225#1:1116,7\n225#1:1151\n225#1:1155\n283#1:1247\n283#1:1248,7\n283#1:1283\n283#1:1287\n322#1:1303\n322#1:1304,7\n322#1:1339\n322#1:1388\n388#1:1481\n388#1:1482,7\n388#1:1517\n388#1:1521\n424#1:1546\n424#1:1547,7\n424#1:1582\n424#1:1631\n466#1:1639\n466#1:1640,7\n466#1:1675\n466#1:1724\n510#1:1732\n510#1:1733,7\n510#1:1768\n523#1:1809\n523#1:1810,7\n523#1:1845\n523#1:1849\n510#1:1858\n554#1:1866\n554#1:1867,7\n554#1:1902\n554#1:1951\n328#1:1340\n328#1:1384\n430#1:1583\n430#1:1627\n474#1:1676\n474#1:1720\n559#1:1903\n559#1:1947\n355#1:1530\n511#1:1769\n511#1:1854\n*E\n"})
public final class SettingsScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    public static final void SettingsScreen(@NotNull IslamicViewModel viewModel, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int n) {
        block35: {
            Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
            $composer = $composer.startRestartGroup(1485362793);
            ComposerKt.sourceInformation((Composer)$composer, (String)"C(SettingsScreen)P(1)27@995L16,28@1055L16,29@1120L16,30@1184L16,32@1232L34,33@1297L34,34@1358L34,35@1423L34,43@1689L17443,37@1463L17669:SettingsScreen.kt#2thlc2");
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
                Composer composer;
                Object object2;
                void $this$cache\10;
                Object object3;
                MutableState mutableState;
                Object object4;
                MutableState mutableState2;
                Object object5;
                MutableState mutableState3;
                if ((n & 2) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1485362793, (int)$dirty, (int)-1, (String)"com.example.ui.screens.SettingsScreen (SettingsScreen.kt:26)");
                }
                State lang$delegate = SnapshotStateKt.collectAsState(viewModel.getAppLanguage(), null, (Composer)$composer, (int)0, (int)1);
                State calcMethod$delegate = SnapshotStateKt.collectAsState(viewModel.getCalcMethod(), null, (Composer)$composer, (int)0, (int)1);
                State juristicMethod$delegate = SnapshotStateKt.collectAsState(viewModel.getAsrJuristic(), null, (Composer)$composer, (int)0, (int)1);
                State locationName$delegate = SnapshotStateKt.collectAsState(viewModel.getLocationName(), null, (Composer)$composer, (int)0, (int)1);
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1504515211, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                Composer composer2 = $composer;
                boolean invalid\22 = false;
                boolean bl = false;
                Object object6 = mutableState3.rememberedValue();
                boolean bl2 = false;
                if (object6 == Composer.Companion.getEmpty()) {
                    boolean bl3 = false;
                    MutableState mutableState4 = SnapshotStateKt.mutableStateOf$default((Object)false, null, (int)2, null);
                    mutableState3.updateRememberedValue((Object)mutableState4);
                    object5 = mutableState4;
                } else {
                    object5 = object6;
                }
                MutableState mutableState5 = (MutableState)object5;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                MutableState showLanguageDialog$delegate = mutableState5;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1504517291, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                Composer invalid\22 = $composer;
                boolean invalid\52 = false;
                boolean bl4 = false;
                Object object7 = mutableState2.rememberedValue();
                boolean bl5 = false;
                if (object7 == Composer.Companion.getEmpty()) {
                    boolean bl6 = false;
                    MutableState mutableState6 = SnapshotStateKt.mutableStateOf$default((Object)false, null, (int)2, null);
                    mutableState2.updateRememberedValue((Object)mutableState6);
                    object4 = mutableState6;
                } else {
                    object4 = object7;
                }
                mutableState3 = (MutableState)object4;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                MutableState showLocationDialog$delegate = mutableState3;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1504519243, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                Composer invalid\52 = $composer;
                boolean invalid\82 = false;
                boolean bl7 = false;
                Object object8 = mutableState.rememberedValue();
                boolean bl8 = false;
                if (object8 == Composer.Companion.getEmpty()) {
                    boolean bl9 = false;
                    MutableState mutableState7 = SnapshotStateKt.mutableStateOf$default((Object)false, null, (int)2, null);
                    mutableState.updateRememberedValue((Object)mutableState7);
                    object3 = mutableState7;
                } else {
                    object3 = object8;
                }
                mutableState2 = (MutableState)object3;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                MutableState showCalcDialog$delegate = mutableState2;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1504521323, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                Composer invalid\82 = $composer;
                boolean bl10 = false;
                boolean bl11 = false;
                Object object9 = $this$cache\10.rememberedValue();
                boolean bl12 = false;
                if (object9 == Composer.Companion.getEmpty()) {
                    boolean bl13 = false;
                    MutableState mutableState8 = SnapshotStateKt.mutableStateOf$default((Object)false, null, (int)2, null);
                    $this$cache\10.updateRememberedValue((Object)mutableState8);
                    object2 = mutableState8;
                } else {
                    object2 = object9;
                }
                mutableState = (MutableState)object2;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                MutableState showJuristicDialog$delegate = mutableState;
                Modifier modifier2 = TestTagKt.testTag((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (String)"settings_screen_scroll");
                LazyListState lazyListState = null;
                int n2 = 16;
                boolean bl14 = false;
                PaddingValues paddingValues = PaddingKt.PaddingValues-0680j_4((float)Dp.constructor-impl((float)n2));
                boolean bl15 = false;
                int $this$dp\152 = 16;
                boolean $i$f$getDp\14\442 = false;
                Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp\152));
                Alignment.Horizontal horizontal = null;
                FlingBehavior flingBehavior = null;
                boolean bl16 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1504547244, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                Composer $i$f$getDp\14\442 = $composer;
                boolean bl17 = $composer.changed((Object)lang$delegate) | $composer.changed((Object)locationName$delegate) | $composer.changed((Object)calcMethod$delegate) | $composer.changed((Object)juristicMethod$delegate) | $composer.changedInstance((Object)viewModel);
                boolean bl18 = false;
                Object object10 = composer.rememberedValue();
                boolean bl19 = false;
                if (bl17 || object10 == Composer.Companion.getEmpty()) {
                    boolean bl20 = bl16;
                    FlingBehavior flingBehavior2 = flingBehavior;
                    Alignment.Horizontal horizontal2 = horizontal;
                    Arrangement.Vertical vertical2 = vertical;
                    boolean bl21 = bl15;
                    PaddingValues paddingValues2 = paddingValues;
                    LazyListState lazyListState2 = lazyListState;
                    Modifier modifier3 = modifier2;
                    boolean bl22 = false;
                    Function1 function1 = arg_0 -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76(showLanguageDialog$delegate, lang$delegate, showLocationDialog$delegate, locationName$delegate, showCalcDialog$delegate, calcMethod$delegate, showJuristicDialog$delegate, juristicMethod$delegate, viewModel, arg_0);
                    modifier2 = modifier3;
                    lazyListState = lazyListState2;
                    paddingValues = paddingValues2;
                    bl15 = bl21;
                    vertical = vertical2;
                    horizontal = horizontal2;
                    flingBehavior = flingBehavior2;
                    bl16 = bl20;
                    Function1 function12 = function1;
                    composer.updateRememberedValue((Object)function12);
                    object = function12;
                } else {
                    object = object10;
                }
                Function1 $this$dp\152 = (Function1)object;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                LazyDslKt.LazyColumn((Modifier)modifier2, lazyListState, (PaddingValues)paddingValues, (boolean)bl15, (Arrangement.Vertical)vertical, horizontal, flingBehavior, (boolean)bl16, (Function1)$this$dp\152, (Composer)$composer, (int)24960, (int)234);
                if (SettingsScreenKt.SettingsScreen$lambda$5((MutableState<Boolean>)showLanguageDialog$delegate)) {
                    Object object11;
                    void $this$cache\18;
                    $composer.startReplaceGroup(-586792377);
                    ComposerKt.sourceInformation((Composer)$composer, (String)"414@19249L30,416@19341L199,421@19562L54,422@19637L1369,413@19205L1858");
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1505091751, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                    composer = $composer;
                    boolean bl23 = false;
                    boolean bl24 = false;
                    Object object12 = $this$cache\18.rememberedValue();
                    boolean bl25 = false;
                    if (object12 == Composer.Companion.getEmpty()) {
                        boolean bl26 = false;
                        Function0 function0 = () -> SettingsScreenKt.SettingsScreen$lambda$79$lambda$78(showLanguageDialog$delegate);
                        $this$cache\18.updateRememberedValue((Object)function0);
                        object11 = function0;
                    } else {
                        object11 = object12;
                    }
                    $this$dp\152 = (Function0)object11;
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                    int n3 = 24;
                    boolean bl27 = false;
                    AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0)$this$dp\152, ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$2103169084$app(), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1518397434, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$83(showLanguageDialog$delegate, lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)933625784, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$84(lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)641239959, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$90(lang$delegate, viewModel, showLanguageDialog$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n3))), (long)0L, (long)0L, (long)0L, (long)0L, (float)0.0f, null, (Composer)$composer, (int)1772598, (int)0, (int)16148);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-605892903);
                    $composer.endReplaceGroup();
                }
                if (SettingsScreenKt.SettingsScreen$lambda$8((MutableState<Boolean>)showLocationDialog$delegate)) {
                    Object object13;
                    void $this$cache\22;
                    $composer.startReplaceGroup(-584861945);
                    ComposerKt.sourceInformation((Composer)$composer, (String)"456@21186L30,458@21278L199,463@21499L58,464@21578L1653,455@21142L2146");
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1505153735, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                    Composer bl27 = $composer;
                    boolean bl28 = false;
                    boolean bl29 = false;
                    Object object14 = $this$cache\22.rememberedValue();
                    boolean bl30 = false;
                    if (object14 == Composer.Companion.getEmpty()) {
                        boolean bl31 = false;
                        Function0 function0 = () -> SettingsScreenKt.SettingsScreen$lambda$92$lambda$91(showLocationDialog$delegate);
                        $this$cache\22.updateRememberedValue((Object)function0);
                        object13 = function0;
                    } else {
                        object13 = object14;
                    }
                    Function0 n3 = (Function0)object13;
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                    int n4 = 24;
                    boolean bl32 = false;
                    AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0)n3, ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$496041843$app(), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1171201969, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$96(showLocationDialog$delegate, lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1846362095, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$97(lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)36458510, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$103(lang$delegate, viewModel, showLocationDialog$delegate, locationName$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n4))), (long)0L, (long)0L, (long)0L, (long)0L, (float)0.0f, null, (Composer)$composer, (int)1772598, (int)0, (int)16148);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-605892903);
                    $composer.endReplaceGroup();
                }
                if (SettingsScreenKt.SettingsScreen$lambda$11((MutableState<Boolean>)showCalcDialog$delegate)) {
                    Object object15;
                    void $this$cache\26;
                    $composer.startReplaceGroup(-582652265);
                    ComposerKt.sourceInformation((Composer)$composer, (String)"500@23417L26,502@23505L195,507@23722L54,508@23797L1553,499@23373L2034");
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1505225123, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                    Composer bl32 = $composer;
                    boolean bl33 = false;
                    boolean bl34 = false;
                    Object object16 = $this$cache\26.rememberedValue();
                    boolean bl35 = false;
                    if (object16 == Composer.Companion.getEmpty()) {
                        boolean bl36 = false;
                        Function0 function0 = () -> SettingsScreenKt.SettingsScreen$lambda$105$lambda$104(showCalcDialog$delegate);
                        $this$cache\26.updateRememberedValue((Object)function0);
                        object15 = function0;
                    } else {
                        object15 = object16;
                    }
                    Function0 n4 = (Function0)object15;
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                    int n5 = 24;
                    boolean bl37 = false;
                    AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0)n4, ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$1989954292$app(), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1629852878, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$109(showCalcDialog$delegate, lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-954692752, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$110(lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1530370959, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$117(viewModel, showCalcDialog$delegate, calcMethod$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n5))), (long)0L, (long)0L, (long)0L, (long)0L, (float)0.0f, null, (Composer)$composer, (int)1772598, (int)0, (int)16148);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-605892903);
                    $composer.endReplaceGroup();
                }
                if (SettingsScreenKt.SettingsScreen$lambda$14((MutableState<Boolean>)showJuristicDialog$delegate)) {
                    Object object17;
                    void $this$cache\30;
                    $composer.startReplaceGroup(-580554061);
                    ComposerKt.sourceInformation((Composer)$composer, (String)"544@25537L30,546@25629L199,551@25850L51,552@25922L1392,543@25493L1878");
                    ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1505292967, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                    Composer bl37 = $composer;
                    boolean bl38 = false;
                    boolean bl39 = false;
                    Object object18 = $this$cache\30.rememberedValue();
                    boolean bl40 = false;
                    if (object18 == Composer.Companion.getEmpty()) {
                        boolean bl41 = false;
                        Function0 function0 = () -> SettingsScreenKt.SettingsScreen$lambda$119$lambda$118(showJuristicDialog$delegate);
                        $this$cache\30.updateRememberedValue((Object)function0);
                        object17 = function0;
                    } else {
                        object17 = object18;
                    }
                    Function0 n5 = (Function0)object17;
                    ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                    int n6 = 24;
                    boolean bl42 = false;
                    AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0)n5, ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$-811100555$app(), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-135940429, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$123(showJuristicDialog$delegate, lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)539219697, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$124(lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1270683888, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$130(lang$delegate, viewModel, showJuristicDialog$delegate, juristicMethod$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n6))), (long)0L, (long)0L, (long)0L, (long)0L, (float)0.0f, null, (Composer)$composer, (int)1772598, (int)0, (int)16148);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-605892903);
                    $composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
            if (scopeUpdateScope == null) break block35;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$131(viewModel, modifier, $changed, n, arg_0, arg_1));
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final String SettingsScreen$lambda$0(State<String> $lang$delegate) {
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
    private static final PrayerTimesCalculator.CalculationMethod SettingsScreen$lambda$1(State<? extends PrayerTimesCalculator.CalculationMethod> $calcMethod$delegate) {
        void $this$getValue\1;
        State<? extends PrayerTimesCalculator.CalculationMethod> state = $calcMethod$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (PrayerTimesCalculator.CalculationMethod)((Object)$this$getValue\1.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private static final PrayerTimesCalculator.AsrJuristic SettingsScreen$lambda$2(State<? extends PrayerTimesCalculator.AsrJuristic> $juristicMethod$delegate) {
        void $this$getValue\1;
        State<? extends PrayerTimesCalculator.AsrJuristic> state = $juristicMethod$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (PrayerTimesCalculator.AsrJuristic)((Object)$this$getValue\1.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private static final String SettingsScreen$lambda$3(State<String> $locationName$delegate) {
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
    private static final boolean SettingsScreen$lambda$5(MutableState<Boolean> $showLanguageDialog$delegate) {
        void $this$getValue\1;
        State state = (State)$showLanguageDialog$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (Boolean)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SettingsScreen$lambda$6(MutableState<Boolean> $showLanguageDialog$delegate, boolean bl) {
        void $this$setValue\1;
        MutableState<Boolean> mutableState = $showLanguageDialog$delegate;
        Object var3_3 = null;
        Object var4_4 = null;
        Boolean bl2 = bl;
        boolean bl3 = false;
        $this$setValue\1.setValue((Object)bl2);
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean SettingsScreen$lambda$8(MutableState<Boolean> $showLocationDialog$delegate) {
        void $this$getValue\1;
        State state = (State)$showLocationDialog$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (Boolean)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SettingsScreen$lambda$9(MutableState<Boolean> $showLocationDialog$delegate, boolean bl) {
        void $this$setValue\1;
        MutableState<Boolean> mutableState = $showLocationDialog$delegate;
        Object var3_3 = null;
        Object var4_4 = null;
        Boolean bl2 = bl;
        boolean bl3 = false;
        $this$setValue\1.setValue((Object)bl2);
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean SettingsScreen$lambda$11(MutableState<Boolean> $showCalcDialog$delegate) {
        void $this$getValue\1;
        State state = (State)$showCalcDialog$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (Boolean)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SettingsScreen$lambda$12(MutableState<Boolean> $showCalcDialog$delegate, boolean bl) {
        void $this$setValue\1;
        MutableState<Boolean> mutableState = $showCalcDialog$delegate;
        Object var3_3 = null;
        Object var4_4 = null;
        Boolean bl2 = bl;
        boolean bl3 = false;
        $this$setValue\1.setValue((Object)bl2);
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean SettingsScreen$lambda$14(MutableState<Boolean> $showJuristicDialog$delegate) {
        void $this$getValue\1;
        State state = (State)$showJuristicDialog$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (Boolean)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SettingsScreen$lambda$15(MutableState<Boolean> $showJuristicDialog$delegate, boolean bl) {
        void $this$setValue\1;
        MutableState<Boolean> mutableState = $showJuristicDialog$delegate;
        Object var3_3 = null;
        Object var4_4 = null;
        Boolean bl2 = bl;
        boolean bl3 = false;
        $this$setValue\1.setValue((Object)bl2);
    }

    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$22$lambda$17$lambda$16(MutableState $showLanguageDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$6((MutableState<Boolean>)$showLanguageDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$22$lambda$21(State $lang$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C55@2214L1842:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\26;
            void $changed\21;
            void $changed\20;
            void $changed\19;
            void $composer\19;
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
            void $changed\2;
            void verticalAlignment\2;
            void horizontalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-230786193, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:55)");
            }
            int $this$dp\22 = 20;
            boolean $i$f$getDp\1\602 = false;
            Modifier $this$dp\22 = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)$this$dp\22));
            Arrangement.Horizontal $i$f$getDp\1\602 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer composer = $composer;
            int n = 438;
            boolean bl = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\2, (Alignment.Vertical)verticalAlignment\2, (Composer)$composer\2, (int)(0xE & $changed\2 >> 3 | 0x70 & $changed\2 >> 3));
            int n2 = 0x70 & $changed\2 << 3;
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
            int n6 = 6 | 0x70 & $changed\2 >> 6;
            void var29_31 = $composer\8;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-915951169, (String)"C62@2517L1280,89@3988L11,86@3818L220:SettingsScreen.kt#2thlc2");
            Alignment.Vertical vertical2 = Alignment.Companion.getCenterVertically();
            int n7 = 16;
            boolean $i$f$getDp\10\662 = false;
            Arrangement.Horizontal $i$f$getDp\10\662 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n7));
            Alignment.Vertical vertical3 = vertical2;
            void var36_40 = $composer\9;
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
            void var58_62 = $composer\17;
            RowScope rowScope2 = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl16 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\18, (int)-777338325, (String)"C69@2900L11,66@2718L227,71@2970L805:SettingsScreen.kt#2thlc2");
            IconKt.Icon-ww6aTOc((ImageVector)LanguageKt.getLanguage((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Language", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\18, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Composer)$composer\18, (int)48, (int)4);
            void var61_65 = $composer\18;
            boolean bl17 = false;
            boolean bl18 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier4 = (Modifier)Modifier.Companion;
            Arrangement.Vertical vertical4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontal = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical4, (Alignment.Horizontal)horizontal, (Composer)$composer\19, (int)(0xE & $changed\19 >> 3 | 0x70 & $changed\19 >> 3));
            int n14 = 0x70 & $changed\19 << 3;
            boolean bl19 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n15 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\19, (int)0);
            CompositionLocalMap compositionLocalMap3 = $composer\19.getCurrentCompositionLocalMap();
            Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\19, (Modifier)modifier4);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            int n16 = 6 | 0x380 & $changed\20 << 6;
            boolean bl20 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\19.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\19.startReusableNode();
            if ($composer\19.getInserting()) {
                void factory\21;
                $composer\19.createNode((Function0)factory\21);
            } else {
                $composer\19.useNode();
            }
            Composer composer6 = Updater.constructor-impl((Composer)$composer\19);
            boolean bl21 = false;
            Updater.set-impl((Composer)composer6, (Object)measurePolicy3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer6, (Object)compositionLocalMap3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl22 = false;
            Composer composer7 = composer6;
            boolean bl23 = false;
            if (composer7.getInserting() || !Intrinsics.areEqual((Object)composer7.rememberedValue(), (Object)n15)) {
                composer7.updateRememberedValue((Object)n15);
                composer6.apply((Object)n15, function23);
            }
            Updater.set-impl((Composer)composer6, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n17 = 0xE & $changed\21 >> 6;
            void $composer\25 = $composer\19;
            boolean bl24 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\25, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n18 = 6 | 0x70 & $changed\19 >> 6;
            void var86_90 = $composer\25;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl25 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\26, (int)1405363920, (String)"C75@3211L10,76@3289L11,72@3007L333,80@3561L10,81@3638L11,78@3369L380:SettingsScreen.kt#2thlc2");
            String string = IslamicTranslations.INSTANCE.get("language", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate));
            FontWeight fontWeight = FontWeight.Companion.getBold();
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\26, MaterialTheme.$stable).getTitleMedium();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getOnSurface-0d7_KjU();
            TextKt.Text--4IGK_g((String)string, null, (long)l, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\26, (int)196608, (int)0, (int)65498);
            string = Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate), (Object)"ar") ? "\u0627\u0644\u0639\u0631\u0628\u064a\u0629 (Arabic)" : (Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate), (Object)"am") ? "\u12a0\u121b\u122d\u129b (Amharic)" : "English");
            fontWeight = MaterialTheme.INSTANCE.getTypography((Composer)$composer\26, MaterialTheme.$stable).getBodyMedium();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getPrimary-0d7_KjU();
            FontWeight fontWeight2 = FontWeight.Companion.getBold();
            TextKt.Text--4IGK_g((String)string, null, (long)l2, (long)0L, null, (FontWeight)fontWeight2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)fontWeight, (Composer)$composer\26, (int)196608, (int)0, (int)65498);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\26);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\25);
            $composer\19.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\18);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\17);
            $composer\11.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            IconKt.Icon-ww6aTOc((ImageVector)ChevronRightKt.getChevronRight((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Edit", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), (Composer)$composer\9, (int)48, (int)4);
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
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$22(MutableState $showLanguageDialog$delegate, State $lang$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C50@1918L29,52@2080L11,52@2038L62,53@2143L38,54@2196L1874,46@1755L2315:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-598231555, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:46)");
            }
            Modifier modifier = TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"language_setting_card");
            boolean bl = false;
            String string = null;
            Role role = null;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)625099002, (String)"CC(remember):SettingsScreen.kt#9igjgp");
            Composer composer = $composer;
            boolean bl2 = false;
            boolean bl3 = false;
            Object object2 = $this$cache\1.rememberedValue();
            boolean bl4 = false;
            if (object2 == Composer.Companion.getEmpty()) {
                Role role2 = role;
                String string2 = string;
                boolean bl5 = bl;
                Modifier modifier2 = modifier;
                boolean bl6 = false;
                Function0 function0 = () -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$22$lambda$17$lambda$16($showLanguageDialog$delegate);
                modifier = modifier2;
                bl = bl5;
                string = string2;
                role = role2;
                Function0 function02 = function0;
                $this$cache\1.updateRememberedValue((Object)function02);
                object = function02;
            } else {
                object = object2;
            }
            Function0 function0 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            int n = 16;
            boolean bl7 = false;
            boolean bl8 = true;
            boolean bl9 = false;
            CardKt.Card((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier, (boolean)bl, string, role, (Function0)function0, (int)7, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), (CardElevation)CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl((float)((float)bl8)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, 6 | CardDefaults.$stable << 18, 62), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-230786193, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$22$lambda$21($lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196608, (int)16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$29$lambda$24$lambda$23(MutableState $showLocationDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$9((MutableState<Boolean>)$showLocationDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$29$lambda$28(State $lang$delegate, State $locationName$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C106@4601L1765:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\26;
            void $changed\21;
            void $changed\20;
            void $changed\19;
            void $composer\19;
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
            void $changed\2;
            void verticalAlignment\2;
            void horizontalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)515823590, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:106)");
            }
            int $this$dp\22 = 20;
            boolean $i$f$getDp\1\1112 = false;
            Modifier $this$dp\22 = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)$this$dp\22));
            Arrangement.Horizontal $i$f$getDp\1\1112 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer composer = $composer;
            int n = 438;
            boolean bl = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\2, (Alignment.Vertical)verticalAlignment\2, (Composer)$composer\2, (int)(0xE & $changed\2 >> 3 | 0x70 & $changed\2 >> 3));
            int n2 = 0x70 & $changed\2 << 3;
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
            int n6 = 6 | 0x70 & $changed\2 >> 6;
            void var30_32 = $composer\8;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-2030711403, (String)"C113@4904L1203,140@6298L11,137@6128L220:SettingsScreen.kt#2thlc2");
            Alignment.Vertical vertical2 = Alignment.Companion.getCenterVertically();
            int n7 = 16;
            boolean $i$f$getDp\10\1172 = false;
            Arrangement.Horizontal $i$f$getDp\10\1172 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n7));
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
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\18, (int)-1957755135, (String)"C120@5289L11,117@5105L229,122@5359L726:SettingsScreen.kt#2thlc2");
            IconKt.Icon-ww6aTOc((ImageVector)LocationOnKt.getLocationOn((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Location", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\18, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Composer)$composer\18, (int)48, (int)4);
            void var62_66 = $composer\18;
            boolean bl17 = false;
            boolean bl18 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier4 = (Modifier)Modifier.Companion;
            Arrangement.Vertical vertical4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontal = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical4, (Alignment.Horizontal)horizontal, (Composer)$composer\19, (int)(0xE & $changed\19 >> 3 | 0x70 & $changed\19 >> 3));
            int n14 = 0x70 & $changed\19 << 3;
            boolean bl19 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n15 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\19, (int)0);
            CompositionLocalMap compositionLocalMap3 = $composer\19.getCurrentCompositionLocalMap();
            Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\19, (Modifier)modifier4);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            int n16 = 6 | 0x380 & $changed\20 << 6;
            boolean bl20 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\19.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\19.startReusableNode();
            if ($composer\19.getInserting()) {
                void factory\21;
                $composer\19.createNode((Function0)factory\21);
            } else {
                $composer\19.useNode();
            }
            Composer composer6 = Updater.constructor-impl((Composer)$composer\19);
            boolean bl21 = false;
            Updater.set-impl((Composer)composer6, (Object)measurePolicy3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer6, (Object)compositionLocalMap3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl22 = false;
            Composer composer7 = composer6;
            boolean bl23 = false;
            if (composer7.getInserting() || !Intrinsics.areEqual((Object)composer7.rememberedValue(), (Object)n15)) {
                composer7.updateRememberedValue((Object)n15);
                composer6.apply((Object)n15, function23);
            }
            Updater.set-impl((Composer)composer6, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n17 = 0xE & $changed\21 >> 6;
            void $composer\25 = $composer\19;
            boolean bl24 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\25, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n18 = 6 | 0x70 & $changed\19 >> 6;
            void var87_91 = $composer\25;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl25 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\26, (int)-319373080, (String)"C126@5600L10,127@5678L11,123@5396L333,131@5871L10,132@5948L11,129@5758L301:SettingsScreen.kt#2thlc2");
            String string = IslamicTranslations.INSTANCE.get("location", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate));
            FontWeight fontWeight = FontWeight.Companion.getBold();
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\26, MaterialTheme.$stable).getTitleMedium();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getOnSurface-0d7_KjU();
            TextKt.Text--4IGK_g((String)string, null, (long)l, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\26, (int)196608, (int)0, (int)65498);
            string = SettingsScreenKt.SettingsScreen$lambda$3((State<String>)$locationName$delegate);
            fontWeight = MaterialTheme.INSTANCE.getTypography((Composer)$composer\26, MaterialTheme.$stable).getBodyMedium();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getPrimary-0d7_KjU();
            FontWeight fontWeight2 = FontWeight.Companion.getBold();
            TextKt.Text--4IGK_g((String)string, null, (long)l2, (long)0L, null, (FontWeight)fontWeight2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)fontWeight, (Composer)$composer\26, (int)196608, (int)0, (int)65498);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\26);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\25);
            $composer\19.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\18);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\17);
            $composer\11.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            IconKt.Icon-ww6aTOc((ImageVector)ChevronRightKt.getChevronRight((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Edit", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), (Composer)$composer\9, (int)48, (int)4);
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
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$29(MutableState $showLocationDialog$delegate, State $lang$delegate, State $locationName$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C101@4305L29,103@4467L11,103@4425L62,104@4530L38,105@4583L1797,97@4142L2238:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-411851020, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:97)");
            }
            Modifier modifier = TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"location_setting_card");
            boolean bl = false;
            String string = null;
            Role role = null;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-651833295, (String)"CC(remember):SettingsScreen.kt#9igjgp");
            Composer composer = $composer;
            boolean bl2 = false;
            boolean bl3 = false;
            Object object2 = $this$cache\1.rememberedValue();
            boolean bl4 = false;
            if (object2 == Composer.Companion.getEmpty()) {
                Role role2 = role;
                String string2 = string;
                boolean bl5 = bl;
                Modifier modifier2 = modifier;
                boolean bl6 = false;
                Function0 function0 = () -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$29$lambda$24$lambda$23($showLocationDialog$delegate);
                modifier = modifier2;
                bl = bl5;
                string = string2;
                role = role2;
                Function0 function02 = function0;
                $this$cache\1.updateRememberedValue((Object)function02);
                object = function02;
            } else {
                object = object2;
            }
            Function0 function0 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            int n = 16;
            boolean bl7 = false;
            boolean bl8 = true;
            boolean bl9 = false;
            CardKt.Card((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier, (boolean)bl, string, role, (Function0)function0, (int)7, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), (CardElevation)CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl((float)((float)bl8)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, 6 | CardDefaults.$stable << 18, 62), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)515823590, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$29$lambda$28($lang$delegate, $locationName$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196608, (int)16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$36$lambda$31$lambda$30(MutableState $showCalcDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$12((MutableState<Boolean>)$showCalcDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$36$lambda$35(State $lang$delegate, State $calcMethod$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C157@6913L1777:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\26;
            void $changed\21;
            void $changed\20;
            void $changed\19;
            void $composer\19;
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
            void $changed\2;
            void verticalAlignment\2;
            void horizontalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1297969113, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:157)");
            }
            int $this$dp\22 = 20;
            boolean $i$f$getDp\1\1622 = false;
            Modifier $this$dp\22 = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)$this$dp\22));
            Arrangement.Horizontal $i$f$getDp\1\1622 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer composer = $composer;
            int n = 438;
            boolean bl = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\2, (Alignment.Vertical)verticalAlignment\2, (Composer)$composer\2, (int)(0xE & $changed\2 >> 3 | 0x70 & $changed\2 >> 3));
            int n2 = 0x70 & $changed\2 << 3;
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
            int n6 = 6 | 0x70 & $changed\2 >> 6;
            void var30_32 = $composer\8;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-1745575128, (String)"C164@7216L1215,191@8622L11,188@8452L220:SettingsScreen.kt#2thlc2");
            Alignment.Vertical vertical2 = Alignment.Companion.getCenterVertically();
            int n7 = 16;
            boolean $i$f$getDp\10\1682 = false;
            Arrangement.Horizontal $i$f$getDp\10\1682 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n7));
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
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\18, (int)-1672618860, (String)"C171@7607L11,168@7417L235,173@7677L732:SettingsScreen.kt#2thlc2");
            IconKt.Icon-ww6aTOc((ImageVector)CalendarMonthKt.getCalendarMonth((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Calculation", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\18, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Composer)$composer\18, (int)48, (int)4);
            void var62_66 = $composer\18;
            boolean bl17 = false;
            boolean bl18 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier4 = (Modifier)Modifier.Companion;
            Arrangement.Vertical vertical4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontal = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical4, (Alignment.Horizontal)horizontal, (Composer)$composer\19, (int)(0xE & $changed\19 >> 3 | 0x70 & $changed\19 >> 3));
            int n14 = 0x70 & $changed\19 << 3;
            boolean bl19 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n15 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\19, (int)0);
            CompositionLocalMap compositionLocalMap3 = $composer\19.getCurrentCompositionLocalMap();
            Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\19, (Modifier)modifier4);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            int n16 = 6 | 0x380 & $changed\20 << 6;
            boolean bl20 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\19.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\19.startReusableNode();
            if ($composer\19.getInserting()) {
                void factory\21;
                $composer\19.createNode((Function0)factory\21);
            } else {
                $composer\19.useNode();
            }
            Composer composer6 = Updater.constructor-impl((Composer)$composer\19);
            boolean bl21 = false;
            Updater.set-impl((Composer)composer6, (Object)measurePolicy3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer6, (Object)compositionLocalMap3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl22 = false;
            Composer composer7 = composer6;
            boolean bl23 = false;
            if (composer7.getInserting() || !Intrinsics.areEqual((Object)composer7.rememberedValue(), (Object)n15)) {
                composer7.updateRememberedValue((Object)n15);
                composer6.apply((Object)n15, function23);
            }
            Updater.set-impl((Composer)composer6, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n17 = 0xE & $changed\21 >> 6;
            void $composer\25 = $composer\19;
            boolean bl24 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\25, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n18 = 6 | 0x70 & $changed\19 >> 6;
            void var87_91 = $composer\25;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl25 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\26, (int)-34236991, (String)"C177@7921L10,178@7999L11,174@7714L336,182@8195L10,183@8272L11,180@8079L304:SettingsScreen.kt#2thlc2");
            String string = IslamicTranslations.INSTANCE.get("calc_method", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate));
            FontWeight fontWeight = FontWeight.Companion.getBold();
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\26, MaterialTheme.$stable).getTitleMedium();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getOnSurface-0d7_KjU();
            TextKt.Text--4IGK_g((String)string, null, (long)l, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\26, (int)196608, (int)0, (int)65498);
            string = SettingsScreenKt.SettingsScreen$lambda$1((State<? extends PrayerTimesCalculator.CalculationMethod>)$calcMethod$delegate).name();
            fontWeight = MaterialTheme.INSTANCE.getTypography((Composer)$composer\26, MaterialTheme.$stable).getBodyMedium();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getPrimary-0d7_KjU();
            FontWeight fontWeight2 = FontWeight.Companion.getBold();
            TextKt.Text--4IGK_g((String)string, null, (long)l2, (long)0L, null, (FontWeight)fontWeight2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)fontWeight, (Composer)$composer\26, (int)196608, (int)0, (int)65498);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\26);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\25);
            $composer\19.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\18);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\17);
            $composer\11.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            IconKt.Icon-ww6aTOc((ImageVector)ChevronRightKt.getChevronRight((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Edit", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), (Composer)$composer\9, (int)48, (int)4);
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
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$36(MutableState $showCalcDialog$delegate, State $lang$delegate, State $calcMethod$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C152@6621L25,154@6779L11,154@6737L62,155@6842L38,156@6895L1809,148@6462L2242:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)2069323573, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:148)");
            }
            Modifier modifier = TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"calc_setting_card");
            boolean bl = false;
            String string = null;
            Role role = null;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)50101166, (String)"CC(remember):SettingsScreen.kt#9igjgp");
            Composer composer = $composer;
            boolean bl2 = false;
            boolean bl3 = false;
            Object object2 = $this$cache\1.rememberedValue();
            boolean bl4 = false;
            if (object2 == Composer.Companion.getEmpty()) {
                Role role2 = role;
                String string2 = string;
                boolean bl5 = bl;
                Modifier modifier2 = modifier;
                boolean bl6 = false;
                Function0 function0 = () -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$36$lambda$31$lambda$30($showCalcDialog$delegate);
                modifier = modifier2;
                bl = bl5;
                string = string2;
                role = role2;
                Function0 function02 = function0;
                $this$cache\1.updateRememberedValue((Object)function02);
                object = function02;
            } else {
                object = object2;
            }
            Function0 function0 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            int n = 16;
            boolean bl7 = false;
            boolean bl8 = true;
            boolean bl9 = false;
            CardKt.Card((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier, (boolean)bl, string, role, (Function0)function0, (int)7, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), (CardElevation)CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl((float)((float)bl8)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, 6 | CardDefaults.$stable << 18, 62), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1297969113, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$36$lambda$35($lang$delegate, $calcMethod$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196608, (int)16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$43$lambda$38$lambda$37(MutableState $showJuristicDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$15((MutableState<Boolean>)$showJuristicDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$43$lambda$42(State $lang$delegate, State $juristicMethod$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C208@9246L2043:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\26;
            void $changed\21;
            void $changed\20;
            void $changed\19;
            void $composer\19;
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
            void $changed\2;
            void verticalAlignment\2;
            void horizontalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)0x46864868, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:208)");
            }
            int $this$dp\22 = 20;
            boolean $i$f$getDp\1\2132 = false;
            Modifier $this$dp\22 = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)$this$dp\22));
            Arrangement.Horizontal $i$f$getDp\1\2132 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer composer = $composer;
            int n = 438;
            boolean bl = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\2, (Alignment.Vertical)verticalAlignment\2, (Composer)$composer\2, (int)(0xE & $changed\2 >> 3 | 0x70 & $changed\2 >> 3));
            int n2 = 0x70 & $changed\2 << 3;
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
            int n6 = 6 | 0x70 & $changed\2 >> 6;
            void var30_32 = $composer\8;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-1460430979, (String)"C215@9549L1481,246@11221L11,243@11051L220:SettingsScreen.kt#2thlc2");
            Alignment.Vertical vertical2 = Alignment.Companion.getCenterVertically();
            int n7 = 16;
            boolean $i$f$getDp\10\2192 = false;
            Arrangement.Horizontal $i$f$getDp\10\2192 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n7));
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
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\18, (int)-1387474711, (String)"C222@9928L11,219@9750L223,224@9998L1010:SettingsScreen.kt#2thlc2");
            IconKt.Icon-ww6aTOc((ImageVector)BookKt.getBook((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Juristic", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\18, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Composer)$composer\18, (int)48, (int)4);
            void var62_66 = $composer\18;
            boolean bl17 = false;
            boolean bl18 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier4 = (Modifier)Modifier.Companion;
            Arrangement.Vertical vertical4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontal = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical4, (Alignment.Horizontal)horizontal, (Composer)$composer\19, (int)(0xE & $changed\19 >> 3 | 0x70 & $changed\19 >> 3));
            int n14 = 0x70 & $changed\19 << 3;
            boolean bl19 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n15 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\19, (int)0);
            CompositionLocalMap compositionLocalMap3 = $composer\19.getCurrentCompositionLocalMap();
            Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\19, (Modifier)modifier4);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            int n16 = 6 | 0x380 & $changed\20 << 6;
            boolean bl20 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\19.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\19.startReusableNode();
            if ($composer\19.getInserting()) {
                void factory\21;
                $composer\19.createNode((Function0)factory\21);
            } else {
                $composer\19.useNode();
            }
            Composer composer6 = Updater.constructor-impl((Composer)$composer\19);
            boolean bl21 = false;
            Updater.set-impl((Composer)composer6, (Object)measurePolicy3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer6, (Object)compositionLocalMap3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl22 = false;
            Composer composer7 = composer6;
            boolean bl23 = false;
            if (composer7.getInserting() || !Intrinsics.areEqual((Object)composer7.rememberedValue(), (Object)n15)) {
                composer7.updateRememberedValue((Object)n15);
                composer6.apply((Object)n15, function23);
            }
            Updater.set-impl((Composer)composer6, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n17 = 0xE & $changed\21 >> 6;
            void $composer\25 = $composer\19;
            boolean bl24 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\25, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n18 = 6 | 0x70 & $changed\19 >> 6;
            void var87_91 = $composer\25;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl25 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\26, (int)250907530, (String)"C228@10239L10,229@10317L11,225@10035L333,237@10794L10,238@10871L11,231@10397L585:SettingsScreen.kt#2thlc2");
            String string = IslamicTranslations.INSTANCE.get("juristic", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate));
            FontWeight fontWeight = FontWeight.Companion.getBold();
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\26, MaterialTheme.$stable).getTitleMedium();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getOnSurface-0d7_KjU();
            TextKt.Text--4IGK_g((String)string, null, (long)l, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\26, (int)196608, (int)0, (int)65498);
            string = SettingsScreenKt.SettingsScreen$lambda$2((State<? extends PrayerTimesCalculator.AsrJuristic>)$juristicMethod$delegate) == PrayerTimesCalculator.AsrJuristic.STANDARD ? IslamicTranslations.INSTANCE.get("standard", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)) : IslamicTranslations.INSTANCE.get("hanafi", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate));
            fontWeight = MaterialTheme.INSTANCE.getTypography((Composer)$composer\26, MaterialTheme.$stable).getBodyMedium();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getPrimary-0d7_KjU();
            FontWeight fontWeight2 = FontWeight.Companion.getBold();
            TextKt.Text--4IGK_g((String)string, null, (long)l2, (long)0L, null, (FontWeight)fontWeight2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)fontWeight, (Composer)$composer\26, (int)196608, (int)0, (int)65498);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\26);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\25);
            $composer\19.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\18);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\17);
            $composer\11.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            IconKt.Icon-ww6aTOc((ImageVector)ChevronRightKt.getChevronRight((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Edit", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), (Composer)$composer\9, (int)48, (int)4);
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
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$43(MutableState $showJuristicDialog$delegate, State $lang$delegate, State $juristicMethod$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C203@8950L29,205@9112L11,205@9070L62,206@9175L38,207@9228L2075,199@8787L2516:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)255530870, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:199)");
            }
            Modifier modifier = TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"juristic_setting_card");
            boolean bl = false;
            String string = null;
            Role role = null;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)752035891, (String)"CC(remember):SettingsScreen.kt#9igjgp");
            Composer composer = $composer;
            boolean bl2 = false;
            boolean bl3 = false;
            Object object2 = $this$cache\1.rememberedValue();
            boolean bl4 = false;
            if (object2 == Composer.Companion.getEmpty()) {
                Role role2 = role;
                String string2 = string;
                boolean bl5 = bl;
                Modifier modifier2 = modifier;
                boolean bl6 = false;
                Function0 function0 = () -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$43$lambda$38$lambda$37($showJuristicDialog$delegate);
                modifier = modifier2;
                bl = bl5;
                string = string2;
                role = role2;
                Function0 function02 = function0;
                $this$cache\1.updateRememberedValue((Object)function02);
                object = function02;
            } else {
                object = object2;
            }
            Function0 function0 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            int n = 16;
            boolean bl7 = false;
            boolean bl8 = true;
            boolean bl9 = false;
            CardKt.Card((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier, (boolean)bl, string, role, (Function0)function0, (int)7, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), (CardElevation)CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl((float)((float)bl8)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, 6 | CardDefaults.$stable << 18, 62), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)0x46864868, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$43$lambda$42($lang$delegate, $juristicMethod$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196608, (int)16);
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
    private static final boolean SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$45(MutableState<Boolean> $showThemeDialog$delegate) {
        void $this$getValue\1;
        State state = (State)$showThemeDialog$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (Boolean)$this$getValue\1.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$46(MutableState<Boolean> $showThemeDialog$delegate, boolean bl) {
        void $this$setValue\1;
        MutableState<Boolean> mutableState = $showThemeDialog$delegate;
        Object var3_3 = null;
        Object var4_4 = null;
        Boolean bl2 = bl;
        boolean bl3 = false;
        $this$setValue\1.setValue((Object)bl2);
    }

    /*
     * WARNING - void declaration
     */
    private static final String SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$47(State<String> $themeMode$delegate) {
        void $this$getValue\1;
        State<String> state = $themeMode$delegate;
        Object var2_2 = null;
        Object property\1 = null;
        boolean bl = false;
        return (String)$this$getValue\1.getValue();
    }

    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$49$lambda$48(MutableState $showThemeDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$46((MutableState<Boolean>)$showThemeDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$53(State $lang$delegate, State $themeMode$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C266@11991L2077:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\26;
            void $changed\21;
            void $changed\20;
            void $changed\19;
            void $composer\19;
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
            void $changed\2;
            void verticalAlignment\2;
            void horizontalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-630587223, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:266)");
            }
            int $this$dp\22 = 20;
            boolean $i$f$getDp\1\2712 = false;
            Modifier $this$dp\22 = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)$this$dp\22));
            Arrangement.Horizontal $i$f$getDp\1\2712 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer composer = $composer;
            int n = 438;
            boolean bl = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\2, (Alignment.Vertical)verticalAlignment\2, (Composer)$composer\2, (int)(0xE & $changed\2 >> 3 | 0x70 & $changed\2 >> 3));
            int n2 = 0x70 & $changed\2 << 3;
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
            int n6 = 6 | 0x70 & $changed\2 >> 6;
            void var30_32 = $composer\8;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-1175294022, (String)"C273@12294L1515,304@14000L11,301@13830L220:SettingsScreen.kt#2thlc2");
            Alignment.Vertical vertical2 = Alignment.Companion.getCenterVertically();
            int n7 = 16;
            boolean $i$f$getDp\10\2772 = false;
            Arrangement.Horizontal $i$f$getDp\10\2772 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n7));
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
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\18, (int)-1102337754, (String)"C280@12677L11,277@12495L227,282@12747L1040:SettingsScreen.kt#2thlc2");
            IconKt.Icon-ww6aTOc((ImageVector)PaletteKt.getPalette((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"App Theme", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\18, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Composer)$composer\18, (int)48, (int)4);
            void var62_66 = $composer\18;
            boolean bl17 = false;
            boolean bl18 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier4 = (Modifier)Modifier.Companion;
            Arrangement.Vertical vertical4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontal = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical4, (Alignment.Horizontal)horizontal, (Composer)$composer\19, (int)(0xE & $changed\19 >> 3 | 0x70 & $changed\19 >> 3));
            int n14 = 0x70 & $changed\19 << 3;
            boolean bl19 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n15 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\19, (int)0);
            CompositionLocalMap compositionLocalMap3 = $composer\19.getCurrentCompositionLocalMap();
            Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\19, (Modifier)modifier4);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            int n16 = 6 | 0x380 & $changed\20 << 6;
            boolean bl20 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\19.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\19.startReusableNode();
            if ($composer\19.getInserting()) {
                void factory\21;
                $composer\19.createNode((Function0)factory\21);
            } else {
                $composer\19.useNode();
            }
            Composer composer6 = Updater.constructor-impl((Composer)$composer\19);
            boolean bl21 = false;
            Updater.set-impl((Composer)composer6, (Object)measurePolicy3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer6, (Object)compositionLocalMap3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl22 = false;
            Composer composer7 = composer6;
            boolean bl23 = false;
            if (composer7.getInserting() || !Intrinsics.areEqual((Object)composer7.rememberedValue(), (Object)n15)) {
                composer7.updateRememberedValue((Object)n15);
                composer6.apply((Object)n15, function23);
            }
            Updater.set-impl((Composer)composer6, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n17 = 0xE & $changed\21 >> 6;
            void $composer\25 = $composer\19;
            boolean bl24 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\25, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n18 = 6 | 0x70 & $changed\19 >> 6;
            void var87_91 = $composer\25;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl25 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\26, (int)536044363, (String)"C286@12990L10,287@13068L11,283@12784L335,295@13573L10,296@13650L11,289@13148L613:SettingsScreen.kt#2thlc2");
            String string = IslamicTranslations.INSTANCE.get("theme_mode", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate));
            Object object = FontWeight.Companion.getBold();
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\26, MaterialTheme.$stable).getTitleMedium();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getOnSurface-0d7_KjU();
            TextKt.Text--4IGK_g((String)string, null, (long)l, (long)0L, null, (FontWeight)object, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\26, (int)196608, (int)0, (int)65498);
            object = SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$47((State<String>)$themeMode$delegate);
            string = Intrinsics.areEqual((Object)object, (Object)"light") ? IslamicTranslations.INSTANCE.get("light_mode", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)) : (Intrinsics.areEqual((Object)object, (Object)"dark") ? IslamicTranslations.INSTANCE.get("dark_mode", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)) : IslamicTranslations.INSTANCE.get("system_default", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)));
            object = MaterialTheme.INSTANCE.getTypography((Composer)$composer\26, MaterialTheme.$stable).getBodyMedium();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getPrimary-0d7_KjU();
            FontWeight fontWeight = FontWeight.Companion.getBold();
            TextKt.Text--4IGK_g((String)string, null, (long)l2, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)object, (Composer)$composer\26, (int)196608, (int)0, (int)65498);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\26);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\25);
            $composer\19.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\18);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\17);
            $composer\11.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            IconKt.Icon-ww6aTOc((ImageVector)ChevronRightKt.getChevronRight((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Edit", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), (Composer)$composer\9, (int)48, (int)4);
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

    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$55$lambda$54(MutableState $showThemeDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$46((MutableState<Boolean>)$showThemeDialog$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$59$lambda$57$lambda$56(MutableState $showThemeDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$46((MutableState<Boolean>)$showThemeDialog$delegate, false);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$59$lambda$58(State $lang$delegate, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C316@14433L74:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1134453291, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:316)");
            }
            TextKt.Text--4IGK_g((String)(Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate), (Object)"ar") ? "\u0625\u0644\u063a\u0627\u0621" : (Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate), (Object)"am") ? "\u1230\u122d\u12dd" : "Cancel")), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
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
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$59(MutableState $showThemeDialog$delegate, State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C315@14374L27,315@14403L130,315@14353L180:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-958655672, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:315)");
            }
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-2145097917, (String)"CC(remember):SettingsScreen.kt#9igjgp");
            Composer composer = $composer;
            boolean bl = false;
            boolean bl2 = false;
            Object object2 = $this$cache\1.rememberedValue();
            boolean bl3 = false;
            if (object2 == Composer.Companion.getEmpty()) {
                boolean bl4 = false;
                Function0 function0 = () -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$59$lambda$57$lambda$56($showThemeDialog$delegate);
                $this$cache\1.updateRememberedValue((Object)function0);
                object = function0;
            } else {
                object = object2;
            }
            Function0 function0 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            ButtonKt.TextButton((Function0)function0, null, (boolean)false, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1134453291, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$59$lambda$58($lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x30000006, (int)510);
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
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$60(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C319@14587L49:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1383761670, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:319)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("theme_mode", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$66$lambda$65$lambda$64$lambda$62$lambda$61(IslamicViewModel $viewModel, String $key, MutableState $showThemeDialog$delegate) {
        $viewModel.setThemeMode($key);
        SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$46((MutableState<Boolean>)$showThemeDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$66(State $lang$delegate, IslamicViewModel $viewModel, MutableState $showThemeDialog$delegate, State $themeMode$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C321@14693L1558:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            void $composer\9;
            void $changed\4;
            void $changed\3;
            void verticalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1739996955, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:321)");
            }
            int $this$dp\22 = 8;
            boolean bl = false;
            Arrangement.Vertical $this$dp\22 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp\22));
            Composer composer = $composer;
            int n = 48;
            boolean bl2 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier = (Modifier)Modifier.Companion;
            Alignment.Horizontal horizontal = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement\2, (Alignment.Horizontal)horizontal, (Composer)$composer\2, (int)(0xE & n >> 3 | 0x70 & n >> 3));
            int n2 = 0x70 & n << 3;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n3 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\2, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\2.getCurrentCompositionLocalMap();
            Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)$composer\2, (Modifier)modifier);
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
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n6 = 6 | 0x70 & n >> 6;
            void var31_33 = $composer\8;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)497219247, (String)"C:SettingsScreen.kt#2thlc2");
            Object[] objectArray = new Pair[]{TuplesKt.to((Object)"system", (Object)IslamicTranslations.INSTANCE.get("system_default", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate))), TuplesKt.to((Object)"light", (Object)IslamicTranslations.INSTANCE.get("light_mode", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate))), TuplesKt.to((Object)"dark", (Object)IslamicTranslations.INSTANCE.get("dark_mode", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)))};
            List list = CollectionsKt.listOf((Object[])objectArray);
            $composer\9.startReplaceGroup(1678618228);
            ComposerKt.sourceInformation((Composer)$composer\9, (String)"*331@15358L183,328@15190L1005");
            Iterable iterable = list;
            boolean bl10 = false;
            for (Object t : iterable) {
                void $composer\23;
                void $changed\18;
                void $changed\17;
                void modifier\16;
                void $changed\16;
                void verticalAlignment\16;
                void horizontalArrangement\16;
                void $composer\16;
                Object object;
                void $this$cache\12;
                Pair pair = (Pair)t;
                boolean bl11 = false;
                String string = (String)pair.component1();
                String string2 = (String)pair.component2();
                Modifier modifier3 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                boolean bl12 = false;
                String string3 = null;
                Role role = null;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)375356077, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                void var43_45 = $composer\9;
                boolean invalid\132 = $composer\9.changedInstance((Object)$viewModel) | $composer\9.changed((Object)string);
                boolean $i$f$cache\12\3332 = false;
                Object it\132 = $this$cache\12.rememberedValue();
                boolean bl13 = false;
                if (invalid\132 || it\132 == Composer.Companion.getEmpty()) {
                    Role role2 = role;
                    String string4 = string3;
                    boolean bl14 = bl12;
                    Modifier modifier4 = modifier3;
                    boolean bl15 = false;
                    Function0 function02 = () -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$66$lambda$65$lambda$64$lambda$62$lambda$61($viewModel, string, $showThemeDialog$delegate);
                    modifier3 = modifier4;
                    bl12 = bl14;
                    string3 = string4;
                    role = role2;
                    Function0 function03 = function02;
                    $this$cache\12.updateRememberedValue((Object)function03);
                    object = function03;
                } else {
                    object = it\132;
                }
                Function0 function04 = (Function0)object;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\9);
                int $this$dp\162 = 12;
                boolean $i$f$getDp\15\3372 = false;
                Modifier $this$dp\162 = PaddingKt.padding-VpY3zN4$default((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier3, (boolean)bl12, string3, role, (Function0)function04, (int)7, null), (float)0.0f, (float)Dp.constructor-impl((float)$this$dp\162), (int)1, null);
                Arrangement.Horizontal $i$f$getDp\15\3372 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical invalid\132 = Alignment.Companion.getCenterVertically();
                void $i$f$cache\12\3332 = $composer\9;
                int it\132 = 432;
                boolean bl16 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\16, (Alignment.Vertical)verticalAlignment\16, (Composer)$composer\16, (int)(0xE & $changed\16 >> 3 | 0x70 & $changed\16 >> 3));
                int function03 = 0x70 & $changed\16 << 3;
                boolean bl17 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int n7 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\16, (int)0);
                CompositionLocalMap compositionLocalMap2 = $composer\16.getCurrentCompositionLocalMap();
                Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\16, (Modifier)modifier\16);
                Function0 function05 = ComposeUiNode.Companion.getConstructor();
                int n8 = 6 | 0x380 & $changed\17 << 6;
                boolean bl18 = false;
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
                boolean bl19 = false;
                Updater.set-impl((Composer)composer4, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                boolean bl20 = false;
                Composer composer5 = composer4;
                boolean bl21 = false;
                if (composer5.getInserting() || !Intrinsics.areEqual((Object)composer5.rememberedValue(), (Object)n7)) {
                    composer5.updateRememberedValue((Object)n7);
                    composer4.apply((Object)n7, function22);
                }
                Updater.set-impl((Composer)composer4, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
                int n9 = 0xE & $changed\18 >> 6;
                void $composer\22 = $composer\16;
                boolean bl22 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\22, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
                int n10 = 6 | 0x70 & $changed\16 >> 6;
                void var73_82 = $composer\22;
                RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
                boolean bl23 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\23, (int)-1568043277, (String)"C339@15892L10,339@15851L92:SettingsScreen.kt#2thlc2");
                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\23, MaterialTheme.$stable).getBodyLarge();
                FontWeight fontWeight = FontWeight.Companion.getBold();
                TextKt.Text--4IGK_g((String)string2, null, (long)0L, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\23, (int)196608, (int)0, (int)65502);
                if (Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$47((State<String>)$themeMode$delegate), (Object)string)) {
                    $composer\23.startReplaceGroup(-1567898167);
                    ComposerKt.sourceInformation((Composer)$composer\23, (String)"341@16103L11,341@16044L79");
                    IconKt.Icon-ww6aTOc((ImageVector)CheckKt.getCheck((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Selected", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\23, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Composer)$composer\23, (int)48, (int)4);
                    $composer\23.endReplaceGroup();
                } else {
                    $composer\23.startReplaceGroup(-1583778072);
                    $composer\23.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\23);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\22);
                $composer\16.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
            }
            $composer\9.endReplaceGroup();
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
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$67(IslamicViewModel $viewModel, State $lang$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C254@11424L34,255@11508L16,261@11698L26,263@11857L11,263@11815L62,264@11920L38,265@11973L2109,257@11538L2544:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\4;
            Object object2;
            Function0 function0;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1558261833, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:254)");
            }
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1453966009, (String)"CC(remember):SettingsScreen.kt#9igjgp");
            Composer composer = $composer;
            boolean invalid\22 = false;
            boolean bl = false;
            Object object3 = function0.rememberedValue();
            boolean bl2 = false;
            if (object3 == Composer.Companion.getEmpty()) {
                boolean bl3 = false;
                MutableState mutableState = SnapshotStateKt.mutableStateOf$default((Object)false, null, (int)2, null);
                function0.updateRememberedValue((Object)mutableState);
                object2 = mutableState;
            } else {
                object2 = object3;
            }
            MutableState mutableState = (MutableState)object2;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            MutableState showThemeDialog$delegate = mutableState;
            State themeMode$delegate = SnapshotStateKt.collectAsState($viewModel.getThemeMode(), null, (Composer)$composer, (int)0, (int)1);
            Modifier modifier = TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"theme_setting_card");
            boolean bl4 = false;
            String string = null;
            Role role = null;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1453974769, (String)"CC(remember):SettingsScreen.kt#9igjgp");
            Composer invalid\22 = $composer;
            boolean bl5 = false;
            boolean bl6 = false;
            Object object4 = $this$cache\4.rememberedValue();
            boolean bl7 = false;
            if (object4 == Composer.Companion.getEmpty()) {
                Role role2 = role;
                String string2 = string;
                boolean bl8 = bl4;
                Modifier modifier2 = modifier;
                boolean bl9 = false;
                Function0 function02 = () -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$49$lambda$48(showThemeDialog$delegate);
                modifier = modifier2;
                bl4 = bl8;
                string = string2;
                role = role2;
                Function0 function03 = function02;
                $this$cache\4.updateRememberedValue((Object)function03);
                object = function03;
            } else {
                object = object4;
            }
            function0 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            int n = 16;
            boolean bl10 = false;
            boolean bl112 = true;
            boolean bl122 = false;
            CardKt.Card((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier, (boolean)bl4, string, role, (Function0)function0, (int)7, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), (CardElevation)CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl((float)((float)bl112)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, 6 | CardDefaults.$stable << 18, 62), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-630587223, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$53($lang$delegate, themeMode$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196608, (int)16);
            if (SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$45((MutableState<Boolean>)showThemeDialog$delegate)) {
                Object object5;
                void $this$cache\9;
                $composer.startReplaceGroup(2126046891);
                ComposerKt.sourceInformation((Composer)$composer, (String)"312@14222L27,314@14327L228,319@14585L53,320@14667L1606,311@14170L2176");
                ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1454055538, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                Composer bl122 = $composer;
                boolean bl13 = false;
                boolean bl14 = false;
                Object object6 = $this$cache\9.rememberedValue();
                boolean bl15 = false;
                if (object6 == Composer.Companion.getEmpty()) {
                    boolean bl16 = false;
                    Function0 function04 = () -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$55$lambda$54(showThemeDialog$delegate);
                    $this$cache\9.updateRememberedValue((Object)function04);
                    object5 = function04;
                } else {
                    object5 = object6;
                }
                Function0 bl112 = (Function0)object5;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
                int n2 = 24;
                boolean bl17 = false;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0)bl112, ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$993894282$app(), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-958655672, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$59(showThemeDialog$delegate, $lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1383761670, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$60($lang$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-1739996955, (boolean)true, (arg_0, arg_1) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67$lambda$66($lang$delegate, $viewModel, showThemeDialog$delegate, themeMode$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n2))), (long)0L, (long)0L, (long)0L, (long)0L, (float)0.0f, null, (Composer)$composer, (int)1772598, (int)0, (int)16148);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(2111938667);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$75$lambda$70$lambda$69(Context $context, State $lang$delegate) {
        Intent intent;
        String shareText = IslamicTranslations.INSTANCE.get("share_text", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate));
        Intent intent2 = intent = new Intent("android.intent.action.SEND");
        boolean bl = false;
        intent2.setType("text/plain");
        intent2.putExtra("android.intent.extra.TEXT", shareText);
        Intent shareIntent = intent;
        $context.startActivity(Intent.createChooser((Intent)shareIntent, (CharSequence)IslamicTranslations.INSTANCE.get("share_app", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate))));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$75$lambda$74(State $lang$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C371@17357L1745:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            void $composer\26;
            void $changed\21;
            void $changed\20;
            void $changed\19;
            void $composer\19;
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
            void $changed\2;
            void verticalAlignment\2;
            void horizontalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1850587370, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:371)");
            }
            int $this$dp\22 = 20;
            boolean $i$f$getDp\1\3762 = false;
            Modifier $this$dp\22 = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)$this$dp\22));
            Arrangement.Horizontal $i$f$getDp\1\3762 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer composer = $composer;
            int n = 438;
            boolean bl = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\2, (Alignment.Vertical)verticalAlignment\2, (Composer)$composer\2, (int)(0xE & $changed\2 >> 3 | 0x70 & $changed\2 >> 3));
            int n2 = 0x70 & $changed\2 << 3;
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
            int n6 = 6 | 0x70 & $changed\2 >> 6;
            void var29_31 = $composer\8;
            RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl8 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-890168411, (String)"C378@17660L1178,404@19034L11,401@18859L225:SettingsScreen.kt#2thlc2");
            Alignment.Vertical vertical2 = Alignment.Companion.getCenterVertically();
            int n7 = 16;
            boolean $i$f$getDp\10\3822 = false;
            Arrangement.Horizontal $i$f$getDp\10\3822 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)n7));
            Alignment.Vertical vertical3 = vertical2;
            void var36_40 = $composer\9;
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
            void var58_62 = $composer\17;
            RowScope rowScope2 = (RowScope)RowScopeInstance.INSTANCE;
            boolean bl16 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\18, (int)-817212298, (String)"C385@18037L11,382@17861L221,387@18107L709:SettingsScreen.kt#2thlc2");
            IconKt.Icon-ww6aTOc((ImageVector)ShareKt.getShare((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Share", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\18, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Composer)$composer\18, (int)48, (int)4);
            void var61_65 = $composer\18;
            boolean bl17 = false;
            boolean bl18 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier4 = (Modifier)Modifier.Companion;
            Arrangement.Vertical vertical4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontal = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical4, (Alignment.Horizontal)horizontal, (Composer)$composer\19, (int)(0xE & $changed\19 >> 3 | 0x70 & $changed\19 >> 3));
            int n14 = 0x70 & $changed\19 << 3;
            boolean bl19 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n15 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\19, (int)0);
            CompositionLocalMap compositionLocalMap3 = $composer\19.getCurrentCompositionLocalMap();
            Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\19, (Modifier)modifier4);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            int n16 = 6 | 0x380 & $changed\20 << 6;
            boolean bl20 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\19, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer\19.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer\19.startReusableNode();
            if ($composer\19.getInserting()) {
                void factory\21;
                $composer\19.createNode((Function0)factory\21);
            } else {
                $composer\19.useNode();
            }
            Composer composer6 = Updater.constructor-impl((Composer)$composer\19);
            boolean bl21 = false;
            Updater.set-impl((Composer)composer6, (Object)measurePolicy3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)composer6, (Object)compositionLocalMap3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 function23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            boolean bl22 = false;
            Composer composer7 = composer6;
            boolean bl23 = false;
            if (composer7.getInserting() || !Intrinsics.areEqual((Object)composer7.rememberedValue(), (Object)n15)) {
                composer7.updateRememberedValue((Object)n15);
                composer6.apply((Object)n15, function23);
            }
            Updater.set-impl((Composer)composer6, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
            int n17 = 0xE & $changed\21 >> 6;
            void $composer\25 = $composer\19;
            boolean bl24 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\25, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n18 = 6 | 0x70 & $changed\19 >> 6;
            void var86_90 = $composer\25;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl25 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\26, (int)821170005, (String)"C391@18349L10,392@18427L11,388@18144L334,396@18655L10,397@18732L11,394@18507L283:SettingsScreen.kt#2thlc2");
            String string = IslamicTranslations.INSTANCE.get("share_app", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate));
            FontWeight fontWeight = FontWeight.Companion.getBold();
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\26, MaterialTheme.$stable).getTitleMedium();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getOnSurface-0d7_KjU();
            TextKt.Text--4IGK_g((String)string, null, (long)l, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\26, (int)196608, (int)0, (int)65498);
            string = IslamicTranslations.INSTANCE.get("share_app_desc", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate));
            fontWeight = MaterialTheme.INSTANCE.getTypography((Composer)$composer\26, MaterialTheme.$stable).getBodyMedium();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\26, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
            TextKt.Text--4IGK_g((String)string, null, (long)l2, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)fontWeight, (Composer)$composer\26, (int)0, (int)0, (int)65530);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\26);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\25);
            $composer\19.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\19);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\18);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\17);
            $composer\11.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer\11);
            IconKt.Icon-ww6aTOc((ImageVector)ChevronRightKt.getChevronRight((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Share App", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\9, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), (Composer)$composer\9, (int)48, (int)4);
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
    private static final Unit SettingsScreen$lambda$77$lambda$76$lambda$75(State $lang$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$item, (String)"$this$item");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C354@16460L7,359@16640L450,368@17223L11,368@17181L62,369@17286L38,370@17339L1777,355@16480L2636:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\2;
            Function0 function0;
            Composer composer;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)922912760, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:354)");
            }
            CompositionLocal compositionLocal = (CompositionLocal)AndroidCompositionLocals_androidKt.getLocalContext();
            Composer composer2 = $composer;
            boolean bl = false;
            boolean bl2 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)composer, (int)2023513938, (String)"CC:CompositionLocal.kt#9igjgp");
            Object object2 = composer.consume((CompositionLocal)function0);
            ComposerKt.sourceInformationMarkerEnd((Composer)composer);
            Context context = (Context)object2;
            Modifier modifier = TestTagKt.testTag((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (String)"share_setting_card");
            boolean bl3 = false;
            String string = null;
            Role role = null;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-2139060390, (String)"CC(remember):SettingsScreen.kt#9igjgp");
            composer = $composer;
            boolean bl4 = $composer.changed((Object)$lang$delegate) | $composer.changedInstance((Object)context);
            boolean bl5 = false;
            Object object3 = $this$cache\2.rememberedValue();
            boolean bl6 = false;
            if (bl4 || object3 == Composer.Companion.getEmpty()) {
                Role role2 = role;
                String string2 = string;
                boolean bl7 = bl3;
                Modifier modifier2 = modifier;
                boolean bl8 = false;
                Function0 function02 = () -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$75$lambda$70$lambda$69(context, $lang$delegate);
                modifier = modifier2;
                bl3 = bl7;
                string = string2;
                role = role2;
                Function0 function03 = function02;
                $this$cache\2.updateRememberedValue((Object)function03);
                object = function03;
            } else {
                object = object3;
            }
            function0 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            int n = 16;
            boolean bl9 = false;
            boolean bl10 = true;
            boolean bl11 = false;
            CardKt.Card((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier, (boolean)bl3, string, role, (Function0)function0, (int)7, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)n))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), (CardElevation)CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl((float)((float)bl10)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, 6 | CardDefaults.$stable << 18, 62), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1850587370, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$75$lambda$74($lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)196608, (int)16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$77$lambda$76(MutableState $showLanguageDialog$delegate, State $lang$delegate, MutableState $showLocationDialog$delegate, State $locationName$delegate, MutableState $showCalcDialog$delegate, State $calcMethod$delegate, MutableState $showJuristicDialog$delegate, State $juristicMethod$delegate, IslamicViewModel $viewModel, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter((Object)$this$LazyColumn, (String)"$this$LazyColumn");
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-598231555, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$22($showLanguageDialog$delegate, $lang$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-411851020, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$29($showLocationDialog$delegate, $lang$delegate, $locationName$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)2069323573, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$36($showCalcDialog$delegate, $lang$delegate, $calcMethod$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)255530870, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$43($showJuristicDialog$delegate, $lang$delegate, $juristicMethod$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)-1558261833, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$67($viewModel, $lang$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        LazyListScope.item$default((LazyListScope)$this$LazyColumn, null, null, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)922912760, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$77$lambda$76$lambda$75($lang$delegate, arg_0, arg_1, arg_2))), (int)3, null);
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$79$lambda$78(MutableState $showLanguageDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$6((MutableState<Boolean>)$showLanguageDialog$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$83$lambda$81$lambda$80(MutableState $showLanguageDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$6((MutableState<Boolean>)$showLanguageDialog$delegate, false);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$83$lambda$82(State $lang$delegate, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C418@19434L74:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)918044893, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:418)");
            }
            TextKt.Text--4IGK_g((String)(Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate), (Object)"ar") ? "\u0625\u0644\u063a\u0627\u0621" : (Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate), (Object)"am") ? "\u1230\u122d\u12dd" : "Cancel")), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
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
    private static final Unit SettingsScreen$lambda$83(MutableState $showLanguageDialog$delegate, State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C417@19380L30,417@19412L114,417@19359L167:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1518397434, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:417)");
            }
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-1108945288, (String)"CC(remember):SettingsScreen.kt#9igjgp");
            Composer composer = $composer;
            boolean bl = false;
            boolean bl2 = false;
            Object object2 = $this$cache\1.rememberedValue();
            boolean bl3 = false;
            if (object2 == Composer.Companion.getEmpty()) {
                boolean bl4 = false;
                Function0 function0 = () -> SettingsScreenKt.SettingsScreen$lambda$83$lambda$81$lambda$80($showLanguageDialog$delegate);
                $this$cache\1.updateRememberedValue((Object)function0);
                object = function0;
            } else {
                object = object2;
            }
            Function0 function0 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            ButtonKt.TextButton((Function0)function0, null, (boolean)false, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)918044893, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$83$lambda$82($lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x30000006, (int)510);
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
    private static final Unit SettingsScreen$lambda$84(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C421@19564L50:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)933625784, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:421)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("select_lang", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$90$lambda$89$lambda$88$lambda$86$lambda$85(IslamicViewModel $viewModel, String $key, MutableState $showLanguageDialog$delegate) {
        $viewModel.setLanguage($key);
        SettingsScreenKt.SettingsScreen$lambda$6((MutableState<Boolean>)$showLanguageDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$90(State $lang$delegate, IslamicViewModel $viewModel, MutableState $showLanguageDialog$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C423@19655L1337:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            void $composer\9;
            void $changed\4;
            void $changed\3;
            void verticalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)641239959, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:423)");
            }
            int $this$dp\22 = 8;
            boolean bl = false;
            Arrangement.Vertical $this$dp\22 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp\22));
            Composer composer = $composer;
            int n = 48;
            boolean bl2 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier = (Modifier)Modifier.Companion;
            Alignment.Horizontal horizontal = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement\2, (Alignment.Horizontal)horizontal, (Composer)$composer\2, (int)(0xE & n >> 3 | 0x70 & n >> 3));
            int n2 = 0x70 & n << 3;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n3 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\2, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\2.getCurrentCompositionLocalMap();
            Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)$composer\2, (Modifier)modifier);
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
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n6 = 6 | 0x70 & n >> 6;
            void var30_32 = $composer\8;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-804367638, (String)"C:SettingsScreen.kt#2thlc2");
            Object[] objectArray = new Pair[]{TuplesKt.to((Object)"en", (Object)IslamicTranslations.INSTANCE.get("english", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate))), TuplesKt.to((Object)"ar", (Object)IslamicTranslations.INSTANCE.get("arabic", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate))), TuplesKt.to((Object)"am", (Object)IslamicTranslations.INSTANCE.get("amharic", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)))};
            List list = CollectionsKt.listOf((Object[])objectArray);
            $composer\9.startReplaceGroup(251156187);
            ComposerKt.sourceInformation((Composer)$composer\9, (String)"*433@20214L161,430@20070L882");
            Iterable iterable = list;
            boolean bl10 = false;
            for (Object t : iterable) {
                void $composer\23;
                void $changed\18;
                void $changed\17;
                void modifier\16;
                void $changed\16;
                void verticalAlignment\16;
                void horizontalArrangement\16;
                void $composer\16;
                Object object;
                void $this$cache\12;
                Pair pair = (Pair)t;
                boolean bl11 = false;
                String string = (String)pair.component1();
                String string2 = (String)pair.component2();
                Modifier modifier3 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                boolean bl12 = false;
                String string3 = null;
                Role role = null;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)42609353, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                void var42_44 = $composer\9;
                boolean invalid\132 = $composer\9.changedInstance((Object)$viewModel) | $composer\9.changed((Object)string);
                boolean $i$f$cache\12\4352 = false;
                Object it\132 = $this$cache\12.rememberedValue();
                boolean bl13 = false;
                if (invalid\132 || it\132 == Composer.Companion.getEmpty()) {
                    Role role2 = role;
                    String string4 = string3;
                    boolean bl14 = bl12;
                    Modifier modifier4 = modifier3;
                    boolean bl15 = false;
                    Function0 function02 = () -> SettingsScreenKt.SettingsScreen$lambda$90$lambda$89$lambda$88$lambda$86$lambda$85($viewModel, string, $showLanguageDialog$delegate);
                    modifier3 = modifier4;
                    bl12 = bl14;
                    string3 = string4;
                    role = role2;
                    Function0 function03 = function02;
                    $this$cache\12.updateRememberedValue((Object)function03);
                    object = function03;
                } else {
                    object = it\132;
                }
                Function0 function04 = (Function0)object;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\9);
                int $this$dp\162 = 12;
                boolean $i$f$getDp\15\4392 = false;
                Modifier $this$dp\162 = PaddingKt.padding-VpY3zN4$default((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier3, (boolean)bl12, string3, role, (Function0)function04, (int)7, null), (float)0.0f, (float)Dp.constructor-impl((float)$this$dp\162), (int)1, null);
                Arrangement.Horizontal $i$f$getDp\15\4392 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical invalid\132 = Alignment.Companion.getCenterVertically();
                void $i$f$cache\12\4352 = $composer\9;
                int it\132 = 432;
                boolean bl16 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\16, (Alignment.Vertical)verticalAlignment\16, (Composer)$composer\16, (int)(0xE & $changed\16 >> 3 | 0x70 & $changed\16 >> 3));
                int function03 = 0x70 & $changed\16 << 3;
                boolean bl17 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int n7 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\16, (int)0);
                CompositionLocalMap compositionLocalMap2 = $composer\16.getCurrentCompositionLocalMap();
                Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\16, (Modifier)modifier\16);
                Function0 function05 = ComposeUiNode.Companion.getConstructor();
                int n8 = 6 | 0x380 & $changed\17 << 6;
                boolean bl18 = false;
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
                boolean bl19 = false;
                Updater.set-impl((Composer)composer4, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                boolean bl20 = false;
                Composer composer5 = composer4;
                boolean bl21 = false;
                if (composer5.getInserting() || !Intrinsics.areEqual((Object)composer5.rememberedValue(), (Object)n7)) {
                    composer5.updateRememberedValue((Object)n7);
                    composer4.apply((Object)n7, function22);
                }
                Updater.set-impl((Composer)composer4, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
                int n9 = 0xE & $changed\18 >> 6;
                void $composer\22 = $composer\16;
                boolean bl22 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\22, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
                int n10 = 6 | 0x70 & $changed\16 >> 6;
                void var72_81 = $composer\22;
                RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
                boolean bl23 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\23, (int)424363646, (String)"C441@20686L10,441@20645L92:SettingsScreen.kt#2thlc2");
                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\23, MaterialTheme.$stable).getBodyLarge();
                FontWeight fontWeight = FontWeight.Companion.getBold();
                TextKt.Text--4IGK_g((String)string2, null, (long)0L, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\23, (int)196608, (int)0, (int)65502);
                if (Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate), (Object)string)) {
                    $composer\23.startReplaceGroup(424496263);
                    ComposerKt.sourceInformation((Composer)$composer\23, (String)"443@20876L11,443@20817L79");
                    IconKt.Icon-ww6aTOc((ImageVector)CheckKt.getCheck((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Selected", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\23, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Composer)$composer\23, (int)48, (int)4);
                    $composer\23.endReplaceGroup();
                } else {
                    $composer\23.startReplaceGroup(403874102);
                    $composer\23.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\23);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\22);
                $composer\16.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
            }
            $composer\9.endReplaceGroup();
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

    private static final Unit SettingsScreen$lambda$92$lambda$91(MutableState $showLocationDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$9((MutableState<Boolean>)$showLocationDialog$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$96$lambda$94$lambda$93(MutableState $showLocationDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$9((MutableState<Boolean>)$showLocationDialog$delegate, false);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$96$lambda$95(State $lang$delegate, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C460@21371L74:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-241972268, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:460)");
            }
            TextKt.Text--4IGK_g((String)(Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate), (Object)"ar") ? "\u0625\u0644\u063a\u0627\u0621" : (Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate), (Object)"am") ? "\u1230\u122d\u12dd" : "Cancel")), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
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
    private static final Unit SettingsScreen$lambda$96(MutableState $showLocationDialog$delegate, State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C459@21317L30,459@21349L114,459@21296L167:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1171201969, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:459)");
            }
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)243661935, (String)"CC(remember):SettingsScreen.kt#9igjgp");
            Composer composer = $composer;
            boolean bl = false;
            boolean bl2 = false;
            Object object2 = $this$cache\1.rememberedValue();
            boolean bl3 = false;
            if (object2 == Composer.Companion.getEmpty()) {
                boolean bl4 = false;
                Function0 function0 = () -> SettingsScreenKt.SettingsScreen$lambda$96$lambda$94$lambda$93($showLocationDialog$delegate);
                $this$cache\1.updateRememberedValue((Object)function0);
                object = function0;
            } else {
                object = object2;
            }
            Function0 function0 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            ButtonKt.TextButton((Function0)function0, null, (boolean)false, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-241972268, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$96$lambda$95($lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x30000006, (int)510);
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
    private static final Unit SettingsScreen$lambda$97(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C463@21501L54:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1846362095, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:463)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("select_location", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$103$lambda$102$lambda$101$lambda$99$lambda$98(IslamicViewModel $viewModel, String $name, double $lat, double $lng, MutableState $showLocationDialog$delegate) {
        $viewModel.selectLocationPreset($name, $lat, $lng);
        SettingsScreenKt.SettingsScreen$lambda$9((MutableState<Boolean>)$showLocationDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$103(State $lang$delegate, IslamicViewModel $viewModel, MutableState $showLocationDialog$delegate, State $locationName$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C465@21596L1621:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            void $composer\9;
            void $changed\4;
            void $changed\3;
            void verticalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)36458510, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:465)");
            }
            int $this$dp\22 = 8;
            boolean bl = false;
            Arrangement.Vertical $this$dp\22 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp\22));
            Composer composer = $composer;
            int n = 48;
            boolean bl2 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier = (Modifier)Modifier.Companion;
            Alignment.Horizontal horizontal = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement\2, (Alignment.Horizontal)horizontal, (Composer)$composer\2, (int)(0xE & n >> 3 | 0x70 & n >> 3));
            int n2 = 0x70 & n << 3;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n3 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\2, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\2.getCurrentCompositionLocalMap();
            Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)$composer\2, (Modifier)modifier);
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
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n6 = 6 | 0x70 & n >> 6;
            void var31_33 = $composer\8;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-1258781705, (String)"C:SettingsScreen.kt#2thlc2");
            Object[] objectArray = new Triple[]{new Triple((Object)IslamicTranslations.INSTANCE.get("mecca", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)), (Object)21.4225, (Object)39.8262), new Triple((Object)IslamicTranslations.INSTANCE.get("addis_ababa", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)), (Object)9.0192, (Object)38.7468), new Triple((Object)IslamicTranslations.INSTANCE.get("london", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)), (Object)51.5074, (Object)-0.1278), new Triple((Object)IslamicTranslations.INSTANCE.get("new_york", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)), (Object)40.7128, (Object)-74.006), new Triple((Object)IslamicTranslations.INSTANCE.get("jakarta", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)), (Object)-6.2088, (Object)106.8456)};
            List list = CollectionsKt.listOf((Object[])objectArray);
            $composer\9.startReplaceGroup(1621978802);
            ComposerKt.sourceInformation((Composer)$composer\9, (String)"*477@22411L181,474@22267L910");
            Iterable iterable = list;
            boolean bl10 = false;
            for (Object t : iterable) {
                void $composer\23;
                void $changed\18;
                void $changed\17;
                void modifier\16;
                void $changed\16;
                void verticalAlignment\16;
                void horizontalArrangement\16;
                void $composer\16;
                Object object;
                void $this$cache\12;
                Triple triple = (Triple)t;
                boolean bl11 = false;
                String string = (String)triple.component1();
                double d = ((Number)triple.component2()).doubleValue();
                double d2 = ((Number)triple.component3()).doubleValue();
                Modifier modifier3 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                boolean bl12 = false;
                String string2 = null;
                Role role = null;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)1474376848, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                void var46_46 = $composer\9;
                boolean invalid\132 = $composer\9.changedInstance((Object)$viewModel) | $composer\9.changed((Object)string) | $composer\9.changed(d) | $composer\9.changed(d2);
                boolean $i$f$cache\12\4792 = false;
                Object it\132 = $this$cache\12.rememberedValue();
                boolean bl13 = false;
                if (invalid\132 || it\132 == Composer.Companion.getEmpty()) {
                    Role role2 = role;
                    String string3 = string2;
                    boolean bl14 = bl12;
                    Modifier modifier4 = modifier3;
                    boolean bl15 = false;
                    Function0 function02 = () -> SettingsScreenKt.SettingsScreen$lambda$103$lambda$102$lambda$101$lambda$99$lambda$98($viewModel, string, d, d2, $showLocationDialog$delegate);
                    modifier3 = modifier4;
                    bl12 = bl14;
                    string2 = string3;
                    role = role2;
                    Function0 function03 = function02;
                    $this$cache\12.updateRememberedValue((Object)function03);
                    object = function03;
                } else {
                    object = it\132;
                }
                Function0 function04 = (Function0)object;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\9);
                int $this$dp\162 = 12;
                boolean $i$f$getDp\15\4832 = false;
                Modifier $this$dp\162 = PaddingKt.padding-VpY3zN4$default((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier3, (boolean)bl12, string2, role, (Function0)function04, (int)7, null), (float)0.0f, (float)Dp.constructor-impl((float)$this$dp\162), (int)1, null);
                Arrangement.Horizontal $i$f$getDp\15\4832 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical invalid\132 = Alignment.Companion.getCenterVertically();
                void $i$f$cache\12\4792 = $composer\9;
                int it\132 = 432;
                boolean bl16 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\16, (Alignment.Vertical)verticalAlignment\16, (Composer)$composer\16, (int)(0xE & $changed\16 >> 3 | 0x70 & $changed\16 >> 3));
                int function03 = 0x70 & $changed\16 << 3;
                boolean bl17 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int n7 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\16, (int)0);
                CompositionLocalMap compositionLocalMap2 = $composer\16.getCurrentCompositionLocalMap();
                Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\16, (Modifier)modifier\16);
                Function0 function05 = ComposeUiNode.Companion.getConstructor();
                int n8 = 6 | 0x380 & $changed\17 << 6;
                boolean bl18 = false;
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
                boolean bl19 = false;
                Updater.set-impl((Composer)composer4, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                boolean bl20 = false;
                Composer composer5 = composer4;
                boolean bl21 = false;
                if (composer5.getInserting() || !Intrinsics.areEqual((Object)composer5.rememberedValue(), (Object)n7)) {
                    composer5.updateRememberedValue((Object)n7);
                    composer4.apply((Object)n7, function22);
                }
                Updater.set-impl((Composer)composer4, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
                int n9 = 0xE & $changed\18 >> 6;
                void $composer\22 = $composer\16;
                boolean bl22 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\22, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
                int n10 = 6 | 0x70 & $changed\16 >> 6;
                void var76_83 = $composer\22;
                RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
                boolean bl23 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\23, (int)1958540963, (String)"C485@22902L10,485@22862L91:SettingsScreen.kt#2thlc2");
                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\23, MaterialTheme.$stable).getBodyLarge();
                FontWeight fontWeight = FontWeight.Companion.getBold();
                TextKt.Text--4IGK_g((String)string, null, (long)0L, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\23, (int)196608, (int)0, (int)65502);
                if (Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$3((State<String>)$locationName$delegate), (Object)string)) {
                    $composer\23.startReplaceGroup(1958681268);
                    ComposerKt.sourceInformation((Composer)$composer\23, (String)"487@23101L11,487@23042L79");
                    IconKt.Icon-ww6aTOc((ImageVector)CheckKt.getCheck((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Selected", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\23, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Composer)$composer\23, (int)48, (int)4);
                    $composer\23.endReplaceGroup();
                } else {
                    $composer\23.startReplaceGroup(1935851907);
                    $composer\23.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\23);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\22);
                $composer\16.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
            }
            $composer\9.endReplaceGroup();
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

    private static final Unit SettingsScreen$lambda$105$lambda$104(MutableState $showCalcDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$12((MutableState<Boolean>)$showCalcDialog$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$109$lambda$107$lambda$106(MutableState $showCalcDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$12((MutableState<Boolean>)$showCalcDialog$delegate, false);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$109$lambda$108(State $lang$delegate, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C504@23594L74:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1251940181, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:504)");
            }
            TextKt.Text--4IGK_g((String)(Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate), (Object)"ar") ? "\u0625\u0644\u063a\u0627\u0621" : (Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate), (Object)"am") ? "\u1230\u122d\u12dd" : "Cancel")), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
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
    private static final Unit SettingsScreen$lambda$109(MutableState $showCalcDialog$delegate, State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C503@23544L26,503@23572L114,503@23523L163:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1629852878, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:503)");
            }
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)1374448556, (String)"CC(remember):SettingsScreen.kt#9igjgp");
            Composer composer = $composer;
            boolean bl = false;
            boolean bl2 = false;
            Object object2 = $this$cache\1.rememberedValue();
            boolean bl3 = false;
            if (object2 == Composer.Companion.getEmpty()) {
                boolean bl4 = false;
                Function0 function0 = () -> SettingsScreenKt.SettingsScreen$lambda$109$lambda$107$lambda$106($showCalcDialog$delegate);
                $this$cache\1.updateRememberedValue((Object)function0);
                object = function0;
            } else {
                object = object2;
            }
            Function0 function0 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            ButtonKt.TextButton((Function0)function0, null, (boolean)false, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1251940181, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$109$lambda$108($lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x30000006, (int)510);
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
    private static final Unit SettingsScreen$lambda$110(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C507@23724L50:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-954692752, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:507)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("calc_method", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$117$lambda$116$lambda$115$lambda$112$lambda$111(IslamicViewModel $viewModel, PrayerTimesCalculator.CalculationMethod $method, MutableState $showCalcDialog$delegate) {
        $viewModel.setCalcMethod($method);
        SettingsScreenKt.SettingsScreen$lambda$12((MutableState<Boolean>)$showCalcDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$117(IslamicViewModel $viewModel, MutableState $showCalcDialog$delegate, State $calcMethod$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C509@23815L1521:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            void $composer\9;
            void $changed\4;
            void $changed\3;
            void verticalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1530370959, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:509)");
            }
            int $this$dp\22 = 8;
            boolean bl = false;
            Arrangement.Vertical $this$dp\22 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp\22));
            Composer composer = $composer;
            int n = 48;
            boolean bl2 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier = (Modifier)Modifier.Companion;
            Alignment.Horizontal horizontal = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement\2, (Alignment.Horizontal)horizontal, (Composer)$composer\2, (int)(0xE & n >> 3 | 0x70 & n >> 3));
            int n2 = 0x70 & n << 3;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n3 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\2, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\2.getCurrentCompositionLocalMap();
            Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)$composer\2, (Modifier)modifier);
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
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n6 = 6 | 0x70 & n >> 6;
            void var30_32 = $composer\8;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-564137798, (String)"C:SettingsScreen.kt#2thlc2");
            $composer\9.startReplaceGroup(-1542217128);
            ComposerKt.sourceInformation((Composer)$composer\9, (String)"*514@24131L162,511@23987L1309");
            PrayerTimesCalculator.CalculationMethod[] calculationMethodArray = PrayerTimesCalculator.CalculationMethod.values();
            boolean bl10 = false;
            int n7 = calculationMethodArray.length;
            for (int i = 0; i < n7; ++i) {
                void $composer\31;
                void $changed\26;
                void $changed\25;
                void $composer\24;
                void $composer\23;
                void $changed\18;
                void $changed\17;
                void modifier\16;
                void $changed\16;
                void verticalAlignment\16;
                void horizontalArrangement\16;
                void $composer\16;
                Object object;
                void $this$cache\12;
                PrayerTimesCalculator.CalculationMethod calculationMethod;
                PrayerTimesCalculator.CalculationMethod calculationMethod2 = calculationMethod = calculationMethodArray[i];
                boolean bl11 = false;
                Modifier modifier3 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                boolean bl12 = false;
                String string = null;
                Role role = null;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)-1099499544, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                void var40_42 = $composer\9;
                boolean invalid\132 = $composer\9.changedInstance((Object)$viewModel) | $composer\9.changed(((Enum)calculationMethod2).ordinal());
                boolean $i$f$cache\12\5162 = false;
                Object it\132 = $this$cache\12.rememberedValue();
                boolean bl13 = false;
                if (invalid\132 || it\132 == Composer.Companion.getEmpty()) {
                    Role role2 = role;
                    String string2 = string;
                    boolean bl14 = bl12;
                    Modifier modifier4 = modifier3;
                    boolean bl15 = false;
                    Function0 function02 = () -> SettingsScreenKt.SettingsScreen$lambda$117$lambda$116$lambda$115$lambda$112$lambda$111($viewModel, calculationMethod2, $showCalcDialog$delegate);
                    modifier3 = modifier4;
                    bl12 = bl14;
                    string = string2;
                    role = role2;
                    Function0 function03 = function02;
                    $this$cache\12.updateRememberedValue((Object)function03);
                    object = function03;
                } else {
                    object = it\132;
                }
                Function0 function04 = (Function0)object;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\9);
                int $this$dp\162 = 12;
                boolean $i$f$getDp\15\5202 = false;
                Modifier $this$dp\162 = PaddingKt.padding-VpY3zN4$default((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier3, (boolean)bl12, string, role, (Function0)function04, (int)7, null), (float)0.0f, (float)Dp.constructor-impl((float)$this$dp\162), (int)1, null);
                Arrangement.Horizontal $i$f$getDp\15\5202 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical invalid\132 = Alignment.Companion.getCenterVertically();
                void $i$f$cache\12\5162 = $composer\9;
                int it\132 = 432;
                boolean bl16 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\16, (Alignment.Vertical)verticalAlignment\16, (Composer)$composer\16, (int)(0xE & $changed\16 >> 3 | 0x70 & $changed\16 >> 3));
                int function03 = 0x70 & $changed\16 << 3;
                boolean bl17 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int n8 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\16, (int)0);
                CompositionLocalMap compositionLocalMap2 = $composer\16.getCurrentCompositionLocalMap();
                Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\16, (Modifier)modifier\16);
                Function0 function05 = ComposeUiNode.Companion.getConstructor();
                int n9 = 6 | 0x380 & $changed\17 << 6;
                boolean bl18 = false;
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
                boolean bl19 = false;
                Updater.set-impl((Composer)composer4, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                boolean bl20 = false;
                Composer composer5 = composer4;
                boolean bl21 = false;
                if (composer5.getInserting() || !Intrinsics.areEqual((Object)composer5.rememberedValue(), (Object)n8)) {
                    composer5.updateRememberedValue((Object)n8);
                    composer4.apply((Object)n8, function22);
                }
                Updater.set-impl((Composer)composer4, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
                int n10 = 0xE & $changed\18 >> 6;
                void $composer\22 = $composer\16;
                boolean bl22 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\22, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
                int n11 = 6 | 0x70 & $changed\16 >> 6;
                void var70_79 = $composer\22;
                RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
                boolean bl23 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\23, (int)1508843582, (String)"C522@24563L509:SettingsScreen.kt#2thlc2");
                void var73_82 = $composer\23;
                int n12 = 0;
                boolean bl24 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\24, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier6 = (Modifier)Modifier.Companion;
                Arrangement.Vertical vertical = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontal2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical, (Alignment.Horizontal)horizontal2, (Composer)$composer\24, (int)(0xE & n12 >> 3 | 0x70 & n12 >> 3));
                int n13 = 0x70 & n12 << 3;
                boolean bl25 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\24, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int n14 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\24, (int)0);
                CompositionLocalMap compositionLocalMap3 = $composer\24.getCurrentCompositionLocalMap();
                Modifier modifier7 = ComposedModifierKt.materializeModifier((Composer)$composer\24, (Modifier)modifier6);
                Function0 function06 = ComposeUiNode.Companion.getConstructor();
                int n15 = 6 | 0x380 & $changed\25 << 6;
                boolean bl26 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\24, (int)-692256719, (String)"CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer\24.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer\24.startReusableNode();
                if ($composer\24.getInserting()) {
                    void factory\26;
                    $composer\24.createNode((Function0)factory\26);
                } else {
                    $composer\24.useNode();
                }
                Composer composer6 = Updater.constructor-impl((Composer)$composer\24);
                boolean bl27 = false;
                Updater.set-impl((Composer)composer6, (Object)measurePolicy3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)composer6, (Object)compositionLocalMap3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 function23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                boolean bl28 = false;
                Composer composer7 = composer6;
                boolean bl29 = false;
                if (composer7.getInserting() || !Intrinsics.areEqual((Object)composer7.rememberedValue(), (Object)n14)) {
                    composer7.updateRememberedValue((Object)n14);
                    composer6.apply((Object)n14, function23);
                }
                Updater.set-impl((Composer)composer6, (Object)modifier7, (Function2)ComposeUiNode.Companion.getSetModifier());
                int n16 = 0xE & $changed\26 >> 6;
                void $composer\30 = $composer\24;
                boolean bl30 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\30, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
                int n17 = 6 | 0x70 & n12 >> 6;
                void var98_107 = $composer\30;
                ColumnScope columnScope2 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                boolean bl31 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\31, (int)504539937, (String)"C523@24651L10,523@24604L98,526@24900L10,527@24980L11,524@24735L307:SettingsScreen.kt#2thlc2");
                Object object2 = calculationMethod2.name();
                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\31, MaterialTheme.$stable).getBodyLarge();
                FontWeight fontWeight = FontWeight.Companion.getBold();
                TextKt.Text--4IGK_g((String)object2, null, (long)0L, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\31, (int)196608, (int)0, (int)65502);
                object2 = "Fajr: " + calculationMethod2.getFajrAngle() + "\u00b0, Isha: " + calculationMethod2.getIshaAngle() + "\u00b0";
                textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\31, MaterialTheme.$stable).getBodySmall();
                long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\31, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                TextKt.Text--4IGK_g((String)object2, null, (long)l, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\31, (int)0, (int)0, (int)65530);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\31);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\30);
                $composer\24.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\24);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\24);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\24);
                if (SettingsScreenKt.SettingsScreen$lambda$1((State<? extends PrayerTimesCalculator.CalculationMethod>)$calcMethod$delegate) == calculationMethod2) {
                    $composer\23.startReplaceGroup(1509385585);
                    ComposerKt.sourceInformation((Composer)$composer\23, (String)"531@25220L11,531@25161L79");
                    IconKt.Icon-ww6aTOc((ImageVector)CheckKt.getCheck((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Selected", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\23, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Composer)$composer\23, (int)48, (int)4);
                    $composer\23.endReplaceGroup();
                } else {
                    $composer\23.startReplaceGroup(1484454176);
                    $composer\23.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\23);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\22);
                $composer\16.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
            }
            $composer\9.endReplaceGroup();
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

    private static final Unit SettingsScreen$lambda$119$lambda$118(MutableState $showJuristicDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$15((MutableState<Boolean>)$showJuristicDialog$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$123$lambda$121$lambda$120(MutableState $showJuristicDialog$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$15((MutableState<Boolean>)$showJuristicDialog$delegate, false);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$123$lambda$122(State $lang$delegate, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$TextButton, (String)"$this$TextButton");
        ComposerKt.sourceInformation((Composer)$composer, (String)"C548@25722L74:SettingsScreen.kt#2thlc2");
        if (($changed & 0x11) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1549114666, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:548)");
            }
            TextKt.Text--4IGK_g((String)(Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate), (Object)"ar") ? "\u0625\u0644\u063a\u0627\u0621" : (Intrinsics.areEqual((Object)SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate), (Object)"am") ? "\u1230\u122d\u12dd" : "Cancel")), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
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
    private static final Unit SettingsScreen$lambda$123(MutableState $showJuristicDialog$delegate, State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C547@25668L30,547@25700L114,547@25647L167:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            Object object;
            void $this$cache\1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-135940429, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:547)");
            }
            ComposerKt.sourceInformationMarkerStart((Composer)$composer, (int)-1789732111, (String)"CC(remember):SettingsScreen.kt#9igjgp");
            Composer composer = $composer;
            boolean bl = false;
            boolean bl2 = false;
            Object object2 = $this$cache\1.rememberedValue();
            boolean bl3 = false;
            if (object2 == Composer.Companion.getEmpty()) {
                boolean bl4 = false;
                Function0 function0 = () -> SettingsScreenKt.SettingsScreen$lambda$123$lambda$121$lambda$120($showJuristicDialog$delegate);
                $this$cache\1.updateRememberedValue((Object)function0);
                object = function0;
            } else {
                object = object2;
            }
            Function0 function0 = (Function0)object;
            ComposerKt.sourceInformationMarkerEnd((Composer)$composer);
            ButtonKt.TextButton((Function0)function0, null, (boolean)false, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1549114666, (boolean)true, (arg_0, arg_1, arg_2) -> SettingsScreenKt.SettingsScreen$lambda$123$lambda$122($lang$delegate, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)0x30000006, (int)510);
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
    private static final Unit SettingsScreen$lambda$124(State $lang$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C551@25852L47:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)539219697, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:551)");
            }
            TextKt.Text--4IGK_g((String)IslamicTranslations.INSTANCE.get("juristic", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)), null, (long)0L, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SettingsScreen$lambda$130$lambda$129$lambda$128$lambda$126$lambda$125(IslamicViewModel $viewModel, PrayerTimesCalculator.AsrJuristic $method, MutableState $showJuristicDialog$delegate) {
        $viewModel.setAsrJuristic($method);
        SettingsScreenKt.SettingsScreen$lambda$15((MutableState<Boolean>)$showJuristicDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    private static final Unit SettingsScreen$lambda$130(State $lang$delegate, IslamicViewModel $viewModel, MutableState $showJuristicDialog$delegate, State $juristicMethod$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation((Composer)$composer, (String)"C553@25940L1360:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            void $composer\9;
            void $changed\4;
            void $changed\3;
            void verticalArrangement\2;
            void $composer\2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1270683888, (int)$changed, (int)-1, (String)"com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:553)");
            }
            int $this$dp\22 = 8;
            boolean bl = false;
            Arrangement.Vertical $this$dp\22 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp\22));
            Composer composer = $composer;
            int n = 48;
            boolean bl2 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-483455358, (String)"CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier = (Modifier)Modifier.Companion;
            Alignment.Horizontal horizontal = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement\2, (Alignment.Horizontal)horizontal, (Composer)$composer\2, (int)(0xE & n >> 3 | 0x70 & n >> 3));
            int n2 = 0x70 & n << 3;
            boolean bl3 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\2, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int n3 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\2, (int)0);
            CompositionLocalMap compositionLocalMap = $composer\2.getCurrentCompositionLocalMap();
            Modifier modifier2 = ComposedModifierKt.materializeModifier((Composer)$composer\2, (Modifier)modifier);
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
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\8, (int)-384862393, (String)"C87@4365L9:Column.kt#2w3rfo");
            int n6 = 6 | 0x70 & n >> 6;
            void var31_33 = $composer\8;
            ColumnScope columnScope = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl9 = false;
            ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)130504218, (String)"C:SettingsScreen.kt#2thlc2");
            Object[] objectArray = new Pair[]{TuplesKt.to((Object)((Object)PrayerTimesCalculator.AsrJuristic.STANDARD), (Object)IslamicTranslations.INSTANCE.get("standard", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate))), TuplesKt.to((Object)((Object)PrayerTimesCalculator.AsrJuristic.HANAFI), (Object)IslamicTranslations.INSTANCE.get("hanafi", SettingsScreenKt.SettingsScreen$lambda$0((State<String>)$lang$delegate)))};
            List list = CollectionsKt.listOf((Object[])objectArray);
            $composer\9.startReplaceGroup(-411423286);
            ComposerKt.sourceInformation((Composer)$composer\9, (String)"*562@26503L167,559@26359L901");
            Iterable iterable = list;
            boolean bl10 = false;
            for (Object t : iterable) {
                void $composer\23;
                void $changed\18;
                void $changed\17;
                void modifier\16;
                void $changed\16;
                void verticalAlignment\16;
                void horizontalArrangement\16;
                void $composer\16;
                Object object;
                void $this$cache\12;
                Pair pair = (Pair)t;
                boolean bl11 = false;
                PrayerTimesCalculator.AsrJuristic asrJuristic = (PrayerTimesCalculator.AsrJuristic)((Object)pair.component1());
                String string = (String)pair.component2();
                Modifier modifier3 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                boolean bl12 = false;
                String string2 = null;
                Role role = null;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\9, (int)1043041320, (String)"CC(remember):SettingsScreen.kt#9igjgp");
                void var43_45 = $composer\9;
                boolean invalid\132 = $composer\9.changedInstance((Object)$viewModel) | $composer\9.changed(((Enum)asrJuristic).ordinal());
                boolean $i$f$cache\12\5642 = false;
                Object it\132 = $this$cache\12.rememberedValue();
                boolean bl13 = false;
                if (invalid\132 || it\132 == Composer.Companion.getEmpty()) {
                    Role role2 = role;
                    String string3 = string2;
                    boolean bl14 = bl12;
                    Modifier modifier4 = modifier3;
                    boolean bl15 = false;
                    Function0 function02 = () -> SettingsScreenKt.SettingsScreen$lambda$130$lambda$129$lambda$128$lambda$126$lambda$125($viewModel, asrJuristic, $showJuristicDialog$delegate);
                    modifier3 = modifier4;
                    bl12 = bl14;
                    string2 = string3;
                    role = role2;
                    Function0 function03 = function02;
                    $this$cache\12.updateRememberedValue((Object)function03);
                    object = function03;
                } else {
                    object = it\132;
                }
                Function0 function04 = (Function0)object;
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\9);
                int $this$dp\162 = 12;
                boolean $i$f$getDp\15\5682 = false;
                Modifier $this$dp\162 = PaddingKt.padding-VpY3zN4$default((Modifier)ClickableKt.clickable-XHw0xAI$default((Modifier)modifier3, (boolean)bl12, string2, role, (Function0)function04, (int)7, null), (float)0.0f, (float)Dp.constructor-impl((float)$this$dp\162), (int)1, null);
                Arrangement.Horizontal $i$f$getDp\15\5682 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical invalid\132 = Alignment.Companion.getCenterVertically();
                void $i$f$cache\12\5642 = $composer\9;
                int it\132 = 432;
                boolean bl16 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)693286680, (String)"CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement\16, (Alignment.Vertical)verticalAlignment\16, (Composer)$composer\16, (int)(0xE & $changed\16 >> 3 | 0x70 & $changed\16 >> 3));
                int function03 = 0x70 & $changed\16 << 3;
                boolean bl17 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\16, (int)-1323940314, (String)"CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int n7 = ComposablesKt.getCurrentCompositeKeyHash((Composer)$composer\16, (int)0);
                CompositionLocalMap compositionLocalMap2 = $composer\16.getCurrentCompositionLocalMap();
                Modifier modifier5 = ComposedModifierKt.materializeModifier((Composer)$composer\16, (Modifier)modifier\16);
                Function0 function05 = ComposeUiNode.Companion.getConstructor();
                int n8 = 6 | 0x380 & $changed\17 << 6;
                boolean bl18 = false;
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
                boolean bl19 = false;
                Updater.set-impl((Composer)composer4, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)composer4, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 function22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                boolean bl20 = false;
                Composer composer5 = composer4;
                boolean bl21 = false;
                if (composer5.getInserting() || !Intrinsics.areEqual((Object)composer5.rememberedValue(), (Object)n7)) {
                    composer5.updateRememberedValue((Object)n7);
                    composer4.apply((Object)n7, function22);
                }
                Updater.set-impl((Composer)composer4, (Object)modifier5, (Function2)ComposeUiNode.Companion.getSetModifier());
                int n9 = 0xE & $changed\18 >> 6;
                void $composer\22 = $composer\16;
                boolean bl22 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\22, (int)-407918630, (String)"C100@5047L9:Row.kt#2w3rfo");
                int n10 = 6 | 0x70 & $changed\16 >> 6;
                void var73_82 = $composer\22;
                RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
                boolean bl23 = false;
                ComposerKt.sourceInformationMarkerStart((Composer)$composer\23, (int)-153817288, (String)"C570@26981L10,570@26940L92:SettingsScreen.kt#2thlc2");
                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer\23, MaterialTheme.$stable).getBodyLarge();
                FontWeight fontWeight = FontWeight.Companion.getBold();
                TextKt.Text--4IGK_g((String)string, null, (long)0L, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer\23, (int)196608, (int)0, (int)65502);
                if (SettingsScreenKt.SettingsScreen$lambda$2((State<? extends PrayerTimesCalculator.AsrJuristic>)$juristicMethod$delegate) == asrJuristic) {
                    $composer\23.startReplaceGroup(-153672178);
                    ComposerKt.sourceInformation((Composer)$composer\23, (String)"572@27184L11,572@27125L79");
                    IconKt.Icon-ww6aTOc((ImageVector)CheckKt.getCheck((Icons.Filled)Icons.INSTANCE.getDefault()), (String)"Selected", null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer\23, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Composer)$composer\23, (int)48, (int)4);
                    $composer\23.endReplaceGroup();
                } else {
                    $composer\23.startReplaceGroup(-180551875);
                    $composer\23.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\23);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\22);
                $composer\16.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
                ComposerKt.sourceInformationMarkerEnd((Composer)$composer\16);
            }
            $composer\9.endReplaceGroup();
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

    private static final Unit SettingsScreen$lambda$131(IslamicViewModel $viewModel, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        SettingsScreenKt.SettingsScreen($viewModel, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}
