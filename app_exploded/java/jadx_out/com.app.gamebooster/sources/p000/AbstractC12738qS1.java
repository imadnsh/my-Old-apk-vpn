package p000;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* renamed from: qS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12738qS1 extends AbstractC1191Rq {
    public static final int $stable = 0;
    private long createdSize = 9205357640488583168L;
    private Hd2 internalTransformShader;
    private float[] transform;

    @Override // p000.AbstractC1191Rq
    /* renamed from: applyTo-Pq9zytI */
    public final void mo36417applyToPq9zytI(long j, InterfaceC10991fl1 interfaceC10991fl1, float f) {
        Hd2 hd2 = this.internalTransformShader;
        if (hd2 == null || !C12417oV1.m33002a(this.createdSize, j)) {
            if (C12417oV1.m33006e(j)) {
                this.internalTransformShader = null;
                this.createdSize = 9205357640488583168L;
                hd2 = null;
            } else {
                hd2 = this.internalTransformShader;
                if (hd2 == null) {
                    hd2 = new Hd2();
                    this.internalTransformShader = hd2;
                }
                float[] fArr = this.transform;
                if (fArr != null) {
                    hd2.m3246a(fArr);
                }
                Shader mo36438createShaderuvyYCjk = mo36438createShaderuvyYCjk(j);
                Matrix matrix = hd2.f5917a;
                if (matrix != null && mo36438createShaderuvyYCjk != null) {
                    mo36438createShaderuvyYCjk.setLocalMatrix(matrix);
                }
                hd2.f5918b = mo36438createShaderuvyYCjk;
                this.internalTransformShader = hd2;
                this.createdSize = j;
            }
        }
        C1760aa c1760aa = (C1760aa) interfaceC10991fl1;
        long m36028e = AbstractC14007yB2.m36028e(((Paint) c1760aa.f20129b).getColor());
        long j2 = C8604zz.f62149b;
        if (!C8604zz.m36409c(m36028e, j2)) {
            c1760aa.m9293g(j2);
        }
        if (!AbstractC10379bz0.m10859k((Shader) c1760aa.f20130c, hd2 != null ? hd2.f5918b : null)) {
            c1760aa.m9296j(hd2 != null ? hd2.f5918b : null);
        }
        if (((Paint) c1760aa.f20129b).getAlpha() / 255.0f == f) {
            return;
        }
        c1760aa.m9291e(f);
    }

    /* renamed from: createShader-uvyYCjk */
    public abstract Shader mo36438createShaderuvyYCjk(long j);

    /* renamed from: getTransform-3i98HWw, reason: not valid java name */
    public final float[] m37043getTransform3i98HWw() {
        return this.transform;
    }

    /* renamed from: setTransform-Q8lPUPs, reason: not valid java name */
    public final void m37044setTransformQ8lPUPs(float[] fArr) {
        this.transform = fArr;
        Hd2 hd2 = this.internalTransformShader;
        if (hd2 != null) {
            hd2.m3246a(fArr);
        }
    }
}
