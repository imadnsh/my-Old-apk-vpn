package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import p000.AbstractC10176al2;
import p000.AbstractC12662py0;
import p000.AbstractC6401cz;
import p000.C8129ss;

/* renamed from: androidx.datastore.preferences.protobuf.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1791b extends AbstractC6401cz {

    /* renamed from: c */
    public final byte[] f20884c;

    /* renamed from: d */
    public int f20885d;

    /* renamed from: e */
    public int f20886e;

    /* renamed from: f */
    public int f20887f;

    /* renamed from: g */
    public final int f20888g;

    /* renamed from: h */
    public int f20889h;

    /* renamed from: i */
    public int f20890i = Integer.MAX_VALUE;

    public C1791b(byte[] bArr, int i, int i2, boolean z) {
        this.f20884c = bArr;
        this.f20885d = i2 + i;
        this.f20887f = i;
        this.f20888g = i;
    }

    /* renamed from: A */
    public final int m9615A() {
        int i = this.f20887f;
        if (this.f20885d - i < 4) {
            throw InvalidProtocolBufferException.m9612e();
        }
        this.f20887f = i + 4;
        byte[] bArr = this.f20884c;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: B */
    public final long m9616B() {
        int i = this.f20887f;
        if (this.f20885d - i < 8) {
            throw InvalidProtocolBufferException.m9612e();
        }
        this.f20887f = i + 8;
        byte[] bArr = this.f20884c;
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* renamed from: C */
    public final int m9617C() {
        int i;
        int i2 = this.f20887f;
        int i3 = this.f20885d;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f20884c;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f20887f = i4;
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
                this.f20887f = i5;
                return i;
            }
        }
        return (int) m9619E();
    }

    /* renamed from: D */
    public final long m9618D() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f20887f;
        int i2 = this.f20885d;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f20884c;
            byte b = bArr[i];
            if (b >= 0) {
                this.f20887f = i3;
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
                this.f20887f = i4;
                return j;
            }
        }
        return m9619E();
    }

    /* renamed from: E */
    public final long m9619E() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.f20887f;
            if (i2 == this.f20885d) {
                throw InvalidProtocolBufferException.m9612e();
            }
            this.f20887f = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.f20884c[i2] & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.m9610c();
    }

    /* renamed from: F */
    public final void m9620F() {
        int i = this.f20885d + this.f20886e;
        this.f20885d = i;
        int i2 = i - this.f20888g;
        int i3 = this.f20890i;
        if (i2 <= i3) {
            this.f20886e = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f20886e = i4;
        this.f20885d = i - i4;
    }

    /* renamed from: G */
    public final void m9621G(int i) {
        if (i >= 0) {
            int i2 = this.f20885d;
            int i3 = this.f20887f;
            if (i <= i2 - i3) {
                this.f20887f = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw InvalidProtocolBufferException.m9612e();
        }
        throw InvalidProtocolBufferException.m9611d();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: a */
    public final void mo9622a(int i) {
        if (this.f20889h != i) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: b */
    public final int mo9623b() {
        return this.f20887f - this.f20888g;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: c */
    public final boolean mo9624c() {
        return this.f20887f == this.f20885d;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: d */
    public final void mo9625d(int i) {
        this.f20890i = i;
        m9620F();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: e */
    public final int mo9626e(int i) {
        if (i < 0) {
            throw InvalidProtocolBufferException.m9611d();
        }
        int mo9623b = mo9623b() + i;
        if (mo9623b < 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
        int i2 = this.f20890i;
        if (mo9623b > i2) {
            throw InvalidProtocolBufferException.m9612e();
        }
        this.f20890i = mo9623b;
        m9620F();
        return i2;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: f */
    public final boolean mo9627f() {
        return m9618D() != 0;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: h */
    public final C8129ss mo9628h() {
        byte[] bArr;
        int m9617C = m9617C();
        byte[] bArr2 = this.f20884c;
        if (m9617C > 0) {
            int i = this.f20885d;
            int i2 = this.f20887f;
            if (m9617C <= i - i2) {
                C8129ss m34447d = C8129ss.m34447d(i2, bArr2, m9617C);
                this.f20887f += m9617C;
                return m34447d;
            }
        }
        if (m9617C == 0) {
            return C8129ss.f57280c;
        }
        if (m9617C > 0) {
            int i3 = this.f20885d;
            int i4 = this.f20887f;
            if (m9617C <= i3 - i4) {
                int i5 = m9617C + i4;
                this.f20887f = i5;
                bArr = Arrays.copyOfRange(bArr2, i4, i5);
                C8129ss c8129ss = C8129ss.f57280c;
                return new C8129ss(bArr);
            }
        }
        if (m9617C > 0) {
            throw InvalidProtocolBufferException.m9612e();
        }
        if (m9617C != 0) {
            throw InvalidProtocolBufferException.m9611d();
        }
        bArr = AbstractC12662py0.f55238b;
        C8129ss c8129ss2 = C8129ss.f57280c;
        return new C8129ss(bArr);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: i */
    public final double mo9629i() {
        return Double.longBitsToDouble(m9616B());
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: j */
    public final int mo9630j() {
        return m9617C();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: k */
    public final int mo9631k() {
        return m9615A();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: l */
    public final long mo9632l() {
        return m9616B();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: m */
    public final float mo9633m() {
        return Float.intBitsToFloat(m9615A());
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: n */
    public final int mo9634n() {
        return m9617C();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: o */
    public final long mo9635o() {
        return m9618D();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: p */
    public final int mo9636p() {
        return m9615A();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: q */
    public final long mo9637q() {
        return m9616B();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: r */
    public final int mo9638r() {
        int m9617C = m9617C();
        return (-(m9617C & 1)) ^ (m9617C >>> 1);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: s */
    public final long mo9639s() {
        long m9618D = m9618D();
        return (-(m9618D & 1)) ^ (m9618D >>> 1);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: t */
    public final String mo9640t() {
        int m9617C = m9617C();
        if (m9617C > 0) {
            int i = this.f20885d;
            int i2 = this.f20887f;
            if (m9617C <= i - i2) {
                String str = new String(this.f20884c, i2, m9617C, AbstractC12662py0.f55237a);
                this.f20887f += m9617C;
                return str;
            }
        }
        if (m9617C == 0) {
            return "";
        }
        if (m9617C < 0) {
            throw InvalidProtocolBufferException.m9611d();
        }
        throw InvalidProtocolBufferException.m9612e();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: u */
    public final String mo9641u() {
        int m9617C = m9617C();
        if (m9617C > 0) {
            int i = this.f20885d;
            int i2 = this.f20887f;
            if (m9617C <= i - i2) {
                String mo7407q = AbstractC10176al2.f20312a.mo7407q(i2, this.f20884c, m9617C);
                this.f20887f += m9617C;
                return mo7407q;
            }
        }
        if (m9617C == 0) {
            return "";
        }
        if (m9617C <= 0) {
            throw InvalidProtocolBufferException.m9611d();
        }
        throw InvalidProtocolBufferException.m9612e();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: v */
    public final int mo9642v() {
        if (mo9624c()) {
            this.f20889h = 0;
            return 0;
        }
        int m9617C = m9617C();
        this.f20889h = m9617C;
        if ((m9617C >>> 3) != 0) {
            return m9617C;
        }
        throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: w */
    public final int mo9643w() {
        return m9617C();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: x */
    public final long mo9644x() {
        return m9618D();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: y */
    public final boolean mo9645y(int i) {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                m9621G(8);
                return true;
            }
            if (i2 == 2) {
                m9621G(m9617C());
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
            m9621G(4);
            return true;
        }
        int i4 = this.f20885d - this.f20887f;
        byte[] bArr = this.f20884c;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.f20887f;
                this.f20887f = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.m9610c();
        }
        while (i3 < 10) {
            int i6 = this.f20887f;
            if (i6 == this.f20885d) {
                throw InvalidProtocolBufferException.m9612e();
            }
            this.f20887f = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw InvalidProtocolBufferException.m9610c();
        return true;
    }
}
