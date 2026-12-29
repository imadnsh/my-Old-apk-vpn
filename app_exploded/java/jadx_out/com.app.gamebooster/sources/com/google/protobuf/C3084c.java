package com.google.protobuf;

import java.nio.ByteBuffer;
import p000.AbstractC10336bk2;
import p000.AbstractC10826ek2;
import p000.AbstractC12333ny0;
import p000.AbstractC6466dz;
import p000.AbstractC8264us;
import p000.C13916xh1;
import p000.C8065rs;
import p000.Zk2;

/* renamed from: com.google.protobuf.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3084c extends AbstractC6466dz {

    /* renamed from: c */
    public final ByteBuffer f27415c;

    /* renamed from: d */
    public final long f27416d;

    /* renamed from: e */
    public long f27417e;

    /* renamed from: f */
    public long f27418f;

    /* renamed from: g */
    public final long f27419g;

    /* renamed from: h */
    public int f27420h;

    /* renamed from: i */
    public int f27421i;

    /* renamed from: j */
    public int f27422j = Integer.MAX_VALUE;

    public C3084c(ByteBuffer byteBuffer, boolean z) {
        this.f27415c = byteBuffer;
        long m10721i = AbstractC10826ek2.f44369c.m10721i(AbstractC10826ek2.f44373g, byteBuffer);
        this.f27416d = m10721i;
        this.f27417e = byteBuffer.limit() + m10721i;
        long position = m10721i + byteBuffer.position();
        this.f27418f = position;
        this.f27419g = position;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: A */
    public final int mo16649A() {
        return m16694G();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: B */
    public final long mo16650B() {
        return m16695H();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: C */
    public final boolean mo16651C(int i) {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                m16698K(8);
                return true;
            }
            if (i2 == 2) {
                m16698K(m16694G());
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
            m16698K(4);
            return true;
        }
        if (((int) (this.f27417e - this.f27418f)) >= 10) {
            while (i3 < 10) {
                long j = this.f27418f;
                this.f27418f = j + 1;
                if (AbstractC10826ek2.f44369c.mo8005e(j) < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.m16645d();
        }
        while (i3 < 10) {
            long j2 = this.f27418f;
            if (j2 == this.f27417e) {
                throw InvalidProtocolBufferException.m16648g();
            }
            this.f27418f = j2 + 1;
            if (AbstractC10826ek2.f44369c.mo8005e(j2) < 0) {
                i3++;
            }
        }
        throw InvalidProtocolBufferException.m16645d();
        return true;
    }

    /* renamed from: E */
    public final int m16692E() {
        long j = this.f27418f;
        if (this.f27417e - j < 4) {
            throw InvalidProtocolBufferException.m16648g();
        }
        this.f27418f = 4 + j;
        AbstractC10336bk2 abstractC10336bk2 = AbstractC10826ek2.f44369c;
        return ((abstractC10336bk2.mo8005e(j + 3) & 255) << 24) | (abstractC10336bk2.mo8005e(j) & 255) | ((abstractC10336bk2.mo8005e(1 + j) & 255) << 8) | ((abstractC10336bk2.mo8005e(2 + j) & 255) << 16);
    }

    /* renamed from: F */
    public final long m16693F() {
        long j = this.f27418f;
        if (this.f27417e - j < 8) {
            throw InvalidProtocolBufferException.m16648g();
        }
        this.f27418f = 8 + j;
        AbstractC10336bk2 abstractC10336bk2 = AbstractC10826ek2.f44369c;
        return ((abstractC10336bk2.mo8005e(j + 7) & 255) << 56) | (abstractC10336bk2.mo8005e(j) & 255) | ((abstractC10336bk2.mo8005e(1 + j) & 255) << 8) | ((abstractC10336bk2.mo8005e(2 + j) & 255) << 16) | ((abstractC10336bk2.mo8005e(3 + j) & 255) << 24) | ((abstractC10336bk2.mo8005e(4 + j) & 255) << 32) | ((abstractC10336bk2.mo8005e(5 + j) & 255) << 40) | ((abstractC10336bk2.mo8005e(6 + j) & 255) << 48);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
    
        if (r4.mo8005e(r8) < 0) goto L34;
     */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m16694G() {
        /*
            r12 = this;
            long r0 = r12.f27418f
            long r2 = r12.f27417e
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto La
            goto L93
        La:
            r2 = 1
            long r2 = r2 + r0
            bk2 r4 = p000.AbstractC10826ek2.f44369c
            byte r5 = r4.mo8005e(r0)
            if (r5 < 0) goto L18
            r12.f27418f = r2
            return r5
        L18:
            long r6 = r12.f27417e
            long r6 = r6 - r2
            r8 = 9
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 >= 0) goto L23
            goto L93
        L23:
            r6 = 2
            long r6 = r6 + r0
            byte r2 = r4.mo8005e(r2)
            int r2 = r2 << 7
            r2 = r2 ^ r5
            if (r2 >= 0) goto L33
            r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
            goto La0
        L33:
            r10 = 3
            long r10 = r10 + r0
            byte r3 = r4.mo8005e(r6)
            int r3 = r3 << 14
            r2 = r2 ^ r3
            if (r2 < 0) goto L43
            r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
        L41:
            r6 = r10
            goto La0
        L43:
            r5 = 4
            long r6 = r0 + r5
            byte r3 = r4.mo8005e(r10)
            int r3 = r3 << 21
            r2 = r2 ^ r3
            if (r2 >= 0) goto L55
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto La0
        L55:
            r10 = 5
            long r10 = r10 + r0
            byte r3 = r4.mo8005e(r6)
            int r5 = r3 << 28
            r2 = r2 ^ r5
            r5 = 266354560(0xfe03f80, float:2.2112565E-29)
            r2 = r2 ^ r5
            if (r3 >= 0) goto L9e
            r5 = 6
            long r6 = r0 + r5
            byte r3 = r4.mo8005e(r10)
            if (r3 >= 0) goto L99
            r10 = 7
            long r10 = r10 + r0
            byte r3 = r4.mo8005e(r6)
            if (r3 >= 0) goto L9e
            r5 = 8
            long r6 = r0 + r5
            byte r3 = r4.mo8005e(r10)
            if (r3 >= 0) goto L99
            long r8 = r8 + r0
            byte r3 = r4.mo8005e(r6)
            if (r3 >= 0) goto L9b
            r5 = 10
            long r6 = r0 + r5
            byte r0 = r4.mo8005e(r8)
            if (r0 >= 0) goto L99
        L93:
            long r0 = r12.m16696I()
            int r0 = (int) r0
            return r0
        L99:
            r0 = r2
            goto La0
        L9b:
            r0 = r2
            r6 = r8
            goto La0
        L9e:
            r0 = r2
            goto L41
        La0:
            r12.f27418f = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3084c.m16694G():int");
    }

    /* renamed from: H */
    public final long m16695H() {
        long j;
        long j2;
        long j3;
        int i;
        long j4 = this.f27418f;
        if (this.f27417e != j4) {
            long j5 = 1 + j4;
            AbstractC10336bk2 abstractC10336bk2 = AbstractC10826ek2.f44369c;
            byte mo8005e = abstractC10336bk2.mo8005e(j4);
            if (mo8005e >= 0) {
                this.f27418f = j5;
                return mo8005e;
            }
            if (this.f27417e - j5 >= 9) {
                long j6 = 2 + j4;
                int mo8005e2 = (abstractC10336bk2.mo8005e(j5) << 7) ^ mo8005e;
                if (mo8005e2 >= 0) {
                    long j7 = 3 + j4;
                    int mo8005e3 = mo8005e2 ^ (abstractC10336bk2.mo8005e(j6) << 14);
                    if (mo8005e3 >= 0) {
                        j = mo8005e3 ^ 16256;
                    } else {
                        j6 = j4 + 4;
                        int mo8005e4 = mo8005e3 ^ (abstractC10336bk2.mo8005e(j7) << 21);
                        if (mo8005e4 < 0) {
                            i = (-2080896) ^ mo8005e4;
                        } else {
                            j7 = 5 + j4;
                            long mo8005e5 = mo8005e4 ^ (abstractC10336bk2.mo8005e(j6) << 28);
                            if (mo8005e5 < 0) {
                                long j8 = 6 + j4;
                                long mo8005e6 = mo8005e5 ^ (abstractC10336bk2.mo8005e(j7) << 35);
                                if (mo8005e6 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    j7 = 7 + j4;
                                    mo8005e5 = mo8005e6 ^ (abstractC10336bk2.mo8005e(j8) << 42);
                                    if (mo8005e5 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        j8 = 8 + j4;
                                        mo8005e6 = mo8005e5 ^ (abstractC10336bk2.mo8005e(j7) << 49);
                                        if (mo8005e6 >= 0) {
                                            long j9 = j4 + 9;
                                            long mo8005e7 = (mo8005e6 ^ (abstractC10336bk2.mo8005e(j8) << 56)) ^ 71499008037633920L;
                                            if (mo8005e7 < 0) {
                                                long j10 = j4 + 10;
                                                if (abstractC10336bk2.mo8005e(j9) >= 0) {
                                                    j6 = j10;
                                                    j = mo8005e7;
                                                }
                                            } else {
                                                j = mo8005e7;
                                                j6 = j9;
                                            }
                                            this.f27418f = j6;
                                            return j;
                                        }
                                        j2 = -558586000294016L;
                                    }
                                }
                                j = j2 ^ mo8005e6;
                                j6 = j8;
                                this.f27418f = j6;
                                return j;
                            }
                            j3 = 266354560;
                            j = j3 ^ mo8005e5;
                        }
                    }
                    j6 = j7;
                    this.f27418f = j6;
                    return j;
                }
                i = mo8005e2 ^ (-128);
                j = i;
                this.f27418f = j6;
                return j;
            }
        }
        return m16696I();
    }

    /* renamed from: I */
    public final long m16696I() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            long j2 = this.f27418f;
            if (j2 == this.f27417e) {
                throw InvalidProtocolBufferException.m16648g();
            }
            this.f27418f = 1 + j2;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((AbstractC10826ek2.f44369c.mo8005e(j2) & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.m16645d();
    }

    /* renamed from: J */
    public final void m16697J() {
        long j = this.f27417e + this.f27420h;
        this.f27417e = j;
        int i = (int) (j - this.f27419g);
        int i2 = this.f27422j;
        if (i <= i2) {
            this.f27420h = 0;
            return;
        }
        int i3 = i - i2;
        this.f27420h = i3;
        this.f27417e = j - i3;
    }

    /* renamed from: K */
    public final void m16698K(int i) {
        if (i >= 0) {
            long j = this.f27417e;
            long j2 = this.f27418f;
            if (i <= ((int) (j - j2))) {
                this.f27418f = j2 + i;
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
        if (this.f27421i != i) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: d */
    public final int mo16660d() {
        return (int) (this.f27418f - this.f27419g);
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: e */
    public final boolean mo16661e() {
        return this.f27418f == this.f27417e;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: h */
    public final void mo16662h(int i) {
        this.f27422j = i;
        m16697J();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: i */
    public final int mo16663i(int i) {
        if (i < 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        int mo16660d = mo16660d() + i;
        int i2 = this.f27422j;
        if (mo16660d > i2) {
            throw InvalidProtocolBufferException.m16648g();
        }
        this.f27422j = mo16660d;
        m16697J();
        return i2;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: j */
    public final boolean mo16664j() {
        return m16695H() != 0;
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: k */
    public final C8065rs mo16665k() {
        int m16694G = m16694G();
        if (m16694G > 0) {
            long j = this.f27417e;
            long j2 = this.f27418f;
            if (m16694G <= ((int) (j - j2))) {
                byte[] bArr = new byte[m16694G];
                long j3 = m16694G;
                AbstractC10826ek2.f44369c.mo8003c(j2, j3, bArr);
                this.f27418f += j3;
                C8065rs c8065rs = AbstractC8264us.f58684b;
                return new C8065rs(bArr);
            }
        }
        if (m16694G == 0) {
            return AbstractC8264us.f58684b;
        }
        if (m16694G < 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        throw InvalidProtocolBufferException.m16648g();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: l */
    public final double mo16666l() {
        return Double.longBitsToDouble(m16693F());
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: m */
    public final int mo16667m() {
        return m16694G();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: n */
    public final int mo16668n() {
        return m16692E();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: o */
    public final long mo16669o() {
        return m16693F();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: p */
    public final float mo16670p() {
        return Float.intBitsToFloat(m16692E());
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: q */
    public final int mo16671q() {
        return m16694G();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: r */
    public final long mo16672r() {
        return m16695H();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: t */
    public final int mo16673t() {
        return m16692E();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: u */
    public final long mo16674u() {
        return m16693F();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: v */
    public final int mo16675v() {
        return AbstractC6466dz.m28981b(m16694G());
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: w */
    public final long mo16676w() {
        return AbstractC6466dz.m28982c(m16695H());
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: x */
    public final String mo16677x() {
        int m16694G = m16694G();
        if (m16694G > 0) {
            long j = this.f27417e;
            long j2 = this.f27418f;
            if (m16694G <= ((int) (j - j2))) {
                byte[] bArr = new byte[m16694G];
                long j3 = m16694G;
                AbstractC10826ek2.f44369c.mo8003c(j2, j3, bArr);
                String str = new String(bArr, AbstractC12333ny0.f53668a);
                this.f27418f += j3;
                return str;
            }
        }
        if (m16694G == 0) {
            return "";
        }
        if (m16694G < 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        throw InvalidProtocolBufferException.m16648g();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: y */
    public final String mo16678y() {
        int m16694G = m16694G();
        if (m16694G > 0) {
            long j = this.f27417e;
            long j2 = this.f27418f;
            if (m16694G <= ((int) (j - j2))) {
                int i = (int) (j2 - this.f27416d);
                C13916xh1 c13916xh1 = Zk2.f19558a;
                c13916xh1.getClass();
                ByteBuffer byteBuffer = this.f27415c;
                String m35826c = byteBuffer.hasArray() ? c13916xh1.m35826c(byteBuffer.arrayOffset() + i, byteBuffer.array(), m16694G) : byteBuffer.isDirect() ? C13916xh1.m35823d(byteBuffer, i, m16694G) : C13916xh1.m35823d(byteBuffer, i, m16694G);
                this.f27418f += m16694G;
                return m35826c;
            }
        }
        if (m16694G == 0) {
            return "";
        }
        if (m16694G <= 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        throw InvalidProtocolBufferException.m16648g();
    }

    @Override // p000.AbstractC6466dz
    /* renamed from: z */
    public final int mo16679z() {
        if (mo16661e()) {
            this.f27421i = 0;
            return 0;
        }
        int m16694G = m16694G();
        this.f27421i = m16694G;
        if ((m16694G >>> 3) != 0) {
            return m16694G;
        }
        throw InvalidProtocolBufferException.m16642a();
    }
}
