/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.example.ui;

import com.example.ui.Muazzin;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 2, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2={"MUAZZINS", "", "Lcom/example/ui/Muazzin;", "getMUAZZINS", "()Ljava/util/List;", "app"})
public final class IslamicViewModelKt {
    @NotNull
    private static final List<Muazzin> MUAZZINS;

    @NotNull
    public static final List<Muazzin> getMUAZZINS() {
        return MUAZZINS;
    }

    static {
        Object[] objectArray = new Muazzin[]{new Muazzin("ali_mulla", "Ali Ahmad Mulla (Mecca)", "\u0639\u0644\u064a \u0623\u062d\u0645\u062f \u0645\u0644\u0627 (\u0645\u0643\u0629)", "\u12a0\u120a \u12a0\u1205\u1218\u12f5 \u1219\u120b (\u1218\u12ab)", "https://download.quranicaudio.com/adhan/makkah.mp3"), new Muazzin("alafasy", "Mishary Alafasy", "\u0645\u0634\u0627\u0631\u064a \u0627\u0644\u0639\u0641\u0627\u0633\u064a", "\u121a\u123b\u122a \u12a0\u120d-\u12a0\u134b\u1232", "https://download.quranicaudio.com/adhan/alafasy.mp3"), new Muazzin("abdul_basit", "Abdul Basit", "\u0639\u0628\u062f \u0627\u0644\u0628\u0627\u0633\u0637 \u0639\u0628\u062f \u0627\u0644\u0635\u0645\u062f", "\u12a0\u1265\u12f1\u120d\u1263\u1232\u1325 \u12a0\u1265\u12f1\u1230\u1218\u12f5", "https://download.quranicaudio.com/adhan/abdul_basit.mp3"), new Muazzin("madinah", "Madinah Muezzin", "\u0645\u0624\u0630\u0646 \u0627\u0644\u0645\u062f\u064a\u0646\u0629 \u0627\u0644\u0645\u0646\u0648\u0631\u0629", "\u12e8\u1218\u12f2\u1293 \u1219\u12a0\u12da\u1295", "https://download.quranicaudio.com/adhan/madinah.mp3")};
        MUAZZINS = CollectionsKt.listOf((Object[])objectArray);
    }
}
