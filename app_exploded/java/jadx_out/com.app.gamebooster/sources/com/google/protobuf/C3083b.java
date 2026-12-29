package com.google.protobuf;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import p000.AbstractC12333ny0;
import p000.AbstractC6466dz;
import p000.AbstractC8264us;
import p000.C8065rs;
import p000.GD0;
import p000.Zk2;

/* renamed from: com.google.protobuf.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3083b extends AbstractC6466dz {

    /* renamed from: c */
    public final InputStream f27407c;

    /* renamed from: d */
    public final byte[] f27408d;

    /* renamed from: e */
    public int f27409e;

    /* renamed from: f */
    public int f27410f;

    /* renamed from: g */
    public int f27411g;

    /* renamed from: h */
    public int f27412h;

    /* renamed from: i */
    public int f27413i;

    /* renamed from: j */
    public int f27414j = Integer.MAX_VALUE;

    public C3083b(InputStream inputStream) {
        AbstractC12333ny0.m32878a(inputStream, "input");
        this.f27407c = inputStream;
        this.f27408d = new byte[4096];
        this.f27409e = 0;
        this.f27411g = 0;
        this.f27413i = 0;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: A */
    public final int mo16649A() {
        return m16685J();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: B */
    public final long mo16650B() {
        return m16686K();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: C */
    public final boolean mo16651C(int i) {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                m16690O(8);
                return true;
            }
            if (i2 == 2) {
                m16690O(m16685J());
                return true;
            }
            if (i2 == 3) {
                m28986D();
                mo16659a(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.m16644c();
            }
            m16690O(4);
            return true;
        }
        int i4 = this.f27409e - this.f27411g;
        byte[] bArr = this.f27408d;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.f27411g;
                this.f27411g = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.m16645d();
        }
        while (i3 < 10) {
            if (this.f27411g == this.f27409e) {
                m16689N(1);
            }
            int i6 = this.f27411g;
            this.f27411g = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw InvalidProtocolBufferException.m16645d();
        return true;
    }

    /* renamed from: E */
    public final byte[] m16680E(int i) {
        byte[] m16681F = m16681F(i);
        if (m16681F != null) {
            return m16681F;
        }
        int i2 = this.f27411g;
        int i3 = this.f27409e;
        int i4 = i3 - i2;
        this.f27413i += i3;
        this.f27411g = 0;
        this.f27409e = 0;
        ArrayList m16682G = m16682G(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f27408d, i2, bArr, 0, i4);
        Iterator it = m16682G.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
            i4 += bArr2.length;
        }
        return bArr;
    }

    /* renamed from: F */
    public final byte[] m16681F(int i) {
        if (i == 0) {
            return AbstractC12333ny0.f53669b;
        }
        if (i < 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        int i2 = this.f27413i;
        int i3 = this.f27411g;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.f27414j;
        if (i4 > i5) {
            m16690O((i5 - i2) - i3);
            throw InvalidProtocolBufferException.m16648g();
        }
        int i6 = this.f27409e - i3;
        int i7 = i - i6;
        InputStream inputStream = this.f27407c;
        if (i7 >= 4096) {
            try {
                if (i7 > inputStream.available()) {
                    return null;
                }
            } catch (InvalidProtocolBufferException e) {
                e.f27399a = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f27408d, this.f27411g, bArr, 0, i6);
        this.f27413i += this.f27409e;
        this.f27411g = 0;
        this.f27409e = 0;
        while (i6 < i) {
            try {
                int read = inputStream.read(bArr, i6, i - i6);
                if (read == -1) {
                    throw InvalidProtocolBufferException.m16648g();
                }
                this.f27413i += read;
                i6 += read;
            } catch (InvalidProtocolBufferException e2) {
                e2.f27399a = true;
                throw e2;
            }
        }
        return bArr;
    }

    /* renamed from: G */
    public final ArrayList m16682G(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                int read = this.f27407c.read(bArr, i2, min - i2);
                if (read == -1) {
                    throw InvalidProtocolBufferException.m16648g();
                }
                this.f27413i += read;
                i2 += read;
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* renamed from: H */
    public final int m16683H() {
        int i = this.f27411g;
        if (this.f27409e - i < 4) {
            m16689N(4);
            i = this.f27411g;
        }
        this.f27411g = i + 4;
        byte[] bArr = this.f27408d;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: I */
    public final long m16684I() {
        int i = this.f27411g;
        if (this.f27409e - i < 8) {
            m16689N(8);
            i = this.f27411g;
        }
        this.f27411g = i + 8;
        byte[] bArr = this.f27408d;
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* renamed from: J */
    public final int m16685J() {
        int i;
        int i2 = this.f27411g;
        int i3 = this.f27409e;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f27408d;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f27411g = i4;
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
                this.f27411g = i5;
                return i;
            }
        }
        return (int) m16687L();
    }

    /* renamed from: K */
    public final long m16686K() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f27411g;
        int i2 = this.f27409e;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f27408d;
            byte b = bArr[i];
            if (b >= 0) {
                this.f27411g = i3;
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
                this.f27411g = i4;
                return j;
            }
        }
        return m16687L();
    }

    /* renamed from: L */
    public final long m16687L() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.f27411g == this.f27409e) {
                m16689N(1);
            }
            int i2 = this.f27411g;
            this.f27411g = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.f27408d[i2] & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.m16645d();
    }

    /* renamed from: M */
    public final void m16688M() {
        int i = this.f27409e + this.f27410f;
        this.f27409e = i;
        int i2 = this.f27413i + i;
        int i3 = this.f27414j;
        if (i2 <= i3) {
            this.f27410f = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f27410f = i4;
        this.f27409e = i - i4;
    }

    /* renamed from: N */
    public final void m16689N(int i) {
        if (m16691P(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.f27413i) - this.f27411g) {
            throw InvalidProtocolBufferException.m16648g();
        }
        throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* renamed from: O */
    public final void m16690O(int i) {
        int i2 = this.f27409e;
        int i3 = this.f27411g;
        if (i <= i2 - i3 && i >= 0) {
            this.f27411g = i3 + i;
            return;
        }
        InputStream inputStream = this.f27407c;
        if (i < 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        int i4 = this.f27413i;
        int i5 = i4 + i3;
        int i6 = i5 + i;
        int i7 = this.f27414j;
        if (i6 > i7) {
            m16690O((i7 - i4) - i3);
            throw InvalidProtocolBufferException.m16648g();
        }
        this.f27413i = i5;
        int i8 = i2 - i3;
        this.f27409e = 0;
        this.f27411g = 0;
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
                    e.f27399a = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f27413i += i8;
                m16688M();
                throw th;
            }
        }
        this.f27413i += i8;
        m16688M();
        if (i8 >= i) {
            return;
        }
        int i9 = this.f27409e;
        int i10 = i9 - this.f27411g;
        this.f27411g = i9;
        m16689N(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.f27409e;
            if (i11 <= i12) {
                this.f27411g = i11;
                return;
            } else {
                i10 += i12;
                this.f27411g = i12;
                m16689N(1);
            }
        }
    }

    /* renamed from: P */
    public final boolean m16691P(int i) {
        InputStream inputStream = this.f27407c;
        int i2 = this.f27411g;
        int i3 = i2 + i;
        int i4 = this.f27409e;
        if (i3 <= i4) {
            throw new IllegalStateException(GD0.m2526h(i, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i5 = this.f27413i;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.f27414j) {
            byte[] bArr = this.f27408d;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.f27413i += i2;
                this.f27409e -= i2;
                this.f27411g = 0;
            }
            int i6 = this.f27409e;
            try {
                int read = inputStream.read(bArr, i6, Math.min(bArr.length - i6, (Integer.MAX_VALUE - this.f27413i) - i6));
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                }
                if (read > 0) {
                    this.f27409e += read;
                    m16688M();
                    if (this.f27409e >= i) {
                        return true;
                    }
                    return m16691P(i);
                }
            } catch (InvalidProtocolBufferException e) {
                e.f27399a = true;
                throw e;
            }
        }
        return false;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: a */
    public final void mo16659a(int i) {
        if (this.f27412h != i) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: d */
    public final int mo16660d() {
        return this.f27413i + this.f27411g;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: e */
    public final boolean mo16661e() {
        return this.f27411g == this.f27409e && !m16691P(1);
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: h */
    public final void mo16662h(int i) {
        this.f27414j = i;
        m16688M();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: i */
    public final int mo16663i(int i) {
        if (i < 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        int i2 = this.f27413i + this.f27411g + i;
        int i3 = this.f27414j;
        if (i2 > i3) {
            throw InvalidProtocolBufferException.m16648g();
        }
        this.f27414j = i2;
        m16688M();
        return i3;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: j */
    public final boolean mo16664j() {
        return m16686K() != 0;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: k */
    public final C8065rs mo16665k() {
        int m16685J = m16685J();
        int i = this.f27409e;
        int i2 = this.f27411g;
        int i3 = i - i2;
        byte[] bArr = this.f27408d;
        if (m16685J <= i3 && m16685J > 0) {
            C8065rs m34999f = AbstractC8264us.m34999f(i2, bArr, m16685J);
            this.f27411g += m16685J;
            return m34999f;
        }
        if (m16685J == 0) {
            return AbstractC8264us.f58684b;
        }
        if (m16685J < 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        byte[] m16681F = m16681F(m16685J);
        if (m16681F != null) {
            return AbstractC8264us.m34999f(0, m16681F, m16681F.length);
        }
        int i4 = this.f27411g;
        int i5 = this.f27409e;
        int i6 = i5 - i4;
        this.f27413i += i5;
        this.f27411g = 0;
        this.f27409e = 0;
        ArrayList m16682G = m16682G(m16685J - i6);
        byte[] bArr2 = new byte[m16685J];
        System.arraycopy(bArr, i4, bArr2, 0, i6);
        Iterator it = m16682G.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            System.arraycopy(bArr3, 0, bArr2, i6, bArr3.length);
            i6 += bArr3.length;
        }
        C8065rs c8065rs = AbstractC8264us.f58684b;
        return new C8065rs(bArr2);
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: l */
    public final double mo16666l() {
        return Double.longBitsToDouble(m16684I());
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: m */
    public final int mo16667m() {
        return m16685J();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: n */
    public final int mo16668n() {
        return m16683H();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: o */
    public final long mo16669o() {
        return m16684I();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: p */
    public final float mo16670p() {
        return Float.intBitsToFloat(m16683H());
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: q */
    public final int mo16671q() {
        return m16685J();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: r */
    public final long mo16672r() {
        return m16686K();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: t */
    public final int mo16673t() {
        return m16683H();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: u */
    public final long mo16674u() {
        return m16684I();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: v */
    public final int mo16675v() {
        return AbstractC6466dz.m28981b(m16685J());
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: w */
    public final long mo16676w() {
        return AbstractC6466dz.m28982c(m16686K());
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: x */
    public final String mo16677x() {
        int m16685J = m16685J();
        byte[] bArr = this.f27408d;
        if (m16685J > 0) {
            int i = this.f27409e;
            int i2 = this.f27411g;
            if (m16685J <= i - i2) {
                String str = new String(bArr, i2, m16685J, AbstractC12333ny0.f53668a);
                this.f27411g += m16685J;
                return str;
            }
        }
        if (m16685J == 0) {
            return "";
        }
        if (m16685J < 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        if (m16685J > this.f27409e) {
            return new String(m16680E(m16685J), AbstractC12333ny0.f53668a);
        }
        m16689N(m16685J);
        String str2 = new String(bArr, this.f27411g, m16685J, AbstractC12333ny0.f53668a);
        this.f27411g += m16685J;
        return str2;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: y */
    public final String mo16678y() {
        int m16685J = m16685J();
        int i = this.f27411g;
        int i2 = this.f27409e;
        int i3 = i2 - i;
        byte[] bArr = this.f27408d;
        if (m16685J <= i3 && m16685J > 0) {
            this.f27411g = i + m16685J;
        } else {
            if (m16685J == 0) {
                return "";
            }
            if (m16685J < 0) {
                throw InvalidProtocolBufferException.m16646e();
            }
            i = 0;
            if (m16685J <= i2) {
                m16689N(m16685J);
                this.f27411g = m16685J;
            } else {
                bArr = m16680E(m16685J);
            }
        }
        return Zk2.f19558a.m35826c(i, bArr, m16685J);
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: z */
    public final int mo16679z() {
        if (mo16661e()) {
            this.f27412h = 0;
            return 0;
        }
        int m16685J = m16685J();
        this.f27412h = m16685J;
        if ((m16685J >>> 3) != 0) {
            return m16685J;
        }
        throw InvalidProtocolBufferException.m16642a();
    }
}
