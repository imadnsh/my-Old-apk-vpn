package p000;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collections;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Fd2 {

    /* renamed from: b */
    public final Matrix f4409b;

    /* renamed from: c */
    public final Matrix f4410c;

    /* renamed from: d */
    public final Matrix f4411d;

    /* renamed from: e */
    public final float[] f4412e;

    /* renamed from: l */
    public AbstractC8458xm f4419l;

    /* renamed from: m */
    public AbstractC8458xm f4420m;

    /* renamed from: n */
    public AbstractC8458xm f4421n;

    /* renamed from: o */
    public AbstractC8458xm f4422o;

    /* renamed from: p */
    public AbstractC8458xm f4423p;

    /* renamed from: q */
    public C13021s90 f4424q;

    /* renamed from: r */
    public C13021s90 f4425r;

    /* renamed from: s */
    public C13021s90 f4426s;

    /* renamed from: t */
    public C13021s90 f4427t;

    /* renamed from: u */
    public C13021s90 f4428u;

    /* renamed from: v */
    public AbstractC8458xm f4429v;

    /* renamed from: w */
    public AbstractC8458xm f4430w;

    /* renamed from: x */
    public final boolean f4431x;

    /* renamed from: a */
    public final Matrix f4408a = new Matrix();

    /* renamed from: f */
    public float f4413f = Float.NaN;

    /* renamed from: g */
    public float f4414g = Float.NaN;

    /* renamed from: h */
    public float f4415h = Float.NaN;

    /* renamed from: i */
    public float f4416i = 1.0f;

    /* renamed from: j */
    public float f4417j = 1.0f;

    /* renamed from: k */
    public boolean f4418k = true;

    public Fd2(C1302Tb c1302Tb) {
        C1040Pb c1040Pb = c1302Tb.f14815a;
        this.f4419l = c1040Pb == null ? null : c1040Pb.mo5012l0();
        InterfaceC1429Vb interfaceC1429Vb = c1302Tb.f14816b;
        this.f4420m = interfaceC1429Vb == null ? null : interfaceC1429Vb.mo5012l0();
        C0909Nb c0909Nb = c1302Tb.f14817c;
        this.f4421n = c0909Nb == null ? null : c0909Nb.mo5012l0();
        C0974Ob c0974Ob = c1302Tb.f14818d;
        this.f4422o = c0974Ob == null ? null : c0974Ob.mo5012l0();
        C0974Ob c0974Ob2 = c1302Tb.f14820f;
        this.f4424q = c0974Ob2 == null ? null : c0974Ob2.mo5012l0();
        this.f4431x = c1302Tb.f14827m;
        C0974Ob c0974Ob3 = c1302Tb.f14822h;
        this.f4426s = c0974Ob3 == null ? null : c0974Ob3.mo5012l0();
        C0974Ob c0974Ob4 = c1302Tb.f14823i;
        this.f4427t = c0974Ob4 == null ? null : c0974Ob4.mo5012l0();
        C0974Ob c0974Ob5 = c1302Tb.f14824j;
        this.f4428u = c0974Ob5 == null ? null : c0974Ob5.mo5012l0();
        if (this.f4424q != null) {
            this.f4409b = new Matrix();
            this.f4410c = new Matrix();
            this.f4411d = new Matrix();
            this.f4412e = new float[9];
        } else {
            this.f4409b = null;
            this.f4410c = null;
            this.f4411d = null;
            this.f4412e = null;
        }
        C0974Ob c0974Ob6 = c1302Tb.f14821g;
        this.f4425r = c0974Ob6 == null ? null : c0974Ob6.mo5012l0();
        C0909Nb c0909Nb2 = c1302Tb.f14819e;
        if (c0909Nb2 != null) {
            this.f4423p = c0909Nb2.mo5012l0();
        }
        C0974Ob c0974Ob7 = c1302Tb.f14825k;
        if (c0974Ob7 != null) {
            this.f4429v = c0974Ob7.mo5012l0();
        } else {
            this.f4429v = null;
        }
        C0974Ob c0974Ob8 = c1302Tb.f14826l;
        if (c0974Ob8 != null) {
            this.f4430w = c0974Ob8.mo5012l0();
        } else {
            this.f4430w = null;
        }
    }

    /* renamed from: a */
    public final void m2319a(AbstractC8526ym abstractC8526ym) {
        abstractC8526ym.m36208f(this.f4423p);
        abstractC8526ym.m36208f(this.f4429v);
        abstractC8526ym.m36208f(this.f4430w);
        abstractC8526ym.m36208f(this.f4419l);
        abstractC8526ym.m36208f(this.f4420m);
        abstractC8526ym.m36208f(this.f4421n);
        abstractC8526ym.m36208f(this.f4422o);
        abstractC8526ym.m36208f(this.f4424q);
        abstractC8526ym.m36208f(this.f4425r);
        abstractC8526ym.m36208f(this.f4426s);
        abstractC8526ym.m36208f(this.f4427t);
        abstractC8526ym.m36208f(this.f4428u);
    }

    /* renamed from: b */
    public final void m2320b(InterfaceC8258um interfaceC8258um) {
        AbstractC8458xm abstractC8458xm = this.f4423p;
        if (abstractC8458xm != null) {
            abstractC8458xm.m35837a(interfaceC8258um);
        }
        AbstractC8458xm abstractC8458xm2 = this.f4429v;
        if (abstractC8458xm2 != null) {
            abstractC8458xm2.m35837a(interfaceC8258um);
        }
        AbstractC8458xm abstractC8458xm3 = this.f4430w;
        if (abstractC8458xm3 != null) {
            abstractC8458xm3.m35837a(interfaceC8258um);
        }
        AbstractC8458xm abstractC8458xm4 = this.f4419l;
        if (abstractC8458xm4 != null) {
            abstractC8458xm4.m35837a(interfaceC8258um);
        }
        AbstractC8458xm abstractC8458xm5 = this.f4420m;
        if (abstractC8458xm5 != null) {
            abstractC8458xm5.m35837a(interfaceC8258um);
        }
        AbstractC8458xm abstractC8458xm6 = this.f4421n;
        if (abstractC8458xm6 != null) {
            abstractC8458xm6.m35837a(interfaceC8258um);
        }
        AbstractC8458xm abstractC8458xm7 = this.f4422o;
        if (abstractC8458xm7 != null) {
            abstractC8458xm7.m35837a(interfaceC8258um);
        }
        C13021s90 c13021s90 = this.f4424q;
        if (c13021s90 != null) {
            c13021s90.m35837a(interfaceC8258um);
        }
        C13021s90 c13021s902 = this.f4425r;
        if (c13021s902 != null) {
            c13021s902.m35837a(interfaceC8258um);
        }
        C13021s90 c13021s903 = this.f4426s;
        if (c13021s903 != null) {
            c13021s903.m35837a(interfaceC8258um);
            this.f4426s.m35837a(new Ed2(this, 0));
        }
        C13021s90 c13021s904 = this.f4427t;
        if (c13021s904 != null) {
            c13021s904.m35837a(interfaceC8258um);
            this.f4427t.m35837a(new Ed2(this, 1));
        }
        C13021s90 c13021s905 = this.f4428u;
        if (c13021s905 != null) {
            c13021s905.m35837a(interfaceC8258um);
            this.f4428u.m35837a(new Ed2(this, 2));
        }
    }

    /* renamed from: c */
    public final boolean m2321c(C9076Hw0 c9076Hw0, Object obj) {
        Float valueOf = Float.valueOf(100.0f);
        Float valueOf2 = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (obj == NU0.f10166a) {
            AbstractC8458xm abstractC8458xm = this.f4419l;
            if (abstractC8458xm == null) {
                this.f4419l = new C13929xl2(c9076Hw0, new PointF());
                return true;
            }
            abstractC8458xm.m35840j(c9076Hw0);
            return true;
        }
        if (obj == NU0.f10167b) {
            AbstractC8458xm abstractC8458xm2 = this.f4420m;
            if (abstractC8458xm2 == null) {
                this.f4420m = new C13929xl2(c9076Hw0, new PointF());
                return true;
            }
            abstractC8458xm2.m35840j(c9076Hw0);
            return true;
        }
        if (obj == NU0.f10168c) {
            AbstractC8458xm abstractC8458xm3 = this.f4420m;
            if (abstractC8458xm3 instanceof EY1) {
                EY1 ey1 = (EY1) abstractC8458xm3;
                C9076Hw0 c9076Hw02 = ey1.f3466m;
                ey1.f3466m = c9076Hw0;
                return true;
            }
        }
        if (obj == NU0.f10169d) {
            AbstractC8458xm abstractC8458xm4 = this.f4420m;
            if (abstractC8458xm4 instanceof EY1) {
                EY1 ey12 = (EY1) abstractC8458xm4;
                C9076Hw0 c9076Hw03 = ey12.f3467n;
                ey12.f3467n = c9076Hw0;
                return true;
            }
        }
        if (obj == NU0.f10175j) {
            AbstractC8458xm abstractC8458xm5 = this.f4421n;
            if (abstractC8458xm5 == null) {
                this.f4421n = new C13929xl2(c9076Hw0, new VL1());
                return true;
            }
            abstractC8458xm5.m35840j(c9076Hw0);
            return true;
        }
        if (obj == NU0.f10176k) {
            AbstractC8458xm abstractC8458xm6 = this.f4422o;
            if (abstractC8458xm6 == null) {
                this.f4422o = new C13929xl2(c9076Hw0, valueOf2);
                return true;
            }
            abstractC8458xm6.m35840j(c9076Hw0);
            return true;
        }
        if (obj == 3) {
            AbstractC8458xm abstractC8458xm7 = this.f4423p;
            if (abstractC8458xm7 == null) {
                this.f4423p = new C13929xl2(c9076Hw0, 100);
                return true;
            }
            abstractC8458xm7.m35840j(c9076Hw0);
            return true;
        }
        if (obj == NU0.f10152A) {
            AbstractC8458xm abstractC8458xm8 = this.f4429v;
            if (abstractC8458xm8 == null) {
                this.f4429v = new C13929xl2(c9076Hw0, valueOf);
                return true;
            }
            abstractC8458xm8.m35840j(c9076Hw0);
            return true;
        }
        if (obj == NU0.f10153B) {
            AbstractC8458xm abstractC8458xm9 = this.f4430w;
            if (abstractC8458xm9 == null) {
                this.f4430w = new C13929xl2(c9076Hw0, valueOf);
                return true;
            }
            abstractC8458xm9.m35840j(c9076Hw0);
            return true;
        }
        if (obj == NU0.f10180o) {
            if (this.f4424q == null) {
                this.f4424q = new C13021s90(Collections.singletonList(new RG0(valueOf2)));
            }
            this.f4424q.m35840j(c9076Hw0);
            return true;
        }
        if (obj == NU0.f10181p) {
            if (this.f4425r == null) {
                this.f4425r = new C13021s90(Collections.singletonList(new RG0(valueOf2)));
            }
            this.f4425r.m35840j(c9076Hw0);
            return true;
        }
        if (obj == NU0.f10177l) {
            if (this.f4426s == null) {
                this.f4426s = new C13021s90(Collections.singletonList(new RG0(valueOf2)));
            }
            this.f4426s.m35840j(c9076Hw0);
            return true;
        }
        if (obj == NU0.f10178m) {
            if (this.f4427t == null) {
                this.f4427t = new C13021s90(Collections.singletonList(new RG0(valueOf2)));
            }
            this.f4427t.m35840j(c9076Hw0);
            return true;
        }
        if (obj != NU0.f10179n) {
            return false;
        }
        if (this.f4428u == null) {
            this.f4428u = new C13021s90(Collections.singletonList(new RG0(valueOf2)));
        }
        this.f4428u.m35840j(c9076Hw0);
        return true;
    }

    /* renamed from: d */
    public final void m2322d() {
        for (int i = 0; i < 9; i++) {
            this.f4412e[i] = 0.0f;
        }
    }

    /* renamed from: e */
    public final Matrix m2323e() {
        C13021s90 c13021s90;
        C13021s90 c13021s902;
        PointF pointF;
        VL1 vl1;
        PointF pointF2;
        Matrix matrix = this.f4408a;
        matrix.reset();
        C13021s90 c13021s903 = this.f4426s;
        if ((c13021s903 == null || c13021s903.m34135l() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) && (((c13021s90 = this.f4427t) == null || c13021s90.m34135l() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) && ((c13021s902 = this.f4428u) == null || c13021s902.m34135l() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT))) {
            AbstractC8458xm abstractC8458xm = this.f4420m;
            if (abstractC8458xm != null && (pointF2 = (PointF) abstractC8458xm.mo1903e()) != null) {
                float f = pointF2.x;
                if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || pointF2.y != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    matrix.preTranslate(f, pointF2.y);
                }
            }
            if (!this.f4431x) {
                AbstractC8458xm abstractC8458xm2 = this.f4422o;
                if (abstractC8458xm2 != null) {
                    float floatValue = abstractC8458xm2 instanceof C13929xl2 ? ((Float) abstractC8458xm2.mo1903e()).floatValue() : ((C13021s90) abstractC8458xm2).m34135l();
                    if (floatValue != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        matrix.preRotate(floatValue);
                    }
                }
            } else if (abstractC8458xm != null) {
                float f2 = abstractC8458xm.f60588d;
                PointF pointF3 = (PointF) abstractC8458xm.mo1903e();
                float f3 = pointF3.x;
                float f4 = pointF3.y;
                abstractC8458xm.mo1905i(1.0E-4f + f2);
                PointF pointF4 = (PointF) abstractC8458xm.mo1903e();
                abstractC8458xm.mo1905i(f2);
                matrix.preRotate((float) Math.toDegrees(Math.atan2(pointF4.y - f4, pointF4.x - f3)));
            }
            if (this.f4424q != null) {
                float cos = this.f4425r == null ? 0.0f : (float) Math.cos(Math.toRadians((-r5.m34135l()) + 90.0f));
                float sin = this.f4425r == null ? 1.0f : (float) Math.sin(Math.toRadians((-r7.m34135l()) + 90.0f));
                float tan = (float) Math.tan(Math.toRadians(r1.m34135l()));
                m2322d();
                float[] fArr = this.f4412e;
                fArr[0] = cos;
                fArr[1] = sin;
                float f5 = -sin;
                fArr[3] = f5;
                fArr[4] = cos;
                fArr[8] = 1.0f;
                Matrix matrix2 = this.f4409b;
                matrix2.setValues(fArr);
                m2322d();
                fArr[0] = 1.0f;
                fArr[3] = tan;
                fArr[4] = 1.0f;
                fArr[8] = 1.0f;
                Matrix matrix3 = this.f4410c;
                matrix3.setValues(fArr);
                m2322d();
                fArr[0] = cos;
                fArr[1] = f5;
                fArr[3] = sin;
                fArr[4] = cos;
                fArr[8] = 1.0f;
                Matrix matrix4 = this.f4411d;
                matrix4.setValues(fArr);
                matrix3.preConcat(matrix2);
                matrix4.preConcat(matrix3);
                matrix.preConcat(matrix4);
            }
            AbstractC8458xm abstractC8458xm3 = this.f4421n;
            if (abstractC8458xm3 != null && (vl1 = (VL1) abstractC8458xm3.mo1903e()) != null) {
                float f6 = vl1.f16214a;
                if (f6 != 1.0f || vl1.f16215b != 1.0f) {
                    matrix.preScale(f6, vl1.f16215b);
                }
            }
            AbstractC8458xm abstractC8458xm4 = this.f4419l;
            if (abstractC8458xm4 != null && (pointF = (PointF) abstractC8458xm4.mo1903e()) != null) {
                float f7 = pointF.x;
                if (f7 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || pointF.y != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    matrix.preTranslate(-f7, -pointF.y);
                }
            }
        } else {
            C13021s90 c13021s904 = this.f4426s;
            float m34135l = c13021s904 != null ? c13021s904.m34135l() : 0.0f;
            C13021s90 c13021s905 = this.f4427t;
            float m34135l2 = c13021s905 != null ? c13021s905.m34135l() : 0.0f;
            C13021s90 c13021s906 = this.f4428u;
            float m34135l3 = c13021s906 != null ? c13021s906.m34135l() : 0.0f;
            if (this.f4418k || m34135l != this.f4413f || m34135l2 != this.f4414g || m34135l3 != this.f4415h) {
                this.f4413f = m34135l;
                this.f4414g = m34135l2;
                this.f4415h = m34135l3;
                if (m34135l != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    this.f4416i = (float) Math.cos(Math.toRadians(m34135l));
                } else {
                    this.f4416i = 1.0f;
                }
                if (m34135l2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    this.f4417j = (float) Math.cos(Math.toRadians(m34135l2));
                } else {
                    this.f4417j = 1.0f;
                }
                this.f4418k = false;
            }
            AbstractC8458xm abstractC8458xm5 = this.f4419l;
            PointF pointF5 = abstractC8458xm5 == null ? null : (PointF) abstractC8458xm5.mo1903e();
            AbstractC8458xm abstractC8458xm6 = this.f4420m;
            PointF pointF6 = abstractC8458xm6 == null ? null : (PointF) abstractC8458xm6.mo1903e();
            AbstractC8458xm abstractC8458xm7 = this.f4421n;
            VL1 vl12 = abstractC8458xm7 != null ? (VL1) abstractC8458xm7.mo1903e() : null;
            float f8 = vl12 != null ? vl12.f16214a : 1.0f;
            float f9 = vl12 != null ? vl12.f16215b : 1.0f;
            float f10 = this.f4416i;
            float f11 = this.f4417j;
            matrix.reset();
            if (pointF6 != null) {
                float f12 = pointF6.x;
                if (f12 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || pointF6.y != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    matrix.preTranslate(f12, pointF6.y);
                }
            }
            if (m34135l3 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                matrix.preRotate(m34135l3);
            }
            if (m34135l2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                matrix.preScale(f11, 1.0f);
            }
            if (m34135l != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                matrix.preScale(1.0f, f10);
            }
            if (f8 != 1.0f || f9 != 1.0f) {
                matrix.preScale(f8, f9);
            }
            if (pointF5 != null) {
                float f13 = pointF5.x;
                if (f13 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || pointF5.y != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    matrix.preTranslate(-f13, -pointF5.y);
                    return matrix;
                }
            }
        }
        return matrix;
    }

    /* renamed from: f */
    public final Matrix m2324f(float f) {
        AbstractC8458xm abstractC8458xm = this.f4420m;
        PointF pointF = abstractC8458xm == null ? null : (PointF) abstractC8458xm.mo1903e();
        AbstractC8458xm abstractC8458xm2 = this.f4421n;
        VL1 vl1 = abstractC8458xm2 == null ? null : (VL1) abstractC8458xm2.mo1903e();
        AbstractC8458xm abstractC8458xm3 = this.f4419l;
        PointF pointF2 = abstractC8458xm3 != null ? (PointF) abstractC8458xm3.mo1903e() : null;
        Matrix matrix = this.f4408a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f, pointF.y * f);
        }
        C13021s90 c13021s90 = this.f4426s;
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float m34135l = c13021s90 != null ? c13021s90.m34135l() * f : 0.0f;
        C13021s90 c13021s902 = this.f4427t;
        float m34135l2 = c13021s902 != null ? c13021s902.m34135l() * f : 0.0f;
        C13021s90 c13021s903 = this.f4428u;
        float m34135l3 = c13021s903 != null ? c13021s903.m34135l() * f : 0.0f;
        if (m34135l == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && m34135l2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && m34135l3 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            AbstractC8458xm abstractC8458xm4 = this.f4422o;
            if (abstractC8458xm4 != null) {
                float floatValue = ((Float) abstractC8458xm4.mo1903e()).floatValue() * f;
                float f3 = pointF2 == null ? 0.0f : pointF2.x;
                if (pointF2 != null) {
                    f2 = pointF2.y;
                }
                matrix.preRotate(floatValue, f3, f2);
            }
        } else {
            float cos = m34135l != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? (float) Math.cos(Math.toRadians(m34135l)) : 1.0f;
            float cos2 = m34135l2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? (float) Math.cos(Math.toRadians(m34135l2)) : 1.0f;
            if (m34135l3 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                float f4 = pointF2 == null ? 0.0f : pointF2.x;
                if (pointF2 != null) {
                    f2 = pointF2.y;
                }
                matrix.preRotate(m34135l3, f4, f2);
            }
            if (m34135l2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                matrix.preScale(cos2, 1.0f);
            }
            if (m34135l != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                matrix.preScale(1.0f, cos);
            }
        }
        if (vl1 != null) {
            double d = f;
            matrix.preScale((float) Math.pow(vl1.f16214a, d), (float) Math.pow(vl1.f16215b, d));
        }
        return matrix;
    }
}
