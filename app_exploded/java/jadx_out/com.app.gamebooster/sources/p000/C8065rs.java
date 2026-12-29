package p000;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;

/* renamed from: rs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C8065rs extends AbstractC8264us {

    /* renamed from: d */
    public final byte[] f56494d;

    public C8065rs(byte[] bArr) {
        this.f58686a = 0;
        bArr.getClass();
        this.f56494d = bArr;
    }

    @Override // p000.AbstractC8264us
    /* renamed from: a */
    public final ByteBuffer mo33968a() {
        return ByteBuffer.wrap(this.f56494d, mo32547v(), size()).asReadOnlyBuffer();
    }

    @Override // p000.AbstractC8264us
    /* renamed from: b */
    public byte mo32544b(int i) {
        return this.f56494d[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC8264us) || size() != ((AbstractC8264us) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C8065rs)) {
            return obj.equals(this);
        }
        C8065rs c8065rs = (C8065rs) obj;
        int i = this.f58686a;
        int i2 = c8065rs.f58686a;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > c8065rs.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c8065rs.size()) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(size, "Ran off end of other: 0, ", ", ");
            m4814u.append(c8065rs.size());
            throw new IllegalArgumentException(m4814u.toString());
        }
        byte[] bArr = c8065rs.f56494d;
        int mo32547v = mo32547v() + size;
        int mo32547v2 = mo32547v();
        int mo32547v3 = c8065rs.mo32547v();
        while (mo32547v2 < mo32547v) {
            if (this.f56494d[mo32547v2] != bArr[mo32547v3]) {
                return false;
            }
            mo32547v2++;
            mo32547v3++;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C7562ks(this);
    }

    @Override // p000.AbstractC8264us
    /* renamed from: k */
    public void mo32545k(int i, byte[] bArr) {
        System.arraycopy(this.f56494d, 0, bArr, 0, i);
    }

    @Override // p000.AbstractC8264us
    /* renamed from: l */
    public byte mo32546l(int i) {
        return this.f56494d[i];
    }

    @Override // p000.AbstractC8264us
    /* renamed from: m */
    public final boolean mo33969m() {
        int mo32547v = mo32547v();
        return Zk2.f19558a.m35827f(mo32547v, this.f56494d, size() + mo32547v);
    }

    @Override // p000.AbstractC8264us
    /* renamed from: n */
    public final AbstractC6466dz mo33970n() {
        return AbstractC6466dz.m28984g(this.f56494d, mo32547v(), size(), true);
    }

    @Override // p000.AbstractC8264us
    /* renamed from: o */
    public final int mo33971o(int i, int i2) {
        int mo32547v = mo32547v();
        Charset charset = AbstractC12333ny0.f53668a;
        for (int i3 = mo32547v; i3 < mo32547v + i2; i3++) {
            i = (i * 31) + this.f56494d[i3];
        }
        return i;
    }

    @Override // p000.AbstractC8264us
    /* renamed from: q */
    public final AbstractC8264us mo33972q(int i) {
        int m34998d = AbstractC8264us.m34998d(0, i, size());
        return m34998d == 0 ? AbstractC8264us.f58684b : new C7702ms(this.f56494d, mo32547v(), m34998d);
    }

    @Override // p000.AbstractC8264us
    public int size() {
        return this.f56494d.length;
    }

    @Override // p000.AbstractC8264us
    /* renamed from: t */
    public final String mo33973t(Charset charset) {
        return new String(this.f56494d, mo32547v(), size(), charset);
    }

    @Override // p000.AbstractC8264us
    /* renamed from: u */
    public final void mo33974u(AbstractC7505jz abstractC7505jz) {
        abstractC7505jz.mo9215L0(mo32547v(), this.f56494d, size());
    }

    /* renamed from: v */
    public int mo32547v() {
        return 0;
    }
}
