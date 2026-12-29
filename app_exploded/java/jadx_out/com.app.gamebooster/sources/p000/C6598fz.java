package p000;

import com.google.protobuf.CodedOutputStream$OutOfSpaceException;

/* renamed from: fz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6598fz extends AbstractC7505jz {

    /* renamed from: l */
    public final byte[] f45320l;

    /* renamed from: m */
    public final int f45321m;

    /* renamed from: n */
    public int f45322n;

    public C6598fz(byte[] bArr, int i) {
        if (((bArr.length - i) | i) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i)));
        }
        this.f45320l = bArr;
        this.f45322n = 0;
        this.f45321m = i;
    }

    @Override // p000.AbstractC10075a61
    /* renamed from: L0 */
    public final void mo9215L0(int i, byte[] bArr, int i2) {
        m29677p1(bArr, i, i2);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: U0 */
    public final void mo29656U0(byte b) {
        try {
            byte[] bArr = this.f45320l;
            int i = this.f45322n;
            this.f45322n = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f45322n), Integer.valueOf(this.f45321m), 1), e);
        }
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: V0 */
    public final void mo29657V0(int i, boolean z) {
        mo29671j1(i, 0);
        mo29656U0(z ? (byte) 1 : (byte) 0);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: W0 */
    public final void mo29658W0(int i, byte[] bArr) {
        mo29673l1(i);
        m29677p1(bArr, 0, i);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: X0 */
    public final void mo29659X0(int i, AbstractC8264us abstractC8264us) {
        mo29671j1(i, 2);
        mo29660Y0(abstractC8264us);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: Y0 */
    public final void mo29660Y0(AbstractC8264us abstractC8264us) {
        mo29673l1(abstractC8264us.size());
        abstractC8264us.mo33974u(this);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: Z0 */
    public final void mo29661Z0(int i, int i2) {
        mo29671j1(i, 5);
        mo29662a1(i2);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: a1 */
    public final void mo29662a1(int i) {
        try {
            byte[] bArr = this.f45320l;
            int i2 = this.f45322n;
            int i3 = i2 + 1;
            this.f45322n = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.f45322n = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.f45322n = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.f45322n = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f45322n), Integer.valueOf(this.f45321m), 1), e);
        }
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: b1 */
    public final void mo29663b1(int i, long j) {
        mo29671j1(i, 1);
        mo29664c1(j);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: c1 */
    public final void mo29664c1(long j) {
        try {
            byte[] bArr = this.f45320l;
            int i = this.f45322n;
            int i2 = i + 1;
            this.f45322n = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i + 2;
            this.f45322n = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i + 3;
            this.f45322n = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i + 4;
            this.f45322n = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i + 5;
            this.f45322n = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i + 6;
            this.f45322n = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i + 7;
            this.f45322n = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.f45322n = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f45322n), Integer.valueOf(this.f45321m), 1), e);
        }
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: d1 */
    public final void mo29665d1(int i, int i2) {
        mo29671j1(i, 0);
        mo29666e1(i2);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: e1 */
    public final void mo29666e1(int i) {
        if (i >= 0) {
            mo29673l1(i);
        } else {
            mo29675n1(i);
        }
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: f1 */
    public final void mo29667f1(int i, ZZ0 zz0, InterfaceC12399oM1 interfaceC12399oM1) {
        mo29671j1(i, 2);
        mo29673l1(((AbstractC0265E1) zz0).getSerializedSize(interfaceC12399oM1));
        interfaceC12399oM1.mo16762e(zz0, this.f50512i);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: g1 */
    public final void mo29668g1(ZZ0 zz0) {
        mo29673l1(zz0.getSerializedSize());
        zz0.writeTo(this);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: h1 */
    public final void mo29669h1(int i, String str) {
        mo29671j1(i, 2);
        mo29670i1(str);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: i1 */
    public final void mo29670i1(String str) {
        int i = this.f45322n;
        try {
            int m31828R0 = AbstractC7505jz.m31828R0(str.length() * 3);
            int m31828R02 = AbstractC7505jz.m31828R0(str.length());
            byte[] bArr = this.f45320l;
            if (m31828R02 != m31828R0) {
                mo29673l1(Zk2.m9047c(str));
                this.f45322n = Zk2.m9046b(str, bArr, this.f45322n, m29676o1());
                return;
            }
            int i2 = i + m31828R02;
            this.f45322n = i2;
            int m9046b = Zk2.m9046b(str, bArr, i2, m29676o1());
            this.f45322n = i;
            mo29673l1((m9046b - i) - m31828R02);
            this.f45322n = m9046b;
        } catch (Wk2 e) {
            this.f45322n = i;
            m31830T0(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new CodedOutputStream$OutOfSpaceException(e2);
        }
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: j1 */
    public final void mo29671j1(int i, int i2) {
        mo29673l1((i << 3) | i2);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: k1 */
    public final void mo29672k1(int i, int i2) {
        mo29671j1(i, 0);
        mo29673l1(i2);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: l1 */
    public final void mo29673l1(int i) {
        while (true) {
            int i2 = i & (-128);
            byte[] bArr = this.f45320l;
            if (i2 == 0) {
                int i3 = this.f45322n;
                this.f45322n = i3 + 1;
                bArr[i3] = (byte) i;
                return;
            } else {
                try {
                    int i4 = this.f45322n;
                    this.f45322n = i4 + 1;
                    bArr[i4] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f45322n), Integer.valueOf(this.f45321m), 1), e);
                }
            }
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f45322n), Integer.valueOf(this.f45321m), 1), e);
        }
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: m1 */
    public final void mo29674m1(int i, long j) {
        mo29671j1(i, 0);
        mo29675n1(j);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: n1 */
    public final void mo29675n1(long j) {
        boolean z = AbstractC7505jz.f50511k;
        byte[] bArr = this.f45320l;
        if (z && m29676o1() >= 10) {
            while ((j & (-128)) != 0) {
                int i = this.f45322n;
                this.f45322n = i + 1;
                AbstractC10826ek2.m29191i(bArr, i, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i2 = this.f45322n;
            this.f45322n = i2 + 1;
            AbstractC10826ek2.m29191i(bArr, i2, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            try {
                int i3 = this.f45322n;
                this.f45322n = i3 + 1;
                bArr[i3] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f45322n), Integer.valueOf(this.f45321m), 1), e);
            }
        }
        int i4 = this.f45322n;
        this.f45322n = i4 + 1;
        bArr[i4] = (byte) j;
    }

    /* renamed from: o1 */
    public final int m29676o1() {
        return this.f45321m - this.f45322n;
    }

    /* renamed from: p1 */
    public final void m29677p1(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, i, this.f45320l, this.f45322n, i2);
            this.f45322n += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f45322n), Integer.valueOf(this.f45321m), Integer.valueOf(i2)), e);
        }
    }
}
