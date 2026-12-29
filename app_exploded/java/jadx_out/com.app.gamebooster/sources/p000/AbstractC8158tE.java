package p000;

/* renamed from: tE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC8158tE {
    /* renamed from: a */
    public static final long m34611a(int i, int i2, int i3, int i4) {
        if (!((i3 >= 0) & (i2 >= i) & (i4 >= i3) & (i >= 0))) {
            AbstractC13471uw0.m35010a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return m34618h(i, i2, i3, i4);
    }

    /* renamed from: b */
    public static /* synthetic */ long m34612b(int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 8) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return m34611a(0, i, 0, i2);
    }

    /* renamed from: c */
    public static final int m34613c(int i) {
        if (i < 8191) {
            return 13;
        }
        if (i < 32767) {
            return 15;
        }
        if (i < 65535) {
            return 16;
        }
        return i < 262143 ? 18 : 255;
    }

    /* renamed from: d */
    public static final long m34614d(long j, long j2) {
        int i = (int) (j2 >> 32);
        int m33515j = C7945qE.m33515j(j);
        int m33513h = C7945qE.m33513h(j);
        if (i < m33515j) {
            i = m33515j;
        }
        if (i <= m33513h) {
            m33513h = i;
        }
        int i2 = (int) (j2 & 4294967295L);
        int m33514i = C7945qE.m33514i(j);
        int m33512g = C7945qE.m33512g(j);
        if (i2 < m33514i) {
            i2 = m33514i;
        }
        if (i2 <= m33512g) {
            m33512g = i2;
        }
        return (m33513h << 32) | (m33512g & 4294967295L);
    }

    /* renamed from: e */
    public static final long m34615e(long j, long j2) {
        int m33515j = C7945qE.m33515j(j);
        int m33513h = C7945qE.m33513h(j);
        int m33514i = C7945qE.m33514i(j);
        int m33512g = C7945qE.m33512g(j);
        int m33515j2 = C7945qE.m33515j(j2);
        if (m33515j2 < m33515j) {
            m33515j2 = m33515j;
        }
        if (m33515j2 > m33513h) {
            m33515j2 = m33513h;
        }
        int m33513h2 = C7945qE.m33513h(j2);
        if (m33513h2 >= m33515j) {
            m33515j = m33513h2;
        }
        if (m33515j <= m33513h) {
            m33513h = m33515j;
        }
        int m33514i2 = C7945qE.m33514i(j2);
        if (m33514i2 < m33514i) {
            m33514i2 = m33514i;
        }
        if (m33514i2 > m33512g) {
            m33514i2 = m33512g;
        }
        int m33512g2 = C7945qE.m33512g(j2);
        if (m33512g2 >= m33514i) {
            m33514i = m33512g2;
        }
        if (m33514i <= m33512g) {
            m33512g = m33514i;
        }
        return m34611a(m33515j2, m33513h, m33514i2, m33512g);
    }

    /* renamed from: f */
    public static final int m34616f(int i, long j) {
        int m33514i = C7945qE.m33514i(j);
        int m33512g = C7945qE.m33512g(j);
        if (i < m33514i) {
            i = m33514i;
        }
        return i > m33512g ? m33512g : i;
    }

    /* renamed from: g */
    public static final int m34617g(int i, long j) {
        int m33515j = C7945qE.m33515j(j);
        int m33513h = C7945qE.m33513h(j);
        if (i < m33515j) {
            i = m33515j;
        }
        return i > m33513h ? m33513h : i;
    }

    /* renamed from: h */
    public static final long m34618h(int i, int i2, int i3, int i4) {
        int i5 = i4 == Integer.MAX_VALUE ? i3 : i4;
        int m34613c = m34613c(i5);
        int i6 = i2 == Integer.MAX_VALUE ? i : i2;
        int m34613c2 = m34613c(i6);
        if (m34613c + m34613c2 > 31) {
            m34621k(i6, i5);
        }
        int i7 = i2 + 1;
        int i8 = i4 + 1;
        int i9 = m34613c2 - 13;
        return ((i7 & (~(i7 >> 31))) << 33) | ((i9 >> 1) + (i9 & 1)) | (i << 2) | (i3 << (m34613c2 + 2)) | ((i8 & (~(i8 >> 31))) << (m34613c2 + 33));
    }

    /* renamed from: i */
    public static final long m34619i(int i, int i2, long j) {
        int m33515j = C7945qE.m33515j(j) + i;
        if (m33515j < 0) {
            m33515j = 0;
        }
        int m33513h = C7945qE.m33513h(j);
        if (m33513h != Integer.MAX_VALUE && (m33513h = m33513h + i) < 0) {
            m33513h = 0;
        }
        int m33514i = C7945qE.m33514i(j) + i2;
        if (m33514i < 0) {
            m33514i = 0;
        }
        int m33512g = C7945qE.m33512g(j);
        return m34611a(m33515j, m33513h, m33514i, (m33512g == Integer.MAX_VALUE || (m33512g = m33512g + i2) >= 0) ? m33512g : 0);
    }

    /* renamed from: j */
    public static /* synthetic */ long m34620j(int i, int i2, int i3, long j) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return m34619i(i, i2, j);
    }

    /* renamed from: k */
    public static final void m34621k(int i, int i2) {
        throw new IllegalArgumentException(GD0.m2525g(i, "Can't represent a width of ", i2, " and height of ", " in Constraints"));
    }

    /* renamed from: l */
    public static final Void m34622l(int i) {
        throw new IllegalArgumentException(GD0.m2526h(i, "Can't represent a size of ", " in Constraints"));
    }
}
