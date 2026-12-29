package p000;

import androidx.glance.appwidget.protobuf.AbstractC1834a;
import androidx.glance.appwidget.protobuf.CodedOutputStream$OutOfSpaceException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: gz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6664gz extends Y51 {

    /* renamed from: p */
    public static final Logger f45961p = Logger.getLogger(C6664gz.class.getName());

    /* renamed from: q */
    public static final boolean f45962q = AbstractC10663dk2.f43580e;

    /* renamed from: k */
    public K71 f45963k;

    /* renamed from: l */
    public final byte[] f45964l;

    /* renamed from: m */
    public final int f45965m;

    /* renamed from: n */
    public int f45966n;

    /* renamed from: o */
    public final Hi2 f45967o;

    public C6664gz(Hi2 hi2, int i) {
        super(8);
        if (i < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int max = Math.max(i, 20);
        this.f45964l = new byte[max];
        this.f45965m = max;
        this.f45967o = hi2;
    }

    /* renamed from: e0 */
    public static int m29925e0(int i, C7985qs c7985qs) {
        return m29926f0(c7985qs) + m29932l0(i);
    }

    /* renamed from: f0 */
    public static int m29926f0(C7985qs c7985qs) {
        int size = c7985qs.size();
        return m29933m0(size) + size;
    }

    /* renamed from: g0 */
    public static int m29927g0(int i) {
        return m29932l0(i) + 4;
    }

    /* renamed from: h0 */
    public static int m29928h0(int i) {
        return m29932l0(i) + 8;
    }

    /* renamed from: i0 */
    public static int m29929i0(int i, AbstractC1834a abstractC1834a, InterfaceC12234nM1 interfaceC12234nM1) {
        return abstractC1834a.mo9909a(interfaceC12234nM1) + (m29932l0(i) * 2);
    }

    /* renamed from: j0 */
    public static int m29930j0(int i) {
        if (i >= 0) {
            return m29933m0(i);
        }
        return 10;
    }

    /* renamed from: k0 */
    public static int m29931k0(String str) {
        int length;
        try {
            length = Yk2.m8675b(str);
        } catch (Vk2 unused) {
            length = str.getBytes(AbstractC12170my0.f52843a).length;
        }
        return m29933m0(length) + length;
    }

    /* renamed from: l0 */
    public static int m29932l0(int i) {
        return m29933m0(i << 3);
    }

    /* renamed from: m0 */
    public static int m29933m0(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    /* renamed from: n0 */
    public static int m29934n0(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    /* renamed from: A0 */
    public final void m29935A0(int i, String str) {
        m29936B0(i, 2);
        try {
            int length = str.length() * 3;
            int m29933m0 = m29933m0(length);
            int i2 = m29933m0 + length;
            int i3 = this.f45965m;
            if (i2 > i3) {
                byte[] bArr = new byte[length];
                int mo7098q = Yk2.f18805a.mo7098q(str, bArr, 0, length);
                m29938D0(mo7098q);
                m29948q0(bArr, 0, mo7098q);
                return;
            }
            if (i2 > i3 - this.f45966n) {
                m29946o0();
            }
            int m29933m02 = m29933m0(str.length());
            int i4 = this.f45966n;
            byte[] bArr2 = this.f45964l;
            try {
                try {
                    if (m29933m02 != m29933m0) {
                        int m8675b = Yk2.m8675b(str);
                        m29944c0(m8675b);
                        this.f45966n = Yk2.f18805a.mo7098q(str, bArr2, this.f45966n, m8675b);
                        return;
                    }
                    int i5 = i4 + m29933m02;
                    this.f45966n = i5;
                    int mo7098q2 = Yk2.f18805a.mo7098q(str, bArr2, i5, i3 - i5);
                    this.f45966n = i4;
                    m29944c0((mo7098q2 - i4) - m29933m02);
                    this.f45966n = mo7098q2;
                } catch (Vk2 e) {
                    this.f45966n = i4;
                    throw e;
                }
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new CodedOutputStream$OutOfSpaceException(e2);
            }
        } catch (Vk2 e3) {
            f45961p.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(AbstractC12170my0.f52843a);
            try {
                m29938D0(bytes.length);
                mo8442Y(0, bytes, bytes.length);
            } catch (IndexOutOfBoundsException e4) {
                throw new CodedOutputStream$OutOfSpaceException(e4);
            }
        }
    }

    /* renamed from: B0 */
    public final void m29936B0(int i, int i2) {
        m29938D0((i << 3) | i2);
    }

    /* renamed from: C0 */
    public final void m29937C0(int i, int i2) {
        m29947p0(20);
        m29943b0(i, 0);
        m29944c0(i2);
    }

    /* renamed from: D0 */
    public final void m29938D0(int i) {
        m29947p0(5);
        m29944c0(i);
    }

    /* renamed from: E0 */
    public final void m29939E0(int i, long j) {
        m29947p0(20);
        m29943b0(i, 0);
        m29945d0(j);
    }

    /* renamed from: F0 */
    public final void m29940F0(long j) {
        m29947p0(10);
        m29945d0(j);
    }

    @Override // p000.Y51
    /* renamed from: Y */
    public final void mo8442Y(int i, byte[] bArr, int i2) {
        m29948q0(bArr, i, i2);
    }

    /* renamed from: Z */
    public final void m29941Z(int i) {
        int i2 = this.f45966n;
        int i3 = i2 + 1;
        this.f45966n = i3;
        byte[] bArr = this.f45964l;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.f45966n = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.f45966n = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.f45966n = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    /* renamed from: a0 */
    public final void m29942a0(long j) {
        int i = this.f45966n;
        int i2 = i + 1;
        this.f45966n = i2;
        byte[] bArr = this.f45964l;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.f45966n = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.f45966n = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.f45966n = i5;
        bArr[i4] = (byte) (255 & (j >> 24));
        int i6 = i + 5;
        this.f45966n = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i + 6;
        this.f45966n = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i8 = i + 7;
        this.f45966n = i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.f45966n = i + 8;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
    }

    /* renamed from: b0 */
    public final void m29943b0(int i, int i2) {
        m29944c0((i << 3) | i2);
    }

    /* renamed from: c0 */
    public final void m29944c0(int i) {
        boolean z = f45962q;
        byte[] bArr = this.f45964l;
        if (z) {
            while ((i & (-128)) != 0) {
                int i2 = this.f45966n;
                this.f45966n = i2 + 1;
                AbstractC10663dk2.m28877k(bArr, i2, (byte) ((i & 127) | 128));
                i >>>= 7;
            }
            int i3 = this.f45966n;
            this.f45966n = i3 + 1;
            AbstractC10663dk2.m28877k(bArr, i3, (byte) i);
            return;
        }
        while ((i & (-128)) != 0) {
            int i4 = this.f45966n;
            this.f45966n = i4 + 1;
            bArr[i4] = (byte) ((i & 127) | 128);
            i >>>= 7;
        }
        int i5 = this.f45966n;
        this.f45966n = i5 + 1;
        bArr[i5] = (byte) i;
    }

    /* renamed from: d0 */
    public final void m29945d0(long j) {
        boolean z = f45962q;
        byte[] bArr = this.f45964l;
        if (z) {
            while ((j & (-128)) != 0) {
                int i = this.f45966n;
                this.f45966n = i + 1;
                AbstractC10663dk2.m28877k(bArr, i, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i2 = this.f45966n;
            this.f45966n = i2 + 1;
            AbstractC10663dk2.m28877k(bArr, i2, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            int i3 = this.f45966n;
            this.f45966n = i3 + 1;
            bArr[i3] = (byte) ((((int) j) & 127) | 128);
            j >>>= 7;
        }
        int i4 = this.f45966n;
        this.f45966n = i4 + 1;
        bArr[i4] = (byte) j;
    }

    /* renamed from: o0 */
    public final void m29946o0() {
        this.f45967o.write(this.f45964l, 0, this.f45966n);
        this.f45966n = 0;
    }

    /* renamed from: p0 */
    public final void m29947p0(int i) {
        if (this.f45965m - this.f45966n < i) {
            m29946o0();
        }
    }

    /* renamed from: q0 */
    public final void m29948q0(byte[] bArr, int i, int i2) {
        int i3 = this.f45966n;
        int i4 = this.f45965m;
        int i5 = i4 - i3;
        byte[] bArr2 = this.f45964l;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f45966n += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f45966n = i4;
        m29946o0();
        if (i7 > i4) {
            this.f45967o.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f45966n = i7;
        }
    }

    /* renamed from: r0 */
    public final void m29949r0(int i, boolean z) {
        m29947p0(11);
        m29943b0(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.f45966n;
        this.f45966n = i2 + 1;
        this.f45964l[i2] = b;
    }

    /* renamed from: s0 */
    public final void m29950s0(int i, C7985qs c7985qs) {
        m29936B0(i, 2);
        m29938D0(c7985qs.size());
        mo8442Y(c7985qs.mo32334f(), c7985qs.f55826b, c7985qs.size());
    }

    /* renamed from: t0 */
    public final void m29951t0(int i, int i2) {
        m29947p0(14);
        m29943b0(i, 5);
        m29941Z(i2);
    }

    /* renamed from: u0 */
    public final void m29952u0(int i) {
        m29947p0(4);
        m29941Z(i);
    }

    /* renamed from: v0 */
    public final void m29953v0(int i, long j) {
        m29947p0(18);
        m29943b0(i, 1);
        m29942a0(j);
    }

    /* renamed from: w0 */
    public final void m29954w0(long j) {
        m29947p0(8);
        m29942a0(j);
    }

    /* renamed from: x0 */
    public final void m29955x0(int i, int i2) {
        m29947p0(20);
        m29943b0(i, 0);
        if (i2 >= 0) {
            m29944c0(i2);
        } else {
            m29945d0(i2);
        }
    }

    /* renamed from: y0 */
    public final void m29956y0(int i) {
        if (i >= 0) {
            m29938D0(i);
        } else {
            m29940F0(i);
        }
    }

    /* renamed from: z0 */
    public final void m29957z0(int i, AbstractC1834a abstractC1834a, InterfaceC12234nM1 interfaceC12234nM1) {
        m29936B0(i, 2);
        m29938D0(abstractC1834a.mo9909a(interfaceC12234nM1));
        interfaceC12234nM1.mo9991h(abstractC1834a, this.f45963k);
    }
}
