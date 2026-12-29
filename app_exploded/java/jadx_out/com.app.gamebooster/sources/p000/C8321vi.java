package p000;

/* renamed from: vi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8321vi extends AbstractC11039g11 implements InterfaceC12227nJ0 {

    /* renamed from: a */
    public float f59284a;

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.f59284a) : interfaceC9674Sy0.mo937c(i);
    }

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.f59284a) : interfaceC9674Sy0.mo935N(i);
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        long m35187s0 = m35187s0(j, true);
        if (C9024Gx0.m2832a(m35187s0, 0L)) {
            m35187s0 = m35186r0(j, true);
            if (C9024Gx0.m2832a(m35187s0, 0L)) {
                m35187s0 = m35189u0(j, true);
                if (C9024Gx0.m2832a(m35187s0, 0L)) {
                    m35187s0 = m35188t0(j, true);
                    if (C9024Gx0.m2832a(m35187s0, 0L)) {
                        m35187s0 = m35187s0(j, false);
                        if (C9024Gx0.m2832a(m35187s0, 0L)) {
                            m35187s0 = m35186r0(j, false);
                            if (C9024Gx0.m2832a(m35187s0, 0L)) {
                                m35187s0 = m35189u0(j, false);
                                if (C9024Gx0.m2832a(m35187s0, 0L)) {
                                    m35187s0 = m35188t0(j, false);
                                    if (C9024Gx0.m2832a(m35187s0, 0L)) {
                                        m35187s0 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!C9024Gx0.m2832a(m35187s0, 0L)) {
            int i = (int) (m35187s0 >> 32);
            int i2 = (int) (m35187s0 & 4294967295L);
            if (!((i2 >= 0) & (i >= 0))) {
                AbstractC13471uw0.m35010a("width and height must be >= 0");
            }
            j = AbstractC8158tE.m34618h(i, i, i2, i2);
        }
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new C8254ui(mo936P, 0));
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.f59284a) : interfaceC9674Sy0.mo932E(i);
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.f59284a) : interfaceC9674Sy0.mo934L(i);
    }

    /* renamed from: r0 */
    public final long m35186r0(long j, boolean z) {
        int round;
        int m33512g = C7945qE.m33512g(j);
        if (m33512g == Integer.MAX_VALUE || (round = Math.round(m33512g * this.f59284a)) <= 0) {
            return 0L;
        }
        if (!z || AbstractC10379bz0.m10828K(round, m33512g, j)) {
            return (round << 32) | (m33512g & 4294967295L);
        }
        return 0L;
    }

    /* renamed from: s0 */
    public final long m35187s0(long j, boolean z) {
        int round;
        int m33513h = C7945qE.m33513h(j);
        if (m33513h == Integer.MAX_VALUE || (round = Math.round(m33513h / this.f59284a)) <= 0) {
            return 0L;
        }
        if (!z || AbstractC10379bz0.m10828K(m33513h, round, j)) {
            return (m33513h << 32) | (round & 4294967295L);
        }
        return 0L;
    }

    /* renamed from: t0 */
    public final long m35188t0(long j, boolean z) {
        int m33514i = C7945qE.m33514i(j);
        int round = Math.round(m33514i * this.f59284a);
        if (round <= 0) {
            return 0L;
        }
        if (!z || AbstractC10379bz0.m10828K(round, m33514i, j)) {
            return (round << 32) | (m33514i & 4294967295L);
        }
        return 0L;
    }

    /* renamed from: u0 */
    public final long m35189u0(long j, boolean z) {
        int m33515j = C7945qE.m33515j(j);
        int round = Math.round(m33515j / this.f59284a);
        if (round <= 0) {
            return 0L;
        }
        if (!z || AbstractC10379bz0.m10828K(m33515j, round, j)) {
            return (m33515j << 32) | (round & 4294967295L);
        }
        return 0L;
    }
}
