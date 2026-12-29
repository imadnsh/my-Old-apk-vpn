package p000;

import androidx.media3.common.PlaybackException;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: ZX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1691ZX implements Comparable {

    /* renamed from: b */
    public static final C1624YX f19391b = new C1624YX();

    /* renamed from: c */
    public static final long f19392c;

    /* renamed from: d */
    public static final long f19393d;

    /* renamed from: a */
    public final long f19394a;

    static {
        int i = AbstractC1959bY.f21853a;
        f19392c = Y51.m8433r(4611686018427387903L);
        f19393d = Y51.m8433r(-4611686018427387903L);
    }

    public /* synthetic */ C1691ZX(long j) {
        this.f19394a = j;
    }

    /* renamed from: a */
    public static final long m8995a(long j, long j2) {
        long j3 = PlaybackException.CUSTOM_ERROR_CODE_BASE;
        long j4 = j2 / j3;
        long j5 = j + j4;
        if (-4611686018426L > j5 || j5 >= 4611686018427L) {
            return Y51.m8433r(C10987fk0.m29589s(j5, -4611686018427387903L, 4611686018427387903L));
        }
        return Y51.m8435t((j5 * j3) + (j2 - (j4 * j3)));
    }

    /* renamed from: b */
    public static final void m8996b(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            String m35604P0 = AbstractC13814x12.m35604P0(i3, String.valueOf(i2));
            int i4 = -1;
            int length = m35604P0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (m35604P0.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) m35604P0, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) m35604P0, 0, i6);
            }
        }
        sb.append(str);
    }

    /* renamed from: c */
    public static final /* synthetic */ C1691ZX m8997c(long j) {
        return new C1691ZX(j);
    }

    /* renamed from: d */
    public static int m8998d(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return AbstractC10379bz0.m10870v(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    /* renamed from: e */
    public static final boolean m8999e(long j, long j2) {
        return j == j2;
    }

    /* renamed from: f */
    public static final long m9000f(long j) {
        return ((((int) j) & 1) != 1 || m9002h(j)) ? m9005k(j, EnumC6439dY.f43421d) : j >> 1;
    }

    /* renamed from: g */
    public static final int m9001g(long j) {
        if (m9002h(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * PlaybackException.CUSTOM_ERROR_CODE_BASE : (j >> 1) % 1000000000);
    }

    /* renamed from: h */
    public static final boolean m9002h(long j) {
        return j == f19392c || j == f19393d;
    }

    /* renamed from: i */
    public static final long m9003i(long j, long j2) {
        if (m9002h(j)) {
            if (!m9002h(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m9002h(j2)) {
            return j2;
        }
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? m8995a(j >> 1, j2 >> 1) : m8995a(j2 >> 1, j >> 1);
        }
        long j3 = (j >> 1) + (j2 >> 1);
        return i == 0 ? (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) ? Y51.m8433r(j3 / PlaybackException.CUSTOM_ERROR_CODE_BASE) : Y51.m8435t(j3) : Y51.m8434s(j3);
    }

    /* renamed from: j */
    public static final double m9004j(long j, EnumC6439dY enumC6439dY) {
        AbstractC10379bz0.m10865q(enumC6439dY, "unit");
        if (j == f19392c) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == f19393d) {
            return Double.NEGATIVE_INFINITY;
        }
        return AbstractC10075a61.m9213z(j >> 1, (((int) j) & 1) == 0 ? EnumC6439dY.f43419b : EnumC6439dY.f43421d, enumC6439dY);
    }

    /* renamed from: k */
    public static final long m9005k(long j, EnumC6439dY enumC6439dY) {
        AbstractC10379bz0.m10865q(enumC6439dY, "unit");
        if (j == f19392c) {
            return Long.MAX_VALUE;
        }
        if (j == f19393d) {
            return Long.MIN_VALUE;
        }
        return AbstractC10075a61.m9126A(j >> 1, (((int) j) & 1) == 0 ? EnumC6439dY.f43419b : EnumC6439dY.f43421d, enumC6439dY);
    }

    /* renamed from: l */
    public static String m9006l(long j) {
        long j2;
        int m9005k;
        if (j == 0) {
            return "0s";
        }
        if (j == f19392c) {
            return "Infinity";
        }
        if (j == f19393d) {
            return "-Infinity";
        }
        int i = 0;
        boolean z = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        long m9007m = j < 0 ? m9007m(j) : j;
        long m9005k2 = m9005k(m9007m, EnumC6439dY.f43425h);
        int m9005k3 = m9002h(m9007m) ? 0 : (int) (m9005k(m9007m, EnumC6439dY.f43424g) % 24);
        if (m9002h(m9007m)) {
            j2 = 0;
            m9005k = 0;
        } else {
            j2 = 0;
            m9005k = (int) (m9005k(m9007m, EnumC6439dY.f43423f) % 60);
        }
        int m9005k4 = m9002h(m9007m) ? 0 : (int) (m9005k(m9007m, EnumC6439dY.f43422e) % 60);
        int m9001g = m9001g(m9007m);
        boolean z2 = m9005k2 != j2;
        boolean z3 = m9005k3 != 0;
        boolean z4 = m9005k != 0;
        boolean z5 = (m9005k4 == 0 && m9001g == 0) ? false : true;
        if (z2) {
            sb.append(m9005k2);
            sb.append('d');
            i = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(m9005k3);
            sb.append('h');
            i = i2;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(m9005k);
            sb.append('m');
            i = i3;
        }
        if (z5) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (m9005k4 != 0 || z2 || z3 || z4) {
                m8996b(sb, m9005k4, m9001g, 9, "s", false);
            } else if (m9001g >= 1000000) {
                m8996b(sb, m9001g / PlaybackException.CUSTOM_ERROR_CODE_BASE, m9001g % PlaybackException.CUSTOM_ERROR_CODE_BASE, 6, "ms", false);
            } else if (m9001g >= 1000) {
                m8996b(sb, m9001g / 1000, m9001g % 1000, 3, "us", false);
            } else {
                sb.append(m9001g);
                sb.append("ns");
            }
            i = i4;
        }
        if (z && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    /* renamed from: m */
    public static final long m9007m(long j) {
        long j2 = ((-(j >> 1)) << 1) + (((int) j) & 1);
        int i = AbstractC1959bY.f21853a;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return m8998d(this.f19394a, ((C1691ZX) obj).f19394a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1691ZX) {
            return this.f19394a == ((C1691ZX) obj).f19394a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f19394a);
    }

    public final String toString() {
        return m9006l(this.f19394a);
    }
}
