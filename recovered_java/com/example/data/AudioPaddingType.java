/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.example.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/example/data/AudioPaddingType;", "", "<init>", "(Ljava/lang/String;I)V", "THREE_DIGITS", "RAW_NUMBER", "app"})
public final class AudioPaddingType
extends Enum<AudioPaddingType> {
    public static final /* enum */ AudioPaddingType THREE_DIGITS = new AudioPaddingType();
    public static final /* enum */ AudioPaddingType RAW_NUMBER = new AudioPaddingType();
    private static final /* synthetic */ AudioPaddingType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static AudioPaddingType[] values() {
        return (AudioPaddingType[])$VALUES.clone();
    }

    public static AudioPaddingType valueOf(String value) {
        return Enum.valueOf(AudioPaddingType.class, value);
    }

    @NotNull
    public static EnumEntries<AudioPaddingType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = audioPaddingTypeArray = new AudioPaddingType[]{AudioPaddingType.THREE_DIGITS, AudioPaddingType.RAW_NUMBER};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}
