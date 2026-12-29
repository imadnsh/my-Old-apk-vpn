package p000;

/* renamed from: y01, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13973y01 extends AbstractC11039g11 implements InterfaceC0882NC, InterfaceC12227nJ0 {
    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        float f = ((C0432GV) AbstractC10379bz0.m10819B(this, AbstractC9726Tx0.f15097a)).f5027a;
        float f2 = 0;
        if (f < f2) {
            f = f2;
        }
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
        boolean z = isAttached() && !Float.isNaN(f) && C0432GV.m2635a(f, f2) > 0;
        int mo1649G = Float.isNaN(f) ? 0 : interfaceC12584pX0.mo1649G(f);
        int max = z ? Math.max(mo936P.f44409a, mo1649G) : mo936P.f44409a;
        int max2 = z ? Math.max(mo936P.f44410b, mo1649G) : mo936P.f44410b;
        return interfaceC12584pX0.mo3059R(max, max2, C13157t00.f57499a, new C6639gc(mo936P, max, max2));
    }
}
