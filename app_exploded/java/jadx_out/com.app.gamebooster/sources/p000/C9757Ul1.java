package p000;

/* renamed from: Ul1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9757Ul1 extends AbstractC11039g11 implements InterfaceC12227nJ0 {

    /* renamed from: a */
    public float f15699a;

    /* renamed from: b */
    public C9271Ll1 f15700b;

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        C9271Ll1 c9271Ll1 = this.f15700b;
        int round = (c9271Ll1 == null || ((Number) c9271Ll1.getValue()).intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(((Number) c9271Ll1.getValue()).floatValue() * this.f15699a);
        int m33515j = round != Integer.MAX_VALUE ? round : C7945qE.m33515j(j);
        int m33514i = C7945qE.m33514i(j);
        if (round == Integer.MAX_VALUE) {
            round = C7945qE.m33513h(j);
        }
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(AbstractC8158tE.m34611a(m33515j, round, m33514i, C7945qE.m33512g(j)));
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new C8254ui(mo936P, 4));
    }
}
