package p000;

/* renamed from: ak0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10171ak0 {

    /* renamed from: a */
    public static final int[] f20304a;

    /* renamed from: b */
    public static final long[] f20305b;

    static {
        int[] iArr = new int[256];
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = "0123456789abcdef".charAt(i2 & 15) | ("0123456789abcdef".charAt(i2 >> 4) << '\b');
        }
        f20304a = iArr;
        int[] iArr2 = new int[256];
        for (int i3 = 0; i3 < 256; i3++) {
            iArr2[i3] = "0123456789ABCDEF".charAt(i3 & 15) | ("0123456789ABCDEF".charAt(i3 >> 4) << '\b');
        }
        int[] iArr3 = new int[256];
        for (int i4 = 0; i4 < 256; i4++) {
            iArr3[i4] = -1;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i5)] = i6;
            i5++;
            i6++;
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i7)] = i8;
            i7++;
            i8++;
        }
        long[] jArr = new long[256];
        for (int i9 = 0; i9 < 256; i9++) {
            jArr[i9] = -1;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i10)] = i11;
            i10++;
            i11++;
        }
        int i12 = 0;
        while (i < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i)] = i12;
            i++;
            i12++;
        }
        f20305b = jArr;
    }

    /* renamed from: a */
    public static final void m9353a(int i, int i2, String str) {
        int i3 = i2 - i;
        if (i3 < 1) {
            String substring = str.substring(i, i2);
            AbstractC10379bz0.m10864p(substring, "substring(...)");
            throw new NumberFormatException("Expected at least 1 hexadecimal digits at index " + i + ", but was \"" + substring + "\" of length " + i3);
        }
        if (i3 > 16) {
            int i4 = (i3 + i) - 16;
            while (i < i4) {
                if (str.charAt(i) != '0') {
                    StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Expected the hexadecimal digit '0' at index ", ", but was '");
                    m4814u.append(str.charAt(i));
                    m4814u.append("'.\nThe result won't fit the type being parsed.");
                    throw new NumberFormatException(m4814u.toString());
                }
                i++;
            }
        }
    }

    /* renamed from: b */
    public static long m9354b(int i, int i2, String str) {
        C10661dk0 c10661dk0 = C10661dk0.f43571d;
        AbstractC10379bz0.m10865q(c10661dk0, "format");
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int length = str.length();
        c6667h1.getClass();
        C6667h1.m29973a(i, i2, length);
        if (c10661dk0.f43574c.f22753a) {
            m9353a(i, i2, str);
            return m9355c(i, i2, str);
        }
        if (i2 - i > 0) {
            m9353a(i, i2, str);
            return m9355c(i, i2, str);
        }
        String substring = str.substring(i, i2);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        throw new NumberFormatException("Expected a hexadecimal number with prefix \"\" and suffix \"\", but was ".concat(substring));
    }

    /* renamed from: c */
    public static final long m9355c(int i, int i2, String str) {
        long j = 0;
        while (i < i2) {
            long j2 = j << 4;
            char charAt = str.charAt(i);
            if ((charAt >>> '\b') == 0) {
                long j3 = f20305b[charAt];
                if (j3 >= 0) {
                    j = j2 | j3;
                    i++;
                }
            }
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Expected a hexadecimal digit at index ", ", but was ");
            m4814u.append(str.charAt(i));
            throw new NumberFormatException(m4814u.toString());
        }
        return j;
    }
}
