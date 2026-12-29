package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I70 extends AbstractC11039g11 implements InterfaceC12227nJ0 {

    /* renamed from: a */
    public EnumC1955bU f6199a;

    /* renamed from: b */
    public float f6200b;

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        int m33515j;
        int m33513h;
        int m33512g;
        int i;
        if (!C7945qE.m33509d(j) || this.f6199a == EnumC1955bU.f21808a) {
            m33515j = C7945qE.m33515j(j);
            m33513h = C7945qE.m33513h(j);
        } else {
            int round = Math.round(C7945qE.m33513h(j) * this.f6200b);
            int m33515j2 = C7945qE.m33515j(j);
            m33515j = C7945qE.m33513h(j);
            if (round < m33515j2) {
                round = m33515j2;
            }
            if (round <= m33515j) {
                m33515j = round;
            }
            m33513h = m33515j;
        }
        if (!C7945qE.m33508c(j) || this.f6199a == EnumC1955bU.f21809b) {
            int m33514i = C7945qE.m33514i(j);
            m33512g = C7945qE.m33512g(j);
            i = m33514i;
        } else {
            int round2 = Math.round(C7945qE.m33512g(j) * this.f6200b);
            int m33514i2 = C7945qE.m33514i(j);
            i = C7945qE.m33512g(j);
            if (round2 < m33514i2) {
                round2 = m33514i2;
            }
            if (round2 <= i) {
                i = round2;
            }
            m33512g = i;
        }
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(AbstractC8158tE.m34611a(m33515j, m33513h, i, m33512g));
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new C8254ui(mo936P, 1));
    }
}
