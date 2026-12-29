package p000;

/* renamed from: uk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13436uk1 extends AbstractC11039g11 implements InterfaceC12227nJ0 {

    /* renamed from: a */
    public InterfaceC12947rk1 f58629a;

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        float m34737a = ((C13273tk1) this.f58629a).m34737a(interfaceC12584pX0.getLayoutDirection());
        C13273tk1 c13273tk1 = (C13273tk1) this.f58629a;
        float f = c13273tk1.f57962b;
        float m34738b = c13273tk1.m34738b(interfaceC12584pX0.getLayoutDirection());
        float f2 = ((C13273tk1) this.f58629a).f57964d;
        float f3 = 0;
        if (!((C0432GV.m2635a(f2, f3) >= 0) & (C0432GV.m2635a(m34737a, f3) >= 0) & (C0432GV.m2635a(f, f3) >= 0) & (C0432GV.m2635a(m34738b, f3) >= 0))) {
            AbstractC12819qw0.m33730a("Padding must be non-negative");
        }
        int mo1649G = interfaceC12584pX0.mo1649G(m34737a);
        int mo1649G2 = interfaceC12584pX0.mo1649G(m34738b) + mo1649G;
        int mo1649G3 = interfaceC12584pX0.mo1649G(f);
        int mo1649G4 = interfaceC12584pX0.mo1649G(f2) + mo1649G3;
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(AbstractC8158tE.m34619i(-mo1649G2, -mo1649G4, j));
        return interfaceC12584pX0.mo3059R(AbstractC8158tE.m34617g(mo936P.f44409a + mo1649G2, j), AbstractC8158tE.m34616f(mo936P.f44410b + mo1649G4, j), C13157t00.f57499a, new C10048Zw0(mo936P, mo1649G, mo1649G3, 1));
    }
}
