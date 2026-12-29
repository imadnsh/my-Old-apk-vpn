package p000;

import android.graphics.Paint;
import android.graphics.Shader;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: vu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8333vu implements InterfaceC0562IW {

    /* renamed from: a */
    public final C8266uu f59385a;

    /* renamed from: b */
    public final C0495HS f59386b;

    /* renamed from: c */
    public C1760aa f59387c;

    /* renamed from: d */
    public C1760aa f59388d;

    public C8333vu() {
        C6432dR c6432dR = AbstractC13263th0.f57916b;
        EnumC10270bJ0 enumC10270bJ0 = EnumC10270bJ0.f21742a;
        C8266uu c8266uu = new C8266uu();
        c8266uu.f58705a = c6432dR;
        c8266uu.f58706b = enumC10270bJ0;
        c8266uu.f58707c = C12176n00.f52858a;
        c8266uu.f58708d = 0L;
        this.f59385a = c8266uu;
        C0495HS c0495hs = new C0495HS();
        c0495hs.f5795c = this;
        c0495hs.f5793a = new Q71(c0495hs);
        this.f59386b = c0495hs;
    }

    /* renamed from: a */
    public static InterfaceC10991fl1 m35239a(C8333vu c8333vu, long j, AbstractC0626JW abstractC0626JW, float f, int i) {
        InterfaceC10991fl1 m35242j = c8333vu.m35242j(abstractC0626JW);
        if (f != 1.0f) {
            j = C8604zz.m36408b(C8604zz.m36410d(j) * f, j);
        }
        C1760aa c1760aa = (C1760aa) m35242j;
        if (!C8604zz.m36409c(AbstractC14007yB2.m36028e(((Paint) c1760aa.f20129b).getColor()), j)) {
            c1760aa.m9293g(j);
        }
        if (((Shader) c1760aa.f20130c) != null) {
            c1760aa.m9296j(null);
        }
        if (!AbstractC10379bz0.m10859k((AbstractC0262Dz) c1760aa.f20131d, null)) {
            c1760aa.m9294h(null);
        }
        if (c1760aa.f20128a != i) {
            c1760aa.m9292f(i);
        }
        if (((Paint) c1760aa.f20129b).isFilterBitmap()) {
            return m35242j;
        }
        c1760aa.m9295i(1);
        return m35242j;
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: H */
    public final void mo3587H(AbstractC1191Rq abstractC1191Rq, float f, long j, AbstractC0626JW abstractC0626JW) {
        this.f59385a.f58707c.mo28756i(j, m35240c(abstractC1191Rq, abstractC0626JW, 1.0f, null, 3, 1), f);
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: S */
    public final void mo3588S(float f, int i, long j, long j2) {
        this.f59385a.f58707c.mo28756i(j2, m35239a(this, j, G70.f4784a, 1.0f, i), f);
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: U */
    public final void mo3589U(AbstractC1191Rq abstractC1191Rq, float f, float f2, long j, long j2, AbstractC0626JW abstractC0626JW) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        this.f59385a.f58707c.mo28751d(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2), f, f2, true, m35240c(abstractC1191Rq, abstractC0626JW, 1.0f, null, 3, 1));
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: Z */
    public final void mo3590Z(InterfaceC9928Xq0 interfaceC9928Xq0, long j, long j2, long j3, float f, AbstractC0262Dz abstractC0262Dz, int i) {
        this.f59385a.f58707c.mo28750c(interfaceC9928Xq0, j, j2, j3, m35240c(null, G70.f4784a, f, abstractC0262Dz, 3, i));
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: a0 */
    public final void mo3591a0(InterfaceC11809km1 interfaceC11809km1, AbstractC1191Rq abstractC1191Rq, float f, AbstractC0626JW abstractC0626JW, int i) {
        this.f59385a.f58707c.mo28760m(interfaceC11809km1, m35240c(abstractC1191Rq, abstractC0626JW, f, null, i, 1));
    }

    /* renamed from: c */
    public final InterfaceC10991fl1 m35240c(AbstractC1191Rq abstractC1191Rq, AbstractC0626JW abstractC0626JW, float f, AbstractC0262Dz abstractC0262Dz, int i, int i2) {
        InterfaceC10991fl1 m35242j = m35242j(abstractC0626JW);
        if (abstractC1191Rq != null) {
            abstractC1191Rq.mo36417applyToPq9zytI(mo3592b(), m35242j, f);
        } else {
            C1760aa c1760aa = (C1760aa) m35242j;
            if (((Shader) c1760aa.f20130c) != null) {
                c1760aa.m9296j(null);
            }
            long m36028e = AbstractC14007yB2.m36028e(((Paint) c1760aa.f20129b).getColor());
            long j = C8604zz.f62149b;
            if (!C8604zz.m36409c(m36028e, j)) {
                c1760aa.m9293g(j);
            }
            if (((Paint) c1760aa.f20129b).getAlpha() / 255.0f != f) {
                c1760aa.m9291e(f);
            }
        }
        C1760aa c1760aa2 = (C1760aa) m35242j;
        if (!AbstractC10379bz0.m10859k((AbstractC0262Dz) c1760aa2.f20131d, abstractC0262Dz)) {
            c1760aa2.m9294h(abstractC0262Dz);
        }
        if (c1760aa2.f20128a != i) {
            c1760aa2.m9292f(i);
        }
        if (((Paint) c1760aa2.f20129b).isFilterBitmap() == i2) {
            return m35242j;
        }
        c1760aa2.m9295i(i2);
        return m35242j;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return this.f59385a.f58705a.mo498d0();
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: e0 */
    public final void mo3593e0(long j, long j2, long j3, long j4) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.f59385a.f58707c.mo28759l(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), m35239a(this, j, G70.f4784a, 1.0f, 3));
    }

    /* renamed from: f */
    public final void m35241f(InterfaceC9928Xq0 interfaceC9928Xq0, C1054Po c1054Po) {
        this.f59385a.f58707c.mo28754g(interfaceC9928Xq0, m35240c(null, G70.f4784a, 1.0f, c1054Po, 3, 1));
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return this.f59385a.f58705a.getDensity();
    }

    @Override // p000.InterfaceC0562IW
    public final EnumC10270bJ0 getLayoutDirection() {
        return this.f59385a.f58706b;
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: h0 */
    public final C0495HS mo3594h0() {
        return this.f59386b;
    }

    /* renamed from: j */
    public final InterfaceC10991fl1 m35242j(AbstractC0626JW abstractC0626JW) {
        if (AbstractC10379bz0.m10859k(abstractC0626JW, G70.f4784a)) {
            C1760aa c1760aa = this.f59387c;
            if (c1760aa != null) {
                return c1760aa;
            }
            C1760aa m2933e = H02.m2933e();
            m2933e.m9300n(0);
            this.f59387c = m2933e;
            return m2933e;
        }
        if (!(abstractC0626JW instanceof F12)) {
            throw new NoWhenBranchMatchedException();
        }
        C1760aa c1760aa2 = this.f59388d;
        if (c1760aa2 == null) {
            c1760aa2 = H02.m2933e();
            c1760aa2.m9300n(1);
            this.f59388d = c1760aa2;
        }
        Paint paint = (Paint) c1760aa2.f20129b;
        float strokeWidth = paint.getStrokeWidth();
        F12 f12 = (F12) abstractC0626JW;
        float f = f12.f3919a;
        if (strokeWidth != f) {
            c1760aa2.m9299m(f);
        }
        int m9289c = c1760aa2.m9289c();
        int i = f12.f3921c;
        if (m9289c != i) {
            c1760aa2.m9297k(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = f12.f3920b;
        if (strokeMiter != f2) {
            ((Paint) c1760aa2.f20129b).setStrokeMiter(f2);
        }
        int m9290d = c1760aa2.m9290d();
        int i2 = f12.f3922d;
        if (m9290d == i2) {
            return c1760aa2;
        }
        c1760aa2.m9298l(i2);
        return c1760aa2;
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: p */
    public final void mo3596p(long j, long j2, long j3, float f, int i) {
        InterfaceC8202tu interfaceC8202tu = this.f59385a.f58707c;
        C1760aa c1760aa = this.f59388d;
        if (c1760aa == null) {
            c1760aa = H02.m2933e();
            c1760aa.m9300n(1);
            this.f59388d = c1760aa;
        }
        Paint paint = (Paint) c1760aa.f20129b;
        if (!C8604zz.m36409c(AbstractC14007yB2.m36028e(paint.getColor()), j)) {
            c1760aa.m9293g(j);
        }
        if (((Shader) c1760aa.f20130c) != null) {
            c1760aa.m9296j(null);
        }
        if (!AbstractC10379bz0.m10859k((AbstractC0262Dz) c1760aa.f20131d, null)) {
            c1760aa.m9294h(null);
        }
        if (c1760aa.f20128a != i) {
            c1760aa.m9292f(i);
        }
        if (paint.getStrokeWidth() != f) {
            c1760aa.m9299m(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            ((Paint) c1760aa.f20129b).setStrokeMiter(4.0f);
        }
        if (c1760aa.m9289c() != 0) {
            c1760aa.m9297k(0);
        }
        if (c1760aa.m9290d() != 0) {
            c1760aa.m9298l(0);
        }
        if (!paint.isFilterBitmap()) {
            c1760aa.m9295i(1);
        }
        interfaceC8202tu.mo28758k(j2, j3, c1760aa);
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: p0 */
    public final void mo3597p0(long j, long j2, long j3, float f, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.f59385a.f58707c.mo28766t(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i3), m35239a(this, j, G70.f4784a, f, i));
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: r */
    public final void mo3598r(InterfaceC11809km1 interfaceC11809km1, long j, AbstractC0626JW abstractC0626JW) {
        this.f59385a.f58707c.mo28760m(interfaceC11809km1, m35239a(this, j, abstractC0626JW, 1.0f, 3));
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: s */
    public final void mo3599s(long j, float f, float f2, boolean z, long j2, long j3, AbstractC0626JW abstractC0626JW) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.f59385a.f58707c.mo28751d(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), f, f2, z, m35239a(this, j, abstractC0626JW, 1.0f, 3));
    }
}
