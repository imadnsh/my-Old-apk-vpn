package p000;

import android.graphics.Path;
import android.graphics.PointF;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: uZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8244uZ implements InterfaceC12298nm1, InterfaceC8258um, ZF0 {

    /* renamed from: b */
    public final String f58523b;

    /* renamed from: c */
    public final IU0 f58524c;

    /* renamed from: d */
    public final C11307hi0 f58525d;

    /* renamed from: e */
    public final AbstractC8458xm f58526e;

    /* renamed from: f */
    public final C0865Mw f58527f;

    /* renamed from: h */
    public boolean f58529h;

    /* renamed from: a */
    public final Path f58522a = new Path();

    /* renamed from: g */
    public final C1473WC f58528g = new C1473WC(0);

    public C8244uZ(IU0 iu0, AbstractC8526ym abstractC8526ym, C0865Mw c0865Mw) {
        this.f58523b = c0865Mw.f9747a;
        this.f58524c = iu0;
        AbstractC8458xm mo5012l0 = c0865Mw.f9749c.mo5012l0();
        this.f58525d = (C11307hi0) mo5012l0;
        AbstractC8458xm mo5012l02 = c0865Mw.f9748b.mo5012l0();
        this.f58526e = mo5012l02;
        this.f58527f = c0865Mw;
        abstractC8526ym.m36208f(mo5012l0);
        abstractC8526ym.m36208f(mo5012l02);
        mo5012l0.m35837a(this);
        mo5012l02.m35837a(this);
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        this.f58529h = false;
        this.f58524c.invalidateSelf();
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
                    this.f58528g.f16786a.add(se2);
                    se2.m6765c(this);
                }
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
        boolean z = this.f58529h;
        Path path = this.f58522a;
        if (z) {
            return path;
        }
        path.reset();
        C0865Mw c0865Mw = this.f58527f;
        if (c0865Mw.f9751e) {
            this.f58529h = true;
            return path;
        }
        PointF pointF = (PointF) this.f58525d.mo1903e();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = f2 * 0.55228f;
        path.reset();
        if (c0865Mw.f9750d) {
            float f5 = -f2;
            path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5);
            float f6 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT - f3;
            float f7 = -f;
            float f8 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT - f4;
            path.cubicTo(f6, f5, f7, f8, f7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f9 = f4 + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            path.cubicTo(f7, f9, f6, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2);
            float f10 = f3 + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            path.cubicTo(f10, f2, f, f9, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.cubicTo(f, f8, f10, f5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5);
        } else {
            float f11 = -f2;
            path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11);
            float f12 = f3 + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            float f13 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT - f4;
            path.cubicTo(f12, f11, f, f13, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f14 = f4 + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            path.cubicTo(f, f14, f12, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2);
            float f15 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT - f3;
            float f16 = -f;
            path.cubicTo(f15, f2, f16, f14, f16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.cubicTo(f16, f13, f15, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11);
        }
        PointF pointF2 = (PointF) this.f58526e.mo1903e();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.f58528g.m7868a(path);
        this.f58529h = true;
        return path;
    }

    @Override // p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        if (obj == NU0.f10171f) {
            this.f58525d.m35840j(c9076Hw0);
        } else if (obj == NU0.f10174i) {
            this.f58526e.m35840j(c9076Hw0);
        }
    }

    @Override // p000.InterfaceC0278EE
    public final String getName() {
        return this.f58523b;
    }
}
