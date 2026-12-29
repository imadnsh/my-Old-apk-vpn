package p000;

import androidx.media3.common.C1848C;
import com.ironsource.C5266r2;
import org.apache.commons.p027io.FilenameUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class E12 extends D12 {
    /* renamed from: i0 */
    public static String m1722i0(char[] cArr, int i, int i2) {
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int length = cArr.length;
        c6667h1.getClass();
        C6667h1.m29973a(i, i2, length);
        return new String(cArr, i, i2 - i);
    }

    /* renamed from: j0 */
    public static String m1723j0(byte[] bArr) {
        return new String(bArr, AbstractC6595fw.f45310a);
    }

    /* renamed from: k0 */
    public static boolean m1724k0(String str, String str2, boolean z) {
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(str2, "suffix");
        return !z ? str.endsWith(str2) : m1729p0(str.length() - str2.length(), 0, str2.length(), str, str2, true);
    }

    /* renamed from: m0 */
    public static boolean m1726m0(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* renamed from: n0 */
    public static void m1727n0() {
        AbstractC10379bz0.m10864p(String.CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
    }

    /* renamed from: o0 */
    public static final void m1728o0(String str) {
        throw new NumberFormatException(AbstractC9327Mm1.m4803j('\'', "Invalid number format: '", str));
    }

    /* renamed from: p0 */
    public static boolean m1729p0(int i, int i2, int i3, String str, String str2, boolean z) {
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(str2, C5266r2.f37146d);
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    /* renamed from: q0 */
    public static String m1730q0(int i, String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + FilenameUtils.EXTENSION_SEPARATOR).toString());
        }
        if (i == 0) {
            return "";
        }
        int i2 = 1;
        if (i == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char charAt = str.charAt(0);
            char[] cArr = new char[i];
            for (int i3 = 0; i3 < i; i3++) {
                cArr[i3] = charAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(str.length() * i);
        if (1 <= i) {
            while (true) {
                sb.append((CharSequence) str);
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10862n(sb2);
        return sb2;
    }

    /* renamed from: r0 */
    public static String m1731r0(String str, char c, char c2) {
        AbstractC10379bz0.m10865q(str, "<this>");
        String replace = str.replace(c, c2);
        AbstractC10379bz0.m10864p(replace, "replace(...)");
        return replace;
    }

    /* renamed from: s0 */
    public static String m1732s0(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(str2, "oldValue");
        AbstractC10379bz0.m10865q(str3, "newValue");
        int m35594F0 = AbstractC13814x12.m35594F0(str, str2, 0, false);
        if (m35594F0 < 0) {
            return str;
        }
        int length = str2.length();
        int i = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, m35594F0);
            sb.append(str3);
            i2 = m35594F0 + length;
            if (m35594F0 >= str.length()) {
                break;
            }
            m35594F0 = AbstractC13814x12.m35594F0(str, str2, m35594F0 + i, false);
        } while (m35594F0 > 0);
        sb.append((CharSequence) str, i2, str.length());
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    /* renamed from: t0 */
    public static String m1733t0(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "<this>");
        int m35597I0 = AbstractC13814x12.m35597I0(str, str2, 0, false, 2);
        return m35597I0 < 0 ? str : AbstractC13814x12.m35609U0(str, m35597I0, str2.length() + m35597I0, str3).toString();
    }

    /* renamed from: u0 */
    public static boolean m1734u0(int i, String str, boolean z, String str2) {
        AbstractC10379bz0.m10865q(str, "<this>");
        return !z ? str.startsWith(str2, i) : m1729p0(i, 0, str2.length(), str, str2, z);
    }

    /* renamed from: v0 */
    public static boolean m1735v0(String str, String str2, boolean z) {
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(str2, "prefix");
        return !z ? str.startsWith(str2) : m1729p0(0, 0, str2.length(), str, str2, z);
    }

    /* renamed from: w0 */
    public static Integer m1736w0(String str) {
        boolean z;
        int i;
        int i2;
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10867s(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char charAt = str.charAt(0);
        int m10869u = AbstractC10379bz0.m10869u(charAt, 48);
        int i4 = C1848C.RATE_UNSET_INT;
        if (m10869u < 0) {
            i = 1;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                z = false;
            } else {
                if (charAt != '-') {
                    return null;
                }
                i4 = Integer.MIN_VALUE;
                z = true;
            }
        } else {
            z = false;
            i = 0;
        }
        int i5 = -59652323;
        while (i < length) {
            int digit = Character.digit((int) str.charAt(i), 10);
            if (digit < 0) {
                return null;
            }
            if ((i3 < i5 && (i5 != -59652323 || i3 < (i5 = i4 / 10))) || (i2 = i3 * 10) < i4 + digit) {
                return null;
            }
            i3 = i2 - digit;
            i++;
        }
        return z ? Integer.valueOf(i3) : Integer.valueOf(-i3);
    }

    /* renamed from: x0 */
    public static Long m1737x0(String str) {
        boolean z;
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10867s(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char charAt = str.charAt(0);
        int m10869u = AbstractC10379bz0.m10869u(charAt, 48);
        long j = C1848C.TIME_UNSET;
        if (m10869u < 0) {
            z = true;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                z = false;
                i = 1;
            } else {
                if (charAt != '-') {
                    return null;
                }
                j = Long.MIN_VALUE;
                i = 1;
            }
        } else {
            z = false;
        }
        long j2 = 0;
        long j3 = -256204778801521550L;
        while (i < length) {
            int digit = Character.digit((int) str.charAt(i), 10);
            if (digit < 0) {
                return null;
            }
            if (j2 < j3) {
                if (j3 != -256204778801521550L) {
                    return null;
                }
                j3 = j / 10;
                if (j2 < j3) {
                    return null;
                }
            }
            long j4 = j2 * 10;
            long j5 = digit;
            if (j4 < j + j5) {
                return null;
            }
            j2 = j4 - j5;
            i++;
        }
        return z ? Long.valueOf(j2) : Long.valueOf(-j2);
    }
}
