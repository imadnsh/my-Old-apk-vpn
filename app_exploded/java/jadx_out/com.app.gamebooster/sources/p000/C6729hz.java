package p000;

import com.google.protobuf.CodedOutputStream$OutOfSpaceException;
import java.io.OutputStream;

/* renamed from: hz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6729hz extends AbstractC7505jz {

    /* renamed from: l */
    public final byte[] f46734l;

    /* renamed from: m */
    public final int f46735m;

    /* renamed from: n */
    public int f46736n;

    /* renamed from: o */
    public final OutputStream f46737o;

    public C6729hz(OutputStream outputStream, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int max = Math.max(i, 20);
        this.f46734l = new byte[max];
        this.f46735m = max;
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f46737o = outputStream;
    }

    @Override // p000.AbstractC10075a61
    /* renamed from: L0 */
    public final void mo9215L0(int i, byte[] bArr, int i2) {
        m30152v1(bArr, i, i2);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: U0 */
    public final void mo29656U0(byte b) {
        if (this.f46736n == this.f46735m) {
            m30150t1();
        }
        int i = this.f46736n;
        this.f46736n = i + 1;
        this.f46734l[i] = b;
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: V0 */
    public final void mo29657V0(int i, boolean z) {
        m30151u1(11);
        m30147q1(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.f46736n;
        this.f46736n = i2 + 1;
        this.f46734l[i2] = b;
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: W0 */
    public final void mo29658W0(int i, byte[] bArr) {
        mo29673l1(i);
        m30152v1(bArr, 0, i);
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
        m30151u1(14);
        m30147q1(i, 5);
        m30145o1(i2);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: a1 */
    public final void mo29662a1(int i) {
        m30151u1(4);
        m30145o1(i);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: b1 */
    public final void mo29663b1(int i, long j) {
        m30151u1(18);
        m30147q1(i, 1);
        m30146p1(j);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: c1 */
    public final void mo29664c1(long j) {
        m30151u1(8);
        m30146p1(j);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: d1 */
    public final void mo29665d1(int i, int i2) {
        m30151u1(20);
        m30147q1(i, 0);
        if (i2 >= 0) {
            m30148r1(i2);
        } else {
            m30149s1(i2);
        }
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
        try {
            int length = str.length() * 3;
            int m31828R0 = AbstractC7505jz.m31828R0(length);
            int i = m31828R0 + length;
            int i2 = this.f46735m;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int m9046b = Zk2.m9046b(str, bArr, 0, length);
                mo29673l1(m9046b);
                m30152v1(bArr, 0, m9046b);
                return;
            }
            if (i > i2 - this.f46736n) {
                m30150t1();
            }
            int m31828R02 = AbstractC7505jz.m31828R0(str.length());
            int i3 = this.f46736n;
            byte[] bArr2 = this.f46734l;
            try {
                if (m31828R02 == m31828R0) {
                    int i4 = i3 + m31828R02;
                    this.f46736n = i4;
                    int m9046b2 = Zk2.m9046b(str, bArr2, i4, i2 - i4);
                    this.f46736n = i3;
                    m30148r1((m9046b2 - i3) - m31828R02);
                    this.f46736n = m9046b2;
                } else {
                    int m9047c = Zk2.m9047c(str);
                    m30148r1(m9047c);
                    this.f46736n = Zk2.m9046b(str, bArr2, this.f46736n, m9047c);
                }
            } catch (Wk2 e) {
                this.f46736n = i3;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new CodedOutputStream$OutOfSpaceException(e2);
            }
        } catch (Wk2 e3) {
            m31830T0(str, e3);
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
        m30151u1(20);
        m30147q1(i, 0);
        m30148r1(i2);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: l1 */
    public final void mo29673l1(int i) {
        m30151u1(5);
        m30148r1(i);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: m1 */
    public final void mo29674m1(int i, long j) {
        m30151u1(20);
        m30147q1(i, 0);
        m30149s1(j);
    }

    @Override // p000.AbstractC7505jz
    /* renamed from: n1 */
    public final void mo29675n1(long j) {
        m30151u1(10);
        m30149s1(j);
    }

    /* renamed from: o1 */
    public final void m30145o1(int i) {
        int i2 = this.f46736n;
        int i3 = i2 + 1;
        this.f46736n = i3;
        byte[] bArr = this.f46734l;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.f46736n = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.f46736n = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.f46736n = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    /* renamed from: p1 */
    public final void m30146p1(long j) {
        int i = this.f46736n;
        int i2 = i + 1;
        this.f46736n = i2;
        byte[] bArr = this.f46734l;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.f46736n = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.f46736n = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.f46736n = i5;
        bArr[i4] = (byte) (255 & (j >> 24));
        int i6 = i + 5;
        this.f46736n = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i + 6;
        this.f46736n = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i8 = i + 7;
        this.f46736n = i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.f46736n = i + 8;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
    }

    /* renamed from: q1 */
    public final void m30147q1(int i, int i2) {
        m30148r1((i << 3) | i2);
    }

    /* renamed from: r1 */
    public final void m30148r1(int i) {
        boolean z = AbstractC7505jz.f50511k;
        byte[] bArr = this.f46734l;
        if (z) {
            while ((i & (-128)) != 0) {
                int i2 = this.f46736n;
                this.f46736n = i2 + 1;
                AbstractC10826ek2.m29191i(bArr, i2, (byte) ((i & 127) | 128));
                i >>>= 7;
            }
            int i3 = this.f46736n;
            this.f46736n = i3 + 1;
            AbstractC10826ek2.m29191i(bArr, i3, (byte) i);
            return;
        }
        while ((i & (-128)) != 0) {
            int i4 = this.f46736n;
            this.f46736n = i4 + 1;
            bArr[i4] = (byte) ((i & 127) | 128);
            i >>>= 7;
        }
        int i5 = this.f46736n;
        this.f46736n = i5 + 1;
        bArr[i5] = (byte) i;
    }

    /* renamed from: s1 */
    public final void m30149s1(long j) {
        boolean z = AbstractC7505jz.f50511k;
        byte[] bArr = this.f46734l;
        if (z) {
            while ((j & (-128)) != 0) {
                int i = this.f46736n;
                this.f46736n = i + 1;
                AbstractC10826ek2.m29191i(bArr, i, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i2 = this.f46736n;
            this.f46736n = i2 + 1;
            AbstractC10826ek2.m29191i(bArr, i2, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            int i3 = this.f46736n;
            this.f46736n = i3 + 1;
            bArr[i3] = (byte) ((((int) j) & 127) | 128);
            j >>>= 7;
        }
        int i4 = this.f46736n;
        this.f46736n = i4 + 1;
        bArr[i4] = (byte) j;
    }

    /* renamed from: t1 */
    public final void m30150t1() {
        this.f46737o.write(this.f46734l, 0, this.f46736n);
        this.f46736n = 0;
    }

    /* renamed from: u1 */
    public final void m30151u1(int i) {
        if (this.f46735m - this.f46736n < i) {
            m30150t1();
        }
    }

    /* renamed from: v1 */
    public final void m30152v1(byte[] bArr, int i, int i2) {
        int i3 = this.f46736n;
        int i4 = this.f46735m;
        int i5 = i4 - i3;
        byte[] bArr2 = this.f46734l;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f46736n += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f46736n = i4;
        m30150t1();
        if (i7 > i4) {
            this.f46737o.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f46736n = i7;
        }
    }
}
