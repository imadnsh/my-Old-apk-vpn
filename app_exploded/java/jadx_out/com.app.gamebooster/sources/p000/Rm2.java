package p000;

import android.content.Context;
import android.opengl.GLSurfaceView;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Rm2 extends GLSurfaceView implements Tm2 {

    /* renamed from: b */
    public static final /* synthetic */ int f13343b = 0;

    /* renamed from: a */
    public final Qm2 f13344a;

    public Rm2(Context context) {
        super(context, null);
        Qm2 qm2 = new Qm2(this);
        this.f13344a = qm2;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(qm2);
        setRenderMode(0);
    }

    @Deprecated
    public Tm2 getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    public void setOutputBuffer(Sm2 sm2) {
        Qm2 qm2 = this.f13344a;
        if (qm2.f12680f.getAndSet(sm2) != null) {
            throw new ClassCastException();
        }
        qm2.f12675a.requestRender();
    }
}
