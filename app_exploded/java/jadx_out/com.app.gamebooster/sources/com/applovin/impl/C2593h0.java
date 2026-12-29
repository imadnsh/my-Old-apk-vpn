package com.applovin.impl;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import com.applovin.impl.C2593h0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import p000.RunnableC11336hr2;

/* renamed from: com.applovin.impl.h0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2593h0 {

    /* renamed from: a */
    private final SensorManager f24231a = (SensorManager) C2782l.m14609p().getSystemService("sensor");

    /* renamed from: b */
    private Handler f24232b;

    public C2593h0() {
        HandlerThread handlerThread = new HandlerThread("AppLovinSdk:background_sensor_manager");
        handlerThread.start();
        this.f24232b = new Handler(handlerThread.getLooper());
    }

    /* renamed from: a */
    public Sensor m12468a(int i) {
        return this.f24231a.getDefaultSensor(i);
    }

    /* renamed from: b */
    public void m12470b(final SensorEventListener sensorEventListener, final Sensor sensor, final int i, final C2803p c2803p) {
        this.f24232b.post(new Runnable() { // from class: Mz2
            @Override // java.lang.Runnable
            public final void run() {
                C2593h0.this.m12465a(sensorEventListener, sensor, i, c2803p);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12465a(SensorEventListener sensorEventListener, Sensor sensor, int i, C2803p c2803p) {
        try {
            this.f24231a.registerListener(sensorEventListener, sensor, i, this.f24232b);
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                c2803p.m15051a("BackgroundSensorManager", "Unable to register sensor listener", th);
            }
        }
    }

    /* renamed from: b */
    public void m12469b(SensorEventListener sensorEventListener) {
        this.f24232b.post(new RunnableC11336hr2(22, this, sensorEventListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12464a(SensorEventListener sensorEventListener) {
        this.f24231a.unregisterListener(sensorEventListener);
    }
}
