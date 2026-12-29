package p000;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: ym */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8526ym implements InterfaceC7744nX, InterfaceC8258um, YF0 {

    /* renamed from: A */
    public float f61383A;

    /* renamed from: B */
    public BlurMaskFilter f61384B;

    /* renamed from: C */
    public CI0 f61385C;

    /* renamed from: a */
    public final Path f61386a = new Path();

    /* renamed from: b */
    public final Matrix f61387b = new Matrix();

    /* renamed from: c */
    public final Matrix f61388c = new Matrix();

    /* renamed from: d */
    public final CI0 f61389d = new CI0(1, 0);

    /* renamed from: e */
    public final CI0 f61390e;

    /* renamed from: f */
    public final CI0 f61391f;

    /* renamed from: g */
    public final CI0 f61392g;

    /* renamed from: h */
    public final CI0 f61393h;

    /* renamed from: i */
    public final RectF f61394i;

    /* renamed from: j */
    public final RectF f61395j;

    /* renamed from: k */
    public final RectF f61396k;

    /* renamed from: l */
    public final RectF f61397l;

    /* renamed from: m */
    public final RectF f61398m;

    /* renamed from: n */
    public final Matrix f61399n;

    /* renamed from: o */
    public final IU0 f61400o;

    /* renamed from: p */
    public final KI0 f61401p;

    /* renamed from: q */
    public final C7473jU f61402q;

    /* renamed from: r */
    public final C13021s90 f61403r;

    /* renamed from: s */
    public AbstractC8526ym f61404s;

    /* renamed from: t */
    public AbstractC8526ym f61405t;

    /* renamed from: u */
    public List f61406u;

    /* renamed from: v */
    public final ArrayList f61407v;

    /* renamed from: w */
    public final Fd2 f61408w;

    /* renamed from: x */
    public boolean f61409x;

    /* renamed from: y */
    public boolean f61410y;

    /* renamed from: z */
    public CI0 f61411z;

    public AbstractC8526ym(IU0 iu0, KI0 ki0) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f61390e = new CI0(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f61391f = new CI0(mode2);
        CI0 ci0 = new CI0(1, 0);
        this.f61392g = ci0;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        CI0 ci02 = new CI0();
        ci02.setXfermode(new PorterDuffXfermode(mode3));
        this.f61393h = ci02;
        this.f61394i = new RectF();
        this.f61395j = new RectF();
        this.f61396k = new RectF();
        this.f61397l = new RectF();
        this.f61398m = new RectF();
        this.f61399n = new Matrix();
        this.f61407v = new ArrayList();
        this.f61409x = true;
        this.f61383A = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f61400o = iu0;
        this.f61401p = ki0;
        List list = ki0.f7826h;
        if (ki0.f7839u == 3) {
            ci0.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            ci0.setXfermode(new PorterDuffXfermode(mode));
        }
        C1302Tb c1302Tb = ki0.f7827i;
        c1302Tb.getClass();
        Fd2 fd2 = new Fd2(c1302Tb);
        this.f61408w = fd2;
        fd2.m2320b(this);
        if (list != null && !list.isEmpty()) {
            C7473jU c7473jU = new C7473jU(list);
            this.f61402q = c7473jU;
            Iterator it = ((ArrayList) c7473jU.f50020b).iterator();
            while (it.hasNext()) {
                ((AbstractC8458xm) it.next()).m35837a(this);
            }
            Iterator it2 = ((ArrayList) this.f61402q.f50021c).iterator();
            while (it2.hasNext()) {
                AbstractC8458xm abstractC8458xm = (AbstractC8458xm) it2.next();
                m36208f(abstractC8458xm);
                abstractC8458xm.m35837a(this);
            }
        }
        KI0 ki02 = this.f61401p;
        if (ki02.f7838t.isEmpty()) {
            if (true != this.f61409x) {
                this.f61409x = true;
                this.f61400o.invalidateSelf();
                return;
            }
            return;
        }
        C13021s90 c13021s90 = new C13021s90(ki02.f7838t);
        this.f61403r = c13021s90;
        c13021s90.f60586b = true;
        c13021s90.m35837a(new Ed2(this, 3));
        boolean z = ((Float) this.f61403r.mo1903e()).floatValue() == 1.0f;
        if (z != this.f61409x) {
            this.f61409x = z;
            this.f61400o.invalidateSelf();
        }
        m36208f(this.f61403r);
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        this.f61400o.invalidateSelf();
    }

    @Override // p000.InterfaceC0278EE
    /* renamed from: b */
    public final void mo1844b(List list, List list2) {
    }

    @Override // p000.YF0
    /* renamed from: c */
    public final void mo2628c(XF0 xf0, int i, ArrayList arrayList, XF0 xf02) {
        AbstractC8526ym abstractC8526ym = this.f61404s;
        KI0 ki0 = this.f61401p;
        if (abstractC8526ym != null) {
            String str = abstractC8526ym.f61401p.f7821c;
            XF0 xf03 = new XF0(xf02);
            xf03.f17537a.add(str);
            if (xf0.m8171a(i, this.f61404s.f61401p.f7821c)) {
                AbstractC8526ym abstractC8526ym2 = this.f61404s;
                XF0 xf04 = new XF0(xf03);
                xf04.f17538b = abstractC8526ym2;
                arrayList.add(xf04);
            }
            if (xf0.m8173c(i, this.f61404s.f61401p.f7821c) && xf0.m8174d(i, ki0.f7821c)) {
                this.f61404s.mo4676p(xf0, xf0.m8172b(i, this.f61404s.f61401p.f7821c) + i, arrayList, xf03);
            }
        }
        String str2 = ki0.f7821c;
        String str3 = ki0.f7821c;
        if (xf0.m8173c(i, str2)) {
            if (!"__container".equals(str3)) {
                XF0 xf05 = new XF0(xf02);
                xf05.f17537a.add(str3);
                if (xf0.m8171a(i, str3)) {
                    XF0 xf06 = new XF0(xf05);
                    xf06.f17538b = this;
                    arrayList.add(xf06);
                }
                xf02 = xf05;
            }
            if (xf0.m8174d(i, str3)) {
                mo4676p(xf0, xf0.m8172b(i, str3) + i, arrayList, xf02);
            }
        }
    }

    @Override // p000.InterfaceC7744nX
    /* renamed from: e */
    public void mo664e(RectF rectF, Matrix matrix, boolean z) {
        this.f61394i.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        m36209i();
        Matrix matrix2 = this.f61399n;
        matrix2.set(matrix);
        if (z) {
            List list = this.f61406u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((AbstractC8526ym) this.f61406u.get(size)).f61408w.m2323e());
                }
            } else {
                AbstractC8526ym abstractC8526ym = this.f61405t;
                if (abstractC8526ym != null) {
                    matrix2.preConcat(abstractC8526ym.f61408w.m2323e());
                }
            }
        }
        matrix2.preConcat(this.f61408w.m2323e());
    }

    /* renamed from: f */
    public final void m36208f(AbstractC8458xm abstractC8458xm) {
        if (abstractC8458xm == null) {
            return;
        }
        this.f61407v.add(abstractC8458xm);
    }

    /* renamed from: g */
    public void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        this.f61408w.m2321c(c9076Hw0, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0216  */
    @Override // p000.InterfaceC7744nX
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo2476h(android.graphics.Canvas r22, android.graphics.Matrix r23, int r24, p000.C0500HX r25) {
        /*
            Method dump skipped, instructions count: 1016
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC8526ym.mo2476h(android.graphics.Canvas, android.graphics.Matrix, int, HX):void");
    }

    /* renamed from: i */
    public final void m36209i() {
        if (this.f61406u != null) {
            return;
        }
        if (this.f61405t == null) {
            this.f61406u = Collections.EMPTY_LIST;
            return;
        }
        this.f61406u = new ArrayList();
        for (AbstractC8526ym abstractC8526ym = this.f61405t; abstractC8526ym != null; abstractC8526ym = abstractC8526ym.f61405t) {
            this.f61406u.add(abstractC8526ym);
        }
    }

    /* renamed from: j */
    public final void m36210j(Canvas canvas) {
        RectF rectF = this.f61394i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f61393h);
    }

    /* renamed from: k */
    public abstract void mo666k(Canvas canvas, Matrix matrix, int i, C0500HX c0500hx);

    /* renamed from: l */
    public C13893xZ1 mo5641l() {
        return this.f61401p.f7841w;
    }

    /* renamed from: m */
    public final boolean m36211m() {
        C7473jU c7473jU = this.f61402q;
        return (c7473jU == null || ((ArrayList) c7473jU.f50020b).isEmpty()) ? false : true;
    }

    /* renamed from: n */
    public final void m36212n() {
        C9975Ym1 c9975Ym1 = this.f61400o.f6399a.f58466a;
        String str = this.f61401p.f7821c;
        HashMap hashMap = c9975Ym1.f18811c;
        if (c9975Ym1.f18809a) {
            C11277hX0 c11277hX0 = (C11277hX0) hashMap.get(str);
            if (c11277hX0 == null) {
                c11277hX0 = new C11277hX0();
                hashMap.put(str, c11277hX0);
            }
            int i = c11277hX0.f46338a + 1;
            c11277hX0.f46338a = i;
            if (i == Integer.MAX_VALUE) {
                c11277hX0.f46338a = i / 2;
            }
            if (str.equals("__container")) {
                C6646gi c6646gi = c9975Ym1.f18810b;
                c6646gi.getClass();
                C1505Wh c1505Wh = new C1505Wh(c6646gi);
                if (c1505Wh.hasNext()) {
                    c1505Wh.next().getClass();
                    throw new ClassCastException();
                }
            }
        }
    }

    /* renamed from: o */
    public final void m36213o(AbstractC8458xm abstractC8458xm) {
        this.f61407v.remove(abstractC8458xm);
    }

    /* renamed from: p */
    public void mo4676p(XF0 xf0, int i, ArrayList arrayList, XF0 xf02) {
    }

    /* renamed from: q */
    public void mo4677q(boolean z) {
        if (z && this.f61411z == null) {
            this.f61411z = new CI0();
        }
        this.f61410y = z;
    }

    /* renamed from: r */
    public void mo4678r(float f) {
        Fd2 fd2 = this.f61408w;
        AbstractC8458xm abstractC8458xm = fd2.f4423p;
        if (abstractC8458xm != null) {
            abstractC8458xm.mo1905i(f);
        }
        AbstractC8458xm abstractC8458xm2 = fd2.f4429v;
        if (abstractC8458xm2 != null) {
            abstractC8458xm2.mo1905i(f);
        }
        AbstractC8458xm abstractC8458xm3 = fd2.f4430w;
        if (abstractC8458xm3 != null) {
            abstractC8458xm3.mo1905i(f);
        }
        AbstractC8458xm abstractC8458xm4 = fd2.f4419l;
        if (abstractC8458xm4 != null) {
            abstractC8458xm4.mo1905i(f);
        }
        AbstractC8458xm abstractC8458xm5 = fd2.f4420m;
        if (abstractC8458xm5 != null) {
            abstractC8458xm5.mo1905i(f);
        }
        AbstractC8458xm abstractC8458xm6 = fd2.f4421n;
        if (abstractC8458xm6 != null) {
            abstractC8458xm6.mo1905i(f);
        }
        AbstractC8458xm abstractC8458xm7 = fd2.f4422o;
        if (abstractC8458xm7 != null) {
            abstractC8458xm7.mo1905i(f);
        }
        C13021s90 c13021s90 = fd2.f4424q;
        if (c13021s90 != null) {
            c13021s90.mo1905i(f);
        }
        C13021s90 c13021s902 = fd2.f4425r;
        if (c13021s902 != null) {
            c13021s902.mo1905i(f);
        }
        C13021s90 c13021s903 = fd2.f4426s;
        if (c13021s903 != null) {
            c13021s903.mo1905i(f);
        }
        C13021s90 c13021s904 = fd2.f4427t;
        if (c13021s904 != null) {
            c13021s904.mo1905i(f);
        }
        C13021s90 c13021s905 = fd2.f4428u;
        if (c13021s905 != null) {
            c13021s905.mo1905i(f);
        }
        int i = 0;
        C7473jU c7473jU = this.f61402q;
        if (c7473jU != null) {
            ArrayList arrayList = (ArrayList) c7473jU.f50020b;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((AbstractC8458xm) arrayList.get(i2)).mo1905i(f);
            }
        }
        C13021s90 c13021s906 = this.f61403r;
        if (c13021s906 != null) {
            c13021s906.mo1905i(f);
        }
        AbstractC8526ym abstractC8526ym = this.f61404s;
        if (abstractC8526ym != null) {
            abstractC8526ym.mo4678r(f);
        }
        while (true) {
            ArrayList arrayList2 = this.f61407v;
            if (i >= arrayList2.size()) {
                return;
            }
            ((AbstractC8458xm) arrayList2.get(i)).mo1905i(f);
            i++;
        }
    }
}
