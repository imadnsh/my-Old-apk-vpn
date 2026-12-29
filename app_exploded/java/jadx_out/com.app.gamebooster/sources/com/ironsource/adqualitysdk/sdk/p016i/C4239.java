package com.ironsource.adqualitysdk.sdk.p016i;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ܫ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4239 implements SensorEventListener {

    /* renamed from: ﻛ */
    public final /* synthetic */ float[] f32222;

    /* renamed from: ｋ */
    public final /* synthetic */ float[] f32223;

    /* renamed from: ﾇ */
    public final /* synthetic */ CopyOnWriteArrayList f32224;

    /* renamed from: ﾒ */
    public final /* synthetic */ CopyOnWriteArrayList f32225;

    public C4239(CopyOnWriteArrayList copyOnWriteArrayList, CopyOnWriteArrayList copyOnWriteArrayList2, float[] fArr, float[] fArr2) {
        this.f32225 = copyOnWriteArrayList;
        this.f32224 = copyOnWriteArrayList2;
        this.f32223 = fArr;
        this.f32222 = fArr2;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            this.f32225.add((float[]) sensorEvent.values.clone());
            return;
        }
        if (type != 2) {
            if (type == 4) {
                this.f32224.add((float[]) sensorEvent.values.clone());
                return;
            } else {
                if (type != 6) {
                    return;
                }
                this.f32223[0] = sensorEvent.values[0];
                return;
            }
        }
        float[] fArr = sensorEvent.values;
        float[] fArr2 = this.f32222;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = f3 * f3;
        fArr2[0] = (float) Math.sqrt(f4 + (f2 * f2) + (f * f));
    }
}
