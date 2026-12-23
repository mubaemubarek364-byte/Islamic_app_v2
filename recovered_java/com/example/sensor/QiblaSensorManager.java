/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.hardware.Sensor
 *  android.hardware.SensorEvent
 *  android.hardware.SensorEventListener
 *  android.hardware.SensorManager
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.sensor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001bJ\u0012\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010 \u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010\"\u001a\u00020#H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lcom/example/sensor/QiblaSensorManager;", "Landroid/hardware/SensorEventListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sensorManager", "Landroid/hardware/SensorManager;", "accelerometer", "Landroid/hardware/Sensor;", "magnetometer", "_azimuth", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "azimuth", "Lkotlinx/coroutines/flow/StateFlow;", "getAzimuth", "()Lkotlinx/coroutines/flow/StateFlow;", "_isSensorAvailable", "", "isSensorAvailable", "gravity", "", "geomagnetic", "hasGravity", "hasGeomagnetic", "start", "", "stop", "onSensorChanged", "event", "Landroid/hardware/SensorEvent;", "onAccuracyChanged", "sensor", "accuracy", "", "app"})
@StabilityInferred(parameters=0)
public final class QiblaSensorManager
implements SensorEventListener {
    @NotNull
    private final SensorManager sensorManager;
    @Nullable
    private final Sensor accelerometer;
    @Nullable
    private final Sensor magnetometer;
    @NotNull
    private final MutableStateFlow<Float> _azimuth;
    @NotNull
    private final StateFlow<Float> azimuth;
    @NotNull
    private final MutableStateFlow<Boolean> _isSensorAvailable;
    @NotNull
    private final StateFlow<Boolean> isSensorAvailable;
    @NotNull
    private final float[] gravity;
    @NotNull
    private final float[] geomagnetic;
    private boolean hasGravity;
    private boolean hasGeomagnetic;
    public static final int $stable = 8;

    public QiblaSensorManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Object object = context.getSystemService("sensor");
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type android.hardware.SensorManager");
        this.sensorManager = (SensorManager)object;
        this.accelerometer = this.sensorManager.getDefaultSensor(1);
        this.magnetometer = this.sensorManager.getDefaultSensor(2);
        this._azimuth = StateFlowKt.MutableStateFlow((Object)Float.valueOf(0.0f));
        this.azimuth = FlowKt.asStateFlow(this._azimuth);
        this._isSensorAvailable = StateFlowKt.MutableStateFlow((Object)(this.accelerometer != null && this.magnetometer != null ? 1 : 0));
        this.isSensorAvailable = FlowKt.asStateFlow(this._isSensorAvailable);
        this.gravity = new float[3];
        this.geomagnetic = new float[3];
    }

    @NotNull
    public final StateFlow<Float> getAzimuth() {
        return this.azimuth;
    }

    @NotNull
    public final StateFlow<Boolean> isSensorAvailable() {
        return this.isSensorAvailable;
    }

    public final void start() {
        if (((Boolean)this._isSensorAvailable.getValue()).booleanValue()) {
            this.sensorManager.registerListener((SensorEventListener)this, this.accelerometer, 2);
            this.sensorManager.registerListener((SensorEventListener)this, this.magnetometer, 2);
        }
    }

    public final void stop() {
        this.sensorManager.unregisterListener((SensorEventListener)this);
        this.hasGravity = false;
        this.hasGeomagnetic = false;
    }

    public void onSensorChanged(@Nullable SensorEvent event) {
        float[] i;
        float[] r;
        boolean success;
        if (event == null) {
            return;
        }
        if (event.sensor.getType() == 1) {
            System.arraycopy(event.values, 0, this.gravity, 0, event.values.length);
            this.hasGravity = true;
        } else if (event.sensor.getType() == 2) {
            System.arraycopy(event.values, 0, this.geomagnetic, 0, event.values.length);
            this.hasGeomagnetic = true;
        }
        if (this.hasGravity && this.hasGeomagnetic && (success = SensorManager.getRotationMatrix((float[])(r = new float[9]), (float[])(i = new float[9]), (float[])this.gravity, (float[])this.geomagnetic))) {
            float[] orientation = new float[3];
            SensorManager.getOrientation((float[])r, (float[])orientation);
            float azimuthDeg = (float)Math.toDegrees(orientation[0]);
            azimuthDeg = (azimuthDeg + (float)360) % (float)360;
            this._azimuth.setValue((Object)Float.valueOf(azimuthDeg));
        }
    }

    public void onAccuracyChanged(@Nullable Sensor sensor, int accuracy) {
    }
}
