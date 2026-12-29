package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Xo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1576Xo extends AbstractC11039g11 implements InterfaceC12227nJ0, OP1 {

    /* renamed from: a */
    public Function1 f18001a;

    public C1576Xo(Function1 function1) {
        this.f18001a = function1;
    }

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        boolean z;
        AS1 as1;
        AbstractC11715k91 m3492q0 = IK1.m3492q0(this, 2);
        if (m3492q0.f50646F) {
            AS1 as12 = m3492q0.f50644D;
            z = m3492q0.f50645E;
            as1 = as12;
        } else {
            BI1 bi1 = Cg2.f2137c;
            if (bi1 == null) {
                Cg2.f2137c = new BI1();
            } else {
                bi1.m496a();
            }
            BI1 bi12 = Cg2.f2137c;
            AbstractC10379bz0.m10862n(bi12);
            bi12.f961q = m3492q0.f50653o.f20688z;
            bi12.f960p = H02.m2931c0(m3492q0.f44411c);
            OW1 m29041J = AbstractC6490eM.m29041J();
            Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
            OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
            try {
                this.f18001a.invoke(bi12);
                AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                as1 = bi12.f957m;
                z = bi12.f958n;
            } catch (Throwable th) {
                AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                throw th;
            }
        }
        if (z) {
            WP1.m7943f(yp1, as1);
        }
    }

    @Override // p000.OP1
    /* renamed from: a */
    public final boolean mo644a() {
        return false;
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new C6471e3(10, mo936P, this));
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f18001a + ')';
    }
}
