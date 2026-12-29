package p000;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class H70 implements InterfaceC7744nX, InterfaceC8258um, ZF0 {

    /* renamed from: a */
    public final Path f5473a;

    /* renamed from: b */
    public final CI0 f5474b;

    /* renamed from: c */
    public final AbstractC8526ym f5475c;

    /* renamed from: d */
    public final String f5476d;

    /* renamed from: e */
    public final boolean f5477e;

    /* renamed from: f */
    public final ArrayList f5478f;

    /* renamed from: g */
    public final C0326Ez f5479g;

    /* renamed from: h */
    public final C0326Ez f5480h;

    /* renamed from: i */
    public C13929xl2 f5481i;

    /* renamed from: j */
    public final IU0 f5482j;

    /* renamed from: k */
    public AbstractC8458xm f5483k;

    /* renamed from: l */
    public float f5484l;

    public H70(IU0 iu0, AbstractC8526ym abstractC8526ym, KS1 ks1) {
        Path path = new Path();
        this.f5473a = path;
        this.f5474b = new CI0(1, 0);
        this.f5478f = new ArrayList();
        this.f5475c = abstractC8526ym;
        String str = ks1.f7957c;
        C0909Nb c0909Nb = ks1.f7959e;
        C0909Nb c0909Nb2 = ks1.f7958d;
        this.f5476d = str;
        this.f5477e = ks1.f7960f;
        this.f5482j = iu0;
        if (abstractC8526ym.mo5641l() != null) {
            C13021s90 mo5012l0 = ((C0974Ob) abstractC8526ym.mo5641l().f60442b).mo5012l0();
            this.f5483k = mo5012l0;
            mo5012l0.m35837a(this);
            abstractC8526ym.m36208f(this.f5483k);
        }
        if (c0909Nb2 == null) {
            this.f5479g = null;
            this.f5480h = null;
            return;
        }
        path.setFillType(ks1.f7956b);
        AbstractC8458xm mo5012l02 = c0909Nb2.mo5012l0();
        this.f5479g = (C0326Ez) mo5012l02;
        mo5012l02.m35837a(this);
        abstractC8526ym.m36208f(mo5012l02);
        AbstractC8458xm mo5012l03 = c0909Nb.mo5012l0();
        this.f5480h = (C0326Ez) mo5012l03;
        mo5012l03.m35837a(this);
        abstractC8526ym.m36208f(mo5012l03);
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        this.f5482j.invalidateSelf();
    }

    @Override // p000.InterfaceC0278EE
    /* renamed from: b */
    public final void mo1844b(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            InterfaceC0278EE interfaceC0278EE = (InterfaceC0278EE) list2.get(i);
            if (interfaceC0278EE instanceof InterfaceC12298nm1) {
                this.f5478f.add((InterfaceC12298nm1) interfaceC0278EE);
            }
        }
    }

    @Override // p000.YF0
    /* renamed from: c */
    public final void mo2628c(XF0 xf0, int i, ArrayList arrayList, XF0 xf02) {
        AbstractC14135z01.m36264g(xf0, i, arrayList, xf02, this);
    }

    @Override // p000.InterfaceC7744nX
    /* renamed from: e */
    public final void mo664e(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f5473a;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f5478f;
            if (i >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((InterfaceC12298nm1) arrayList.get(i)).mo2629d(), matrix);
                i++;
            }
        }
    }

    @Override // p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        PointF pointF = NU0.f10166a;
        if (obj == 1) {
            this.f5479g.m35840j(c9076Hw0);
            return;
        }
        if (obj == 4) {
            this.f5480h.m35840j(c9076Hw0);
            return;
        }
        ColorFilter colorFilter = NU0.f10160I;
        AbstractC8526ym abstractC8526ym = this.f5475c;
        if (obj == colorFilter) {
            C13929xl2 c13929xl2 = this.f5481i;
            if (c13929xl2 != null) {
                abstractC8526ym.m36213o(c13929xl2);
            }
            C13929xl2 c13929xl22 = new C13929xl2(c9076Hw0, null);
            this.f5481i = c13929xl22;
            c13929xl22.m35837a(this);
            abstractC8526ym.m36208f(this.f5481i);
            return;
        }
        if (obj == NU0.f10170e) {
            AbstractC8458xm abstractC8458xm = this.f5483k;
            if (abstractC8458xm != null) {
                abstractC8458xm.m35840j(c9076Hw0);
                return;
            }
            C13929xl2 c13929xl23 = new C13929xl2(c9076Hw0, null);
            this.f5483k = c13929xl23;
            c13929xl23.m35837a(this);
            abstractC8526ym.m36208f(this.f5483k);
        }
    }

    @Override // p000.InterfaceC0278EE
    public final String getName() {
        return this.f5476d;
    }

    @Override // p000.InterfaceC7744nX
    /* renamed from: h */
    public final void mo2476h(Canvas canvas, Matrix matrix, int i, C0500HX c0500hx) {
        BlurMaskFilter blurMaskFilter;
        if (this.f5477e) {
            return;
        }
        C0326Ez c0326Ez = this.f5479g;
        float intValue = ((Integer) this.f5480h.mo1903e()).intValue() / 100.0f;
        int m36260c = (AbstractC14135z01.m36260c((int) (i * intValue)) << 24) | (c0326Ez.m2045l(c0326Ez.f60587c.mo4559f(), c0326Ez.m35838c()) & 16777215);
        CI0 ci0 = this.f5474b;
        ci0.setColor(m36260c);
        C13929xl2 c13929xl2 = this.f5481i;
        if (c13929xl2 != null) {
            ci0.setColorFilter((ColorFilter) c13929xl2.mo1903e());
        }
        AbstractC8458xm abstractC8458xm = this.f5483k;
        if (abstractC8458xm != null) {
            float floatValue = ((Float) abstractC8458xm.mo1903e()).floatValue();
            if (floatValue == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ci0.setMaskFilter(null);
            } else if (floatValue != this.f5484l) {
                AbstractC8526ym abstractC8526ym = this.f5475c;
                if (abstractC8526ym.f61383A == floatValue) {
                    blurMaskFilter = abstractC8526ym.f61384B;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(floatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    abstractC8526ym.f61384B = blurMaskFilter2;
                    abstractC8526ym.f61383A = floatValue;
                    blurMaskFilter = blurMaskFilter2;
                }
                ci0.setMaskFilter(blurMaskFilter);
            }
            this.f5484l = floatValue;
        }
        if (c0500hx != null) {
            c0500hx.m3221a((int) (intValue * 255.0f), ci0);
        } else {
            ci0.clearShadowLayer();
        }
        Path path = this.f5473a;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f5478f;
            if (i2 >= arrayList.size()) {
                canvas.drawPath(path, ci0);
                return;
            } else {
                path.addPath(((InterfaceC12298nm1) arrayList.get(i2)).mo2629d(), matrix);
                i2++;
            }
        }
    }
}
