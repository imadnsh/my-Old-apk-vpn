package p000;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* renamed from: mz2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12175mz2 implements SensorEventListener {

    /* renamed from: a */
    public final /* synthetic */ Bz2 f52852a;

    public C12175mz2(Bz2 bz2) {
        this.f52852a = bz2;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        Bz2 bz2 = this.f52852a;
        if (type == 8) {
            bz2.f1488m = sensorEvent.values[0];
        }
        if (sensorEvent.sensor.getType() == 5) {
            bz2.f1491p = sensorEvent.values[0];
        }
        if (sensorEvent.sensor.getType() == 2) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            float f4 = f3 * f3;
            bz2.f1493r = (float) Math.sqrt(f4 + (f2 * f2) + (f * f));
        }
    }
}
