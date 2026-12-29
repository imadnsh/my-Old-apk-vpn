package com.google.protobuf;

import java.util.Arrays;
import p000.AbstractC12333ny0;
import p000.AbstractC6466dz;
import p000.AbstractC8264us;
import p000.C8065rs;
import p000.Zk2;

/* renamed from: com.google.protobuf.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3082a extends AbstractC6466dz {

    /* renamed from: c */
    public final byte[] f27400c;

    /* renamed from: d */
    public int f27401d;

    /* renamed from: e */
    public int f27402e;

    /* renamed from: f */
    public int f27403f;

    /* renamed from: g */
    public final int f27404g;

    /* renamed from: h */
    public int f27405h;

    /* renamed from: i */
    public int f27406i = Integer.MAX_VALUE;

    public C3082a(byte[] bArr, int i, int i2, boolean z) {
        this.f27400c = bArr;
        this.f27401d = i2 + i;
        this.f27403f = i;
        this.f27404g = i;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: A */
    public final int mo16649A() {
        return m16654G();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: B */
    public final long mo16650B() {
        return m16655H();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: C */
    public final boolean mo16651C(int i) {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                m16658K(8);
                return true;
            }
            if (i2 == 2) {
                m16658K(m16654G());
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
            m16658K(4);
            return true;
        }
        int i4 = this.f27401d - this.f27403f;
        byte[] bArr = this.f27400c;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.f27403f;
                this.f27403f = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.m16645d();
        }
        while (i3 < 10) {
            int i6 = this.f27403f;
            if (i6 == this.f27401d) {
                throw InvalidProtocolBufferException.m16648g();
            }
            this.f27403f = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw InvalidProtocolBufferException.m16645d();
        return true;
    }

    /* renamed from: E */
    public final int m16652E() {
        int i = this.f27403f;
        if (this.f27401d - i < 4) {
            throw InvalidProtocolBufferException.m16648g();
        }
        this.f27403f = i + 4;
        byte[] bArr = this.f27400c;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: F */
    public final long m16653F() {
        int i = this.f27403f;
        if (this.f27401d - i < 8) {
            throw InvalidProtocolBufferException.m16648g();
        }
        this.f27403f = i + 8;
        byte[] bArr = this.f27400c;
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* renamed from: G */
    public final int m16654G() {
        int i;
        int i2 = this.f27403f;
        int i3 = this.f27401d;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f27400c;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f27403f = i4;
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
                this.f27403f = i5;
                return i;
            }
        }
        return (int) m16656I();
    }

    /* renamed from: H */
    public final long m16655H() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f27403f;
        int i2 = this.f27401d;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f27400c;
            byte b = bArr[i];
            if (b >= 0) {
                this.f27403f = i3;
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
                this.f27403f = i4;
                return j;
            }
        }
        return m16656I();
    }

    /* renamed from: I */
    public final long m16656I() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.f27403f;
            if (i2 == this.f27401d) {
                throw InvalidProtocolBufferException.m16648g();
            }
            this.f27403f = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.f27400c[i2] & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.m16645d();
    }

    /* renamed from: J */
    public final void m16657J() {
        int i = this.f27401d + this.f27402e;
        this.f27401d = i;
        int i2 = i - this.f27404g;
        int i3 = this.f27406i;
        if (i2 <= i3) {
            this.f27402e = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f27402e = i4;
        this.f27401d = i - i4;
    }

    /* renamed from: K */
    public final void m16658K(int i) {
        if (i >= 0) {
            int i2 = this.f27401d;
            int i3 = this.f27403f;
            if (i <= i2 - i3) {
                this.f27403f = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw InvalidProtocolBufferException.m16648g();
        }
        throw InvalidProtocolBufferException.m16646e();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: a */
    public final void mo16659a(int i) {
        if (this.f27405h != i) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: d */
    public final int mo16660d() {
        return this.f27403f - this.f27404g;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: e */
    public final boolean mo16661e() {
        return this.f27403f == this.f27401d;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: h */
    public final void mo16662h(int i) {
        this.f27406i = i;
        m16657J();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: i */
    public final int mo16663i(int i) {
        if (i < 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        int mo16660d = mo16660d() + i;
        if (mo16660d < 0) {
            throw InvalidProtocolBufferException.m16647f();
        }
        int i2 = this.f27406i;
        if (mo16660d > i2) {
            throw InvalidProtocolBufferException.m16648g();
        }
        this.f27406i = mo16660d;
        m16657J();
        return i2;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: j */
    public final boolean mo16664j() {
        return m16655H() != 0;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: k */
    public final C8065rs mo16665k() {
        byte[] bArr;
        int m16654G = m16654G();
        byte[] bArr2 = this.f27400c;
        if (m16654G > 0) {
            int i = this.f27401d;
            int i2 = this.f27403f;
            if (m16654G <= i - i2) {
                C8065rs m34999f = AbstractC8264us.m34999f(i2, bArr2, m16654G);
                this.f27403f += m16654G;
                return m34999f;
            }
        }
        if (m16654G == 0) {
            return AbstractC8264us.f58684b;
        }
        if (m16654G > 0) {
            int i3 = this.f27401d;
            int i4 = this.f27403f;
            if (m16654G <= i3 - i4) {
                int i5 = m16654G + i4;
                this.f27403f = i5;
                bArr = Arrays.copyOfRange(bArr2, i4, i5);
                C8065rs c8065rs = AbstractC8264us.f58684b;
                return new C8065rs(bArr);
            }
        }
        if (m16654G > 0) {
            throw InvalidProtocolBufferException.m16648g();
        }
        if (m16654G != 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        bArr = AbstractC12333ny0.f53669b;
        C8065rs c8065rs2 = AbstractC8264us.f58684b;
        return new C8065rs(bArr);
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: l */
    public final double mo16666l() {
        return Double.longBitsToDouble(m16653F());
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: m */
    public final int mo16667m() {
        return m16654G();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: n */
    public final int mo16668n() {
        return m16652E();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: o */
    public final long mo16669o() {
        return m16653F();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: p */
    public final float mo16670p() {
        return Float.intBitsToFloat(m16652E());
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: q */
    public final int mo16671q() {
        return m16654G();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: r */
    public final long mo16672r() {
        return m16655H();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: t */
    public final int mo16673t() {
        return m16652E();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: u */
    public final long mo16674u() {
        return m16653F();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: v */
    public final int mo16675v() {
        return AbstractC6466dz.m28981b(m16654G());
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: w */
    public final long mo16676w() {
        return AbstractC6466dz.m28982c(m16655H());
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: x */
    public final String mo16677x() {
        int m16654G = m16654G();
        if (m16654G > 0) {
            int i = this.f27401d;
            int i2 = this.f27403f;
            if (m16654G <= i - i2) {
                String str = new String(this.f27400c, i2, m16654G, AbstractC12333ny0.f53668a);
                this.f27403f += m16654G;
                return str;
            }
        }
        if (m16654G == 0) {
            return "";
        }
        if (m16654G < 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        throw InvalidProtocolBufferException.m16648g();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: y */
    public final String mo16678y() {
        int m16654G = m16654G();
        if (m16654G > 0) {
            int i = this.f27401d;
            int i2 = this.f27403f;
            if (m16654G <= i - i2) {
                String m35826c = Zk2.f19558a.m35826c(i2, this.f27400c, m16654G);
                this.f27403f += m16654G;
                return m35826c;
            }
        }
        if (m16654G == 0) {
            return "";
        }
        if (m16654G <= 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        throw InvalidProtocolBufferException.m16648g();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: z */
    public final int mo16679z() {
        if (mo16661e()) {
            this.f27405h = 0;
            return 0;
        }
        int m16654G = m16654G();
        this.f27405h = m16654G;
        if ((m16654G >>> 3) != 0) {
            return m16654G;
        }
        throw InvalidProtocolBufferException.m16642a();
    }
}
