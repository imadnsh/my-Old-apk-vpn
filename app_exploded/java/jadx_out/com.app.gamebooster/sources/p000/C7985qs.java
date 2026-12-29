package p000;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: qs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C7985qs implements Iterable, Serializable {

    /* renamed from: c */
    public static final C7985qs f55823c = new C7985qs(AbstractC12170my0.f52844b);

    /* renamed from: d */
    public static final InterfaceC7853os f55824d;

    /* renamed from: a */
    public int f55825a = 0;

    /* renamed from: b */
    public final byte[] f55826b;

    static {
        f55824d = AbstractC1144R7.m6202a() ? new X81(14) : new V81(14);
    }

    public C7985qs(byte[] bArr) {
        bArr.getClass();
        this.f55826b = bArr;
    }

    /* renamed from: b */
    public static int m33702b(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(GD0.m2526h(i, "Beginning index: ", " < 0"));
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException(GD0.m2524f(i, "Beginning index larger than ending index: ", i2, ", "));
        }
        throw new IndexOutOfBoundsException(GD0.m2524f(i2, "End index: ", i3, " >= "));
    }

    /* renamed from: d */
    public static C7985qs m33703d(int i, byte[] bArr, int i2) {
        m33702b(i, i + i2, bArr.length);
        return new C7985qs(f55824d.mo7578b(i, bArr, i2));
    }

    /* renamed from: a */
    public byte mo32333a(int i) {
        return this.f55826b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7985qs) || size() != ((C7985qs) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C7985qs)) {
            return obj.equals(this);
        }
        C7985qs c7985qs = (C7985qs) obj;
        int i = this.f55825a;
        int i2 = c7985qs.f55825a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > c7985qs.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c7985qs.size()) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(size, "Ran off end of other: 0, ", ", ");
            m4814u.append(c7985qs.size());
            throw new IllegalArgumentException(m4814u.toString());
        }
        byte[] bArr = c7985qs.f55826b;
        int mo32334f = mo32334f() + size;
        int mo32334f2 = mo32334f();
        int mo32334f3 = c7985qs.mo32334f();
        while (mo32334f2 < mo32334f) {
            if (this.f55826b[mo32334f2] != bArr[mo32334f3]) {
                return false;
            }
            mo32334f2++;
            mo32334f3++;
        }
        return true;
    }

    /* renamed from: f */
    public int mo32334f() {
        return 0;
    }

    public final int hashCode() {
        int i = this.f55825a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int mo32334f = mo32334f();
        int i2 = size;
        for (int i3 = mo32334f; i3 < mo32334f + size; i3++) {
            i2 = (i2 * 31) + this.f55826b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.f55825a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C7562ks(this);
    }

    /* renamed from: j */
    public byte mo32335j(int i) {
        return this.f55826b[i];
    }

    public int size() {
        return this.f55826b.length;
    }

    public final String toString() {
        String sb;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            sb = R81.m6247x(this);
        } else {
            StringBuilder sb2 = new StringBuilder();
            int m33702b = m33702b(0, 47, size());
            sb2.append(R81.m6247x(m33702b == 0 ? f55823c : new C7637ls(this.f55826b, mo32334f(), m33702b)));
            sb2.append("...");
            sb = sb2.toString();
        }
        return AbstractC0804Lz.m4595l(sb, "\">", AbstractC8323vk.m35206q("<ByteString@", hexString, " size=", size, " contents=\""));
    }
}
