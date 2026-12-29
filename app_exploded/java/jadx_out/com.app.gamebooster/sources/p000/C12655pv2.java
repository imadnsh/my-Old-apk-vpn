package p000;

/* renamed from: pv2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12655pv2 {

    /* renamed from: x */
    public static final String f55185x;

    /* renamed from: y */
    public static final C12732qP1 f55186y;

    /* renamed from: a */
    public final String f55187a;

    /* renamed from: b */
    public Vu2 f55188b;

    /* renamed from: c */
    public final String f55189c;

    /* renamed from: d */
    public final String f55190d;

    /* renamed from: e */
    public C8093sJ f55191e;

    /* renamed from: f */
    public final C8093sJ f55192f;

    /* renamed from: g */
    public long f55193g;

    /* renamed from: h */
    public long f55194h;

    /* renamed from: i */
    public long f55195i;

    /* renamed from: j */
    public C7876pE f55196j;

    /* renamed from: k */
    public final int f55197k;

    /* renamed from: l */
    public int f55198l;

    /* renamed from: m */
    public long f55199m;

    /* renamed from: n */
    public long f55200n;

    /* renamed from: o */
    public final long f55201o;

    /* renamed from: p */
    public final long f55202p;

    /* renamed from: q */
    public boolean f55203q;

    /* renamed from: r */
    public final int f55204r;

    /* renamed from: s */
    public final int f55205s;

    /* renamed from: t */
    public final int f55206t;

    /* renamed from: u */
    public final long f55207u;

    /* renamed from: v */
    public final int f55208v;

    /* renamed from: w */
    public final int f55209w;

    static {
        String m35990l = C13996y80.m35990l("WorkSpec");
        AbstractC10379bz0.m10864p(m35990l, "tagWithPrefix(\"WorkSpec\")");
        f55185x = m35990l;
        f55186y = new C12732qP1(19);
    }

    public C12655pv2(String str, Vu2 vu2, String str2, String str3, C8093sJ c8093sJ, C8093sJ c8093sJ2, long j, long j2, long j3, C7876pE c7876pE, int i, int i2, long j4, long j5, long j6, long j7, boolean z, int i3, int i4, int i5, long j8, int i6, int i7) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(vu2, "state");
        AbstractC10379bz0.m10865q(str2, "workerClassName");
        AbstractC10379bz0.m10865q(str3, "inputMergerClassName");
        AbstractC10379bz0.m10865q(c8093sJ, "input");
        AbstractC10379bz0.m10865q(c8093sJ2, "output");
        AbstractC10379bz0.m10865q(c7876pE, "constraints");
        AbstractC8432xM.m35732r(i2, "backoffPolicy");
        AbstractC8432xM.m35732r(i3, "outOfQuotaPolicy");
        this.f55187a = str;
        this.f55188b = vu2;
        this.f55189c = str2;
        this.f55190d = str3;
        this.f55191e = c8093sJ;
        this.f55192f = c8093sJ2;
        this.f55193g = j;
        this.f55194h = j2;
        this.f55195i = j3;
        this.f55196j = c7876pE;
        this.f55197k = i;
        this.f55198l = i2;
        this.f55199m = j4;
        this.f55200n = j5;
        this.f55201o = j6;
        this.f55202p = j7;
        this.f55203q = z;
        this.f55204r = i3;
        this.f55205s = i4;
        this.f55206t = i5;
        this.f55207u = j8;
        this.f55208v = i6;
        this.f55209w = i7;
    }

    /* renamed from: a */
    public final long m33446a() {
        return AbstractC12163mv2.m32554a(this.f55188b == Vu2.f16571a && this.f55197k > 0, this.f55197k, this.f55198l, this.f55199m, this.f55200n, this.f55205s, m33448c(), this.f55193g, this.f55195i, this.f55194h, this.f55207u);
    }

    /* renamed from: b */
    public final boolean m33447b() {
        return !AbstractC10379bz0.m10859k(C7876pE.f54646i, this.f55196j);
    }

    /* renamed from: c */
    public final boolean m33448c() {
        return this.f55194h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12655pv2)) {
            return false;
        }
        C12655pv2 c12655pv2 = (C12655pv2) obj;
        return AbstractC10379bz0.m10859k(this.f55187a, c12655pv2.f55187a) && this.f55188b == c12655pv2.f55188b && AbstractC10379bz0.m10859k(this.f55189c, c12655pv2.f55189c) && AbstractC10379bz0.m10859k(this.f55190d, c12655pv2.f55190d) && AbstractC10379bz0.m10859k(this.f55191e, c12655pv2.f55191e) && AbstractC10379bz0.m10859k(this.f55192f, c12655pv2.f55192f) && this.f55193g == c12655pv2.f55193g && this.f55194h == c12655pv2.f55194h && this.f55195i == c12655pv2.f55195i && AbstractC10379bz0.m10859k(this.f55196j, c12655pv2.f55196j) && this.f55197k == c12655pv2.f55197k && this.f55198l == c12655pv2.f55198l && this.f55199m == c12655pv2.f55199m && this.f55200n == c12655pv2.f55200n && this.f55201o == c12655pv2.f55201o && this.f55202p == c12655pv2.f55202p && this.f55203q == c12655pv2.f55203q && this.f55204r == c12655pv2.f55204r && this.f55205s == c12655pv2.f55205s && this.f55206t == c12655pv2.f55206t && this.f55207u == c12655pv2.f55207u && this.f55208v == c12655pv2.f55208v && this.f55209w == c12655pv2.f55209w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int m4799f = AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f((AbstractC0804Lz.m4582A(this.f55198l) + GD0.m2519a(this.f55197k, (this.f55196j.hashCode() + AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f((this.f55192f.hashCode() + ((this.f55191e.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c((this.f55188b.hashCode() + (this.f55187a.hashCode() * 31)) * 31, 31, this.f55189c), 31, this.f55190d)) * 31)) * 31, 31, this.f55193g), 31, this.f55194h), 31, this.f55195i)) * 31, 31)) * 31, 31, this.f55199m), 31, this.f55200n), 31, this.f55201o), 31, this.f55202p);
        boolean z = this.f55203q;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return Integer.hashCode(this.f55209w) + GD0.m2519a(this.f55208v, AbstractC9327Mm1.m4799f(GD0.m2519a(this.f55206t, GD0.m2519a(this.f55205s, (AbstractC0804Lz.m4582A(this.f55204r) + ((m4799f + i) * 31)) * 31, 31), 31), 31, this.f55207u), 31);
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("{WorkSpec: "), this.f55187a, '}');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C12655pv2(java.lang.String r35, p000.Vu2 r36, java.lang.String r37, java.lang.String r38, p000.C8093sJ r39, p000.C8093sJ r40, long r41, long r43, long r45, p000.C7876pE r47, int r48, int r49, long r50, long r52, long r54, long r56, boolean r58, int r59, int r60, long r61, int r63, int r64, int r65) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12655pv2.<init>(java.lang.String, Vu2, java.lang.String, java.lang.String, sJ, sJ, long, long, long, pE, int, int, long, long, long, long, boolean, int, int, long, int, int, int):void");
    }
}
