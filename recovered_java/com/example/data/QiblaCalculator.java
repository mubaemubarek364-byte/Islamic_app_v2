/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.example.data;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/example/data/QiblaCalculator;", "", "<init>", "()V", "MECCA_LATITUDE", "", "MECCA_LONGITUDE", "calculateQiblaDirection", "latitude", "longitude", "app"})
@StabilityInferred(parameters=1)
public final class QiblaCalculator {
    @NotNull
    public static final QiblaCalculator INSTANCE = new QiblaCalculator();
    public static final double MECCA_LATITUDE = 21.4225241;
    public static final double MECCA_LONGITUDE = 39.8261818;
    public static final int $stable;

    private QiblaCalculator() {
    }

    public final double calculateQiblaDirection(double latitude, double longitude) {
        double latRad = latitude * Math.PI / 180.0;
        double lngRad = longitude * Math.PI / 180.0;
        double meccaLatRad = 0.3738935796328349;
        double meccaLngRad = 0.6950980009078418;
        double dLng = meccaLngRad - lngRad;
        double y = Math.sin(dLng) * Math.cos(meccaLatRad);
        double x = Math.cos(latRad) * Math.sin(meccaLatRad) - Math.sin(latRad) * Math.cos(meccaLatRad) * Math.cos(dLng);
        double bearing = Math.atan2(y, x) * 180.0 / Math.PI;
        bearing = (bearing + 360.0) % 360.0;
        return bearing;
    }
}
