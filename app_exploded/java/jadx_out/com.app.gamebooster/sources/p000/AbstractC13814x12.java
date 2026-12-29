package p000;

import com.ironsource.C5266r2;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: x12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC13814x12 extends E12 {
    /* renamed from: A0 */
    public static String m35589A0(int i, String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(GD0.m2526h(i, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        String substring = str.substring(i);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: B0 */
    public static String m35590B0(int i, String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(GD0.m2526h(i, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length() - i;
        if (length < 0) {
            length = 0;
        }
        return m35625k1(length, str);
    }

    /* renamed from: C0 */
    public static boolean m35591C0(CharSequence charSequence, String str) {
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        return charSequence instanceof String ? E12.m1724k0((String) charSequence, str, false) : m35605Q0(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    /* renamed from: D0 */
    public static boolean m35592D0(String str, char c) {
        AbstractC10379bz0.m10865q(str, "<this>");
        return str.length() > 0 && AbstractC10379bz0.m10820C(str.charAt(m35593E0(str)), c, false);
    }

    /* renamed from: E0 */
    public static int m35593E0(CharSequence charSequence) {
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* renamed from: F0 */
    public static final int m35594F0(CharSequence charSequence, String str, int i, boolean z) {
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        AbstractC10379bz0.m10865q(str, "string");
        return (z || !(charSequence instanceof String)) ? m35595G0(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    /* renamed from: G0 */
    public static final int m35595G0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        C14287zx0 c14287zx0;
        if (z2) {
            int m35593E0 = m35593E0(charSequence);
            if (i > m35593E0) {
                i = m35593E0;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            c14287zx0 = new C14287zx0(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            c14287zx0 = new C8754Bx0(i, i2, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = c14287zx0.f62139c;
        int i4 = c14287zx0.f62138b;
        int i5 = c14287zx0.f62137a;
        if (!z3 || !(charSequence2 instanceof String)) {
            boolean z4 = z;
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z5 = z4;
                    z4 = z5;
                    if (!m35605Q0(charSequence4, 0, charSequence3, i5, charSequence2.length(), z5)) {
                        if (i5 == i4) {
                            break;
                        }
                        i5 += i3;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    } else {
                        return i5;
                    }
                }
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            int i6 = i5;
            while (true) {
                String str = (String) charSequence2;
                boolean z6 = z;
                if (!E12.m1729p0(0, i6, str.length(), str, (String) charSequence, z6)) {
                    if (i6 == i4) {
                        break;
                    }
                    i6 += i3;
                    z = z6;
                } else {
                    return i6;
                }
            }
        }
        return -1;
    }

    /* renamed from: H0 */
    public static int m35596H0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        return !(charSequence instanceof String) ? m35598J0(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    /* renamed from: I0 */
    public static /* synthetic */ int m35597I0(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m35594F0(charSequence, str, i, z);
    }

    /* renamed from: J0 */
    public static final int m35598J0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(AbstractC7626li.m32271I0(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int m35593E0 = m35593E0(charSequence);
        if (i > m35593E0) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (AbstractC10379bz0.m10820C(c, charAt, z)) {
                    return i;
                }
            }
            if (i == m35593E0) {
                return -1;
            }
            i++;
        }
    }

    /* renamed from: K0 */
    public static boolean m35599K0(CharSequence charSequence) {
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        for (int i = 0; i < charSequence.length(); i++) {
            if (!AbstractC10379bz0.m10830M(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: L0 */
    public static char m35600L0(CharSequence charSequence) {
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(m35593E0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* renamed from: M0 */
    public static int m35601M0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = m35593E0(charSequence);
        }
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        return !(charSequence instanceof String) ? m35603O0(charSequence, new char[]{c}, i) : ((String) charSequence).lastIndexOf(c, i);
    }

    /* renamed from: N0 */
    public static int m35602N0(CharSequence charSequence, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = m35593E0(charSequence);
        }
        int i3 = i;
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        AbstractC10379bz0.m10865q(str, "string");
        return !(charSequence instanceof String) ? m35595G0(charSequence, str, i3, 0, false, true) : ((String) charSequence).lastIndexOf(str, i3);
    }

    /* renamed from: O0 */
    public static final int m35603O0(CharSequence charSequence, char[] cArr, int i) {
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        if (cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(AbstractC7626li.m32271I0(cArr), i);
        }
        int m35593E0 = m35593E0(charSequence);
        if (i > m35593E0) {
            i = m35593E0;
        }
        while (-1 < i) {
            char charAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (AbstractC10379bz0.m10820C(c, charAt, false)) {
                    return i;
                }
            }
            i--;
        }
        return -1;
    }

    /* renamed from: P0 */
    public static String m35604P0(int i, String str) {
        CharSequence charSequence;
        AbstractC10379bz0.m10865q(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(GD0.m2526h(i, "Desired length ", " is less than zero."));
        }
        if (i <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequence = sb;
        }
        return charSequence.toString();
    }

    /* renamed from: Q0 */
    public static final boolean m35605Q0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        AbstractC10379bz0.m10865q(charSequence2, C5266r2.f37146d);
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!AbstractC10379bz0.m10820C(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: R0 */
    public static String m35606R0(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(str2, "prefix");
        if (!m35614Z0(str2, str)) {
            return str;
        }
        String substring = str.substring(str2.length());
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: S0 */
    public static String m35607S0(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "<this>");
        if (!m35591C0(str, str2)) {
            return str;
        }
        String substring = str.substring(0, str.length() - str2.length());
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: T0 */
    public static String m35608T0(String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        if (str.length() < 2 || !m35614Z0("\"", str) || !m35591C0(str, "\"")) {
            return str;
        }
        String substring = str.substring(1, str.length() - 1);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: U0 */
    public static StringBuilder m35609U0(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        AbstractC10379bz0.m10865q(charSequence2, "replacement");
        if (i2 < i) {
            throw new IndexOutOfBoundsException(GD0.m2525g(i2, "End index (", i, ") is less than start index (", ")."));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, i);
        sb.append(charSequence2);
        sb.append(charSequence, i2, charSequence.length());
        return sb;
    }

    /* renamed from: V0 */
    public static final void m35610V0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Limit must be non-negative, but was ").toString());
        }
    }

    /* renamed from: W0 */
    public static final List m35611W0(CharSequence charSequence, String str, int i) {
        m35610V0(i);
        int m35594F0 = m35594F0(charSequence, str, 0, false);
        if (m35594F0 == -1 || i == 1) {
            return Uv2.m7483R(charSequence.toString());
        }
        boolean z = i > 0;
        int i2 = 10;
        if (z && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        do {
            arrayList.add(charSequence.subSequence(i3, m35594F0).toString());
            i3 = str.length() + m35594F0;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            m35594F0 = m35594F0(charSequence, str, i3, false);
        } while (m35594F0 != -1);
        arrayList.add(charSequence.subSequence(i3, charSequence.length()).toString());
        return arrayList;
    }

    /* renamed from: X0 */
    public static List m35612X0(CharSequence charSequence, String[] strArr, int i) {
        int i2 = (i & 4) != 0 ? 0 : 2;
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return m35611W0(charSequence, str, i2);
            }
        }
        m35610V0(i2);
        C1751aR<C8754Bx0> c1751aR = new C1751aR(charSequence, i2, new C11471ii1(AbstractC7626li.m32282a0(strArr)));
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(new C7755ni(c1751aR, 3), 10));
        for (C8754Bx0 c8754Bx0 : c1751aR) {
            AbstractC10379bz0.m10865q(c8754Bx0, "range");
            arrayList.add(charSequence.subSequence(c8754Bx0.f62137a, c8754Bx0.f62138b + 1).toString());
        }
        return arrayList;
    }

    /* renamed from: Y0 */
    public static List m35613Y0(String str, char[] cArr) {
        AbstractC10379bz0.m10865q(str, "<this>");
        if (cArr.length == 1) {
            return m35611W0(str, String.valueOf(cArr[0]), 0);
        }
        m35610V0(0);
        C1751aR<C8754Bx0> c1751aR = new C1751aR(str, 0, new C2025ca(cArr, 15));
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(new C7755ni(c1751aR, 3), 10));
        for (C8754Bx0 c8754Bx0 : c1751aR) {
            AbstractC10379bz0.m10865q(c8754Bx0, "range");
            arrayList.add(str.subSequence(c8754Bx0.f62137a, c8754Bx0.f62138b + 1).toString());
        }
        return arrayList;
    }

    /* renamed from: Z0 */
    public static boolean m35614Z0(CharSequence charSequence, String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(charSequence, "prefix");
        return charSequence instanceof String ? E12.m1735v0(str, (String) charSequence, false) : m35605Q0(str, 0, charSequence, 0, charSequence.length(), false);
    }

    /* renamed from: a1 */
    public static boolean m35615a1(String str, char c) {
        AbstractC10379bz0.m10865q(str, "<this>");
        return str.length() > 0 && AbstractC10379bz0.m10820C(str.charAt(0), c, false);
    }

    /* renamed from: b1 */
    public static String m35616b1(char c, String str, String str2) {
        int m35596H0 = m35596H0(str, c, 0, 6);
        if (m35596H0 == -1) {
            return str2;
        }
        String substring = str.substring(m35596H0 + 1, str.length());
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: c1 */
    public static String m35617c1(String str, String str2) {
        AbstractC10379bz0.m10865q(str2, "delimiter");
        int m35597I0 = m35597I0(str, str2, 0, false, 6);
        if (m35597I0 == -1) {
            return str;
        }
        String substring = str.substring(str2.length() + m35597I0, str.length());
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: d1 */
    public static String m35618d1(char c, String str, String str2) {
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(str2, "missingDelimiterValue");
        int m35601M0 = m35601M0(str, c, 0, 6);
        if (m35601M0 == -1) {
            return str2;
        }
        String substring = str.substring(m35601M0 + 1, str.length());
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: e1 */
    public static String m35619e1(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(str, "missingDelimiterValue");
        int m35602N0 = m35602N0(str, str2, 0, 6);
        if (m35602N0 == -1) {
            return str;
        }
        String substring = str.substring(str2.length() + m35602N0, str.length());
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: f1 */
    public static String m35620f1(String str, char c) {
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(str, "missingDelimiterValue");
        int m35596H0 = m35596H0(str, c, 0, 6);
        if (m35596H0 == -1) {
            return str;
        }
        String substring = str.substring(0, m35596H0);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: g1 */
    public static String m35621g1(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(str, "missingDelimiterValue");
        int m35597I0 = m35597I0(str, str2, 0, false, 6);
        if (m35597I0 == -1) {
            return str;
        }
        String substring = str.substring(0, m35597I0);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: h1 */
    public static String m35622h1(char c, String str, String str2) {
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(str2, "missingDelimiterValue");
        int m35601M0 = m35601M0(str, c, 0, 6);
        if (m35601M0 == -1) {
            return str2;
        }
        String substring = str.substring(0, m35601M0);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: i1 */
    public static String m35623i1(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10865q(str3, "missingDelimiterValue");
        int m35602N0 = m35602N0(str, str2, 0, 6);
        if (m35602N0 == -1) {
            return str3;
        }
        String substring = str.substring(0, m35602N0);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: k1 */
    public static String m35625k1(int i, String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(GD0.m2526h(i, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        String substring = str.substring(0, i);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: l1 */
    public static String m35626l1(int i, String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(GD0.m2526h(i, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        String substring = str.substring(length - i);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: m1 */
    public static Boolean m35627m1(String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        if (str.equals("true")) {
            return Boolean.TRUE;
        }
        if (str.equals("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* renamed from: n1 */
    public static CharSequence m35628n1(CharSequence charSequence) {
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean m10830M = AbstractC10379bz0.m10830M(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!m10830M) {
                    break;
                }
                length--;
            } else if (m10830M) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    /* renamed from: o1 */
    public static String m35629o1(String str, char... cArr) {
        AbstractC10379bz0.m10865q(str, "<this>");
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            char charAt = str.charAt(!z ? i : length);
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    i2 = -1;
                    break;
                }
                if (charAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            boolean z2 = i2 >= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    /* renamed from: p1 */
    public static String m35630p1(String str, char... cArr) {
        CharSequence charSequence;
        AbstractC10379bz0.m10865q(str, "<this>");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                char charAt = str.charAt(length);
                int length2 = cArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        i2 = -1;
                        break;
                    }
                    if (charAt == cArr[i2]) {
                        break;
                    }
                    i2++;
                }
                if (!(i2 >= 0)) {
                    charSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        charSequence = "";
        return charSequence.toString();
    }

    /* renamed from: y0 */
    public static boolean m35631y0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        AbstractC10379bz0.m10865q(charSequence2, C5266r2.f37146d);
        if (charSequence2 instanceof String) {
            if (m35597I0(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (m35595G0(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: z0 */
    public static boolean m35632z0(CharSequence charSequence, char c) {
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        return m35596H0(charSequence, c, 0, 2) >= 0;
    }
}
