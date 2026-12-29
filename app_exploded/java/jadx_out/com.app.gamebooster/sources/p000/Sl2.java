package p000;

import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Sl2 {

    /* renamed from: d */
    public static final long[] f14112d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: a */
    public int f14113a;

    /* renamed from: b */
    public int f14114b;

    /* renamed from: c */
    public final byte[] f14115c;

    public Sl2(byte[] bArr) {
        int length = bArr.length;
        this.f14115c = bArr;
        this.f14113a = 0;
        this.f14114b = length;
    }

    /* renamed from: a */
    public static long m6777a(int i, byte[] bArr, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~f14112d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }

    /* renamed from: b */
    public static void m6778b(int i, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Field ", ": expected ");
        AbstractC8323vk.m35208s(i2, i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 5 ? "unknown" : "fixed32" : "length-delimited" : "fixed64" : "varint", " (wire type ", ") but got ", m4814u);
        m4814u.append(i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 5 ? "unknown" : "fixed32" : "length-delimited" : "fixed64" : "varint");
        m4814u.append(" (wire type ");
        m4814u.append(i3);
        m4814u.append(")");
        throw new IOException(m4814u.toString());
    }

    /* renamed from: c */
    public boolean m6779c() {
        return m6785i() != 0;
    }

    /* renamed from: d */
    public byte[] m6780d() {
        int m6785i = (int) m6785i();
        if (m6785i < 0) {
            throw new IOException(AbstractC9327Mm1.m4805l(m6785i, "Negative length: "));
        }
        int i = this.f14114b;
        int i2 = this.f14113a;
        if (i - i2 < m6785i) {
            throw new EOFException("Not enough bytes for length-delimited field");
        }
        byte[] bArr = new byte[m6785i];
        System.arraycopy(this.f14115c, i2, bArr, 0, m6785i);
        this.f14113a += m6785i;
        return bArr;
    }

    /* renamed from: e */
    public Sl2 m6781e() {
        return new Sl2(m6780d());
    }

    /* renamed from: f */
    public String m6782f() {
        return new String(m6780d(), StandardCharsets.UTF_8);
    }

    /* renamed from: g */
    public int m6783g() {
        if (this.f14113a < this.f14114b) {
            return (int) m6785i();
        }
        return 0;
    }

    /* renamed from: h */
    public long m6784h(InterfaceC12520p50 interfaceC12520p50, boolean z, boolean z2, int i) {
        int i2;
        int i3 = this.f14113a;
        byte[] bArr = this.f14115c;
        if (i3 == 0) {
            if (!interfaceC12520p50.mo5273c(bArr, 0, 1, z)) {
                return -1L;
            }
            int i4 = bArr[0] & 255;
            int i5 = 0;
            while (true) {
                if (i5 >= 8) {
                    i2 = -1;
                    break;
                }
                if ((f14112d[i5] & i4) != 0) {
                    i2 = i5 + 1;
                    break;
                }
                i5++;
            }
            this.f14114b = i2;
            if (i2 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f14113a = 1;
        }
        int i6 = this.f14114b;
        if (i6 > i) {
            this.f14113a = 0;
            return -2L;
        }
        if (i6 != 1) {
            interfaceC12520p50.readFully(bArr, 1, i6 - 1);
        }
        this.f14113a = 0;
        return m6777a(this.f14114b, bArr, z2);
    }

    /* renamed from: i */
    public long m6785i() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.f14113a;
            if (i2 >= this.f14114b) {
                throw new EOFException("Truncated varint");
            }
            this.f14113a = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.f14115c[i2] & 128) == 0) {
                return j;
            }
        }
        throw new IOException("Malformed varint");
    }

    /* renamed from: j */
    public void m6786j(int i) {
        int i2 = this.f14114b;
        if (i == 0) {
            m6785i();
            return;
        }
        if (i == 1) {
            int i3 = this.f14113a;
            if (i2 - i3 < 8) {
                throw new EOFException("Not enough bytes to skip fixed64");
            }
            this.f14113a = i3 + 8;
            return;
        }
        if (i == 2) {
            int m6785i = (int) m6785i();
            int i4 = this.f14113a;
            if (i2 - i4 < m6785i) {
                throw new EOFException("Not enough bytes to skip length-delimited");
            }
            this.f14113a = i4 + m6785i;
            return;
        }
        if (i != 5) {
            throw new IOException(AbstractC9327Mm1.m4805l(i, "Unknown wire type: "));
        }
        int i5 = this.f14113a;
        if (i2 - i5 < 4) {
            throw new EOFException("Not enough bytes to skip fixed32");
        }
        this.f14113a = i5 + 4;
    }

    public Sl2() {
        this.f14115c = new byte[8];
    }

    public Sl2(byte[] bArr, int i, int i2) {
        this.f14115c = bArr;
        this.f14113a = i;
        this.f14114b = i2;
    }
}
