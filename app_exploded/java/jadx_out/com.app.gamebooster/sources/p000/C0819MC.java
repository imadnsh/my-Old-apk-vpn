package p000;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: MC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0819MC extends AbstractC8526ym {

    /* renamed from: D */
    public AbstractC8458xm f9216D;

    /* renamed from: E */
    public final ArrayList f9217E;

    /* renamed from: F */
    public final RectF f9218F;

    /* renamed from: G */
    public final RectF f9219G;

    /* renamed from: H */
    public final RectF f9220H;

    /* renamed from: I */
    public final C12926rd1 f9221I;

    /* renamed from: J */
    public final C6454dm f9222J;

    /* renamed from: K */
    public float f9223K;

    /* renamed from: L */
    public boolean f9224L;

    /* renamed from: M */
    public final C0709KX f9225M;

    public C0819MC(IU0 iu0, KI0 ki0, List list, C13393uU0 c13393uU0) {
        super(iu0, ki0);
        AbstractC8526ym abstractC8526ym;
        AbstractC8526ym c0819mc;
        String str;
        this.f9217E = new ArrayList();
        this.f9218F = new RectF();
        this.f9219G = new RectF();
        this.f9220H = new RectF();
        this.f9221I = new C12926rd1();
        this.f9222J = new C6454dm(13);
        this.f9224L = true;
        C0974Ob c0974Ob = ki0.f7837s;
        if (c0974Ob != null) {
            C13021s90 mo5012l0 = c0974Ob.mo5012l0();
            this.f9216D = mo5012l0;
            m36208f(mo5012l0);
            this.f9216D.m35837a(this);
        } else {
            this.f9216D = null;
        }
        ST0 st0 = new ST0(c13393uU0.f58475j.size());
        int size = list.size() - 1;
        AbstractC8526ym abstractC8526ym2 = null;
        while (true) {
            if (size < 0) {
                for (int i = 0; i < st0.m6725g(); i++) {
                    AbstractC8526ym abstractC8526ym3 = (AbstractC8526ym) st0.m6720b(st0.m6722d(i));
                    if (abstractC8526ym3 != null && (abstractC8526ym = (AbstractC8526ym) st0.m6720b(abstractC8526ym3.f61401p.f7824f)) != null) {
                        abstractC8526ym3.f61405t = abstractC8526ym;
                    }
                }
                C8097sN c8097sN = this.f61401p.f7842x;
                if (c8097sN != null) {
                    this.f9225M = new C0709KX(this, this, c8097sN);
                    return;
                }
                return;
            }
            KI0 ki02 = (KI0) list.get(size);
            int m4582A = AbstractC0804Lz.m4582A(ki02.f7823e);
            if (m4582A == 0) {
                c0819mc = new C0819MC(iu0, ki02, (List) c13393uU0.f58468c.get(ki02.f7825g), c13393uU0);
            } else if (m4582A == 1) {
                c0819mc = new BX1(iu0, ki02);
            } else if (m4582A == 2) {
                c0819mc = new C12641pr0(iu0, ki02);
            } else if (m4582A == 3) {
                c0819mc = new C12923rc1(iu0, ki02);
            } else if (m4582A == 4) {
                c0819mc = new PS1(iu0, ki02, this, c13393uU0);
            } else if (m4582A != 5) {
                switch (ki02.f7823e) {
                    case 1:
                        str = "PRE_COMP";
                        break;
                    case 2:
                        str = "SOLID";
                        break;
                    case 3:
                        str = "IMAGE";
                        break;
                    case 4:
                        str = "NULL";
                        break;
                    case 5:
                        str = "SHAPE";
                        break;
                    case 6:
                        str = "TEXT";
                        break;
                    case 7:
                        str = "UNKNOWN";
                        break;
                    default:
                        str = "null";
                        break;
                }
                AS0.m177b("Unknown layer type ".concat(str));
                c0819mc = null;
            } else {
                c0819mc = new X82(iu0, ki02);
            }
            if (c0819mc != null) {
                st0.m6723e(c0819mc.f61401p.f7822d, c0819mc);
                if (abstractC8526ym2 != null) {
                    abstractC8526ym2.f61404s = c0819mc;
                    abstractC8526ym2 = null;
                } else {
                    this.f9217E.add(0, c0819mc);
                    int m4582A2 = AbstractC0804Lz.m4582A(ki02.f7839u);
                    if (m4582A2 == 1 || m4582A2 == 2) {
                        abstractC8526ym2 = c0819mc;
                    }
                }
            }
            size--;
        }
    }

    @Override // p000.AbstractC8526ym, p000.InterfaceC7744nX
    /* renamed from: e */
    public final void mo664e(RectF rectF, Matrix matrix, boolean z) {
        super.mo664e(rectF, matrix, z);
        ArrayList arrayList = this.f9217E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.f9218F;
            rectF2.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            ((AbstractC8526ym) arrayList.get(size)).mo664e(rectF2, this.f61399n, true);
            rectF.union(rectF2);
        }
    }

    @Override // p000.AbstractC8526ym, p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        super.mo665g(c9076Hw0, obj);
        if (obj == NU0.f10154C) {
            C13929xl2 c13929xl2 = new C13929xl2(c9076Hw0, null);
            this.f9216D = c13929xl2;
            c13929xl2.m35837a(this);
            m36208f(this.f9216D);
            return;
        }
        C0709KX c0709kx = this.f9225M;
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
        Canvas canvas2;
        boolean z = false;
        C0709KX c0709kx = this.f9225M;
        boolean z2 = (c0500hx == null && c0709kx == null) ? false : true;
        IU0 iu0 = this.f61400o;
        boolean z3 = iu0.f6419u;
        ArrayList arrayList = this.f9217E;
        if ((z3 && arrayList.size() > 1 && i != 255) || (z2 && iu0.f6420v)) {
            z = true;
        }
        int i2 = z ? 255 : i;
        if (c0709kx != null) {
            c0500hx = c0709kx.m4145b(matrix, i2);
        }
        boolean z4 = this.f9224L;
        KI0 ki0 = this.f61401p;
        RectF rectF = this.f9219G;
        if (z4 || !"__container".equals(ki0.f7821c)) {
            rectF.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, ki0.f7833o, ki0.f7834p);
            matrix.mapRect(rectF);
        } else {
            rectF.setEmpty();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractC8526ym abstractC8526ym = (AbstractC8526ym) it.next();
                RectF rectF2 = this.f9220H;
                abstractC8526ym.mo664e(rectF2, matrix, true);
                rectF.union(rectF2);
            }
        }
        C12926rd1 c12926rd1 = this.f9221I;
        if (z) {
            C6454dm c6454dm = this.f9222J;
            c6454dm.f43602c = null;
            c6454dm.f43601b = i;
            if (c0500hx != null) {
                if (Color.alpha(c0500hx.f5834d) > 0) {
                    c6454dm.f43602c = c0500hx;
                } else {
                    c6454dm.f43602c = null;
                }
                c0500hx = null;
            }
            canvas2 = c12926rd1.m33852e(canvas, rectF, c6454dm);
        } else {
            canvas2 = canvas;
        }
        canvas.save();
        if (canvas.clipRect(rectF)) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC8526ym) arrayList.get(size)).mo2476h(canvas2, matrix, i2, c0500hx);
            }
        }
        if (z) {
            c12926rd1.m33851c();
        }
        canvas.restore();
    }

    @Override // p000.AbstractC8526ym
    /* renamed from: p */
    public final void mo4676p(XF0 xf0, int i, ArrayList arrayList, XF0 xf02) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.f9217E;
            if (i2 >= arrayList2.size()) {
                return;
            }
            ((AbstractC8526ym) arrayList2.get(i2)).mo2628c(xf0, i, arrayList, xf02);
            i2++;
        }
    }

    @Override // p000.AbstractC8526ym
    /* renamed from: q */
    public final void mo4677q(boolean z) {
        super.mo4677q(z);
        Iterator it = this.f9217E.iterator();
        while (it.hasNext()) {
            ((AbstractC8526ym) it.next()).mo4677q(z);
        }
    }

    @Override // p000.AbstractC8526ym
    /* renamed from: r */
    public final void mo4678r(float f) {
        this.f9223K = f;
        super.mo4678r(f);
        AbstractC8458xm abstractC8458xm = this.f9216D;
        KI0 ki0 = this.f61401p;
        if (abstractC8458xm != null) {
            C13393uU0 c13393uU0 = this.f61400o.f6399a;
            f = ((((Float) abstractC8458xm.mo1903e()).floatValue() * ki0.f7820b.f58479n) - ki0.f7820b.f58477l) / ((c13393uU0.f58478m - c13393uU0.f58477l) + 0.01f);
        }
        if (this.f9216D == null) {
            float f2 = ki0.f7832n;
            C13393uU0 c13393uU02 = ki0.f7820b;
            f -= f2 / (c13393uU02.f58478m - c13393uU02.f58477l);
        }
        if (ki0.f7831m != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !"__container".equals(ki0.f7821c)) {
            f /= ki0.f7831m;
        }
        ArrayList arrayList = this.f9217E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((AbstractC8526ym) arrayList.get(size)).mo4678r(f);
        }
    }
}
