package androidx.glance.appwidget.protobuf;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import p000.AbstractC12170my0;
import p000.AbstractC6401cz;
import p000.C7985qs;
import p000.GD0;
import p000.Yk2;

/* renamed from: androidx.glance.appwidget.protobuf.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1836c extends AbstractC6401cz {

    /* renamed from: c */
    public final InputStream f21103c;

    /* renamed from: d */
    public final byte[] f21104d;

    /* renamed from: e */
    public int f21105e;

    /* renamed from: f */
    public int f21106f;

    /* renamed from: g */
    public int f21107g;

    /* renamed from: h */
    public int f21108h;

    /* renamed from: i */
    public int f21109i;

    /* renamed from: j */
    public int f21110j = Integer.MAX_VALUE;

    public C1836c(InputStream inputStream) {
        AbstractC12170my0.m32558a(inputStream, "input");
        this.f21103c = inputStream;
        this.f21104d = new byte[4096];
        this.f21105e = 0;
        this.f21107g = 0;
        this.f21109i = 0;
    }

    /* renamed from: A */
    public final byte[] m9917A(int i) {
        byte[] m9918B = m9918B(i);
        if (m9918B != null) {
            return m9918B;
        }
        int i2 = this.f21107g;
        int i3 = this.f21105e;
        int i4 = i3 - i2;
        this.f21109i += i3;
        this.f21107g = 0;
        this.f21105e = 0;
        ArrayList m9919C = m9919C(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f21104d, i2, bArr, 0, i4);
        Iterator it = m9919C.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
            i4 += bArr2.length;
        }
        return bArr;
    }

    /* renamed from: B */
    public final byte[] m9918B(int i) {
        if (i == 0) {
            return AbstractC12170my0.f52844b;
        }
        if (i < 0) {
            throw InvalidProtocolBufferException.m9907d();
        }
        int i2 = this.f21109i;
        int i3 = this.f21107g;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.f21110j;
        if (i4 > i5) {
            m9927K((i5 - i2) - i3);
            throw InvalidProtocolBufferException.m9908e();
        }
        int i6 = this.f21105e - i3;
        int i7 = i - i6;
        InputStream inputStream = this.f21103c;
        if (i7 >= 4096) {
            try {
                if (i7 > inputStream.available()) {
                    return null;
                }
            } catch (InvalidProtocolBufferException e) {
                e.f21095a = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f21104d, this.f21107g, bArr, 0, i6);
        this.f21109i += this.f21105e;
        this.f21107g = 0;
        this.f21105e = 0;
        while (i6 < i) {
            try {
                int read = inputStream.read(bArr, i6, i - i6);
                if (read == -1) {
                    throw InvalidProtocolBufferException.m9908e();
                }
                this.f21109i += read;
                i6 += read;
            } catch (InvalidProtocolBufferException e2) {
                e2.f21095a = true;
                throw e2;
            }
        }
        return bArr;
    }

    /* renamed from: C */
    public final ArrayList m9919C(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                int read = this.f21103c.read(bArr, i2, min - i2);
                if (read == -1) {
                    throw InvalidProtocolBufferException.m9908e();
                }
                this.f21109i += read;
                i2 += read;
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* renamed from: D */
    public final int m9920D() {
        int i = this.f21107g;
        if (this.f21105e - i < 4) {
            m9926J(4);
            i = this.f21107g;
        }
        this.f21107g = i + 4;
        byte[] bArr = this.f21104d;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: E */
    public final long m9921E() {
        int i = this.f21107g;
        if (this.f21105e - i < 8) {
            m9926J(8);
            i = this.f21107g;
        }
        this.f21107g = i + 8;
        byte[] bArr = this.f21104d;
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* renamed from: F */
    public final int m9922F() {
        int i;
        int i2 = this.f21107g;
        int i3 = this.f21105e;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f21104d;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f21107g = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.f21107g = i5;
                return i;
            }
        }
        return (int) m9924H();
    }

    /* renamed from: G */
    public final long m9923G() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f21107g;
        int i2 = this.f21105e;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f21104d;
            byte b = bArr[i];
            if (b >= 0) {
                this.f21107g = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j4 = (-2080896) ^ i9;
                        } else {
                            long j5 = i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (bArr[i8] << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (bArr[i4] << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (bArr[i8] << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (bArr[i4] << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j8 = (j7 ^ (bArr[i8] << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i10 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i10;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.f21107g = i4;
                return j;
            }
        }
        return m9924H();
    }

    /* renamed from: H */
    public final long m9924H() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.f21107g == this.f21105e) {
                m9926J(1);
            }
            int i2 = this.f21107g;
            this.f21107g = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.f21104d[i2] & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.m9906c();
    }

    /* renamed from: I */
    public final void m9925I() {
        int i = this.f21105e + this.f21106f;
        this.f21105e = i;
        int i2 = this.f21109i + i;
        int i3 = this.f21110j;
        if (i2 <= i3) {
            this.f21106f = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f21106f = i4;
        this.f21105e = i - i4;
    }

    /* renamed from: J */
    public final void m9926J(int i) {
        if (m9928L(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.f21109i) - this.f21107g) {
            throw InvalidProtocolBufferException.m9908e();
        }
        throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* renamed from: K */
    public final void m9927K(int i) {
        int i2 = this.f21105e;
        int i3 = this.f21107g;
        if (i <= i2 - i3 && i >= 0) {
            this.f21107g = i3 + i;
            return;
        }
        InputStream inputStream = this.f21103c;
        if (i < 0) {
            throw InvalidProtocolBufferException.m9907d();
        }
        int i4 = this.f21109i;
        int i5 = i4 + i3;
        int i6 = i5 + i;
        int i7 = this.f21110j;
        if (i6 > i7) {
            m9927K((i7 - i4) - i3);
            throw InvalidProtocolBufferException.m9908e();
        }
        this.f21109i = i5;
        int i8 = i2 - i3;
        this.f21105e = 0;
        this.f21107g = 0;
        while (i8 < i) {
            long j = i - i8;
            try {
                try {
                    long skip = inputStream.skip(j);
                    if (skip < 0 || skip > j) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i8 += (int) skip;
                    }
                } catch (InvalidProtocolBufferException e) {
                    e.f21095a = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f21109i += i8;
                m9925I();
                throw th;
            }
        }
        this.f21109i += i8;
        m9925I();
        if (i8 >= i) {
            return;
        }
        int i9 = this.f21105e;
        int i10 = i9 - this.f21107g;
        this.f21107g = i9;
        m9926J(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.f21105e;
            if (i11 <= i12) {
                this.f21107g = i11;
                return;
            } else {
                i10 += i12;
                this.f21107g = i12;
                m9926J(1);
            }
        }
    }

    /* renamed from: L */
    public final boolean m9928L(int i) {
        InputStream inputStream = this.f21103c;
        int i2 = this.f21107g;
        int i3 = i2 + i;
        int i4 = this.f21105e;
        if (i3 <= i4) {
            throw new IllegalStateException(GD0.m2526h(i, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i5 = this.f21109i;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.f21110j) {
            byte[] bArr = this.f21104d;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.f21109i += i2;
                this.f21105e -= i2;
                this.f21107g = 0;
            }
            int i6 = this.f21105e;
            try {
                int read = inputStream.read(bArr, i6, Math.min(bArr.length - i6, (Integer.MAX_VALUE - this.f21109i) - i6));
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                }
                if (read > 0) {
                    this.f21105e += read;
                    m9925I();
                    if (this.f21105e >= i) {
                        return true;
                    }
                    return m9928L(i);
                }
            } catch (InvalidProtocolBufferException e) {
                e.f21095a = true;
                throw e;
            }
        }
        return false;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: a */
    public final void mo9622a(int i) {
        if (this.f21108h != i) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: b */
    public final int mo9623b() {
        return this.f21109i + this.f21107g;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: c */
    public final boolean mo9624c() {
        return this.f21107g == this.f21105e && !m9928L(1);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: d */
    public final void mo9625d(int i) {
        this.f21110j = i;
        m9925I();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: e */
    public final int mo9626e(int i) {
        if (i < 0) {
            throw InvalidProtocolBufferException.m9907d();
        }
        int i2 = this.f21109i + this.f21107g + i;
        int i3 = this.f21110j;
        if (i2 > i3) {
            throw InvalidProtocolBufferException.m9908e();
        }
        this.f21110j = i2;
        m9925I();
        return i3;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: f */
    public final boolean mo9627f() {
        return m9923G() != 0;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: g */
    public final C7985qs mo9916g() {
        int m9922F = m9922F();
        int i = this.f21105e;
        int i2 = this.f21107g;
        int i3 = i - i2;
        byte[] bArr = this.f21104d;
        if (m9922F <= i3 && m9922F > 0) {
            C7985qs m33703d = C7985qs.m33703d(i2, bArr, m9922F);
            this.f21107g += m9922F;
            return m33703d;
        }
        if (m9922F == 0) {
            return C7985qs.f55823c;
        }
        byte[] m9918B = m9918B(m9922F);
        if (m9918B != null) {
            return C7985qs.m33703d(0, m9918B, m9918B.length);
        }
        int i4 = this.f21107g;
        int i5 = this.f21105e;
        int i6 = i5 - i4;
        this.f21109i += i5;
        this.f21107g = 0;
        this.f21105e = 0;
        ArrayList m9919C = m9919C(m9922F - i6);
        byte[] bArr2 = new byte[m9922F];
        System.arraycopy(bArr, i4, bArr2, 0, i6);
        Iterator it = m9919C.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            System.arraycopy(bArr3, 0, bArr2, i6, bArr3.length);
            i6 += bArr3.length;
        }
        C7985qs c7985qs = C7985qs.f55823c;
        return new C7985qs(bArr2);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: i */
    public final double mo9629i() {
        return Double.longBitsToDouble(m9921E());
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: j */
    public final int mo9630j() {
        return m9922F();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: k */
    public final int mo9631k() {
        return m9920D();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: l */
    public final long mo9632l() {
        return m9921E();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: m */
    public final float mo9633m() {
        return Float.intBitsToFloat(m9920D());
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: n */
    public final int mo9634n() {
        return m9922F();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: o */
    public final long mo9635o() {
        return m9923G();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: p */
    public final int mo9636p() {
        return m9920D();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: q */
    public final long mo9637q() {
        return m9921E();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: r */
    public final int mo9638r() {
        int m9922F = m9922F();
        return (-(m9922F & 1)) ^ (m9922F >>> 1);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: s */
    public final long mo9639s() {
        long m9923G = m9923G();
        return (-(m9923G & 1)) ^ (m9923G >>> 1);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: t */
    public final String mo9640t() {
        int m9922F = m9922F();
        byte[] bArr = this.f21104d;
        if (m9922F > 0) {
            int i = this.f21105e;
            int i2 = this.f21107g;
            if (m9922F <= i - i2) {
                String str = new String(bArr, i2, m9922F, AbstractC12170my0.f52843a);
                this.f21107g += m9922F;
                return str;
            }
        }
        if (m9922F == 0) {
            return "";
        }
        if (m9922F > this.f21105e) {
            return new String(m9917A(m9922F), AbstractC12170my0.f52843a);
        }
        m9926J(m9922F);
        String str2 = new String(bArr, this.f21107g, m9922F, AbstractC12170my0.f52843a);
        this.f21107g += m9922F;
        return str2;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: u */
    public final String mo9641u() {
        int m9922F = m9922F();
        int i = this.f21107g;
        int i2 = this.f21105e;
        int i3 = i2 - i;
        byte[] bArr = this.f21104d;
        if (m9922F <= i3 && m9922F > 0) {
            this.f21107g = i + m9922F;
        } else {
            if (m9922F == 0) {
                return "";
            }
            i = 0;
            if (m9922F <= i2) {
                m9926J(m9922F);
                this.f21107g = m9922F;
            } else {
                bArr = m9917A(m9922F);
            }
        }
        return Yk2.f18805a.mo7097n(i, bArr, m9922F);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: v */
    public final int mo9642v() {
        if (mo9624c()) {
            this.f21108h = 0;
            return 0;
        }
        int m9922F = m9922F();
        this.f21108h = m9922F;
        if ((m9922F >>> 3) != 0) {
            return m9922F;
        }
        throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: w */
    public final int mo9643w() {
        return m9922F();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: x */
    public final long mo9644x() {
        return m9923G();
    }
}
