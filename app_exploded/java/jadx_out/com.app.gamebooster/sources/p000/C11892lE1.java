package p000;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: lE1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11892lE1 implements InterfaceC8258um, ZF0, InterfaceC12298nm1 {

    /* renamed from: c */
    public final String f51420c;

    /* renamed from: d */
    public final boolean f51421d;

    /* renamed from: e */
    public final IU0 f51422e;

    /* renamed from: f */
    public final AbstractC8458xm f51423f;

    /* renamed from: g */
    public final AbstractC8458xm f51424g;

    /* renamed from: h */
    public final C13021s90 f51425h;

    /* renamed from: k */
    public boolean f51428k;

    /* renamed from: a */
    public final Path f51418a = new Path();

    /* renamed from: b */
    public final RectF f51419b = new RectF();

    /* renamed from: i */
    public final C1473WC f51426i = new C1473WC(0);

    /* renamed from: j */
    public AbstractC8458xm f51427j = null;

    public C11892lE1(IU0 iu0, AbstractC8526ym abstractC8526ym, C12055mE1 c12055mE1) {
        this.f51420c = c12055mE1.f52280b;
        this.f51421d = c12055mE1.f52282d;
        this.f51422e = iu0;
        AbstractC8458xm mo5012l0 = c12055mE1.f52283e.mo5012l0();
        this.f51423f = mo5012l0;
        AbstractC8458xm mo5012l02 = ((InterfaceC1429Vb) c12055mE1.f52284f).mo5012l0();
        this.f51424g = mo5012l02;
        C13021s90 mo5012l03 = c12055mE1.f52281c.mo5012l0();
        this.f51425h = mo5012l03;
        abstractC8526ym.m36208f(mo5012l0);
        abstractC8526ym.m36208f(mo5012l02);
        abstractC8526ym.m36208f(mo5012l03);
        mo5012l0.m35837a(this);
        mo5012l02.m35837a(this);
        mo5012l03.m35837a(this);
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        this.f51428k = false;
        this.f51422e.invalidateSelf();
    }

    @Override // p000.InterfaceC0278EE
    /* renamed from: b */
    public final void mo1844b(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            InterfaceC0278EE interfaceC0278EE = (InterfaceC0278EE) arrayList.get(i);
            if (interfaceC0278EE instanceof Se2) {
                Se2 se2 = (Se2) interfaceC0278EE;
                if (se2.f14047c == 1) {
                    this.f51426i.f16786a.add(se2);
                    se2.m6765c(this);
                    i++;
                }
            }
            if (interfaceC0278EE instanceof WJ1) {
                this.f51427j = ((WJ1) interfaceC0278EE).f16847b;
            }
            i++;
        }
    }

    @Override // p000.YF0
    /* renamed from: c */
    public final void mo2628c(XF0 xf0, int i, ArrayList arrayList, XF0 xf02) {
        AbstractC14135z01.m36264g(xf0, i, arrayList, xf02, this);
    }

    @Override // p000.InterfaceC12298nm1
    /* renamed from: d */
    public final Path mo2629d() {
        float f;
        AbstractC8458xm abstractC8458xm;
        boolean z = this.f51428k;
        Path path = this.f51418a;
        if (z) {
            return path;
        }
        path.reset();
        if (this.f51421d) {
            this.f51428k = true;
            return path;
        }
        PointF pointF = (PointF) this.f51424g.mo1903e();
        float f2 = pointF.x / 2.0f;
        float f3 = pointF.y / 2.0f;
        C13021s90 c13021s90 = this.f51425h;
        float m34135l = c13021s90 == null ? 0.0f : c13021s90.m34135l();
        if (m34135l == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && (abstractC8458xm = this.f51427j) != null) {
            m34135l = Math.min(((Float) abstractC8458xm.mo1903e()).floatValue(), Math.min(f2, f3));
        }
        float min = Math.min(f2, f3);
        if (m34135l > min) {
            m34135l = min;
        }
        PointF pointF2 = (PointF) this.f51423f.mo1903e();
        path.moveTo(pointF2.x + f2, (pointF2.y - f3) + m34135l);
        path.lineTo(pointF2.x + f2, (pointF2.y + f3) - m34135l);
        RectF rectF = this.f51419b;
        if (m34135l > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f4 = pointF2.x + f2;
            float f5 = m34135l * 2.0f;
            f = 2.0f;
            float f6 = pointF2.y + f3;
            rectF.set(f4 - f5, f6 - f5, f4, f6);
            path.arcTo(rectF, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 90.0f, false);
        } else {
            f = 2.0f;
        }
        path.lineTo((pointF2.x - f2) + m34135l, pointF2.y + f3);
        if (m34135l > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f7 = pointF2.x - f2;
            float f8 = pointF2.y + f3;
            float f9 = m34135l * f;
            rectF.set(f7, f8 - f9, f9 + f7, f8);
            path.arcTo(rectF, 90.0f, 90.0f, false);
        }
        path.lineTo(pointF2.x - f2, (pointF2.y - f3) + m34135l);
        if (m34135l > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f10 = pointF2.x - f2;
            float f11 = pointF2.y - f3;
            float f12 = m34135l * f;
            rectF.set(f10, f11, f10 + f12, f12 + f11);
            path.arcTo(rectF, 180.0f, 90.0f, false);
        }
        path.lineTo((pointF2.x + f2) - m34135l, pointF2.y - f3);
        if (m34135l > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f13 = pointF2.x + f2;
            float f14 = m34135l * f;
            float f15 = pointF2.y - f3;
            rectF.set(f13 - f14, f15, f13, f14 + f15);
            path.arcTo(rectF, 270.0f, 90.0f, false);
        }
        path.close();
        this.f51426i.m7868a(path);
        this.f51428k = true;
        return path;
    }

    @Override // p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        if (obj == NU0.f10172g) {
            this.f51424g.m35840j(c9076Hw0);
        } else if (obj == NU0.f10174i) {
            this.f51423f.m35840j(c9076Hw0);
        } else if (obj == NU0.f10173h) {
            this.f51425h.m35840j(c9076Hw0);
        }
    }

    @Override // p000.InterfaceC0278EE
    public final String getName() {
        return this.f51420c;
    }
}
