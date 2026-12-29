package io.sentry.android.core;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import p000.RW1;

/* renamed from: io.sentry.android.core.G0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6903G0 implements SensorEventListener {

    /* renamed from: a */
    public SensorManager f47701a;

    /* renamed from: b */
    public Sensor f47702b;

    /* renamed from: c */
    public HandlerThread f47703c;

    /* renamed from: d */
    public Handler f47704d;

    /* renamed from: e */
    public volatile InterfaceC6899E0 f47705e;

    /* renamed from: f */
    public ILogger f47706f;

    /* renamed from: g */
    public boolean f47707g;

    /* renamed from: h */
    public final RW1 f47708h;

    public C6903G0(ILogger iLogger) {
        RW1 rw1 = new RW1();
        rw1.f13199c = new C6926T();
        this.f47708h = rw1;
        this.f47706f = iLogger;
    }

    /* renamed from: a */
    public final synchronized void m30712a() {
        this.f47707g = true;
        m30715d();
        HandlerThread handlerThread = this.f47703c;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f47703c = null;
            this.f47704d = null;
        }
    }

    /* renamed from: b */
    public final synchronized void m30713b(Context context) {
        try {
            if (this.f47707g) {
                return;
            }
            if (this.f47701a == null) {
                this.f47701a = (SensorManager) context.getSystemService("sensor");
            }
            SensorManager sensorManager = this.f47701a;
            if (sensorManager != null && this.f47702b == null) {
                this.f47702b = sensorManager.getDefaultSensor(1, false);
            }
            if (this.f47702b != null && this.f47703c == null) {
                HandlerThread handlerThread = new HandlerThread("sentry-shake");
                this.f47703c = handlerThread;
                handlerThread.start();
                this.f47704d = new Handler(this.f47703c.getLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: c */
    public final synchronized void m30714c(Context context, InterfaceC6899E0 interfaceC6899E0) {
        if (this.f47707g) {
            return;
        }
        this.f47705e = interfaceC6899E0;
        m30713b(context);
        SensorManager sensorManager = this.f47701a;
        if (sensorManager == null) {
            this.f47706f.mo30505i(EnumC7361t2.WARNING, "SensorManager is not available. Shake detection disabled.", new Object[0]);
            return;
        }
        Sensor sensor = this.f47702b;
        if (sensor == null) {
            this.f47706f.mo30505i(EnumC7361t2.WARNING, "Accelerometer sensor not available. Shake detection disabled.", new Object[0]);
        } else {
            sensorManager.registerListener(this, sensor, 3, this.f47704d);
        }
    }

    /* renamed from: d */
    public final synchronized void m30715d() {
        try {
            this.f47705e = null;
            SensorManager sensorManager = this.f47701a;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
            Handler handler = this.f47704d;
            if (handler != null) {
                handler.post(new RunnableC7022t(this, 6));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i;
        int i2;
        C6901F0 c6901f0;
        int i3;
        C6901F0 c6901f02;
        int i4 = 1;
        if (sensorEvent.sensor.getType() != 1) {
            return;
        }
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        boolean z = Math.sqrt((double) ((f3 * f3) + ((f2 * f2) + (f * f)))) > 13.0d;
        RW1 rw1 = this.f47708h;
        long j = sensorEvent.timestamp;
        C6926T c6926t = (C6926T) rw1.f13199c;
        long j2 = j - 500000000;
        while (true) {
            i = rw1.f13197a;
            if (i >= 4 && (c6901f02 = (C6901F0) rw1.f13200d) != null) {
                i2 = i4;
                if (j2 - c6901f02.f47689a <= 0) {
                    break;
                }
                if (c6901f02.f47690b) {
                    rw1.f13198b -= i2;
                }
                rw1.f13197a = i - 1;
                C6901F0 c6901f03 = c6901f02.f47691c;
                rw1.f13200d = c6901f03;
                if (c6901f03 == null) {
                    rw1.f13201e = null;
                }
                c6901f02.f47691c = (C6901F0) c6926t.f47826a;
                c6926t.f47826a = c6901f02;
                i4 = i2;
            } else {
                break;
            }
        }
        i2 = i4;
        C6901F0 c6901f04 = (C6901F0) c6926t.f47826a;
        if (c6901f04 == null) {
            c6901f04 = new C6901F0();
        } else {
            c6926t.f47826a = c6901f04.f47691c;
        }
        c6901f04.f47689a = j;
        c6901f04.f47690b = z;
        c6901f04.f47691c = null;
        C6901F0 c6901f05 = (C6901F0) rw1.f13201e;
        if (c6901f05 != null) {
            c6901f05.f47691c = c6901f04;
        }
        rw1.f13201e = c6901f04;
        if (((C6901F0) rw1.f13200d) == null) {
            rw1.f13200d = c6901f04;
        }
        rw1.f13197a = i + i2;
        if (z) {
            rw1.f13198b += i2;
        }
        RW1 rw12 = this.f47708h;
        C6901F0 c6901f06 = (C6901F0) rw12.f13201e;
        if (c6901f06 == null || (c6901f0 = (C6901F0) rw12.f13200d) == null || (i3 = rw12.f13197a) < 4 || c6901f06.f47689a - c6901f0.f47689a < 250000000 || rw12.f13198b < (i3 >> 1) + (i3 >> 2)) {
            return;
        }
        while (true) {
            C6901F0 c6901f07 = (C6901F0) rw12.f13200d;
            if (c6901f07 == null) {
                break;
            }
            rw12.f13200d = c6901f07.f47691c;
            C6926T c6926t2 = (C6926T) rw12.f13199c;
            c6901f07.f47691c = (C6901F0) c6926t2.f47826a;
            c6926t2.f47826a = c6901f07;
        }
        rw12.f13201e = null;
        rw12.f13197a = 0;
        rw12.f13198b = 0;
        InterfaceC6899E0 interfaceC6899E0 = this.f47705e;
        if (interfaceC6899E0 != null) {
            interfaceC6899E0.mo11148a();
        }
    }
}
