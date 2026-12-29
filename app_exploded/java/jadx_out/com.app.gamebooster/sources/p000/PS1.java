package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PS1 extends AbstractC8526ym {

    /* renamed from: D */
    public final C0821ME f11587D;

    /* renamed from: E */
    public final C0819MC f11588E;

    /* renamed from: F */
    public final C0709KX f11589F;

    public PS1(IU0 iu0, KI0 ki0, C0819MC c0819mc, C13393uU0 c13393uU0) {
        super(iu0, ki0);
        this.f11588E = c0819mc;
        C0821ME c0821me = new C0821ME(iu0, this, new MS1("__container", ki0.f7819a, false), c13393uU0);
        this.f11587D = c0821me;
        List list = Collections.EMPTY_LIST;
        c0821me.mo1844b(list, list);
        C8097sN c8097sN = this.f61401p.f7842x;
        if (c8097sN != null) {
            this.f11589F = new C0709KX(this, this, c8097sN);
        }
    }

    @Override // p000.AbstractC8526ym, p000.InterfaceC7744nX
    /* renamed from: e */
    public final void mo664e(RectF rectF, Matrix matrix, boolean z) {
        super.mo664e(rectF, matrix, z);
        this.f11587D.mo664e(rectF, this.f61399n, z);
    }

    @Override // p000.AbstractC8526ym, p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        super.mo665g(c9076Hw0, obj);
        PointF pointF = NU0.f10166a;
        C0709KX c0709kx = this.f11589F;
        if (obj == 5 && c0709kx != null) {
            c0709kx.f8018c.m35840j(c9076Hw0);
            return;
        }
        if (obj == NU0.f10156E && c0709kx != null) {
            c0709kx.m4146c(c9076Hw0);
            return;
        }
        if (obj == NU0.f10157F && c0709kx != null) {
            c0709kx.f8020e.m35840j(c9076Hw0);
            return;
        }
        if (obj == NU0.f10158G && c0709kx != null) {
            c0709kx.f8021f.m35840j(c9076Hw0);
        } else {
            if (obj != NU0.f10159H || c0709kx == null) {
                return;
            }
            c0709kx.f8022g.m35840j(c9076Hw0);
        }
    }

    @Override // p000.AbstractC8526ym
    /* renamed from: k */
    public final void mo666k(Canvas canvas, Matrix matrix, int i, C0500HX c0500hx) {
        C0709KX c0709kx = this.f11589F;
        if (c0709kx != null) {
            c0500hx = c0709kx.m4145b(matrix, i);
        }
        this.f11587D.mo2476h(canvas, matrix, i, c0500hx);
    }

    @Override // p000.AbstractC8526ym
    /* renamed from: l */
    public final C13893xZ1 mo5641l() {
        C13893xZ1 c13893xZ1 = this.f61401p.f7841w;
        return c13893xZ1 != null ? c13893xZ1 : this.f11588E.f61401p.f7841w;
    }

    @Override // p000.AbstractC8526ym
    /* renamed from: p */
    public final void mo4676p(XF0 xf0, int i, ArrayList arrayList, XF0 xf02) {
        this.f11587D.mo2628c(xf0, i, arrayList, xf02);
    }
}
