package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.SessionTracker;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.n1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2691n1 implements SensorEventListener, AppLovinBroadcastManager.Receiver {

    /* renamed from: a */
    private final C2782l f25129a;

    /* renamed from: b */
    private final C2593h0 f25130b;

    /* renamed from: c */
    private final Sensor f25131c;

    /* renamed from: d */
    private final a f25132d;

    /* renamed from: e */
    private float f25133e;

    /* renamed from: com.applovin.impl.n1$a */
    public interface a {
        /* renamed from: a */
        void mo12220a();

        /* renamed from: b */
        void mo12223b();
    }

    public C2691n1(C2782l c2782l, a aVar) {
        this.f25129a = c2782l;
        C2593h0 c2593h0 = new C2593h0();
        this.f25130b = c2593h0;
        this.f25131c = c2593h0.m12468a(1);
        this.f25132d = aVar;
    }

    /* renamed from: a */
    public void m13504a() {
        if (Boolean.parseBoolean(this.f25129a.m14700p0().getExtraParameters().get("disable_sensor_data_collection"))) {
            return;
        }
        this.f25130b.m12469b(this);
        this.f25130b.m12470b(this, this.f25131c, (int) TimeUnit.MILLISECONDS.toMicros(50L), this.f25129a.m14635Q());
        AppLovinBroadcastManager.unregisterReceiver(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    /* renamed from: b */
    public void m13505b() {
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.f25130b.m12469b(this);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f25130b.m12469b(this);
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            m13504a();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            float max = Math.max(Math.min(sensorEvent.values[2] / 9.81f, 1.0f), -1.0f);
            float f = this.f25133e;
            float f2 = (max * 0.5f) + (f * 0.5f);
            this.f25133e = f2;
            if (f < 0.8f && f2 > 0.8f) {
                this.f25132d.mo12220a();
            } else {
                if (f <= -0.8f || f2 >= -0.8f) {
                    return;
                }
                this.f25132d.mo12223b();
            }
        }
    }
}
