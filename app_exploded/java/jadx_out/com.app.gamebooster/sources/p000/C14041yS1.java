package p000;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: yS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14041yS1 implements SensorEventListener {

    /* renamed from: a */
    public final C0162CS f61152a;

    /* renamed from: b */
    public float f61153b;

    /* renamed from: c */
    public float f61154c;

    /* renamed from: d */
    public float f61155d;

    /* renamed from: e */
    public SensorManager f61156e;

    /* renamed from: f */
    public long f61157f;

    /* renamed from: g */
    public int f61158g;

    /* renamed from: h */
    public long f61159h;

    public C14041yS1(C0162CS c0162cs) {
        this.f61152a = c0162cs;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        AbstractC10379bz0.m10865q(sensor, "sensor");
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        AbstractC10379bz0.m10865q(sensorEvent, "sensorEvent");
        long j = sensorEvent.timestamp;
        if (j - this.f61157f < AbstractC14203zS1.f61837a) {
            return;
        }
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2] - 9.80665f;
        this.f61157f = j;
        if (Math.abs(f) > 13.042845f && this.f61153b * f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.f61159h = sensorEvent.timestamp;
            this.f61158g++;
            this.f61153b = f;
        } else if (Math.abs(f2) > 13.042845f && this.f61154c * f2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.f61159h = sensorEvent.timestamp;
            this.f61158g++;
            this.f61154c = f2;
        } else if (Math.abs(f3) > 13.042845f && this.f61155d * f3 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.f61159h = sensorEvent.timestamp;
            this.f61158g++;
            this.f61155d = f3;
        }
        long j2 = sensorEvent.timestamp;
        if (this.f61158g >= 16) {
            this.f61158g = 0;
            this.f61153b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.f61154c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.f61155d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.f61152a.f1898a.mo625x();
        }
        if (j2 - this.f61159h > AbstractC14203zS1.f61838b) {
            this.f61158g = 0;
            this.f61153b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.f61154c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.f61155d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
    }
}
