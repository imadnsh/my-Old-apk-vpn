package p000;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: ss */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C8129ss implements Iterable, Serializable {

    /* renamed from: c */
    public static final C8129ss f57280c = new C8129ss(AbstractC12662py0.f55238b);

    /* renamed from: d */
    public static final InterfaceC7918ps f57281d;

    /* renamed from: a */
    public int f57282a = 0;

    /* renamed from: b */
    public final byte[] f57283b;

    static {
        f57281d = AbstractC1272T7.m6939a() ? new Z81(14) : new W81(14);
    }

    public C8129ss(byte[] bArr) {
        bArr.getClass();
        this.f57283b = bArr;
    }

    /* renamed from: b */
    public static int m34446b(int i, int i2, int i3) {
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
    public static C8129ss m34447d(int i, byte[] bArr, int i2) {
        m34446b(i, i + i2, bArr.length);
        return new C8129ss(f57281d.mo7860b(i, bArr, i2));
    }

    /* renamed from: a */
    public byte mo32836a(int i) {
        return this.f57283b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8129ss) || size() != ((C8129ss) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C8129ss)) {
            return obj.equals(this);
        }
        C8129ss c8129ss = (C8129ss) obj;
        int i = this.f57282a;
        int i2 = c8129ss.f57282a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > c8129ss.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c8129ss.size()) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(size, "Ran off end of other: 0, ", ", ");
            m4814u.append(c8129ss.size());
            throw new IllegalArgumentException(m4814u.toString());
        }
        byte[] bArr = c8129ss.f57283b;
        int mo32838j = mo32838j() + size;
        int mo32838j2 = mo32838j();
        int mo32838j3 = c8129ss.mo32838j();
        while (mo32838j2 < mo32838j) {
            if (this.f57283b[mo32838j2] != bArr[mo32838j3]) {
                return false;
            }
            mo32838j2++;
            mo32838j3++;
        }
        return true;
    }

    /* renamed from: f */
    public void mo32837f(int i, byte[] bArr) {
        System.arraycopy(this.f57283b, 0, bArr, 0, i);
    }

    public final int hashCode() {
        int i = this.f57282a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int mo32838j = mo32838j();
        int i2 = size;
        for (int i3 = mo32838j; i3 < mo32838j + size; i3++) {
            i2 = (i2 * 31) + this.f57283b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.f57282a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C7562ks(this);
    }

    /* renamed from: j */
    public int mo32838j() {
        return 0;
    }

    /* renamed from: k */
    public byte mo32839k(int i) {
        return this.f57283b[i];
    }

    public int size() {
        return this.f57283b.length;
    }

    public final String toString() {
        String sb;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            sb = IK1.m3476a0(this);
        } else {
            StringBuilder sb2 = new StringBuilder();
            int m34446b = m34446b(0, 47, size());
            sb2.append(IK1.m3476a0(m34446b == 0 ? f57280c : new C7768ns(this.f57283b, mo32838j(), m34446b)));
            sb2.append("...");
            sb = sb2.toString();
        }
        return AbstractC0804Lz.m4595l(sb, "\">", AbstractC8323vk.m35206q("<ByteString@", hexString, " size=", size, " contents=\""));
    }
}
