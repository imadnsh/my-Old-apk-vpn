package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.SessionTracker;
import com.unity3d.services.UnityAdsConstants;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.b5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2538b5 implements SensorEventListener, AppLovinBroadcastManager.Receiver {

    /* renamed from: a */
    private final int f23355a;

    /* renamed from: b */
    private final float f23356b;

    /* renamed from: c */
    private final C2593h0 f23357c;

    /* renamed from: d */
    private final Sensor f23358d;

    /* renamed from: e */
    private final Sensor f23359e;

    /* renamed from: f */
    private final C2782l f23360f;

    /* renamed from: g */
    private float[] f23361g;

    /* renamed from: h */
    private float f23362h;

    public C2538b5(C2782l c2782l) {
        this.f23360f = c2782l;
        C2593h0 c2593h0 = new C2593h0();
        this.f23357c = c2593h0;
        this.f23358d = c2593h0.m12468a(9);
        this.f23359e = c2593h0.m12468a(4);
        this.f23355a = ((Integer) c2782l.m14652a(C2548c5.f23777q4)).intValue();
        this.f23356b = ((Float) c2782l.m14652a(C2548c5.f23768p4)).floatValue();
    }

    /* renamed from: a */
    public float m11844a() {
        return this.f23361g == null ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : (float) Math.toDegrees(Math.acos(r0[2] / 9.81f));
    }

    /* renamed from: b */
    public float m11845b() {
        return this.f23362h;
    }

    /* renamed from: c */
    public void m11846c() {
        if (Boolean.parseBoolean(this.f23360f.m14700p0().getExtraParameters().get("disable_sensor_data_collection"))) {
            return;
        }
        this.f23357c.m12469b(this);
        if (((Boolean) this.f23360f.m14702q0().m12105a(C2548c5.f23750n4)).booleanValue()) {
            this.f23357c.m12470b(this, this.f23358d, (int) TimeUnit.MILLISECONDS.toMicros(this.f23355a), this.f23360f.m14635Q());
        }
        if (((Boolean) this.f23360f.m14702q0().m12105a(C2548c5.f23759o4)).booleanValue()) {
            this.f23357c.m12470b(this, this.f23359e, (int) TimeUnit.MILLISECONDS.toMicros(this.f23355a), this.f23360f.m14635Q());
        }
        AppLovinBroadcastManager.unregisterReceiver(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f23357c.m12469b(this);
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            m11846c();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 9) {
            this.f23361g = sensorEvent.values;
            return;
        }
        if (sensorEvent.sensor.getType() == 4) {
            float f = this.f23362h * this.f23356b;
            this.f23362h = f;
            this.f23362h = Math.abs(sensorEvent.values[2]) + Math.abs(sensorEvent.values[1]) + Math.abs(sensorEvent.values[0]) + f;
        }
    }
}
