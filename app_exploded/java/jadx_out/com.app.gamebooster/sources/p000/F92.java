package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F92 {

    /* renamed from: d */
    public static final F92 f4059d = new F92(0, 0, null, null, 0, 0, 0, 16777215);

    /* renamed from: a */
    public final PX1 f4060a;

    /* renamed from: b */
    public final C12787ql1 f4061b;

    /* renamed from: c */
    public final C9817Vo1 f4062c;

    public F92(PX1 px1, C12787ql1 c12787ql1, C9817Vo1 c9817Vo1) {
        this.f4060a = px1;
        this.f4061b = c12787ql1;
        this.f4062c = c9817Vo1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v19, types: [JW] */
    /* renamed from: a */
    public static F92 m2119a(F92 f92, long j, long j2, C12432oc0 c12432oc0, AbstractC9087Ib0 abstractC9087Ib0, long j3, F12 f12, long j4, C9817Vo1 c9817Vo1, C12892rO0 c12892rO0, int i) {
        long mo1047b = (i & 1) != 0 ? f92.f4060a.f11631a.mo1047b() : j;
        long j5 = (i & 2) != 0 ? f92.f4060a.f11632b : j2;
        C12432oc0 c12432oc02 = (i & 4) != 0 ? f92.f4060a.f11633c : c12432oc0;
        PX1 px1 = f92.f4060a;
        C11289hc0 c11289hc0 = px1.f11634d;
        C11452ic0 c11452ic0 = px1.f11635e;
        AbstractC9087Ib0 abstractC9087Ib02 = (i & 32) != 0 ? px1.f11636f : abstractC9087Ib0;
        String str = px1.f11637g;
        long j6 = (i & 128) != 0 ? px1.f11638h : j3;
        C1377Um c1377Um = px1.f11639i;
        E82 e82 = px1.f11640j;
        JQ0 jq0 = px1.f11641k;
        long j7 = px1.f11642l;
        C13506v72 c13506v72 = px1.f11643m;
        C13064sS1 c13064sS1 = px1.f11644n;
        F12 f122 = (i & 16384) != 0 ? px1.f11646p : f12;
        int i2 = (32768 & i) != 0 ? f92.f4061b.f55748a : 3;
        C12787ql1 c12787ql1 = f92.f4061b;
        int i3 = i2;
        int i4 = c12787ql1.f55749b;
        long j8 = (i & 131072) != 0 ? c12787ql1.f55750c : j4;
        F82 f82 = c12787ql1.f55751d;
        C9817Vo1 c9817Vo12 = (i & 524288) != 0 ? f92.f4062c : c9817Vo1;
        return new F92(new PX1(C8604zz.m36409c(mo1047b, px1.f11631a.mo1047b()) ? px1.f11631a : mo1047b != 16 ? new C1263Sz(mo1047b) : C82.f1656a, j5, c12432oc02, c11289hc0, c11452ic0, abstractC9087Ib02, str, j6, c1377Um, e82, jq0, j7, c13506v72, c13064sS1, c9817Vo12 != null ? c9817Vo12.f16491a : null, f122), new C12787ql1(i3, i4, j8, f82, c9817Vo12 != null ? c9817Vo12.f16492b : null, (i & 1048576) != 0 ? c12787ql1.f55753f : c12892rO0, c12787ql1.f55754g, c12787ql1.f55755h, c12787ql1.f55756i), c9817Vo12);
    }

    /* renamed from: e */
    public static F92 m2120e(F92 f92, long j, long j2, AbstractC9087Ib0 abstractC9087Ib0, long j3, long j4, C13506v72 c13506v72, int i, long j5, C12892rO0 c12892rO0, C9817Vo1 c9817Vo1, int i2) {
        long j6 = (i2 & 2) != 0 ? M92.f9203c : j2;
        AbstractC9087Ib0 abstractC9087Ib02 = (i2 & 32) != 0 ? null : abstractC9087Ib0;
        long j7 = (i2 & 128) != 0 ? M92.f9203c : j3;
        long j8 = (i2 & 2048) != 0 ? C8604zz.f62154g : j4;
        C13506v72 c13506v722 = (i2 & 4096) != 0 ? null : c13506v72;
        int i3 = (32768 & i2) != 0 ? 0 : i;
        long j9 = (131072 & i2) != 0 ? M92.f9203c : j5;
        C12892rO0 c12892rO02 = (524288 & i2) != 0 ? null : c12892rO0;
        C9817Vo1 c9817Vo12 = (i2 & 4194304) != 0 ? null : c9817Vo1;
        PX1 m6058a = QX1.m6058a(f92.f4060a, j, null, Float.NaN, j6, null, null, null, abstractC9087Ib02, null, j7, null, null, null, j8, c13506v722, null, c9817Vo12 != null ? c9817Vo12.f16491a : null, null);
        C12787ql1 m33956a = AbstractC12950rl1.m33956a(f92.f4061b, i3, 0, j9, null, c9817Vo12 != null ? c9817Vo12.f16492b : null, c12892rO02, 0, 0, null);
        return (f92.f4060a == m6058a && f92.f4061b == m33956a) ? f92 : new F92(m6058a, m33956a);
    }

    /* renamed from: b */
    public final long m2121b() {
        return this.f4060a.f11631a.mo1047b();
    }

    /* renamed from: c */
    public final boolean m2122c(F92 f92) {
        if (this != f92) {
            return AbstractC10379bz0.m10859k(this.f4061b, f92.f4061b) && this.f4060a.m5647a(f92.f4060a);
        }
        return true;
    }

    /* renamed from: d */
    public final F92 m2123d(F92 f92) {
        return (f92 == null || f92.equals(f4059d)) ? this : new F92(this.f4060a.m5649c(f92.f4060a), this.f4061b.m33681a(f92.f4061b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F92)) {
            return false;
        }
        F92 f92 = (F92) obj;
        return AbstractC10379bz0.m10859k(this.f4060a, f92.f4060a) && AbstractC10379bz0.m10859k(this.f4061b, f92.f4061b) && AbstractC10379bz0.m10859k(this.f4062c, f92.f4062c);
    }

    public final int hashCode() {
        int hashCode = (this.f4061b.hashCode() + (this.f4060a.hashCode() * 31)) * 31;
        C9817Vo1 c9817Vo1 = this.f4062c;
        return hashCode + (c9817Vo1 != null ? c9817Vo1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) C8604zz.m36415i(m2121b()));
        sb.append(", brush=");
        PX1 px1 = this.f4060a;
        sb.append(px1.f11631a.mo1048c());
        sb.append(", alpha=");
        sb.append(px1.f11631a.mo1046a());
        sb.append(", fontSize=");
        sb.append((Object) M92.m4651e(px1.f11632b));
        sb.append(", fontWeight=");
        sb.append(px1.f11633c);
        sb.append(", fontStyle=");
        sb.append(px1.f11634d);
        sb.append(", fontSynthesis=");
        sb.append(px1.f11635e);
        sb.append(", fontFamily=");
        sb.append(px1.f11636f);
        sb.append(", fontFeatureSettings=");
        sb.append(px1.f11637g);
        sb.append(", letterSpacing=");
        sb.append((Object) M92.m4651e(px1.f11638h));
        sb.append(", baselineShift=");
        sb.append(px1.f11639i);
        sb.append(", textGeometricTransform=");
        sb.append(px1.f11640j);
        sb.append(", localeList=");
        sb.append(px1.f11641k);
        sb.append(", background=");
        GD0.m2536r(px1.f11642l, ", textDecoration=", sb);
        sb.append(px1.f11643m);
        sb.append(", shadow=");
        sb.append(px1.f11644n);
        sb.append(", drawStyle=");
        sb.append(px1.f11646p);
        sb.append(", textAlign=");
        C12787ql1 c12787ql1 = this.f4061b;
        sb.append((Object) J62.m3742a(c12787ql1.f55748a));
        sb.append(", textDirection=");
        sb.append((Object) C14157z72.m36284a(c12787ql1.f55749b));
        sb.append(", lineHeight=");
        sb.append((Object) M92.m4651e(c12787ql1.f55750c));
        sb.append(", textIndent=");
        sb.append(c12787ql1.f55751d);
        sb.append(", platformStyle=");
        sb.append(this.f4062c);
        sb.append(", lineHeightStyle=");
        sb.append(c12787ql1.f55753f);
        sb.append(", lineBreak=");
        sb.append((Object) C12074mO0.m32475a(c12787ql1.f55754g));
        sb.append(", hyphens=");
        sb.append((Object) C9108Il0.m3662a(c12787ql1.f55755h));
        sb.append(", textMotion=");
        sb.append(c12787ql1.f55756i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public F92(p000.PX1 r4, p000.C12787ql1 r5) {
        /*
            r3 = this;
            Qo1 r0 = r4.f11645o
            Bo1 r1 = r5.f55752e
            if (r0 != 0) goto La
            if (r1 != 0) goto La
            r0 = 0
            goto L10
        La:
            Vo1 r2 = new Vo1
            r2.<init>(r0, r1)
            r0 = r2
        L10:
            r3.<init>(r4, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.F92.<init>(PX1, ql1):void");
    }

    public F92(long j, long j2, C12432oc0 c12432oc0, AbstractC9087Ib0 abstractC9087Ib0, long j3, int i, long j4, int i2) {
        this(new PX1((i2 & 1) != 0 ? C8604zz.f62154g : j, (i2 & 2) != 0 ? M92.f9203c : j2, (i2 & 4) != 0 ? null : c12432oc0, (C11289hc0) null, (C11452ic0) null, (i2 & 32) != 0 ? null : abstractC9087Ib0, (String) null, (i2 & 128) != 0 ? M92.f9203c : j3, (C1377Um) null, (E82) null, (JQ0) null, C8604zz.f62154g, (C13506v72) null, (C13064sS1) null, (C9547Qo1) null), new C12787ql1((32768 & i2) != 0 ? 0 : i, 0, (i2 & 131072) != 0 ? M92.f9203c : j4, null, null, null, 0, 0, null), null);
    }
}
