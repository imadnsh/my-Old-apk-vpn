package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class V21 {

    /* renamed from: a */
    public C8380wd f15956a;

    /* renamed from: b */
    public InterfaceC9033Hb0 f15957b;

    /* renamed from: c */
    public int f15958c;

    /* renamed from: d */
    public boolean f15959d;

    /* renamed from: e */
    public int f15960e;

    /* renamed from: f */
    public int f15961f;

    /* renamed from: g */
    public List f15962g;

    /* renamed from: h */
    public W62 f15963h;

    /* renamed from: i */
    public C13321u01 f15964i;

    /* renamed from: k */
    public InterfaceC2015cR f15966k;

    /* renamed from: l */
    public F92 f15967l;

    /* renamed from: m */
    public C8097sN f15968m;

    /* renamed from: n */
    public EnumC10270bJ0 f15969n;

    /* renamed from: o */
    public C10738e92 f15970o;

    /* renamed from: r */
    public U21 f15973r;

    /* renamed from: s */
    public long f15974s;

    /* renamed from: j */
    public long f15965j = AbstractC14122yw0.f61506a;

    /* renamed from: p */
    public int f15971p = -1;

    /* renamed from: q */
    public int f15972q = -1;

    public V21(C8380wd c8380wd, F92 f92, InterfaceC9033Hb0 interfaceC9033Hb0, int i, boolean z, int i2, int i3, List list, W62 w62) {
        this.f15956a = c8380wd;
        this.f15957b = interfaceC9033Hb0;
        this.f15958c = i;
        this.f15959d = z;
        this.f15960e = i2;
        this.f15961f = i3;
        this.f15962g = list;
        this.f15963h = w62;
        this.f15967l = f92;
    }

    /* renamed from: a */
    public final int m7558a(int i, EnumC10270bJ0 enumC10270bJ0) {
        int i2 = this.f15971p;
        int i3 = this.f15972q;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long m34611a = AbstractC8158tE.m34611a(0, i, 0, Integer.MAX_VALUE);
        if (this.f15961f > 1) {
            m34611a = m7565h(m34611a, enumC10270bJ0);
        }
        int m2848F = AbstractC9028Gz0.m2848F(m7559b(m34611a, enumC10270bJ0).f13601e);
        int m33514i = C7945qE.m33514i(m34611a);
        if (m2848F < m33514i) {
            m2848F = m33514i;
        }
        this.f15971p = i;
        this.f15972q = m2848F;
        return m2848F;
    }

    /* renamed from: b */
    public final S21 m7559b(long j, EnumC10270bJ0 enumC10270bJ0) {
        C8097sN m7562e = m7562e(enumC10270bJ0);
        long m10822E = AbstractC10379bz0.m10822E(j, this.f15959d, this.f15958c, m7562e.mo30076b());
        boolean z = this.f15959d;
        int i = this.f15958c;
        int i2 = this.f15960e;
        return new S21(m7562e, m10822E, ((z || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i);
    }

    /* renamed from: c */
    public final boolean m7560c(long j, EnumC10270bJ0 enumC10270bJ0) {
        this.f15974s = (this.f15974s << 2) | 3;
        long m7565h = this.f15961f > 1 ? m7565h(j, enumC10270bJ0) : j;
        C10738e92 c10738e92 = this.f15970o;
        if (c10738e92 != null) {
            S21 s21 = c10738e92.f43866b;
            Z82 z82 = c10738e92.f43865a;
            if (!s21.f13597a.mo30075a()) {
                EnumC10270bJ0 enumC10270bJ02 = z82.f19056h;
                long j2 = z82.f19058j;
                if (enumC10270bJ0 == enumC10270bJ02 && (C7945qE.m33507b(m7565h, j2) || (C7945qE.m33513h(m7565h) == C7945qE.m33513h(j2) && C7945qE.m33515j(m7565h) == C7945qE.m33515j(j2) && C7945qE.m33512g(m7565h) >= s21.f13601e && !s21.f13599c))) {
                    C10738e92 c10738e922 = this.f15970o;
                    AbstractC10379bz0.m10862n(c10738e922);
                    if (C7945qE.m33507b(m7565h, c10738e922.f43865a.f19058j)) {
                        return false;
                    }
                    C10738e92 c10738e923 = this.f15970o;
                    AbstractC10379bz0.m10862n(c10738e923);
                    this.f15970o = m7564g(enumC10270bJ0, m7565h, c10738e923.f43866b);
                    return true;
                }
            }
        }
        W62 w62 = this.f15963h;
        if (w62 != null) {
            this.f15969n = enumC10270bJ0;
            long j3 = this.f15967l.f4060a.f11632b;
            if (this.f15973r == null) {
                this.f15973r = new U21(this);
            }
            U21 u21 = this.f15973r;
            AbstractC10379bz0.m10862n(u21);
            long mo36439getFontSizeCi0_558 = w62.mo36439getFontSizeCi0_558(u21, j, this.f15956a);
            if (M92.m4650d(mo36439getFontSizeCi0_558)) {
                mo36439getFontSizeCi0_558 = W21.m7820a(j3, mo36439getFontSizeCi0_558);
            }
            long j4 = mo36439getFontSizeCi0_558;
            if (this.f15973r == null) {
                this.f15973r = new U21(this);
            }
            U21 u212 = this.f15973r;
            AbstractC10379bz0.m10862n(u212);
            C10738e92 c10738e924 = u212.f15151a;
            if (c10738e924 != null) {
                Z82 z822 = c10738e924.f43865a;
                if (M92.m4647a(j4, z822.f19050b.f4060a.f11632b) && z822.f19054f == this.f15958c) {
                    this.f15970o = c10738e924;
                    return true;
                }
            }
            m7563f(F92.m2119a(this.f15967l, 0L, j4, null, null, 0L, null, 0L, null, null, 16777213));
        }
        this.f15970o = m7564g(enumC10270bJ0, m7565h, m7559b(m7565h, enumC10270bJ0));
        return true;
    }

    /* renamed from: d */
    public final void m7561d(InterfaceC2015cR interfaceC2015cR) {
        long j;
        InterfaceC2015cR interfaceC2015cR2 = this.f15966k;
        if (interfaceC2015cR != null) {
            int i = AbstractC14122yw0.f61507b;
            j = AbstractC14122yw0.m36230a(interfaceC2015cR.getDensity(), interfaceC2015cR.mo498d0());
        } else {
            j = AbstractC14122yw0.f61506a;
        }
        if (interfaceC2015cR2 == null) {
            this.f15966k = interfaceC2015cR;
            this.f15965j = j;
            return;
        }
        if (interfaceC2015cR == null || this.f15965j != j) {
            this.f15966k = interfaceC2015cR;
            this.f15965j = j;
            this.f15974s = (this.f15974s << 2) | 1;
            this.f15968m = null;
            this.f15970o = null;
            this.f15972q = -1;
            this.f15971p = -1;
            this.f15973r = null;
        }
    }

    /* renamed from: e */
    public final C8097sN m7562e(EnumC10270bJ0 enumC10270bJ0) {
        C8097sN c8097sN = this.f15968m;
        if (c8097sN == null || enumC10270bJ0 != this.f15969n || c8097sN.mo30075a()) {
            this.f15969n = enumC10270bJ0;
            C8380wd c8380wd = this.f15956a;
            F92 m29885S = AbstractC11188gw2.m29885S(this.f15967l, enumC10270bJ0);
            InterfaceC2015cR interfaceC2015cR = this.f15966k;
            AbstractC10379bz0.m10862n(interfaceC2015cR);
            InterfaceC9033Hb0 interfaceC9033Hb0 = this.f15957b;
            List list = this.f15962g;
            if (list == null) {
                list = C12994s00.f56619a;
            }
            c8097sN = new C8097sN(c8380wd, m29885S, list, interfaceC2015cR, interfaceC9033Hb0);
        }
        this.f15968m = c8097sN;
        return c8097sN;
    }

    /* renamed from: f */
    public final void m7563f(F92 f92) {
        boolean m2122c = f92.m2122c(this.f15967l);
        this.f15967l = f92;
        if (m2122c) {
            return;
        }
        this.f15974s <<= 2;
        this.f15968m = null;
        this.f15970o = null;
        this.f15972q = -1;
        this.f15971p = -1;
    }

    /* renamed from: g */
    public final C10738e92 m7564g(EnumC10270bJ0 enumC10270bJ0, long j, S21 s21) {
        float min = Math.min(s21.f13597a.mo30076b(), s21.f13600d);
        C8380wd c8380wd = this.f15956a;
        F92 f92 = this.f15967l;
        List list = this.f15962g;
        if (list == null) {
            list = C12994s00.f56619a;
        }
        int i = this.f15960e;
        boolean z = this.f15959d;
        int i2 = this.f15958c;
        InterfaceC2015cR interfaceC2015cR = this.f15966k;
        AbstractC10379bz0.m10862n(interfaceC2015cR);
        return new C10738e92(new Z82(c8380wd, f92, list, i, z, i2, interfaceC2015cR, enumC10270bJ0, this.f15957b, j), s21, AbstractC8158tE.m34614d(j, (AbstractC9028Gz0.m2848F(min) << 32) | (AbstractC9028Gz0.m2848F(s21.f13601e) & 4294967295L)));
    }

    /* renamed from: h */
    public final long m7565h(long j, EnumC10270bJ0 enumC10270bJ0) {
        C13321u01 c13321u01 = this.f15964i;
        F92 f92 = this.f15967l;
        InterfaceC2015cR interfaceC2015cR = this.f15966k;
        AbstractC10379bz0.m10862n(interfaceC2015cR);
        C13321u01 m6203A = R81.m6203A(c13321u01, enumC10270bJ0, f92, interfaceC2015cR, this.f15957b);
        this.f15964i = m6203A;
        return m6203A.m34832a(this.f15961f, j);
    }

    public final String toString() {
        Z82 z82;
        StringBuilder sb = new StringBuilder("MultiParagraphLayoutCache(textLayoutResult=");
        Object obj = "null";
        sb.append(this.f15970o != null ? "<TextLayoutResult>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) AbstractC14122yw0.m36231b(this.f15965j));
        sb.append(", history=");
        sb.append(this.f15974s);
        sb.append(", constraints=");
        C10738e92 c10738e92 = this.f15970o;
        if (c10738e92 != null && (z82 = c10738e92.f43865a) != null) {
            obj = new C7945qE(z82.f19058j);
        }
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }
}
