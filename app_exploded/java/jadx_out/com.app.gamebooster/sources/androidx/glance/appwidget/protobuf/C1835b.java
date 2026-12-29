package androidx.glance.appwidget.protobuf;

import java.util.Arrays;
import p000.AbstractC12170my0;
import p000.AbstractC6401cz;
import p000.C7985qs;
import p000.Yk2;

/* renamed from: androidx.glance.appwidget.protobuf.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1835b extends AbstractC6401cz {

    /* renamed from: c */
    public final byte[] f21096c;

    /* renamed from: d */
    public int f21097d;

    /* renamed from: e */
    public int f21098e;

    /* renamed from: f */
    public int f21099f;

    /* renamed from: g */
    public final int f21100g;

    /* renamed from: h */
    public int f21101h;

    /* renamed from: i */
    public int f21102i = Integer.MAX_VALUE;

    public C1835b(byte[] bArr, int i, int i2, boolean z) {
        this.f21096c = bArr;
        this.f21097d = i2 + i;
        this.f21099f = i;
        this.f21100g = i;
    }

    /* renamed from: A */
    public final int m9910A() {
        int i = this.f21099f;
        if (this.f21097d - i < 4) {
            throw InvalidProtocolBufferException.m9908e();
        }
        this.f21099f = i + 4;
        byte[] bArr = this.f21096c;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: B */
    public final long m9911B() {
        int i = this.f21099f;
        if (this.f21097d - i < 8) {
            throw InvalidProtocolBufferException.m9908e();
        }
        this.f21099f = i + 8;
        byte[] bArr = this.f21096c;
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* renamed from: C */
    public final int m9912C() {
        int i;
        int i2 = this.f21099f;
        int i3 = this.f21097d;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f21096c;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f21099f = i4;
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
                this.f21099f = i5;
                return i;
            }
        }
        return (int) m9914E();
    }

    /* renamed from: D */
    public final long m9913D() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f21099f;
        int i2 = this.f21097d;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f21096c;
            byte b = bArr[i];
            if (b >= 0) {
                this.f21099f = i3;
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
                this.f21099f = i4;
                return j;
            }
        }
        return m9914E();
    }

    /* renamed from: E */
    public final long m9914E() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.f21099f;
            if (i2 == this.f21097d) {
                throw InvalidProtocolBufferException.m9908e();
            }
            this.f21099f = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.f21096c[i2] & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.m9906c();
    }

    /* renamed from: F */
    public final void m9915F() {
        int i = this.f21097d + this.f21098e;
        this.f21097d = i;
        int i2 = i - this.f21100g;
        int i3 = this.f21102i;
        if (i2 <= i3) {
            this.f21098e = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f21098e = i4;
        this.f21097d = i - i4;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: a */
    public final void mo9622a(int i) {
        if (this.f21101h != i) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: b */
    public final int mo9623b() {
        return this.f21099f - this.f21100g;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: c */
    public final boolean mo9624c() {
        return this.f21099f == this.f21097d;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: d */
    public final void mo9625d(int i) {
        this.f21102i = i;
        m9915F();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: e */
    public final int mo9626e(int i) {
        if (i < 0) {
            throw InvalidProtocolBufferException.m9907d();
        }
        int mo9623b = mo9623b() + i;
        if (mo9623b < 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
        int i2 = this.f21102i;
        if (mo9623b > i2) {
            throw InvalidProtocolBufferException.m9908e();
        }
        this.f21102i = mo9623b;
        m9915F();
        return i2;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: f */
    public final boolean mo9627f() {
        return m9913D() != 0;
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: g */
    public final C7985qs mo9916g() {
        byte[] bArr;
        int m9912C = m9912C();
        byte[] bArr2 = this.f21096c;
        if (m9912C > 0) {
            int i = this.f21097d;
            int i2 = this.f21099f;
            if (m9912C <= i - i2) {
                C7985qs m33703d = C7985qs.m33703d(i2, bArr2, m9912C);
                this.f21099f += m9912C;
                return m33703d;
            }
        }
        if (m9912C == 0) {
            return C7985qs.f55823c;
        }
        if (m9912C > 0) {
            int i3 = this.f21097d;
            int i4 = this.f21099f;
            if (m9912C <= i3 - i4) {
                int i5 = m9912C + i4;
                this.f21099f = i5;
                bArr = Arrays.copyOfRange(bArr2, i4, i5);
                C7985qs c7985qs = C7985qs.f55823c;
                return new C7985qs(bArr);
            }
        }
        if (m9912C > 0) {
            throw InvalidProtocolBufferException.m9908e();
        }
        if (m9912C != 0) {
            throw InvalidProtocolBufferException.m9907d();
        }
        bArr = AbstractC12170my0.f52844b;
        C7985qs c7985qs2 = C7985qs.f55823c;
        return new C7985qs(bArr);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: i */
    public final double mo9629i() {
        return Double.longBitsToDouble(m9911B());
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: j */
    public final int mo9630j() {
        return m9912C();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: k */
    public final int mo9631k() {
        return m9910A();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: l */
    public final long mo9632l() {
        return m9911B();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: m */
    public final float mo9633m() {
        return Float.intBitsToFloat(m9910A());
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: n */
    public final int mo9634n() {
        return m9912C();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: o */
    public final long mo9635o() {
        return m9913D();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: p */
    public final int mo9636p() {
        return m9910A();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: q */
    public final long mo9637q() {
        return m9911B();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: r */
    public final int mo9638r() {
        int m9912C = m9912C();
        return (-(m9912C & 1)) ^ (m9912C >>> 1);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: s */
    public final long mo9639s() {
        long m9913D = m9913D();
        return (-(m9913D & 1)) ^ (m9913D >>> 1);
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: t */
    public final String mo9640t() {
        int m9912C = m9912C();
        if (m9912C > 0) {
            int i = this.f21097d;
            int i2 = this.f21099f;
            if (m9912C <= i - i2) {
                String str = new String(this.f21096c, i2, m9912C, AbstractC12170my0.f52843a);
                this.f21099f += m9912C;
                return str;
            }
        }
        if (m9912C == 0) {
            return "";
        }
        if (m9912C < 0) {
            throw InvalidProtocolBufferException.m9907d();
        }
        throw InvalidProtocolBufferException.m9908e();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: u */
    public final String mo9641u() {
        int m9912C = m9912C();
        if (m9912C > 0) {
            int i = this.f21097d;
            int i2 = this.f21099f;
            if (m9912C <= i - i2) {
                String mo7097n = Yk2.f18805a.mo7097n(i2, this.f21096c, m9912C);
                this.f21099f += m9912C;
                return mo7097n;
            }
        }
        if (m9912C == 0) {
            return "";
        }
        if (m9912C <= 0) {
            throw InvalidProtocolBufferException.m9907d();
        }
        throw InvalidProtocolBufferException.m9908e();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: v */
    public final int mo9642v() {
        if (mo9624c()) {
            this.f21101h = 0;
            return 0;
        }
        int m9912C = m9912C();
        this.f21101h = m9912C;
        if ((m9912C >>> 3) != 0) {
            return m9912C;
        }
        throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: w */
    public final int mo9643w() {
        return m9912C();
    }

    @Override // p000.AbstractC6401cz
    /* renamed from: x */
    public final long mo9644x() {
        return m9913D();
    }
}
