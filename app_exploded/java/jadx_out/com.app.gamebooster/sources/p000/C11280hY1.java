package p000;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import androidx.media3.common.util.GlUtil;
import com.unity3d.services.UnityAdsConstants;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* renamed from: hY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11280hY1 implements GLSurfaceView.Renderer, InterfaceC9045Hg1 {

    /* renamed from: a */
    public final C10440cM1 f46352a;

    /* renamed from: d */
    public final float[] f46355d;

    /* renamed from: e */
    public final float[] f46356e;

    /* renamed from: f */
    public final float[] f46357f;

    /* renamed from: g */
    public float f46358g;

    /* renamed from: h */
    public float f46359h;

    /* renamed from: k */
    public final /* synthetic */ C11606jY1 f46362k;

    /* renamed from: b */
    public final float[] f46353b = new float[16];

    /* renamed from: c */
    public final float[] f46354c = new float[16];

    /* renamed from: i */
    public final float[] f46360i = new float[16];

    /* renamed from: j */
    public final float[] f46361j = new float[16];

    public C11280hY1(C11606jY1 c11606jY1, C10440cM1 c10440cM1) {
        this.f46362k = c11606jY1;
        float[] fArr = new float[16];
        this.f46355d = fArr;
        float[] fArr2 = new float[16];
        this.f46356e = fArr2;
        float[] fArr3 = new float[16];
        this.f46357f = fArr3;
        this.f46352a = c10440cM1;
        GlUtil.setToIdentity(fArr);
        GlUtil.setToIdentity(fArr2);
        GlUtil.setToIdentity(fArr3);
        this.f46359h = 3.1415927f;
    }

    @Override // p000.InterfaceC9045Hg1
    /* renamed from: a */
    public final synchronized void mo3271a(float[] fArr, float f) {
        float[] fArr2 = this.f46355d;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        float f2 = -f;
        this.f46359h = f2;
        Matrix.setRotateM(this.f46356e, 0, -this.f46358g, (float) Math.cos(f2), (float) Math.sin(this.f46359h), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f1  */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v9 */
    @Override // android.opengl.GLSurfaceView.Renderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDrawFrame(javax.microedition.khronos.opengles.GL10 r21) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11280hY1.onDrawFrame(javax.microedition.khronos.opengles.GL10):void");
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
        float f = i / i2;
        Matrix.perspectiveM(this.f46353b, 0, f > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / f)) * 2.0d) : 90.0f, f, 0.1f, 100.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        C11606jY1 c11606jY1 = this.f46362k;
        c11606jY1.f50090e.post(new QI1(9, c11606jY1, this.f46352a.m11024a()));
    }
}
