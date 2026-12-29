package p000;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;

/* renamed from: Ig1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9099Ig1 implements SensorEventListener {

    /* renamed from: a */
    public final float[] f6527a = new float[16];

    /* renamed from: b */
    public final float[] f6528b = new float[16];

    /* renamed from: c */
    public final float[] f6529c = new float[16];

    /* renamed from: d */
    public final float[] f6530d = new float[3];

    /* renamed from: e */
    public final Display f6531e;

    /* renamed from: f */
    public final InterfaceC9045Hg1[] f6532f;

    /* renamed from: g */
    public boolean f6533g;

    public C9099Ig1(Display display, InterfaceC9045Hg1... interfaceC9045Hg1Arr) {
        this.f6531e = display;
        this.f6532f = interfaceC9045Hg1Arr;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i;
        float[] fArr = sensorEvent.values;
        float[] fArr2 = this.f6527a;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        int rotation = this.f6531e.getRotation();
        float[] fArr3 = this.f6528b;
        if (rotation != 0) {
            int i2 = Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE;
            if (rotation != 1) {
                i = Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
                if (rotation != 2) {
                    if (rotation != 3) {
                        throw new IllegalStateException();
                    }
                    i2 = 130;
                    i = 1;
                }
            } else {
                i = 129;
                i2 = 2;
            }
            System.arraycopy(fArr2, 0, fArr3, 0, fArr3.length);
            SensorManager.remapCoordinateSystem(fArr3, i2, i, fArr2);
        }
        SensorManager.remapCoordinateSystem(fArr2, 1, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, fArr3);
        float[] fArr4 = this.f6530d;
        SensorManager.getOrientation(fArr3, fArr4);
        float f = fArr4[2];
        Matrix.rotateM(fArr2, 0, 90.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        boolean z = this.f6533g;
        float[] fArr5 = this.f6529c;
        if (!z) {
            C12273ne0.m32777c(fArr5, fArr2);
            this.f6533g = true;
        }
        System.arraycopy(fArr2, 0, fArr3, 0, fArr3.length);
        Matrix.multiplyMM(fArr2, 0, fArr3, 0, fArr5, 0);
        for (int i3 = 0; i3 < 2; i3++) {
            this.f6532f[i3].mo3271a(fArr2, f);
        }
    }
}
