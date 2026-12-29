package p000;

import androidx.datastore.preferences.protobuf.AbstractC1790a;
import androidx.datastore.preferences.protobuf.CodedOutputStream$OutOfSpaceException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: iz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7440iz extends AbstractC13019s81 {

    /* renamed from: n */
    public static final Logger f49665n = Logger.getLogger(C7440iz.class.getName());

    /* renamed from: o */
    public static final boolean f49666o = AbstractC10989fk2.f45175e;

    /* renamed from: i */
    public C13893xZ1 f49667i;

    /* renamed from: j */
    public final byte[] f49668j;

    /* renamed from: k */
    public final int f49669k;

    /* renamed from: l */
    public int f49670l;

    /* renamed from: m */
    public final Hi2 f49671m;

    public C7440iz(Hi2 hi2, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int max = Math.max(i, 20);
        this.f49668j = new byte[max];
        this.f49669k = max;
        this.f49671m = hi2;
    }

    /* renamed from: A0 */
    public static int m31357A0(int i) {
        return AbstractC8323vk.m35190a(i, 9, 352) >>> 6;
    }

    /* renamed from: B0 */
    public static int m31358B0(long j) {
        return AbstractC8323vk.m35191b(9, 640, j) >>> 6;
    }

    /* renamed from: w0 */
    public static int m31359w0(int i, C8129ss c8129ss) {
        return m31360x0(c8129ss) + m31362z0(i);
    }

    /* renamed from: x0 */
    public static int m31360x0(C8129ss c8129ss) {
        int size = c8129ss.size();
        return m31357A0(size) + size;
    }

    /* renamed from: y0 */
    public static int m31361y0(String str) {
        int length;
        try {
            length = AbstractC10176al2.m9365a(str);
        } catch (Xk2 unused) {
            length = str.getBytes(AbstractC12662py0.f55237a).length;
        }
        return m31357A0(length) + length;
    }

    /* renamed from: z0 */
    public static int m31362z0(int i) {
        return m31357A0(i << 3);
    }

    /* renamed from: C0 */
    public final void m31363C0() {
        this.f49671m.write(this.f49668j, 0, this.f49670l);
        this.f49670l = 0;
    }

    /* renamed from: D0 */
    public final void m31364D0(int i) {
        if (this.f49669k - this.f49670l < i) {
            m31363C0();
        }
    }

    /* renamed from: E0 */
    public final void m31365E0(byte b) {
        if (this.f49670l == this.f49669k) {
            m31363C0();
        }
        int i = this.f49670l;
        this.f49670l = i + 1;
        this.f49668j[i] = b;
    }

    /* renamed from: F0 */
    public final void m31366F0(byte[] bArr, int i, int i2) {
        int i3 = this.f49670l;
        int i4 = this.f49669k;
        int i5 = i4 - i3;
        byte[] bArr2 = this.f49668j;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f49670l += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f49670l = i4;
        m31363C0();
        if (i7 > i4) {
            this.f49671m.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f49670l = i7;
        }
    }

    /* renamed from: G0 */
    public final void m31367G0(int i, boolean z) {
        m31364D0(11);
        m31387t0(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.f49670l;
        this.f49670l = i2 + 1;
        this.f49668j[i2] = b;
    }

    /* renamed from: H0 */
    public final void m31368H0(int i, C8129ss c8129ss) {
        m31379S0(i, 2);
        m31369I0(c8129ss);
    }

    /* renamed from: I0 */
    public final void m31369I0(C8129ss c8129ss) {
        m31381U0(c8129ss.size());
        mo31384p0(c8129ss.mo32838j(), c8129ss.f57283b, c8129ss.size());
    }

    /* renamed from: J0 */
    public final void m31370J0(int i, int i2) {
        m31364D0(14);
        m31387t0(i, 5);
        m31385r0(i2);
    }

    /* renamed from: K0 */
    public final void m31371K0(int i) {
        m31364D0(4);
        m31385r0(i);
    }

    /* renamed from: L0 */
    public final void m31372L0(int i, long j) {
        m31364D0(18);
        m31387t0(i, 1);
        m31386s0(j);
    }

    /* renamed from: M0 */
    public final void m31373M0(long j) {
        m31364D0(8);
        m31386s0(j);
    }

    /* renamed from: N0 */
    public final void m31374N0(int i, int i2) {
        m31364D0(20);
        m31387t0(i, 0);
        if (i2 >= 0) {
            m31388u0(i2);
        } else {
            m31389v0(i2);
        }
    }

    /* renamed from: O0 */
    public final void m31375O0(int i) {
        if (i >= 0) {
            m31381U0(i);
        } else {
            m31383W0(i);
        }
    }

    /* renamed from: P0 */
    public final void m31376P0(int i, AbstractC1790a abstractC1790a, InterfaceC12563pM1 interfaceC12563pM1) {
        m31379S0(i, 2);
        m31381U0(abstractC1790a.mo9613a(interfaceC12563pM1));
        interfaceC12563pM1.mo9720g(abstractC1790a, this.f49667i);
    }

    /* renamed from: Q0 */
    public final void m31377Q0(int i, String str) {
        m31379S0(i, 2);
        m31378R0(str);
    }

    /* renamed from: R0 */
    public final void m31378R0(String str) {
        try {
            int length = str.length() * 3;
            int m31357A0 = m31357A0(length);
            int i = m31357A0 + length;
            int i2 = this.f49669k;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int mo7408u = AbstractC10176al2.f20312a.mo7408u(str, bArr, 0, length);
                m31381U0(mo7408u);
                m31366F0(bArr, 0, mo7408u);
                return;
            }
            if (i > i2 - this.f49670l) {
                m31363C0();
            }
            int m31357A02 = m31357A0(str.length());
            int i3 = this.f49670l;
            byte[] bArr2 = this.f49668j;
            try {
                try {
                    if (m31357A02 == m31357A0) {
                        int i4 = i3 + m31357A02;
                        this.f49670l = i4;
                        int mo7408u2 = AbstractC10176al2.f20312a.mo7408u(str, bArr2, i4, i2 - i4);
                        this.f49670l = i3;
                        m31388u0((mo7408u2 - i3) - m31357A02);
                        this.f49670l = mo7408u2;
                    } else {
                        int m9365a = AbstractC10176al2.m9365a(str);
                        m31388u0(m9365a);
                        this.f49670l = AbstractC10176al2.f20312a.mo7408u(str, bArr2, this.f49670l, m9365a);
                    }
                } catch (Xk2 e) {
                    this.f49670l = i3;
                    throw e;
                }
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new CodedOutputStream$OutOfSpaceException(e2);
            }
        } catch (Xk2 e3) {
            f49665n.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(AbstractC12662py0.f55237a);
            try {
                m31381U0(bytes.length);
                mo31384p0(0, bytes, bytes.length);
            } catch (IndexOutOfBoundsException e4) {
                throw new CodedOutputStream$OutOfSpaceException(e4);
            }
        }
    }

    /* renamed from: S0 */
    public final void m31379S0(int i, int i2) {
        m31381U0((i << 3) | i2);
    }

    /* renamed from: T0 */
    public final void m31380T0(int i, int i2) {
        m31364D0(20);
        m31387t0(i, 0);
        m31388u0(i2);
    }

    /* renamed from: U0 */
    public final void m31381U0(int i) {
        m31364D0(5);
        m31388u0(i);
    }

    /* renamed from: V0 */
    public final void m31382V0(int i, long j) {
        m31364D0(20);
        m31387t0(i, 0);
        m31389v0(j);
    }

    /* renamed from: W0 */
    public final void m31383W0(long j) {
        m31364D0(10);
        m31389v0(j);
    }

    @Override // p000.AbstractC13019s81
    /* renamed from: p0 */
    public final void mo31384p0(int i, byte[] bArr, int i2) {
        m31366F0(bArr, i, i2);
    }

    /* renamed from: r0 */
    public final void m31385r0(int i) {
        int i2 = this.f49670l;
        int i3 = i2 + 1;
        this.f49670l = i3;
        byte[] bArr = this.f49668j;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.f49670l = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.f49670l = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.f49670l = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    /* renamed from: s0 */
    public final void m31386s0(long j) {
        int i = this.f49670l;
        int i2 = i + 1;
        this.f49670l = i2;
        byte[] bArr = this.f49668j;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.f49670l = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.f49670l = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.f49670l = i5;
        bArr[i4] = (byte) (255 & (j >> 24));
        int i6 = i + 5;
        this.f49670l = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i + 6;
        this.f49670l = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i8 = i + 7;
        this.f49670l = i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.f49670l = i + 8;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
    }

    /* renamed from: t0 */
    public final void m31387t0(int i, int i2) {
        m31388u0((i << 3) | i2);
    }

    /* renamed from: u0 */
    public final void m31388u0(int i) {
        boolean z = f49666o;
        byte[] bArr = this.f49668j;
        if (z) {
            while ((i & (-128)) != 0) {
                int i2 = this.f49670l;
                this.f49670l = i2 + 1;
                AbstractC10989fk2.m29613j(bArr, i2, (byte) ((i | 128) & 255));
                i >>>= 7;
            }
            int i3 = this.f49670l;
            this.f49670l = i3 + 1;
            AbstractC10989fk2.m29613j(bArr, i3, (byte) i);
            return;
        }
        while ((i & (-128)) != 0) {
            int i4 = this.f49670l;
            this.f49670l = i4 + 1;
            bArr[i4] = (byte) ((i | 128) & 255);
            i >>>= 7;
        }
        int i5 = this.f49670l;
        this.f49670l = i5 + 1;
        bArr[i5] = (byte) i;
    }

    /* renamed from: v0 */
    public final void m31389v0(long j) {
        boolean z = f49666o;
        byte[] bArr = this.f49668j;
        if (z) {
            while ((j & (-128)) != 0) {
                int i = this.f49670l;
                this.f49670l = i + 1;
                AbstractC10989fk2.m29613j(bArr, i, (byte) ((((int) j) | 128) & 255));
                j >>>= 7;
            }
            int i2 = this.f49670l;
            this.f49670l = i2 + 1;
            AbstractC10989fk2.m29613j(bArr, i2, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            int i3 = this.f49670l;
            this.f49670l = i3 + 1;
            bArr[i3] = (byte) ((((int) j) | 128) & 255);
            j >>>= 7;
        }
        int i4 = this.f49670l;
        this.f49670l = i4 + 1;
        bArr[i4] = (byte) j;
    }
}
