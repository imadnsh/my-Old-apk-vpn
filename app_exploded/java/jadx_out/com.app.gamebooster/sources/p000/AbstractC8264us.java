package p000;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Locale;

/* renamed from: us */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8264us implements Iterable, Serializable {

    /* renamed from: b */
    public static final C8065rs f58684b = new C8065rs(AbstractC12333ny0.f53669b);

    /* renamed from: c */
    public static final Y81 f58685c;

    /* renamed from: a */
    public int f58686a;

    static {
        Class cls = AbstractC1209S7.f13665a;
        f58685c = new Y81(14);
    }

    /* renamed from: d */
    public static int m34998d(int i, int i2, int i3) {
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

    /* renamed from: f */
    public static C8065rs m34999f(int i, byte[] bArr, int i2) {
        m34998d(i, i + i2, bArr.length);
        f58685c.getClass();
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new C8065rs(bArr2);
    }

    /* renamed from: j */
    public static C8065rs m35000j(String str) {
        return new C8065rs(str.getBytes(AbstractC12333ny0.f53668a));
    }

    /* renamed from: a */
    public abstract ByteBuffer mo33968a();

    /* renamed from: b */
    public abstract byte mo32544b(int i);

    public final int hashCode() {
        int i = this.f58686a;
        if (i == 0) {
            int size = size();
            i = mo33971o(size, size);
            if (i == 0) {
                i = 1;
            }
            this.f58686a = i;
        }
        return i;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    /* renamed from: k */
    public abstract void mo32545k(int i, byte[] bArr);

    /* renamed from: l */
    public abstract byte mo32546l(int i);

    /* renamed from: m */
    public abstract boolean mo33969m();

    /* renamed from: n */
    public abstract AbstractC6466dz mo33970n();

    /* renamed from: o */
    public abstract int mo33971o(int i, int i2);

    /* renamed from: q */
    public abstract AbstractC8264us mo33972q(int i);

    /* renamed from: r */
    public final byte[] m35001r() {
        int size = size();
        if (size == 0) {
            return AbstractC12333ny0.f53669b;
        }
        byte[] bArr = new byte[size];
        mo32545k(size, bArr);
        return bArr;
    }

    /* renamed from: s */
    public final String m35002s(Charset charset) {
        return size() == 0 ? "" : mo33973t(charset);
    }

    public abstract int size();

    /* renamed from: t */
    public abstract String mo33973t(Charset charset);

    public final String toString() {
        String str;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            str = FB1.m2153Z(this);
        } else {
            str = FB1.m2153Z(mo33972q(47)) + "...";
        }
        return AbstractC0804Lz.m4595l(str, "\">", AbstractC8323vk.m35206q("<ByteString@", hexString, " size=", size, " contents=\""));
    }

    /* renamed from: u */
    public abstract void mo33974u(AbstractC7505jz abstractC7505jz);
}
