package p000;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: iq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11495iq1 implements InterfaceC12298nm1, InterfaceC8258um, ZF0 {

    /* renamed from: e */
    public final String f49580e;

    /* renamed from: f */
    public final IU0 f49581f;

    /* renamed from: g */
    public final int f49582g;

    /* renamed from: h */
    public final boolean f49583h;

    /* renamed from: i */
    public final boolean f49584i;

    /* renamed from: j */
    public final C13021s90 f49585j;

    /* renamed from: k */
    public final AbstractC8458xm f49586k;

    /* renamed from: l */
    public final C13021s90 f49587l;

    /* renamed from: m */
    public final C13021s90 f49588m;

    /* renamed from: n */
    public final C13021s90 f49589n;

    /* renamed from: o */
    public final C13021s90 f49590o;

    /* renamed from: p */
    public final C13021s90 f49591p;

    /* renamed from: r */
    public boolean f49593r;

    /* renamed from: a */
    public final Path f49576a = new Path();

    /* renamed from: b */
    public final Path f49577b = new Path();

    /* renamed from: c */
    public final PathMeasure f49578c = new PathMeasure();

    /* renamed from: d */
    public final float[] f49579d = new float[2];

    /* renamed from: q */
    public final C1473WC f49592q = new C1473WC(0);

    public C11495iq1(IU0 iu0, AbstractC8526ym abstractC8526ym, C11658jq1 c11658jq1) {
        this.f49581f = iu0;
        this.f49580e = c11658jq1.f50392a;
        int i = c11658jq1.f50393b;
        this.f49582g = i;
        this.f49583h = c11658jq1.f50401j;
        this.f49584i = c11658jq1.f50402k;
        C13021s90 mo5012l0 = c11658jq1.f50394c.mo5012l0();
        this.f49585j = mo5012l0;
        AbstractC8458xm mo5012l02 = c11658jq1.f50395d.mo5012l0();
        this.f49586k = mo5012l02;
        C13021s90 mo5012l03 = c11658jq1.f50396e.mo5012l0();
        this.f49587l = mo5012l03;
        C13021s90 mo5012l04 = c11658jq1.f50398g.mo5012l0();
        this.f49589n = mo5012l04;
        C13021s90 mo5012l05 = c11658jq1.f50400i.mo5012l0();
        this.f49591p = mo5012l05;
        if (i == 1) {
            this.f49588m = c11658jq1.f50397f.mo5012l0();
            this.f49590o = c11658jq1.f50399h.mo5012l0();
        } else {
            this.f49588m = null;
            this.f49590o = null;
        }
        abstractC8526ym.m36208f(mo5012l0);
        abstractC8526ym.m36208f(mo5012l02);
        abstractC8526ym.m36208f(mo5012l03);
        abstractC8526ym.m36208f(mo5012l04);
        abstractC8526ym.m36208f(mo5012l05);
        if (i == 1) {
            abstractC8526ym.m36208f(this.f49588m);
            abstractC8526ym.m36208f(this.f49590o);
        }
        mo5012l0.m35837a(this);
        mo5012l02.m35837a(this);
        mo5012l03.m35837a(this);
        mo5012l04.m35837a(this);
        mo5012l05.m35837a(this);
        if (i == 1) {
            this.f49588m.m35837a(this);
            this.f49590o.m35837a(this);
        }
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        this.f49593r = false;
        this.f49581f.invalidateSelf();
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
                    this.f49592q.f16786a.add(se2);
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
        boolean z;
        float f;
        double d;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i;
        double d2;
        boolean z2 = this.f49593r;
        Path path = this.f49576a;
        if (z2) {
            return path;
        }
        path.reset();
        if (this.f49583h) {
            this.f49593r = true;
            return path;
        }
        int m4582A = AbstractC0804Lz.m4582A(this.f49582g);
        AbstractC8458xm abstractC8458xm = this.f49586k;
        C13021s90 c13021s90 = this.f49589n;
        C13021s90 c13021s902 = this.f49591p;
        double d3 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        C13021s90 c13021s903 = this.f49587l;
        C13021s90 c13021s904 = this.f49585j;
        if (m4582A == 0) {
            z = true;
            float floatValue = ((Float) c13021s904.mo1903e()).floatValue();
            if (c13021s903 != null) {
                d3 = ((Float) c13021s903.mo1903e()).floatValue();
            }
            double radians = Math.toRadians(d3 - 90.0d);
            double d4 = floatValue;
            float f7 = (float) (6.283185307179586d / d4);
            if (this.f49584i) {
                f7 *= -1.0f;
            }
            float f8 = f7;
            float f9 = f8 / 2.0f;
            float f10 = floatValue - ((int) floatValue);
            if (f10 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f = 2.0f;
                radians += (1.0f - f10) * f9;
            } else {
                f = 2.0f;
            }
            float floatValue2 = ((Float) c13021s90.mo1903e()).floatValue();
            float floatValue3 = ((Float) this.f49588m.mo1903e()).floatValue();
            C13021s90 c13021s905 = this.f49590o;
            float floatValue4 = c13021s905 != null ? ((Float) c13021s905.mo1903e()).floatValue() / 100.0f : 0.0f;
            float floatValue5 = c13021s902 != null ? ((Float) c13021s902.mo1903e()).floatValue() / 100.0f : 0.0f;
            if (f10 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                float m4586c = AbstractC0804Lz.m4586c(floatValue2, floatValue3, f10, floatValue3);
                double d5 = m4586c;
                f4 = m4586c;
                float cos = (float) (Math.cos(radians) * d5);
                float sin = (float) (Math.sin(radians) * d5);
                path.moveTo(cos, sin);
                d = radians + ((f8 * f10) / f);
                f2 = cos;
                f3 = sin;
            } else {
                double d6 = floatValue2;
                float cos2 = (float) (Math.cos(radians) * d6);
                float sin2 = (float) (Math.sin(radians) * d6);
                path.moveTo(cos2, sin2);
                d = radians + f9;
                f2 = cos2;
                f3 = sin2;
                f4 = 0.0f;
            }
            double ceil = Math.ceil(d4) * 2.0d;
            double d7 = d;
            int i2 = 0;
            boolean z3 = false;
            while (true) {
                double d8 = i2;
                if (d8 >= ceil) {
                    break;
                }
                float f11 = z3 ? floatValue2 : floatValue3;
                float f12 = (f4 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || d8 != ceil - 2.0d) ? f9 : (f8 * f10) / f;
                if (f4 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && d8 == ceil - 1.0d) {
                    f11 = f4;
                }
                double d9 = f11;
                float cos3 = (float) (Math.cos(d7) * d9);
                float sin3 = (float) (Math.sin(d7) * d9);
                if (floatValue4 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && floatValue5 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    path.lineTo(cos3, sin3);
                    f5 = f10;
                    f6 = cos3;
                } else {
                    f5 = f10;
                    Path path2 = path;
                    double atan2 = (float) (Math.atan2(f3, f2) - 1.5707963267948966d);
                    float cos4 = (float) Math.cos(atan2);
                    float sin4 = (float) Math.sin(atan2);
                    float f13 = f2;
                    float f14 = f3;
                    double atan22 = (float) (Math.atan2(sin3, cos3) - 1.5707963267948966d);
                    float cos5 = (float) Math.cos(atan22);
                    float sin5 = (float) Math.sin(atan22);
                    float f15 = z3 ? floatValue4 : floatValue5;
                    float f16 = z3 ? floatValue5 : floatValue4;
                    float f17 = (z3 ? floatValue3 : floatValue2) * f15 * 0.47829f;
                    float f18 = cos4 * f17;
                    float f19 = f17 * sin4;
                    float f20 = (z3 ? floatValue2 : floatValue3) * f16 * 0.47829f;
                    float f21 = cos5 * f20;
                    float f22 = f20 * sin5;
                    if (f10 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        if (i2 == 0) {
                            f18 *= f5;
                            f19 *= f5;
                        } else if (d8 == ceil - 1.0d) {
                            f21 *= f5;
                            f22 *= f5;
                        }
                    }
                    f6 = cos3;
                    path = path2;
                    path.cubicTo(f13 - f18, f14 - f19, f21 + cos3, sin3 + f22, f6, sin3);
                }
                d7 += f12;
                z3 = !z3;
                i2++;
                f2 = f6;
                f3 = sin3;
                f10 = f5;
                f = 2.0f;
            }
            PointF pointF = (PointF) abstractC8458xm.mo1903e();
            path.offset(pointF.x, pointF.y);
            path.close();
        } else if (m4582A != 1) {
            z = true;
        } else {
            int floor = (int) Math.floor(((Float) c13021s904.mo1903e()).floatValue());
            if (c13021s903 != null) {
                d3 = ((Float) c13021s903.mo1903e()).floatValue();
            }
            double radians2 = Math.toRadians(d3 - 90.0d);
            double d10 = floor;
            float floatValue6 = ((Float) c13021s902.mo1903e()).floatValue() / 100.0f;
            float floatValue7 = ((Float) c13021s90.mo1903e()).floatValue();
            double d11 = floatValue7;
            z = true;
            float cos6 = (float) (Math.cos(radians2) * d11);
            float sin6 = (float) (Math.sin(radians2) * d11);
            path.moveTo(cos6, sin6);
            double d12 = (float) (6.283185307179586d / d10);
            double ceil2 = Math.ceil(d10);
            double d13 = radians2 + d12;
            int i3 = 0;
            while (true) {
                double d14 = i3;
                if (d14 >= ceil2) {
                    break;
                }
                double d15 = ceil2;
                float cos7 = (float) (Math.cos(d13) * d11);
                float sin7 = (float) (Math.sin(d13) * d11);
                if (floatValue6 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    i = i3;
                    Path path3 = path;
                    d2 = d11;
                    double atan23 = (float) (Math.atan2(sin6, cos6) - 1.5707963267948966d);
                    float cos8 = (float) Math.cos(atan23);
                    float sin8 = (float) Math.sin(atan23);
                    double atan24 = (float) (Math.atan2(sin7, cos7) - 1.5707963267948966d);
                    float f23 = floatValue7 * floatValue6 * 0.25f;
                    float f24 = f23 * cos8;
                    float f25 = f23 * sin8;
                    float cos9 = ((float) Math.cos(atan24)) * f23;
                    float sin9 = f23 * ((float) Math.sin(atan24));
                    if (d14 == d15 - 1.0d) {
                        Path path4 = this.f49577b;
                        path4.reset();
                        path4.moveTo(cos6, sin6);
                        float f26 = cos6 - f24;
                        float f27 = sin6 - f25;
                        float f28 = cos7 + cos9;
                        float f29 = sin7 + sin9;
                        path4.cubicTo(f26, f27, f28, f29, cos7, sin7);
                        PathMeasure pathMeasure = this.f49578c;
                        pathMeasure.setPath(path4, false);
                        float length = pathMeasure.getLength() * 0.9999f;
                        float[] fArr = this.f49579d;
                        pathMeasure.getPosTan(length, fArr, null);
                        path = path3;
                        path.cubicTo(f26, f27, f28, f29, fArr[0], fArr[1]);
                        cos6 = cos7;
                        sin6 = sin7;
                    } else {
                        float f30 = sin7 + sin9;
                        path = path3;
                        sin6 = sin7;
                        path.cubicTo(cos6 - f24, sin6 - f25, cos7 + cos9, f30, cos7, sin6);
                        cos6 = cos7;
                    }
                } else {
                    i = i3;
                    d2 = d11;
                    cos6 = cos7;
                    sin6 = sin7;
                    if (d14 == d15 - 1.0d) {
                        i3 = i + 1;
                        ceil2 = d15;
                        d11 = d2;
                    } else {
                        path.lineTo(cos6, sin6);
                    }
                }
                d13 += d12;
                i3 = i + 1;
                ceil2 = d15;
                d11 = d2;
            }
            PointF pointF2 = (PointF) abstractC8458xm.mo1903e();
            path.offset(pointF2.x, pointF2.y);
            path.close();
        }
        path.close();
        this.f49592q.m7868a(path);
        this.f49593r = z;
        return path;
    }

    @Override // p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        C13021s90 c13021s90;
        C13021s90 c13021s902;
        if (obj == NU0.f10186u) {
            this.f49585j.m35840j(c9076Hw0);
            return;
        }
        if (obj == NU0.f10187v) {
            this.f49587l.m35840j(c9076Hw0);
            return;
        }
        if (obj == NU0.f10174i) {
            this.f49586k.m35840j(c9076Hw0);
            return;
        }
        if (obj == NU0.f10188w && (c13021s902 = this.f49588m) != null) {
            c13021s902.m35840j(c9076Hw0);
            return;
        }
        if (obj == NU0.f10189x) {
            this.f49589n.m35840j(c9076Hw0);
            return;
        }
        if (obj == NU0.f10190y && (c13021s90 = this.f49590o) != null) {
            c13021s90.m35840j(c9076Hw0);
        } else if (obj == NU0.f10191z) {
            this.f49591p.m35840j(c9076Hw0);
        }
    }

    @Override // p000.InterfaceC0278EE
    public final String getName() {
        return this.f49580e;
    }
}
