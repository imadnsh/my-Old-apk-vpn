package p000;

/* renamed from: qE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7945qE {

    /* renamed from: a */
    public final long f55405a;

    public /* synthetic */ C7945qE(long j) {
        this.f55405a = j;
    }

    /* renamed from: a */
    public static long m33506a(long j, int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = m33515j(j);
        }
        if ((i5 & 2) != 0) {
            i2 = m33513h(j);
        }
        if ((i5 & 4) != 0) {
            i3 = m33514i(j);
        }
        if ((i5 & 8) != 0) {
            i4 = m33512g(j);
        }
        if (i2 < i || i4 < i3 || i < 0 || i3 < 0) {
            AbstractC13471uw0.m35010a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return AbstractC8158tE.m34618h(i, i2, i3, i4);
    }

    /* renamed from: b */
    public static final boolean m33507b(long j, long j2) {
        return j == j2;
    }

    /* renamed from: c */
    public static final boolean m33508c(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        return (((int) (j >> (i2 + 46))) & ((1 << (18 - i2)) - 1)) != 0;
    }

    /* renamed from: d */
    public static final boolean m33509d(long j) {
        int i = (int) (3 & j);
        return (((int) (j >> 33)) & ((1 << (((((i & 2) >> 1) * 3) + ((i & 1) << 1)) + 13)) - 1)) != 0;
    }

    /* renamed from: e */
    public static final boolean m33510e(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        int i3 = (1 << (18 - i2)) - 1;
        int i4 = ((int) (j >> (i2 + 15))) & i3;
        int i5 = ((int) (j >> (i2 + 46))) & i3;
        return i4 == (i5 == 0 ? Integer.MAX_VALUE : i5 - 1);
    }

    /* renamed from: f */
    public static final boolean m33511f(long j) {
        int i = (int) (3 & j);
        int i2 = (1 << (((((i & 2) >> 1) * 3) + ((i & 1) << 1)) + 13)) - 1;
        int i3 = ((int) (j >> 2)) & i2;
        int i4 = ((int) (j >> 33)) & i2;
        return i3 == (i4 == 0 ? Integer.MAX_VALUE : i4 - 1);
    }

    /* renamed from: g */
    public static final int m33512g(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        int i3 = ((int) (j >> (i2 + 46))) & ((1 << (18 - i2)) - 1);
        if (i3 == 0) {
            return Integer.MAX_VALUE;
        }
        return i3 - 1;
    }

    /* renamed from: h */
    public static final int m33513h(long j) {
        int i = (int) (3 & j);
        int i2 = (int) (j >> 33);
        int i3 = i2 & ((1 << (((((i & 2) >> 1) * 3) + ((i & 1) << 1)) + 13)) - 1);
        if (i3 == 0) {
            return Integer.MAX_VALUE;
        }
        return i3 - 1;
    }

    /* renamed from: i */
    public static final int m33514i(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        return ((int) (j >> (i2 + 15))) & ((1 << (18 - i2)) - 1);
    }

    /* renamed from: j */
    public static final int m33515j(long j) {
        int i = (int) (3 & j);
        return ((int) (j >> 2)) & ((1 << (((((i & 2) >> 1) * 3) + ((i & 1) << 1)) + 13)) - 1);
    }

    /* renamed from: k */
    public static String m33516k(long j) {
        int m33513h = m33513h(j);
        String valueOf = m33513h == Integer.MAX_VALUE ? "Infinity" : String.valueOf(m33513h);
        int m33512g = m33512g(j);
        String valueOf2 = m33512g != Integer.MAX_VALUE ? String.valueOf(m33512g) : "Infinity";
        StringBuilder sb = new StringBuilder("Constraints(minWidth = ");
        sb.append(m33515j(j));
        sb.append(", maxWidth = ");
        sb.append(valueOf);
        sb.append(", minHeight = ");
        sb.append(m33514i(j));
        sb.append(", maxHeight = ");
        return GD0.m2531m(sb, valueOf2, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7945qE) {
            return this.f55405a == ((C7945qE) obj).f55405a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f55405a);
    }

    public final String toString() {
        return m33516k(this.f55405a);
    }
}
