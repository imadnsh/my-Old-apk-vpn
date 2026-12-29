package p000;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import androidx.media3.common.util.Assertions;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: jY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11606jY1 extends GLSurfaceView {

    /* renamed from: l */
    public static final /* synthetic */ int f50085l = 0;

    /* renamed from: a */
    public final CopyOnWriteArrayList f50086a;

    /* renamed from: b */
    public final SensorManager f50087b;

    /* renamed from: c */
    public final Sensor f50088c;

    /* renamed from: d */
    public final C9099Ig1 f50089d;

    /* renamed from: e */
    public final Handler f50090e;

    /* renamed from: f */
    public final C10440cM1 f50091f;

    /* renamed from: g */
    public SurfaceTexture f50092g;

    /* renamed from: h */
    public Surface f50093h;

    /* renamed from: i */
    public boolean f50094i;

    /* renamed from: j */
    public boolean f50095j;

    /* renamed from: k */
    public boolean f50096k;

    public C11606jY1(Context context) {
        super(context, null);
        this.f50086a = new CopyOnWriteArrayList();
        this.f50090e = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) Assertions.checkNotNull(context.getSystemService("sensor"));
        this.f50087b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f50088c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        C10440cM1 c10440cM1 = new C10440cM1();
        this.f50091f = c10440cM1;
        C11280hY1 c11280hY1 = new C11280hY1(this, c10440cM1);
        View.OnTouchListener kc2 = new Kc2(context, c11280hY1);
        this.f50089d = new C9099Ig1(((WindowManager) Assertions.checkNotNull((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), kc2, c11280hY1);
        this.f50094i = true;
        setEGLContextClientVersion(2);
        setRenderer(c11280hY1);
        setOnTouchListener(kc2);
    }

    /* renamed from: a */
    public final void m31618a() {
        boolean z = this.f50094i && this.f50095j;
        Sensor sensor = this.f50088c;
        if (sensor == null || z == this.f50096k) {
            return;
        }
        C9099Ig1 c9099Ig1 = this.f50089d;
        SensorManager sensorManager = this.f50087b;
        if (z) {
            sensorManager.registerListener(c9099Ig1, sensor, 0);
        } else {
            sensorManager.unregisterListener(c9099Ig1);
        }
        this.f50096k = z;
    }

    public InterfaceC1384Ut getCameraMotionListener() {
        return this.f50091f;
    }

    public Um2 getVideoFrameMetadataListener() {
        return this.f50091f;
    }

    public Surface getVideoSurface() {
        return this.f50093h;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f50090e.post(new RunnableC10740eA1(this, 14));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.f50095j = false;
        m31618a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.f50095j = true;
        m31618a();
    }

    public void setDefaultStereoMode(int i) {
        this.f50091f.f22447k = i;
    }

    public void setUseSensorRotation(boolean z) {
        this.f50094i = z;
        m31618a();
    }
}
