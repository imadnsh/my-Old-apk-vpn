package p000;

/* renamed from: n10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12179n10 extends AbstractC9890Wy0 {

    /* renamed from: b */
    public C10645de2 f52863b;

    /* renamed from: c */
    public Vd2 f52864c;

    /* renamed from: d */
    public Vd2 f52865d;

    /* renamed from: e */
    public Vd2 f52866e;

    /* renamed from: f */
    public C12342o10 f52867f;

    /* renamed from: g */
    public P30 f52868g;

    /* renamed from: h */
    public InterfaceC13254te0 f52869h;

    /* renamed from: i */
    public C10875f10 f52870i;

    /* renamed from: j */
    public long f52871j;

    /* renamed from: k */
    public InterfaceC7869p7 f52872k;

    /* renamed from: l */
    public final C12016m10 f52873l;

    /* renamed from: m */
    public final C12016m10 f52874m;

    public C12179n10(C10645de2 c10645de2, Vd2 vd2, Vd2 vd22, Vd2 vd23, C12342o10 c12342o10, P30 p30, InterfaceC13254te0 interfaceC13254te0, C10875f10 c10875f10) {
        super(1);
        this.f52863b = c10645de2;
        this.f52864c = vd2;
        this.f52865d = vd22;
        this.f52866e = vd23;
        this.f52867f = c12342o10;
        this.f52868g = p30;
        this.f52869h = interfaceC13254te0;
        this.f52870i = c10875f10;
        this.f52871j = AbstractC6509ed.f44269a;
        AbstractC8158tE.m34612b(0, 0, 15);
        this.f52873l = new C12016m10(this, 0);
        this.f52874m = new C12016m10(this, 1);
    }

    @Override // p000.AbstractC9890Wy0, p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        long j2;
        if (this.f52863b.m28847c() == this.f52863b.f43504d.getValue()) {
            this.f52872k = null;
        } else if (this.f52872k == null) {
            InterfaceC7869p7 m32570t0 = m32570t0();
            if (m32570t0 == null) {
                m32570t0 = C14046yV0.f61191b;
            }
            this.f52872k = m32570t0;
        }
        boolean mo1144z = interfaceC12584pX0.mo1144z();
        C13157t00 c13157t00 = C13157t00.f57499a;
        if (mo1144z) {
            AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
            long j3 = (mo936P.f44409a << 32) | (mo936P.f44410b & 4294967295L);
            this.f52871j = j3;
            return interfaceC12584pX0.mo3059R((int) (j3 >> 32), (int) (4294967295L & j3), c13157t00, new C7515k8(mo936P, 3));
        }
        if (!((Boolean) this.f52869h.invoke()).booleanValue()) {
            AbstractC10837eo1 mo936P2 = interfaceC11440iX0.mo936P(j);
            return interfaceC12584pX0.mo3059R(mo936P2.f44409a, mo936P2.f44410b, c13157t00, new C7515k8(mo936P2, 4));
        }
        C10875f10 c10875f10 = this.f52870i;
        Vd2 vd2 = c10875f10.f44573a;
        Vd2 vd22 = c10875f10.f44574b;
        C10645de2 c10645de2 = c10875f10.f44575c;
        C12342o10 c12342o10 = c10875f10.f44576d;
        P30 p30 = c10875f10.f44577e;
        Vd2 vd23 = c10875f10.f44578f;
        Ud2 m7692a = vd2 != null ? vd2.m7692a(new C11038g10(c12342o10, p30, 0), new C11038g10(c12342o10, p30, 1)) : null;
        Ud2 m7692a2 = vd22 != null ? vd22.m7692a(new C11038g10(c12342o10, p30, 2), new C11038g10(c12342o10, p30, 3)) : null;
        if (c10645de2.m28847c() == EnumC10549d10.f42979a) {
            C10808ee2 c10808ee2 = p30.f11322a;
        } else {
            C10808ee2 c10808ee22 = p30.f11322a;
        }
        C1991c3 c1991c3 = new C1991c3(m7692a, m7692a2, vd23 != null ? vd23.m7692a(C7952qL.f55473t, new C1991c3(null, c12342o10, p30, 5)) : null, 4);
        AbstractC10837eo1 mo936P3 = interfaceC11440iX0.mo936P(j);
        long j4 = (mo936P3.f44410b & 4294967295L) | (mo936P3.f44409a << 32);
        long j5 = !C9024Gx0.m2832a(this.f52871j, AbstractC6509ed.f44269a) ? this.f52871j : j4;
        Vd2 vd24 = this.f52864c;
        Ud2 m7692a3 = vd24 != null ? vd24.m7692a(this.f52873l, new C11853l10(this, j5, 0)) : null;
        if (m7692a3 != null) {
            j4 = ((C9024Gx0) m7692a3.getValue()).f5379a;
        }
        long m34614d = AbstractC8158tE.m34614d(j, j4);
        Vd2 vd25 = this.f52865d;
        long j6 = 0;
        long j7 = vd25 != null ? ((C14125yx0) vd25.m7692a(C7952qL.f55474u, new C11853l10(this, j5, 1)).getValue()).f61522a : 0L;
        Vd2 vd26 = this.f52866e;
        long j8 = vd26 != null ? ((C14125yx0) vd26.m7692a(this.f52874m, new C11853l10(this, j5, 2)).getValue()).f61522a : 0L;
        InterfaceC7869p7 interfaceC7869p7 = this.f52872k;
        if (interfaceC7869p7 != null) {
            long j9 = j5;
            j2 = j8;
            j6 = interfaceC7869p7.mo312a(j9, m34614d, EnumC10270bJ0.f21742a);
        } else {
            j2 = j8;
        }
        return interfaceC12584pX0.mo3059R((int) (m34614d >> 32), (int) (m34614d & 4294967295L), c13157t00, new C11690k10(mo936P3, C14125yx0.m36234c(j6, j2), j7, c1991c3));
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        super.onAttach();
        this.f52871j = AbstractC6509ed.f44269a;
    }

    /* renamed from: t0 */
    public final InterfaceC7869p7 m32570t0() {
        InterfaceC7869p7 interfaceC7869p7;
        InterfaceC7869p7 interfaceC7869p72;
        if (this.f52863b.m28850f().m8231b(EnumC10549d10.f42979a, EnumC10549d10.f42980b)) {
            C8068rv c8068rv = this.f52867f.f53705a.f44280c;
            if (c8068rv != null && (interfaceC7869p72 = c8068rv.f56547a) != null) {
                return interfaceC7869p72;
            }
            C8068rv c8068rv2 = this.f52868g.f11322a.f44280c;
            if (c8068rv2 != null) {
                return c8068rv2.f56547a;
            }
            return null;
        }
        C8068rv c8068rv3 = this.f52868g.f11322a.f44280c;
        if (c8068rv3 != null && (interfaceC7869p7 = c8068rv3.f56547a) != null) {
            return interfaceC7869p7;
        }
        C8068rv c8068rv4 = this.f52867f.f53705a.f44280c;
        if (c8068rv4 != null) {
            return c8068rv4.f56547a;
        }
        return null;
    }
}
