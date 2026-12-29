package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PX1 implements InterfaceC8113sd {

    /* renamed from: a */
    public final D82 f11631a;

    /* renamed from: b */
    public final long f11632b;

    /* renamed from: c */
    public final C12432oc0 f11633c;

    /* renamed from: d */
    public final C11289hc0 f11634d;

    /* renamed from: e */
    public final C11452ic0 f11635e;

    /* renamed from: f */
    public final AbstractC9087Ib0 f11636f;

    /* renamed from: g */
    public final String f11637g;

    /* renamed from: h */
    public final long f11638h;

    /* renamed from: i */
    public final C1377Um f11639i;

    /* renamed from: j */
    public final E82 f11640j;

    /* renamed from: k */
    public final JQ0 f11641k;

    /* renamed from: l */
    public final long f11642l;

    /* renamed from: m */
    public final C13506v72 f11643m;

    /* renamed from: n */
    public final C13064sS1 f11644n;

    /* renamed from: o */
    public final C9547Qo1 f11645o;

    /* renamed from: p */
    public final AbstractC0626JW f11646p;

    public PX1(long j, long j2, C12432oc0 c12432oc0, C11289hc0 c11289hc0, C11452ic0 c11452ic0, AbstractC9087Ib0 abstractC9087Ib0, String str, long j3, C1377Um c1377Um, E82 e82, JQ0 jq0, long j4, C13506v72 c13506v72, C13064sS1 c13064sS1, C9547Qo1 c9547Qo1) {
        this(j != 16 ? new C1263Sz(j) : C82.f1656a, j2, c12432oc0, c11289hc0, c11452ic0, abstractC9087Ib0, str, j3, c1377Um, e82, jq0, j4, c13506v72, c13064sS1, c9547Qo1, null);
    }

    /* renamed from: a */
    public final boolean m5647a(PX1 px1) {
        if (this == px1) {
            return true;
        }
        return M92.m4647a(this.f11632b, px1.f11632b) && AbstractC10379bz0.m10859k(this.f11633c, px1.f11633c) && AbstractC10379bz0.m10859k(this.f11634d, px1.f11634d) && AbstractC10379bz0.m10859k(this.f11635e, px1.f11635e) && AbstractC10379bz0.m10859k(this.f11636f, px1.f11636f) && AbstractC10379bz0.m10859k(this.f11637g, px1.f11637g) && M92.m4647a(this.f11638h, px1.f11638h) && AbstractC10379bz0.m10859k(this.f11639i, px1.f11639i) && AbstractC10379bz0.m10859k(this.f11640j, px1.f11640j) && AbstractC10379bz0.m10859k(this.f11641k, px1.f11641k) && C8604zz.m36409c(this.f11642l, px1.f11642l) && AbstractC10379bz0.m10859k(this.f11645o, px1.f11645o);
    }

    /* renamed from: b */
    public final boolean m5648b(PX1 px1) {
        return AbstractC10379bz0.m10859k(this.f11631a, px1.f11631a) && AbstractC10379bz0.m10859k(this.f11643m, px1.f11643m) && AbstractC10379bz0.m10859k(this.f11644n, px1.f11644n) && AbstractC10379bz0.m10859k(this.f11646p, px1.f11646p);
    }

    /* renamed from: c */
    public final PX1 m5649c(PX1 px1) {
        if (px1 == null) {
            return this;
        }
        D82 d82 = px1.f11631a;
        return QX1.m6058a(this, d82.mo1047b(), d82.mo1048c(), d82.mo1046a(), px1.f11632b, px1.f11633c, px1.f11634d, px1.f11635e, px1.f11636f, px1.f11637g, px1.f11638h, px1.f11639i, px1.f11640j, px1.f11641k, px1.f11642l, px1.f11643m, px1.f11644n, px1.f11645o, px1.f11646p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PX1)) {
            return false;
        }
        PX1 px1 = (PX1) obj;
        return m5647a(px1) && m5648b(px1);
    }

    public final int hashCode() {
        D82 d82 = this.f11631a;
        long mo1047b = d82.mo1047b();
        int i = C8604zz.f62155h;
        int hashCode = Long.hashCode(mo1047b) * 31;
        AbstractC1191Rq mo1048c = d82.mo1048c();
        int hashCode2 = (Float.hashCode(d82.mo1046a()) + ((hashCode + (mo1048c != null ? mo1048c.hashCode() : 0)) * 31)) * 31;
        N92[] n92Arr = M92.f9202b;
        int m4799f = AbstractC9327Mm1.m4799f(hashCode2, 31, this.f11632b);
        C12432oc0 c12432oc0 = this.f11633c;
        int i2 = (m4799f + (c12432oc0 != null ? c12432oc0.f54099a : 0)) * 31;
        C11289hc0 c11289hc0 = this.f11634d;
        int hashCode3 = (i2 + (c11289hc0 != null ? Integer.hashCode(c11289hc0.f46402a) : 0)) * 31;
        C11452ic0 c11452ic0 = this.f11635e;
        int hashCode4 = (hashCode3 + (c11452ic0 != null ? Integer.hashCode(c11452ic0.f47208a) : 0)) * 31;
        AbstractC9087Ib0 abstractC9087Ib0 = this.f11636f;
        int hashCode5 = (hashCode4 + (abstractC9087Ib0 != null ? abstractC9087Ib0.hashCode() : 0)) * 31;
        String str = this.f11637g;
        int m4799f2 = AbstractC9327Mm1.m4799f((hashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f11638h);
        C1377Um c1377Um = this.f11639i;
        int hashCode6 = (m4799f2 + (c1377Um != null ? Float.hashCode(c1377Um.f15713a) : 0)) * 31;
        E82 e82 = this.f11640j;
        int hashCode7 = (hashCode6 + (e82 != null ? e82.hashCode() : 0)) * 31;
        JQ0 jq0 = this.f11641k;
        int m4799f3 = AbstractC9327Mm1.m4799f((hashCode7 + (jq0 != null ? jq0.f7132a.hashCode() : 0)) * 31, 31, this.f11642l);
        C13506v72 c13506v72 = this.f11643m;
        int i3 = (m4799f3 + (c13506v72 != null ? c13506v72.f58858a : 0)) * 31;
        C13064sS1 c13064sS1 = this.f11644n;
        int hashCode8 = (i3 + (c13064sS1 != null ? c13064sS1.hashCode() : 0)) * 31;
        C9547Qo1 c9547Qo1 = this.f11645o;
        int hashCode9 = (hashCode8 + (c9547Qo1 != null ? c9547Qo1.hashCode() : 0)) * 31;
        AbstractC0626JW abstractC0626JW = this.f11646p;
        return hashCode9 + (abstractC0626JW != null ? abstractC0626JW.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        D82 d82 = this.f11631a;
        sb.append((Object) C8604zz.m36415i(d82.mo1047b()));
        sb.append(", brush=");
        sb.append(d82.mo1048c());
        sb.append(", alpha=");
        sb.append(d82.mo1046a());
        sb.append(", fontSize=");
        sb.append((Object) M92.m4651e(this.f11632b));
        sb.append(", fontWeight=");
        sb.append(this.f11633c);
        sb.append(", fontStyle=");
        sb.append(this.f11634d);
        sb.append(", fontSynthesis=");
        sb.append(this.f11635e);
        sb.append(", fontFamily=");
        sb.append(this.f11636f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.f11637g);
        sb.append(", letterSpacing=");
        sb.append((Object) M92.m4651e(this.f11638h));
        sb.append(", baselineShift=");
        sb.append(this.f11639i);
        sb.append(", textGeometricTransform=");
        sb.append(this.f11640j);
        sb.append(", localeList=");
        sb.append(this.f11641k);
        sb.append(", background=");
        GD0.m2536r(this.f11642l, ", textDecoration=", sb);
        sb.append(this.f11643m);
        sb.append(", shadow=");
        sb.append(this.f11644n);
        sb.append(", platformStyle=");
        sb.append(this.f11645o);
        sb.append(", drawStyle=");
        sb.append(this.f11646p);
        sb.append(')');
        return sb.toString();
    }

    public PX1(D82 d82, long j, C12432oc0 c12432oc0, C11289hc0 c11289hc0, C11452ic0 c11452ic0, AbstractC9087Ib0 abstractC9087Ib0, String str, long j2, C1377Um c1377Um, E82 e82, JQ0 jq0, long j3, C13506v72 c13506v72, C13064sS1 c13064sS1, C9547Qo1 c9547Qo1, AbstractC0626JW abstractC0626JW) {
        this.f11631a = d82;
        this.f11632b = j;
        this.f11633c = c12432oc0;
        this.f11634d = c11289hc0;
        this.f11635e = c11452ic0;
        this.f11636f = abstractC9087Ib0;
        this.f11637g = str;
        this.f11638h = j2;
        this.f11639i = c1377Um;
        this.f11640j = e82;
        this.f11641k = jq0;
        this.f11642l = j3;
        this.f11643m = c13506v72;
        this.f11644n = c13064sS1;
        this.f11645o = c9547Qo1;
        this.f11646p = abstractC0626JW;
    }

    public PX1(long j, long j2, C12432oc0 c12432oc0, C11289hc0 c11289hc0, C11452ic0 c11452ic0, AbstractC9087Ib0 abstractC9087Ib0, String str, long j3, C1377Um c1377Um, E82 e82, JQ0 jq0, long j4, C13506v72 c13506v72, C13064sS1 c13064sS1, int i) {
        this((i & 1) != 0 ? C8604zz.f62154g : j, (i & 2) != 0 ? M92.f9203c : j2, (i & 4) != 0 ? null : c12432oc0, (i & 8) != 0 ? null : c11289hc0, (i & 16) != 0 ? null : c11452ic0, (i & 32) != 0 ? null : abstractC9087Ib0, (i & 64) != 0 ? null : str, (i & 128) != 0 ? M92.f9203c : j3, (i & 256) != 0 ? null : c1377Um, (i & 512) != 0 ? null : e82, (i & 1024) != 0 ? null : jq0, (i & 2048) != 0 ? C8604zz.f62154g : j4, (i & 4096) != 0 ? null : c13506v72, (i & 8192) != 0 ? null : c13064sS1, (C9547Qo1) null);
    }
}
