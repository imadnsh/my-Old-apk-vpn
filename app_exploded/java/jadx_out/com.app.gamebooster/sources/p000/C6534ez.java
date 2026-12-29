package p000;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: ez */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6534ez {

    /* renamed from: c */
    public int f44538c;

    /* renamed from: e */
    public final InputStream f44540e;

    /* renamed from: f */
    public int f44541f;

    /* renamed from: i */
    public int f44544i;

    /* renamed from: h */
    public int f44543h = Integer.MAX_VALUE;

    /* renamed from: a */
    public final byte[] f44536a = new byte[4096];

    /* renamed from: b */
    public int f44537b = 0;

    /* renamed from: d */
    public int f44539d = 0;

    /* renamed from: g */
    public int f44542g = 0;

    public C6534ez(InputStream inputStream) {
        this.f44540e = inputStream;
    }

    /* renamed from: a */
    public final void m29254a(int i) {
        if (this.f44541f != i) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
    }

    /* renamed from: b */
    public final int m29255b() {
        int i = this.f44543h;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - (this.f44542g + this.f44539d);
    }

    /* renamed from: c */
    public final void m29256c(int i) {
        this.f44543h = i;
        m29268o();
    }

    /* renamed from: d */
    public final int m29257d(int i) {
        if (i < 0) {
            throw new InvalidProtocolBufferException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = this.f44542g + this.f44539d + i;
        int i3 = this.f44543h;
        if (i2 > i3) {
            throw InvalidProtocolBufferException.m32057b();
        }
        this.f44543h = i2;
        m29268o();
        return i3;
    }

    /* renamed from: e */
    public final OP0 m29258e() {
        int m29264k = m29264k();
        int i = this.f44537b;
        int i2 = this.f44539d;
        if (m29264k > i - i2 || m29264k <= 0) {
            return m29264k == 0 ? AbstractC8331vs.f59375a : new OP0(m29261h(m29264k));
        }
        byte[] bArr = new byte[m29264k];
        System.arraycopy(this.f44536a, i2, bArr, 0, m29264k);
        OP0 op0 = new OP0(bArr);
        this.f44539d += m29264k;
        return op0;
    }

    /* renamed from: f */
    public final int m29259f() {
        return m29264k();
    }

    /* renamed from: g */
    public final AbstractC0200D1 m29260g(InterfaceC9919Xl1 interfaceC9919Xl1, X40 x40) {
        int m29264k = m29264k();
        if (this.f44544i >= 64) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int m29257d = m29257d(m29264k);
        this.f44544i++;
        AbstractC0200D1 abstractC0200D1 = (AbstractC0200D1) interfaceC9919Xl1.mo8265a(this, x40);
        m29254a(0);
        this.f44544i--;
        m29256c(m29257d);
        return abstractC0200D1;
    }

    /* renamed from: h */
    public final byte[] m29261h(int i) {
        if (i <= 0) {
            if (i == 0) {
                return AbstractC12499oy0.f54446a;
            }
            throw new InvalidProtocolBufferException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = this.f44542g;
        int i3 = this.f44539d;
        int i4 = i2 + i3 + i;
        int i5 = this.f44543h;
        if (i4 > i5) {
            m29271r((i5 - i2) - i3);
            throw InvalidProtocolBufferException.m32057b();
        }
        byte[] bArr = this.f44536a;
        if (i < 4096) {
            byte[] bArr2 = new byte[i];
            int i6 = this.f44537b - i3;
            System.arraycopy(bArr, i3, bArr2, 0, i6);
            this.f44539d = this.f44537b;
            int i7 = i - i6;
            if (i7 > 0) {
                m29269p(i7);
            }
            System.arraycopy(bArr, 0, bArr2, i6, i7);
            this.f44539d = i7;
            return bArr2;
        }
        int i8 = this.f44537b;
        this.f44542g = i2 + i8;
        this.f44539d = 0;
        this.f44537b = 0;
        int i9 = i8 - i3;
        int i10 = i - i9;
        ArrayList arrayList = new ArrayList();
        while (i10 > 0) {
            int min = Math.min(i10, 4096);
            byte[] bArr3 = new byte[min];
            int i11 = 0;
            while (i11 < min) {
                int read = this.f44540e.read(bArr3, i11, min - i11);
                if (read == -1) {
                    throw InvalidProtocolBufferException.m32057b();
                }
                this.f44542g += read;
                i11 += read;
            }
            i10 -= min;
            arrayList.add(bArr3);
        }
        byte[] bArr4 = new byte[i];
        System.arraycopy(bArr, i3, bArr4, 0, i9);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            byte[] bArr5 = (byte[]) it.next();
            System.arraycopy(bArr5, 0, bArr4, i9, bArr5.length);
            i9 += bArr5.length;
        }
        return bArr4;
    }

    /* renamed from: i */
    public final int m29262i() {
        int i = this.f44539d;
        if (this.f44537b - i < 4) {
            m29269p(4);
            i = this.f44539d;
        }
        this.f44539d = i + 4;
        byte[] bArr = this.f44536a;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: j */
    public final long m29263j() {
        int i = this.f44539d;
        if (this.f44537b - i < 8) {
            m29269p(8);
            i = this.f44539d;
        }
        this.f44539d = i + 8;
        byte[] bArr = this.f44536a;
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* renamed from: k */
    public final int m29264k() {
        int i;
        int i2 = this.f44539d;
        int i3 = this.f44537b;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f44536a;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f44539d = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                long j = i6;
                if (j < 0) {
                    i = (int) ((-128) ^ j);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    long j2 = i8;
                    if (j2 >= 0) {
                        i = (int) (16256 ^ j2);
                    } else {
                        int i9 = i2 + 4;
                        long j3 = i8 ^ (bArr[i7] << 21);
                        if (j3 < 0) {
                            i = (int) ((-2080896) ^ j3);
                        } else {
                            i7 = i2 + 5;
                            int i10 = (int) ((r1 ^ (r2 << 28)) ^ 266354560);
                            if (bArr[i9] < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i11 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i11;
                                                    i = i10;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i10;
                            }
                            i = i10;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.f44539d = i5;
                return i;
            }
        }
        return (int) m29266m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b6, code lost:
    
        if (r3[r2] < 0) goto L39;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m29265l() {
        /*
            Method dump skipped, instructions count: 196
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6534ez.m29265l():long");
    }

    /* renamed from: m */
    public final long m29266m() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.f44539d == this.f44537b) {
                m29269p(1);
            }
            int i2 = this.f44539d;
            this.f44539d = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.f44536a[i2] & 128) == 0) {
                return j;
            }
        }
        throw new InvalidProtocolBufferException("CodedInputStream encountered a malformed varint.");
    }

    /* renamed from: n */
    public final int m29267n() {
        if (this.f44539d == this.f44537b && !m29272s(1)) {
            this.f44541f = 0;
            return 0;
        }
        int m29264k = m29264k();
        this.f44541f = m29264k;
        if ((m29264k >>> 3) != 0) {
            return m29264k;
        }
        throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    /* renamed from: o */
    public final void m29268o() {
        int i = this.f44537b + this.f44538c;
        this.f44537b = i;
        int i2 = this.f44542g + i;
        int i3 = this.f44543h;
        if (i2 <= i3) {
            this.f44538c = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f44538c = i4;
        this.f44537b = i - i4;
    }

    /* renamed from: p */
    public final void m29269p(int i) {
        if (!m29272s(i)) {
            throw InvalidProtocolBufferException.m32057b();
        }
    }

    /* renamed from: q */
    public final boolean m29270q(int i, C1774aj c1774aj) {
        int m29267n;
        int i2 = i & 7;
        if (i2 == 0) {
            long m29265l = m29265l();
            c1774aj.m9332J(i);
            c1774aj.m9333K(m29265l);
            return true;
        }
        if (i2 == 1) {
            long m29263j = m29263j();
            c1774aj.m9332J(i);
            c1774aj.m9331I(m29263j);
            return true;
        }
        if (i2 == 2) {
            OP0 m29258e = m29258e();
            c1774aj.m9332J(i);
            c1774aj.m9332J(m29258e.size());
            c1774aj.m9328F(m29258e);
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw new InvalidProtocolBufferException("Protocol message tag had invalid wire type.");
            }
            int m29262i = m29262i();
            c1774aj.m9332J(i);
            c1774aj.m9330H(m29262i);
            return true;
        }
        c1774aj.m9332J(i);
        do {
            m29267n = m29267n();
            if (m29267n == 0) {
                break;
            }
        } while (m29270q(m29267n, c1774aj));
        int i3 = ((i >>> 3) << 3) | 4;
        m29254a(i3);
        c1774aj.m9332J(i3);
        return true;
    }

    /* renamed from: r */
    public final void m29271r(int i) {
        int i2 = this.f44537b;
        int i3 = this.f44539d;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.f44539d = i3 + i;
            return;
        }
        if (i < 0) {
            throw new InvalidProtocolBufferException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i5 = this.f44542g;
        int i6 = i5 + i3 + i;
        int i7 = this.f44543h;
        if (i6 > i7) {
            m29271r((i7 - i5) - i3);
            throw InvalidProtocolBufferException.m32057b();
        }
        this.f44539d = i2;
        m29269p(1);
        while (true) {
            int i8 = i - i4;
            int i9 = this.f44537b;
            if (i8 <= i9) {
                this.f44539d = i8;
                return;
            } else {
                i4 += i9;
                this.f44539d = i9;
                m29269p(1);
            }
        }
    }

    /* renamed from: s */
    public final boolean m29272s(int i) {
        InputStream inputStream;
        int i2 = this.f44539d;
        int i3 = i2 + i;
        int i4 = this.f44537b;
        if (i3 <= i4) {
            StringBuilder sb = new StringBuilder(77);
            sb.append("refillBuffer() called when ");
            sb.append(i);
            sb.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb.toString());
        }
        if (this.f44542g + i2 + i <= this.f44543h && (inputStream = this.f44540e) != null) {
            byte[] bArr = this.f44536a;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.f44542g += i2;
                this.f44537b -= i2;
                this.f44539d = 0;
            }
            int i5 = this.f44537b;
            int read = inputStream.read(bArr, i5, bArr.length - i5);
            if (read == 0 || read < -1 || read > bArr.length) {
                StringBuilder sb2 = new StringBuilder(102);
                sb2.append("InputStream#read(byte[]) returned invalid result: ");
                sb2.append(read);
                sb2.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb2.toString());
            }
            if (read > 0) {
                this.f44537b += read;
                if ((this.f44542g + i) - 67108864 > 0) {
                    throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
                }
                m29268o();
                if (this.f44537b >= i) {
                    return true;
                }
                return m29272s(i);
            }
        }
        return false;
    }
}
