package p000;

/* renamed from: pl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12624pl1 {

    /* renamed from: a */
    public String f55053a;

    /* renamed from: b */
    public F92 f55054b;

    /* renamed from: c */
    public InterfaceC9033Hb0 f55055c;

    /* renamed from: d */
    public int f55056d;

    /* renamed from: e */
    public boolean f55057e;

    /* renamed from: f */
    public int f55058f;

    /* renamed from: g */
    public int f55059g;

    /* renamed from: i */
    public InterfaceC2015cR f55061i;

    /* renamed from: j */
    public C6441da f55062j;

    /* renamed from: k */
    public boolean f55063k;

    /* renamed from: l */
    public long f55064l;

    /* renamed from: m */
    public C13321u01 f55065m;

    /* renamed from: n */
    public InterfaceC12461ol1 f55066n;

    /* renamed from: o */
    public EnumC10270bJ0 f55067o;

    /* renamed from: s */
    public long f55071s;

    /* renamed from: h */
    public long f55060h = AbstractC14122yw0.f61506a;

    /* renamed from: p */
    public long f55068p = AbstractC8158tE.m34618h(0, 0, 0, 0);

    /* renamed from: q */
    public int f55069q = -1;

    /* renamed from: r */
    public int f55070r = -1;

    public C12624pl1(String str, F92 f92, InterfaceC9033Hb0 interfaceC9033Hb0, int i, boolean z, int i2, int i3) {
        this.f55053a = str;
        this.f55054b = f92;
        this.f55055c = interfaceC9033Hb0;
        this.f55056d = i;
        this.f55057e = z;
        this.f55058f = i2;
        this.f55059g = i3;
        long j = 0;
        this.f55064l = (j & 4294967295L) | (j << 32);
    }

    /* renamed from: f */
    public static long m33404f(C12624pl1 c12624pl1, long j, EnumC10270bJ0 enumC10270bJ0) {
        F92 f92 = c12624pl1.f55054b;
        C13321u01 c13321u01 = c12624pl1.f55065m;
        InterfaceC2015cR interfaceC2015cR = c12624pl1.f55061i;
        AbstractC10379bz0.m10862n(interfaceC2015cR);
        C13321u01 m6203A = R81.m6203A(c13321u01, enumC10270bJ0, f92, interfaceC2015cR, c12624pl1.f55055c);
        c12624pl1.f55065m = m6203A;
        return m6203A.m34832a(c12624pl1.f55059g, j);
    }

    /* renamed from: a */
    public final int m33405a(int i, EnumC10270bJ0 enumC10270bJ0) {
        int i2 = this.f55069q;
        int i3 = this.f55070r;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long m34611a = AbstractC8158tE.m34611a(0, i, 0, Integer.MAX_VALUE);
        if (this.f55059g > 1) {
            m34611a = m33404f(this, m34611a, enumC10270bJ0);
        }
        InterfaceC12461ol1 m33409e = m33409e(enumC10270bJ0);
        long m10822E = AbstractC10379bz0.m10822E(m34611a, this.f55057e, this.f55056d, m33409e.mo30076b());
        boolean z = this.f55057e;
        int i4 = this.f55056d;
        int i5 = this.f55058f;
        int m2848F = AbstractC9028Gz0.m2848F(new C6441da((C6703ha) m33409e, ((z || !(i4 == 2 || i4 == 4 || i4 == 5)) && i5 >= 1) ? i5 : 1, i4, m10822E).m28828b());
        int m33514i = C7945qE.m33514i(m34611a);
        if (m2848F < m33514i) {
            m2848F = m33514i;
        }
        this.f55069q = i;
        this.f55070r = m2848F;
        return m2848F;
    }

    /* renamed from: b */
    public final boolean m33406b(long j, EnumC10270bJ0 enumC10270bJ0) {
        InterfaceC12461ol1 interfaceC12461ol1;
        this.f55071s = (this.f55071s << 2) | 3;
        boolean z = true;
        long m33404f = this.f55059g > 1 ? m33404f(this, j, enumC10270bJ0) : j;
        C6441da c6441da = this.f55062j;
        boolean z2 = false;
        if (c6441da != null && (interfaceC12461ol1 = this.f55066n) != null && !interfaceC12461ol1.mo30075a() && enumC10270bJ0 == this.f55067o && (C7945qE.m33507b(m33404f, this.f55068p) || (C7945qE.m33513h(m33404f) == C7945qE.m33513h(this.f55068p) && C7945qE.m33515j(m33404f) == C7945qE.m33515j(this.f55068p) && C7945qE.m33512g(m33404f) >= c6441da.m28828b() && !c6441da.f43445d.f18291d))) {
            if (!C7945qE.m33507b(m33404f, this.f55068p)) {
                C6441da c6441da2 = this.f55062j;
                AbstractC10379bz0.m10862n(c6441da2);
                this.f55064l = AbstractC8158tE.m34614d(m33404f, (AbstractC9028Gz0.m2848F(Math.min(c6441da2.f43442a.f46373i.m31910c(), c6441da2.m28830d())) << 32) | (AbstractC9028Gz0.m2848F(c6441da2.m28828b()) & 4294967295L));
                if (this.f55056d == 3 || (((int) (r12 >> 32)) >= c6441da2.m28830d() && ((int) (4294967295L & r12)) >= c6441da2.m28828b())) {
                    z = false;
                }
                this.f55063k = z;
                this.f55068p = m33404f;
            }
            return false;
        }
        InterfaceC12461ol1 m33409e = m33409e(enumC10270bJ0);
        long m10822E = AbstractC10379bz0.m10822E(m33404f, this.f55057e, this.f55056d, m33409e.mo30076b());
        boolean z3 = this.f55057e;
        int i = this.f55056d;
        int i2 = this.f55058f;
        C6441da c6441da3 = new C6441da((C6703ha) m33409e, ((z3 || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i, m10822E);
        this.f55068p = m33404f;
        this.f55064l = AbstractC8158tE.m34614d(m33404f, (AbstractC9028Gz0.m2848F(c6441da3.m28828b()) & 4294967295L) | (AbstractC9028Gz0.m2848F(c6441da3.m28830d()) << 32));
        if (this.f55056d != 3 && (((int) (r1 >> 32)) < c6441da3.m28830d() || ((int) (r1 & 4294967295L)) < c6441da3.m28828b())) {
            z2 = true;
        }
        this.f55063k = z2;
        this.f55062j = c6441da3;
        return true;
    }

    /* renamed from: c */
    public final void m33407c() {
        this.f55062j = null;
        this.f55066n = null;
        this.f55067o = null;
        this.f55069q = -1;
        this.f55070r = -1;
        this.f55068p = AbstractC8158tE.m34618h(0, 0, 0, 0);
        long j = 0;
        this.f55064l = (j & 4294967295L) | (j << 32);
        this.f55063k = false;
    }

    /* renamed from: d */
    public final void m33408d(InterfaceC2015cR interfaceC2015cR) {
        long j;
        InterfaceC2015cR interfaceC2015cR2 = this.f55061i;
        if (interfaceC2015cR != null) {
            int i = AbstractC14122yw0.f61507b;
            j = AbstractC14122yw0.m36230a(interfaceC2015cR.getDensity(), interfaceC2015cR.mo498d0());
        } else {
            j = AbstractC14122yw0.f61506a;
        }
        if (interfaceC2015cR2 == null) {
            this.f55061i = interfaceC2015cR;
            this.f55060h = j;
        } else if (interfaceC2015cR == null || this.f55060h != j) {
            this.f55061i = interfaceC2015cR;
            this.f55060h = j;
            this.f55071s = (this.f55071s << 2) | 1;
            m33407c();
        }
    }

    /* renamed from: e */
    public final InterfaceC12461ol1 m33409e(EnumC10270bJ0 enumC10270bJ0) {
        InterfaceC12461ol1 interfaceC12461ol1 = this.f55066n;
        if (interfaceC12461ol1 == null || enumC10270bJ0 != this.f55067o || interfaceC12461ol1.mo30075a()) {
            this.f55067o = enumC10270bJ0;
            String str = this.f55053a;
            F92 m29885S = AbstractC11188gw2.m29885S(this.f55054b, enumC10270bJ0);
            InterfaceC2015cR interfaceC2015cR = this.f55061i;
            AbstractC10379bz0.m10862n(interfaceC2015cR);
            InterfaceC9033Hb0 interfaceC9033Hb0 = this.f55055c;
            C12994s00 c12994s00 = C12994s00.f56619a;
            interfaceC12461ol1 = new C6703ha(str, m29885S, c12994s00, c12994s00, interfaceC9033Hb0, interfaceC2015cR);
        }
        this.f55066n = interfaceC12461ol1;
        return interfaceC12461ol1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.f55062j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) AbstractC14122yw0.m36231b(this.f55060h));
        sb.append(", history=");
        return GD0.m2527i(this.f55071s, ", constraints=$)", sb);
    }
}
