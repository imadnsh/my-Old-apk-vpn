package p000;

import java.math.RoundingMode;
import java.util.Arrays;

/* renamed from: om */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7836om {

    /* renamed from: a */
    public final String f54259a;

    /* renamed from: b */
    public final char[] f54260b;

    /* renamed from: c */
    public final int f54261c;

    /* renamed from: d */
    public final int f54262d;

    /* renamed from: e */
    public final int f54263e;

    /* renamed from: f */
    public final int f54264f;

    /* renamed from: g */
    public final byte[] f54265g;

    public C7836om(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        int i = 0;
        while (true) {
            if (i >= cArr.length) {
                this.f54259a = str;
                this.f54260b = cArr;
                try {
                    int length = cArr.length;
                    RoundingMode roundingMode = RoundingMode.UNNECESSARY;
                    int m6213K = R81.m6213K(length);
                    this.f54262d = m6213K;
                    int numberOfTrailingZeros = Integer.numberOfTrailingZeros(m6213K);
                    int i2 = 1 << (3 - numberOfTrailingZeros);
                    this.f54263e = i2;
                    this.f54264f = m6213K >> numberOfTrailingZeros;
                    this.f54261c = cArr.length - 1;
                    this.f54265g = bArr;
                    boolean[] zArr = new boolean[i2];
                    for (int i3 = 0; i3 < this.f54264f; i3++) {
                        int i4 = this.f54262d;
                        RoundingMode roundingMode2 = RoundingMode.CEILING;
                        zArr[R81.m6244u(i3 * 8, i4)] = true;
                    }
                    return;
                } catch (ArithmeticException e) {
                    throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
                }
            }
            char c = cArr[i];
            if (!(c < 128)) {
                throw new IllegalArgumentException(AbstractC14007yB2.m36007K("Non-ASCII character: %s", Character.valueOf(c)));
            }
            if (!(bArr[c] == -1)) {
                throw new IllegalArgumentException(AbstractC14007yB2.m36007K("Duplicate character: %s", Character.valueOf(c)));
            }
            bArr[c] = (byte) i;
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7836om)) {
            return false;
        }
        C7836om c7836om = (C7836om) obj;
        c7836om.getClass();
        return Arrays.equals(this.f54260b, c7836om.f54260b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f54260b) + 1237;
    }

    public final String toString() {
        return this.f54259a;
    }
}
