/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.data;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Arrays;
import java.util.Calendar;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0003#$%B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ \u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002J*\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0002J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002J\u0010\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u0007H\u0002\u00a8\u0006&"}, d2={"Lcom/example/data/PrayerTimesCalculator;", "", "<init>", "()V", "calculateTimes", "Lcom/example/data/PrayerTimesCalculator$PrayerTimes;", "latitude", "", "longitude", "timezoneOffset", "calendar", "Ljava/util/Calendar;", "method", "Lcom/example/data/PrayerTimesCalculator$CalculationMethod;", "asrJuristic", "Lcom/example/data/PrayerTimesCalculator$AsrJuristic;", "julianDate", "year", "", "month", "day", "tHour", "angle", "declination", "isBelowHorizon", "", "r", "deg", "ddeg", "rad", "fixAngle", "fixHour", "hour", "formatTime", "", "CalculationMethod", "AsrJuristic", "PrayerTimes", "app"})
@StabilityInferred(parameters=1)
public final class PrayerTimesCalculator {
    @NotNull
    public static final PrayerTimesCalculator INSTANCE = new PrayerTimesCalculator();
    public static final int $stable;

    private PrayerTimesCalculator() {
    }

    @NotNull
    public final PrayerTimes calculateTimes(double latitude, double longitude, double timezoneOffset, @NotNull Calendar calendar, @NotNull CalculationMethod method, @NotNull AsrJuristic asrJuristic) {
        Intrinsics.checkNotNullParameter((Object)calendar, (String)"calendar");
        Intrinsics.checkNotNullParameter((Object)((Object)method), (String)"method");
        Intrinsics.checkNotNullParameter((Object)((Object)asrJuristic), (String)"asrJuristic");
        int year = calendar.get(1);
        int month = calendar.get(2) + 1;
        int day = calendar.get(5);
        double jd = this.julianDate(year, month, day);
        double d = jd - 2451545.0;
        double g = this.fixAngle(357.529 + 0.98560028 * d);
        double q = this.fixAngle(280.459 + 0.98564736 * d);
        double l = this.fixAngle(q + 1.915 * Math.sin(this.r(g)) + 0.02 * Math.sin(this.r((double)2 * g)));
        double e = 23.439 - 3.6E-7 * d;
        double dec = this.ddeg(Math.asin(Math.sin(this.r(e)) * Math.sin(this.r(l))));
        double ra = this.fixAngle(this.ddeg(Math.atan2(Math.cos(this.r(e)) * Math.sin(this.r(l)), Math.cos(this.r(l)))) / 15.0);
        double eqt = q / 15.0 - ra;
        double noon = this.fixHour(12.0 - longitude / 15.0 + timezoneOffset - eqt);
        double sunriseAngle = 0.833 + 0.0347 * Math.sqrt(Math.abs(latitude));
        double sunriseHour = noon - this.tHour(sunriseAngle, latitude, dec, true);
        double sunsetHour = noon + this.tHour(sunriseAngle, latitude, dec, true);
        double fajrHour = noon - this.tHour(method.getFajrAngle(), latitude, dec, true);
        double ishaHour = method == CalculationMethod.UMM_AL_QURA ? sunsetHour + 1.5 : noon + this.tHour(method.getIshaAngle(), latitude, dec, true);
        double asrAngle = this.ddeg(Math.atan(1.0 / ((double)asrJuristic.getShadowFactor() + Math.tan(this.r(Math.abs(latitude - dec))))));
        double asrHour = noon + this.tHour(asrAngle, latitude, dec, false);
        double maghribHour = sunsetHour;
        return new PrayerTimes(this.formatTime(fajrHour), this.formatTime(sunriseHour), this.formatTime(noon), this.formatTime(asrHour), this.formatTime(maghribHour), this.formatTime(ishaHour));
    }

    public static /* synthetic */ PrayerTimes calculateTimes$default(PrayerTimesCalculator prayerTimesCalculator, double d, double d2, double d3, Calendar calendar, CalculationMethod calculationMethod, AsrJuristic asrJuristic, int n, Object object) {
        if ((n & 4) != 0) {
            d3 = (double)TimeZone.getDefault().getRawOffset() / 3600000.0;
        }
        if ((n & 8) != 0) {
            Calendar calendar2 = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue((Object)calendar2, (String)"getInstance(...)");
            calendar = calendar2;
        }
        if ((n & 0x10) != 0) {
            calculationMethod = CalculationMethod.MWL;
        }
        if ((n & 0x20) != 0) {
            asrJuristic = AsrJuristic.STANDARD;
        }
        return prayerTimesCalculator.calculateTimes(d, d2, d3, calendar, calculationMethod, asrJuristic);
    }

    private final double julianDate(int year, int month, int day) {
        int y = year;
        int m = month;
        if (m <= 2) {
            --y;
            m += 12;
        }
        double a = Math.floor((double)y / 100.0);
        double b = (double)2 - a + Math.floor(a / 4.0);
        return Math.floor(365.25 * (double)(y + 4716)) + Math.floor(30.6001 * (double)(m + 1)) + (double)day + b - 1524.5;
    }

    private final double tHour(double angle, double latitude, double declination, boolean isBelowHorizon) {
        double latRad = this.r(latitude);
        double decRad = this.r(declination);
        double altitudeRad = isBelowHorizon ? -this.r(angle) : this.r(angle);
        double cosH = (Math.sin(altitudeRad) - Math.sin(latRad) * Math.sin(decRad)) / (Math.cos(latRad) * Math.cos(decRad));
        if (cosH > 1.0) {
            return 0.0;
        }
        if (cosH < -1.0) {
            return 12.0;
        }
        return this.ddeg(Math.acos(cosH)) / 15.0;
    }

    static /* synthetic */ double tHour$default(PrayerTimesCalculator prayerTimesCalculator, double d, double d2, double d3, boolean bl, int n, Object object) {
        if ((n & 8) != 0) {
            bl = true;
        }
        return prayerTimesCalculator.tHour(d, d2, d3, bl);
    }

    private final double r(double deg) {
        return deg * Math.PI / 180.0;
    }

    private final double ddeg(double rad) {
        return rad * 180.0 / Math.PI;
    }

    private final double fixAngle(double angle) {
        double a = angle % 360.0;
        if (a < 0.0) {
            a += 360.0;
        }
        return a;
    }

    private final double fixHour(double hour) {
        double h = hour % 24.0;
        if (h < 0.0) {
            h += 24.0;
        }
        return h;
    }

    private final String formatTime(double hour) {
        double h = this.fixHour(hour);
        int minutes = (int)Math.rint((h - Math.floor(h)) * (double)60);
        int finalHour = minutes == 60 ? (int)Math.floor(h) + 1 : (int)Math.floor(h);
        int finalMinutes = minutes == 60 ? 0 : minutes;
        String string = "%02d:%02d";
        Object[] objectArray = new Object[]{finalHour % 24, finalMinutes};
        String string2 = String.format(string, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"format(...)");
        return string2;
    }

    @Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2={"Lcom/example/data/PrayerTimesCalculator$AsrJuristic;", "", "shadowFactor", "", "<init>", "(Ljava/lang/String;II)V", "getShadowFactor", "()I", "STANDARD", "HANAFI", "app"})
    public static final class AsrJuristic
    extends Enum<AsrJuristic> {
        private final int shadowFactor;
        public static final /* enum */ AsrJuristic STANDARD = new AsrJuristic(1);
        public static final /* enum */ AsrJuristic HANAFI = new AsrJuristic(2);
        private static final /* synthetic */ AsrJuristic[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        private AsrJuristic(int shadowFactor) {
            this.shadowFactor = shadowFactor;
        }

        public final int getShadowFactor() {
            return this.shadowFactor;
        }

        public static AsrJuristic[] values() {
            return (AsrJuristic[])$VALUES.clone();
        }

        public static AsrJuristic valueOf(String value) {
            return Enum.valueOf(AsrJuristic.class, value);
        }

        @NotNull
        public static EnumEntries<AsrJuristic> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = asrJuristicArray = new AsrJuristic[]{AsrJuristic.STANDARD, AsrJuristic.HANAFI};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }

    @Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u00a8\u0006\u000f"}, d2={"Lcom/example/data/PrayerTimesCalculator$CalculationMethod;", "", "fajrAngle", "", "ishaAngle", "<init>", "(Ljava/lang/String;IDD)V", "getFajrAngle", "()D", "getIshaAngle", "MWL", "ISNA", "EGYPT", "UMM_AL_QURA", "KARACHI", "app"})
    public static final class CalculationMethod
    extends Enum<CalculationMethod> {
        private final double fajrAngle;
        private final double ishaAngle;
        public static final /* enum */ CalculationMethod MWL = new CalculationMethod(18.0, 17.0);
        public static final /* enum */ CalculationMethod ISNA = new CalculationMethod(15.0, 15.0);
        public static final /* enum */ CalculationMethod EGYPT = new CalculationMethod(19.5, 17.5);
        public static final /* enum */ CalculationMethod UMM_AL_QURA = new CalculationMethod(18.5, 90.0);
        public static final /* enum */ CalculationMethod KARACHI = new CalculationMethod(18.0, 18.0);
        private static final /* synthetic */ CalculationMethod[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        private CalculationMethod(double fajrAngle, double ishaAngle) {
            this.fajrAngle = fajrAngle;
            this.ishaAngle = ishaAngle;
        }

        public final double getFajrAngle() {
            return this.fajrAngle;
        }

        public final double getIshaAngle() {
            return this.ishaAngle;
        }

        public static CalculationMethod[] values() {
            return (CalculationMethod[])$VALUES.clone();
        }

        public static CalculationMethod valueOf(String value) {
            return Enum.valueOf(CalculationMethod.class, value);
        }

        @NotNull
        public static EnumEntries<CalculationMethod> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = calculationMethodArray = new CalculationMethod[]{CalculationMethod.MWL, CalculationMethod.ISNA, CalculationMethod.EGYPT, CalculationMethod.UMM_AL_QURA, CalculationMethod.KARACHI};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }

    @Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f\u00a8\u0006\u001f"}, d2={"Lcom/example/data/PrayerTimesCalculator$PrayerTimes;", "", "fajr", "", "sunrise", "dhuhr", "asr", "maghrib", "isha", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFajr", "()Ljava/lang/String;", "getSunrise", "getDhuhr", "getAsr", "getMaghrib", "getIsha", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app"})
    @StabilityInferred(parameters=1)
    public static final class PrayerTimes {
        @NotNull
        private final String fajr;
        @NotNull
        private final String sunrise;
        @NotNull
        private final String dhuhr;
        @NotNull
        private final String asr;
        @NotNull
        private final String maghrib;
        @NotNull
        private final String isha;
        public static final int $stable;

        public PrayerTimes(@NotNull String fajr, @NotNull String sunrise, @NotNull String dhuhr, @NotNull String asr, @NotNull String maghrib, @NotNull String isha) {
            Intrinsics.checkNotNullParameter((Object)fajr, (String)"fajr");
            Intrinsics.checkNotNullParameter((Object)sunrise, (String)"sunrise");
            Intrinsics.checkNotNullParameter((Object)dhuhr, (String)"dhuhr");
            Intrinsics.checkNotNullParameter((Object)asr, (String)"asr");
            Intrinsics.checkNotNullParameter((Object)maghrib, (String)"maghrib");
            Intrinsics.checkNotNullParameter((Object)isha, (String)"isha");
            this.fajr = fajr;
            this.sunrise = sunrise;
            this.dhuhr = dhuhr;
            this.asr = asr;
            this.maghrib = maghrib;
            this.isha = isha;
        }

        @NotNull
        public final String getFajr() {
            return this.fajr;
        }

        @NotNull
        public final String getSunrise() {
            return this.sunrise;
        }

        @NotNull
        public final String getDhuhr() {
            return this.dhuhr;
        }

        @NotNull
        public final String getAsr() {
            return this.asr;
        }

        @NotNull
        public final String getMaghrib() {
            return this.maghrib;
        }

        @NotNull
        public final String getIsha() {
            return this.isha;
        }

        @NotNull
        public final String component1() {
            return this.fajr;
        }

        @NotNull
        public final String component2() {
            return this.sunrise;
        }

        @NotNull
        public final String component3() {
            return this.dhuhr;
        }

        @NotNull
        public final String component4() {
            return this.asr;
        }

        @NotNull
        public final String component5() {
            return this.maghrib;
        }

        @NotNull
        public final String component6() {
            return this.isha;
        }

        @NotNull
        public final PrayerTimes copy(@NotNull String fajr, @NotNull String sunrise, @NotNull String dhuhr, @NotNull String asr, @NotNull String maghrib, @NotNull String isha) {
            Intrinsics.checkNotNullParameter((Object)fajr, (String)"fajr");
            Intrinsics.checkNotNullParameter((Object)sunrise, (String)"sunrise");
            Intrinsics.checkNotNullParameter((Object)dhuhr, (String)"dhuhr");
            Intrinsics.checkNotNullParameter((Object)asr, (String)"asr");
            Intrinsics.checkNotNullParameter((Object)maghrib, (String)"maghrib");
            Intrinsics.checkNotNullParameter((Object)isha, (String)"isha");
            return new PrayerTimes(fajr, sunrise, dhuhr, asr, maghrib, isha);
        }

        public static /* synthetic */ PrayerTimes copy$default(PrayerTimes prayerTimes, String string, String string2, String string3, String string4, String string5, String string6, int n, Object object) {
            if ((n & 1) != 0) {
                string = prayerTimes.fajr;
            }
            if ((n & 2) != 0) {
                string2 = prayerTimes.sunrise;
            }
            if ((n & 4) != 0) {
                string3 = prayerTimes.dhuhr;
            }
            if ((n & 8) != 0) {
                string4 = prayerTimes.asr;
            }
            if ((n & 0x10) != 0) {
                string5 = prayerTimes.maghrib;
            }
            if ((n & 0x20) != 0) {
                string6 = prayerTimes.isha;
            }
            return prayerTimes.copy(string, string2, string3, string4, string5, string6);
        }

        @NotNull
        public String toString() {
            return "PrayerTimes(fajr=" + this.fajr + ", sunrise=" + this.sunrise + ", dhuhr=" + this.dhuhr + ", asr=" + this.asr + ", maghrib=" + this.maghrib + ", isha=" + this.isha + ")";
        }

        public int hashCode() {
            int result = this.fajr.hashCode();
            result = result * 31 + this.sunrise.hashCode();
            result = result * 31 + this.dhuhr.hashCode();
            result = result * 31 + this.asr.hashCode();
            result = result * 31 + this.maghrib.hashCode();
            result = result * 31 + this.isha.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrayerTimes)) {
                return false;
            }
            PrayerTimes prayerTimes = (PrayerTimes)other;
            if (!Intrinsics.areEqual((Object)this.fajr, (Object)prayerTimes.fajr)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.sunrise, (Object)prayerTimes.sunrise)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.dhuhr, (Object)prayerTimes.dhuhr)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.asr, (Object)prayerTimes.asr)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.maghrib, (Object)prayerTimes.maghrib)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.isha, (Object)prayerTimes.isha);
        }
    }
}
