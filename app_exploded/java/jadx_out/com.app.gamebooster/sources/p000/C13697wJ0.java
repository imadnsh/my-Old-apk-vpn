package p000;

import androidx.compose.p003ui.node.LayoutNode;

/* renamed from: wJ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13697wJ0 implements InterfaceC0562IW, InterfaceC0683KE {

    /* renamed from: a */
    public final C8333vu f59631a = new C8333vu();

    /* renamed from: b */
    public InterfaceC0499HW f59632b;

    @Override // p000.InterfaceC2015cR
    /* renamed from: G */
    public final int mo1649G(float f) {
        return this.f59631a.mo1649G(f);
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: H */
    public final void mo3587H(AbstractC1191Rq abstractC1191Rq, float f, long j, AbstractC0626JW abstractC0626JW) {
        this.f59631a.mo3587H(abstractC1191Rq, f, j, abstractC0626JW);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: I */
    public final float mo1650I(long j) {
        return this.f59631a.mo1650I(j);
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: S */
    public final void mo3588S(float f, int i, long j, long j2) {
        this.f59631a.mo3588S(f, i, j, j2);
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: U */
    public final void mo3589U(AbstractC1191Rq abstractC1191Rq, float f, float f2, long j, long j2, AbstractC0626JW abstractC0626JW) {
        this.f59631a.mo3589U(abstractC1191Rq, f, f2, j, j2, abstractC0626JW);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: X */
    public final float mo1651X(int i) {
        return this.f59631a.mo1651X(i);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: Y */
    public final float mo1652Y(float f) {
        return f / this.f59631a.getDensity();
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: Z */
    public final void mo3590Z(InterfaceC9928Xq0 interfaceC9928Xq0, long j, long j2, long j3, float f, AbstractC0262Dz abstractC0262Dz, int i) {
        this.f59631a.mo3590Z(interfaceC9928Xq0, j, j2, j3, f, abstractC0262Dz, i);
    }

    /* renamed from: a */
    public final void m35344a() {
        C8333vu c8333vu = this.f59631a;
        InterfaceC8202tu m3155B = c8333vu.f59386b.m3155B();
        InterfaceC0499HW interfaceC0499HW = this.f59632b;
        if (interfaceC0499HW == null) {
            throw AbstractC0804Lz.m4600q("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        AbstractC11039g11 child$ui = interfaceC0499HW.getNode().getChild$ui();
        if (child$ui != null && (child$ui.getAggregateChildKindSet$ui() & 4) != 0) {
            while (child$ui != null && (child$ui.getKindSet$ui() & 2) == 0) {
                if ((child$ui.getKindSet$ui() & 4) != 0) {
                    break;
                } else {
                    child$ui = child$ui.getChild$ui();
                }
            }
        }
        child$ui = null;
        if (child$ui == null) {
            AbstractC11715k91 m3492q0 = IK1.m3492q0(interfaceC0499HW, 4);
            if (m3492q0.mo1420U0() == interfaceC0499HW.getNode()) {
                m3492q0 = m3492q0.f50654p;
                AbstractC10379bz0.m10862n(m3492q0);
            }
            m3492q0.mo1422j1(m3155B, (C12940ri0) c8333vu.f59386b.f5794b);
            return;
        }
        X31 x31 = null;
        while (child$ui != null) {
            if (child$ui instanceof InterfaceC0499HW) {
                InterfaceC0499HW interfaceC0499HW2 = (InterfaceC0499HW) child$ui;
                C12940ri0 c12940ri0 = (C12940ri0) c8333vu.f59386b.f5794b;
                AbstractC11715k91 m3492q02 = IK1.m3492q0(interfaceC0499HW2, 4);
                long m2931c0 = H02.m2931c0(m3492q02.f44411c);
                LayoutNode layoutNode = m3492q02.f50653o;
                layoutNode.getClass();
                AbstractC13860xJ0.m35710a(layoutNode).getSharedDrawScope().m35345c(m3155B, m2931c0, m3492q02, interfaceC0499HW2, c12940ri0);
            } else if ((child$ui.getKindSet$ui() & 4) != 0 && (child$ui instanceof AbstractC0766LQ)) {
                int i = 0;
                for (AbstractC11039g11 abstractC11039g11 = ((AbstractC0766LQ) child$ui).f8682b; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getChild$ui()) {
                    if ((abstractC11039g11.getKindSet$ui() & 4) != 0) {
                        i++;
                        if (i == 1) {
                            child$ui = abstractC11039g11;
                        } else {
                            if (x31 == null) {
                                x31 = new X31(new AbstractC11039g11[16]);
                            }
                            if (child$ui != null) {
                                x31.m8107b(child$ui);
                                child$ui = null;
                            }
                            x31.m8107b(abstractC11039g11);
                        }
                    }
                }
                if (i == 1) {
                }
            }
            child$ui = IK1.m3465M(x31);
        }
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: a0 */
    public final void mo3591a0(InterfaceC11809km1 interfaceC11809km1, AbstractC1191Rq abstractC1191Rq, float f, AbstractC0626JW abstractC0626JW, int i) {
        this.f59631a.mo3591a0(interfaceC11809km1, abstractC1191Rq, f, abstractC0626JW, i);
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: b */
    public final long mo3592b() {
        return this.f59631a.mo3592b();
    }

    /* renamed from: c */
    public final void m35345c(InterfaceC8202tu interfaceC8202tu, long j, AbstractC11715k91 abstractC11715k91, InterfaceC0499HW interfaceC0499HW, C12940ri0 c12940ri0) {
        InterfaceC0499HW interfaceC0499HW2 = this.f59632b;
        this.f59632b = interfaceC0499HW;
        EnumC10270bJ0 enumC10270bJ0 = abstractC11715k91.f50653o.f20645A;
        C8333vu c8333vu = this.f59631a;
        C0495HS c0495hs = c8333vu.f59386b;
        C8266uu c8266uu = ((C8333vu) c0495hs.f5795c).f59385a;
        InterfaceC2015cR interfaceC2015cR = c8266uu.f58705a;
        EnumC10270bJ0 enumC10270bJ02 = c8266uu.f58706b;
        InterfaceC8202tu m3155B = c0495hs.m3155B();
        C0495HS c0495hs2 = c8333vu.f59386b;
        long m3158G = c0495hs2.m3158G();
        C12940ri0 c12940ri02 = (C12940ri0) c0495hs2.f5794b;
        c0495hs2.m3170T(abstractC11715k91);
        c0495hs2.m3171U(enumC10270bJ0);
        c0495hs2.m3169S(interfaceC8202tu);
        c0495hs2.m3172V(j);
        c0495hs2.f5794b = c12940ri0;
        interfaceC8202tu.mo28761n();
        try {
            interfaceC0499HW.draw(this);
            interfaceC8202tu.mo28755h();
            c0495hs2.m3170T(interfaceC2015cR);
            c0495hs2.m3171U(enumC10270bJ02);
            c0495hs2.m3169S(m3155B);
            c0495hs2.m3172V(m3158G);
            c0495hs2.f5794b = c12940ri02;
            this.f59632b = interfaceC0499HW2;
        } catch (Throwable th) {
            interfaceC8202tu.mo28755h();
            c0495hs2.m3170T(interfaceC2015cR);
            c0495hs2.m3171U(enumC10270bJ02);
            c0495hs2.m3169S(m3155B);
            c0495hs2.m3172V(m3158G);
            c0495hs2.f5794b = c12940ri02;
            throw th;
        }
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return this.f59631a.mo498d0();
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: e0 */
    public final void mo3593e0(long j, long j2, long j3, long j4) {
        this.f59631a.mo3593e0(j, j2, j3, j4);
    }

    /* renamed from: f */
    public final void m35346f(AbstractC1191Rq abstractC1191Rq, long j, long j2, float f, AbstractC0626JW abstractC0626JW) {
        C8333vu c8333vu = this.f59631a;
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        c8333vu.f59385a.f58707c.mo28766t(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat(i2) + Float.intBitsToFloat((int) (j2 & 4294967295L)), c8333vu.m35240c(abstractC1191Rq, abstractC0626JW, f, null, 3, 1));
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: f0 */
    public final float mo1656f0(float f) {
        return this.f59631a.getDensity() * f;
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return this.f59631a.getDensity();
    }

    @Override // p000.InterfaceC0562IW
    public final EnumC10270bJ0 getLayoutDirection() {
        return this.f59631a.f59385a.f58706b;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: h */
    public final long mo1657h(float f) {
        return this.f59631a.mo1657h(f);
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: h0 */
    public final C0495HS mo3594h0() {
        return this.f59631a.f59386b;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: i */
    public final long mo1658i(long j) {
        return this.f59631a.mo1658i(j);
    }

    /* renamed from: j */
    public final void m35347j(AbstractC1191Rq abstractC1191Rq, long j, long j2, long j3, float f, AbstractC0626JW abstractC0626JW) {
        C8333vu c8333vu = this.f59631a;
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        c8333vu.f59385a.f58707c.mo28759l(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), c8333vu.m35240c(abstractC1191Rq, abstractC0626JW, f, null, 3, 1));
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: k0 */
    public final long mo3595k0() {
        return this.f59631a.mo3595k0();
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: m0 */
    public final long mo1660m0(long j) {
        return this.f59631a.mo1660m0(j);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: n */
    public final float mo1661n(long j) {
        return this.f59631a.mo1661n(j);
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: p */
    public final void mo3596p(long j, long j2, long j3, float f, int i) {
        this.f59631a.mo3596p(j, j2, j3, f, i);
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: p0 */
    public final void mo3597p0(long j, long j2, long j3, float f, int i) {
        this.f59631a.mo3597p0(j, j2, j3, f, i);
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: r */
    public final void mo3598r(InterfaceC11809km1 interfaceC11809km1, long j, AbstractC0626JW abstractC0626JW) {
        this.f59631a.mo3598r(interfaceC11809km1, j, abstractC0626JW);
    }

    @Override // p000.InterfaceC0562IW
    /* renamed from: s */
    public final void mo3599s(long j, float f, float f2, boolean z, long j2, long j3, AbstractC0626JW abstractC0626JW) {
        this.f59631a.mo3599s(j, f, f2, z, j2, j3, abstractC0626JW);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: u */
    public final long mo1662u(float f) {
        return this.f59631a.mo1662u(f);
    }
}
