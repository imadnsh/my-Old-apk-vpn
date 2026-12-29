package androidx.datastore.preferences.protobuf;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import p000.AbstractC10176al2;
import p000.AbstractC12662py0;
import p000.AbstractC6401cz;
import p000.C8129ss;
import p000.GD0;

/* renamed from: androidx.datastore.preferences.protobuf.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1792c extends AbstractC6401cz {

    /* renamed from: c */
    public final InputStream f20891c;

    /* renamed from: d */
    public final byte[] f20892d;

    /* renamed from: e */
    public int f20893e;

    /* renamed from: f */
    public int f20894f;

    /* renamed from: g */
    public int f20895g;

    /* renamed from: h */
    public int f20896h;

    /* renamed from: i */
    public int f20897i;

    /* renamed from: j */
    public int f20898j = Integer.MAX_VALUE;

    public C1792c(InputStream inputStream) {
        AbstractC12662py0.m33457a(inputStream, "input");
        this.f20891c = inputStream;
        this.f20892d = new byte[4096];
        this.f20893e = 0;
        this.f20895g = 0;
        this.f20897i = 0;
    }

    /* renamed from: A */
    public final byte[] m9646A(int i) {
        byte[] m9647B = m9647B(i);
        if (m9647B != null) {
            return m9647B;
        }
        int i2 = this.f20895g;
        int i3 = this.f20893e;
        int i4 = i3 - i2;
        this.f20897i += i3;
        this.f20895g = 0;
        this.f20893e = 0;
        ArrayList m9648C = m9648C(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f20892d, i2, bArr, 0, i4);
        Iterator it = m9648C.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
            i4 += bArr2.length;
        }
        return bArr;
    }

    /* renamed from: B */
    public final byte[] m9647B(int i) {
        if (i == 0) {
            return AbstractC12662py0.f55238b;
        }
        if (i < 0) {
            throw InvalidProtocolBufferException.m9611d();
        }
        int i2 = this.f20897i;
        int i3 = this.f20895g;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.f20898j;
        if (i4 > i5) {
            m9656K((i5 - i2) - i3);
            throw InvalidProtocolBufferException.m9612e();
        }
        int i6 = this.f20893e - i3;
        int i7 = i - i6;
        InputStream inputStream = this.f20891c;
        if (i7 >= 4096) {
            try {
                if (i7 > inputStream.available()) {
                    return null;
                }
            } catch (InvalidProtocolBufferException e) {
                e.f20883a = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f20892d, this.f20895g, bArr, 0, i6);
        this.f20897i += this.f20893e;
        this.f20895g = 0;
        this.f20893e = 0;
        while (i6 < i) {
            try {
                int read = inputStream.read(bArr, i6, i - i6);
                if (read == -1) {
                    throw InvalidProtocolBufferException.m9612e();
                }
                this.f20897i += read;
                i6 += read;
            } catch (InvalidProtocolBufferException e2) {
                e2.f20883a = true;
                throw e2;
            }
        }
        return bArr;
    }

    /* renamed from: C */
    public final ArrayList m9648C(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                int read = this.f20891c.read(bArr, i2, min - i2);
                if (read == -1) {
                    throw InvalidProtocolBufferException.m9612e();
                }
                this.f20897i += read;
                i2 += read;
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* renamed from: D */
    public final int m9649D() {
        int i = this.f20895g;
        if (this.f20893e - i < 4) {
            m9655J(4);
            i = this.f20895g;
        }
        this.f20895g = i + 4;
        byte[] bArr = this.f20892d;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: E */
    public final long m9650E() {
        int i = this.f20895g;
        if (this.f20893e - i < 8) {
            m9655J(8);
            i = this.f20895g;
        }
        this.f20895g = i + 8;
        byte[] bArr = this.f20892d;
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* renamed from: F */
    public final int m9651F() {
        int i;
        int i2 = this.f20895g;
        int i3 = this.f20893e;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f20892d;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f20895g = i4;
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
                this.f20895g = i5;
                return i;
            }
        }
        return (int) m9653H();
    }

    /* renamed from: G */
    public final long m9652G() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f20895g;
        int i2 = this.f20893e;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f20892d;
            byte b = bArr[i];
            if (b >= 0) {
                this.f20895g = i3;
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
                this.f20895g = i4;
                return j;
            }
        }
        return m9653H();
    }

    /* renamed from: H */
    public final long m9653H() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.f20895g == this.f20893e) {
                m9655J(1);
            }
            int i2 = this.f20895g;
            this.f20895g = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.f20892d[i2] & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.m9610c();
    }

    /* renamed from: I */
    public final void m9654I() {
        int i = this.f20893e + this.f20894f;
        this.f20893e = i;
        int i2 = this.f20897i + i;
        int i3 = this.f20898j;
        if (i2 <= i3) {
            this.f20894f = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f20894f = i4;
        this.f20893e = i - i4;
    }

    /* renamed from: J */
    public final void m9655J(int i) {
        if (m9657L(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.f20897i) - this.f20895g) {
            throw InvalidProtocolBufferException.m9612e();
        }
        throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* renamed from: K */
    public final void m9656K(int i) {
        int i2 = this.f20893e;
        int i3 = this.f20895g;
        if (i <= i2 - i3 && i >= 0) {
            this.f20895g = i3 + i;
            return;
        }
        InputStream inputStream = this.f20891c;
        if (i < 0) {
            throw InvalidProtocolBufferException.m9611d();
        }
        int i4 = this.f20897i;
        int i5 = i4 + i3;
        int i6 = i5 + i;
        int i7 = this.f20898j;
        if (i6 > i7) {
            m9656K((i7 - i4) - i3);
            throw InvalidProtocolBufferException.m9612e();
        }
        this.f20897i = i5;
        int i8 = i2 - i3;
        this.f20893e = 0;
        this.f20895g = 0;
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
                    e.f20883a = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f20897i += i8;
                m9654I();
                throw th;
            }
        }
        this.f20897i += i8;
        m9654I();
        if (i8 >= i) {
            return;
        }
        int i9 = this.f20893e;
        int i10 = i9 - this.f20895g;
        this.f20895g = i9;
        m9655J(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.f20893e;
            if (i11 <= i12) {
                this.f20895g = i11;
                return;
            } else {
                i10 += i12;
                this.f20895g = i12;
                m9655J(1);
            }
        }
    }

    /* renamed from: L */
    public final boolean m9657L(int i) {
        InputStream inputStream = this.f20891c;
        int i2 = this.f20895g;
        int i3 = i2 + i;
        int i4 = this.f20893e;
        if (i3 <= i4) {
            throw new IllegalStateException(GD0.m2526h(i, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i5 = this.f20897i;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.f20898j) {
            byte[] bArr = this.f20892d;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.f20897i += i2;
                this.f20893e -= i2;
                this.f20895g = 0;
            }
            int i6 = this.f20893e;
            try {
                int read = inputStream.read(bArr, i6, Math.min(bArr.length - i6, (Integer.MAX_VALUE - this.f20897i) - i6));
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                }
                if (read > 0) {
                    this.f20893e += read;
                    m9654I();
                    if (this.f20893e >= i) {
                        return true;
                    }
                    return m9657L(i);
                }
            } catch (InvalidProtocolBufferException e) {
                e.f20883a = true;
                throw e;
            }
        }
        return false;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: a */
    public final void mo9622a(int i) {
        if (this.f20896h != i) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: b */
    public final int mo9623b() {
        return this.f20897i + this.f20895g;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: c */
    public final boolean mo9624c() {
        return this.f20895g == this.f20893e && !m9657L(1);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: d */
    public final void mo9625d(int i) {
        this.f20898j = i;
        m9654I();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: e */
    public final int mo9626e(int i) {
        if (i < 0) {
            throw InvalidProtocolBufferException.m9611d();
        }
        int i2 = this.f20897i + this.f20895g + i;
        if (i2 < 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
        int i3 = this.f20898j;
        if (i2 > i3) {
            throw InvalidProtocolBufferException.m9612e();
        }
        this.f20898j = i2;
        m9654I();
        return i3;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: f */
    public final boolean mo9627f() {
        return m9652G() != 0;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: h */
    public final C8129ss mo9628h() {
        int m9651F = m9651F();
        int i = this.f20893e;
        int i2 = this.f20895g;
        int i3 = i - i2;
        byte[] bArr = this.f20892d;
        if (m9651F <= i3 && m9651F > 0) {
            C8129ss m34447d = C8129ss.m34447d(i2, bArr, m9651F);
            this.f20895g += m9651F;
            return m34447d;
        }
        if (m9651F == 0) {
            return C8129ss.f57280c;
        }
        if (m9651F < 0) {
            throw InvalidProtocolBufferException.m9611d();
        }
        byte[] m9647B = m9647B(m9651F);
        if (m9647B != null) {
            return C8129ss.m34447d(0, m9647B, m9647B.length);
        }
        int i4 = this.f20895g;
        int i5 = this.f20893e;
        int i6 = i5 - i4;
        this.f20897i += i5;
        this.f20895g = 0;
        this.f20893e = 0;
        ArrayList m9648C = m9648C(m9651F - i6);
        byte[] bArr2 = new byte[m9651F];
        System.arraycopy(bArr, i4, bArr2, 0, i6);
        Iterator it = m9648C.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            System.arraycopy(bArr3, 0, bArr2, i6, bArr3.length);
            i6 += bArr3.length;
        }
        C8129ss c8129ss = C8129ss.f57280c;
        return new C8129ss(bArr2);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: i */
    public final double mo9629i() {
        return Double.longBitsToDouble(m9650E());
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: j */
    public final int mo9630j() {
        return m9651F();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: k */
    public final int mo9631k() {
        return m9649D();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: l */
    public final long mo9632l() {
        return m9650E();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: m */
    public final float mo9633m() {
        return Float.intBitsToFloat(m9649D());
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: n */
    public final int mo9634n() {
        return m9651F();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: o */
    public final long mo9635o() {
        return m9652G();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: p */
    public final int mo9636p() {
        return m9649D();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: q */
    public final long mo9637q() {
        return m9650E();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: r */
    public final int mo9638r() {
        int m9651F = m9651F();
        return (-(m9651F & 1)) ^ (m9651F >>> 1);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: s */
    public final long mo9639s() {
        long m9652G = m9652G();
        return (-(m9652G & 1)) ^ (m9652G >>> 1);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: t */
    public final String mo9640t() {
        int m9651F = m9651F();
        byte[] bArr = this.f20892d;
        if (m9651F > 0) {
            int i = this.f20893e;
            int i2 = this.f20895g;
            if (m9651F <= i - i2) {
                String str = new String(bArr, i2, m9651F, AbstractC12662py0.f55237a);
                this.f20895g += m9651F;
                return str;
            }
        }
        if (m9651F == 0) {
            return "";
        }
        if (m9651F < 0) {
            throw InvalidProtocolBufferException.m9611d();
        }
        if (m9651F > this.f20893e) {
            return new String(m9646A(m9651F), AbstractC12662py0.f55237a);
        }
        m9655J(m9651F);
        String str2 = new String(bArr, this.f20895g, m9651F, AbstractC12662py0.f55237a);
        this.f20895g += m9651F;
        return str2;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: u */
    public final String mo9641u() {
        int m9651F = m9651F();
        int i = this.f20895g;
        int i2 = this.f20893e;
        int i3 = i2 - i;
        byte[] bArr = this.f20892d;
        if (m9651F <= i3 && m9651F > 0) {
            this.f20895g = i + m9651F;
        } else {
            if (m9651F == 0) {
                return "";
            }
            if (m9651F < 0) {
                throw InvalidProtocolBufferException.m9611d();
            }
            i = 0;
            if (m9651F <= i2) {
                m9655J(m9651F);
                this.f20895g = m9651F;
            } else {
                bArr = m9646A(m9651F);
            }
        }
        return AbstractC10176al2.f20312a.mo7407q(i, bArr, m9651F);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: v */
    public final int mo9642v() {
        if (mo9624c()) {
            this.f20896h = 0;
            return 0;
        }
        int m9651F = m9651F();
        this.f20896h = m9651F;
        if ((m9651F >>> 3) != 0) {
            return m9651F;
        }
        throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: w */
    public final int mo9643w() {
        return m9651F();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: x */
    public final long mo9644x() {
        return m9652G();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: y */
    public final boolean mo9645y(int i) {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                m9656K(8);
                return true;
            }
            if (i2 == 2) {
                m9656K(m9651F());
                return true;
            }
            if (i2 == 3) {
                m28625z();
                mo9622a(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.m9609b();
            }
            m9656K(4);
            return true;
        }
        int i4 = this.f20893e - this.f20895g;
        byte[] bArr = this.f20892d;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.f20895g;
                this.f20895g = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.m9610c();
        }
        while (i3 < 10) {
            if (this.f20895g == this.f20893e) {
                m9655J(1);
            }
            int i6 = this.f20895g;
            this.f20895g = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw InvalidProtocolBufferException.m9610c();
        return true;
    }
}
