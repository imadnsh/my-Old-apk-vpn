package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TW1 implements Iterable, InterfaceC13687wE0 {

    /* renamed from: e */
    public static final TW1 f14744e = new TW1(0, 0, 0, null);

    /* renamed from: a */
    public final long f14745a;

    /* renamed from: b */
    public final long f14746b;

    /* renamed from: c */
    public final long f14747c;

    /* renamed from: d */
    public final long[] f14748d;

    public TW1(long j, long j2, long j3, long[] jArr) {
        this.f14745a = j;
        this.f14746b = j2;
        this.f14747c = j3;
        this.f14748d = jArr;
    }

    /* renamed from: a */
    public final TW1 m7009a(TW1 tw1) {
        TW1 tw12;
        long j;
        long[] jArr;
        TW1 tw13 = f14744e;
        if (tw1 == tw13) {
            return this;
        }
        if (this == tw13) {
            return tw13;
        }
        long j2 = tw1.f14747c;
        long j3 = tw1.f14747c;
        long[] jArr2 = tw1.f14748d;
        long j4 = tw1.f14746b;
        long j5 = tw1.f14745a;
        long j6 = this.f14747c;
        if (j2 == j6 && jArr2 == (jArr = this.f14748d)) {
            return new TW1(this.f14745a & (~j5), this.f14746b & (~j4), j6, jArr);
        }
        if (jArr2 != null) {
            tw12 = this;
            for (long j7 : jArr2) {
                tw12 = tw12.m7010b(j7);
            }
        } else {
            tw12 = this;
        }
        long j8 = 0;
        if (j4 != 0) {
            int i = 0;
            while (i < 64) {
                if (((1 << i) & j4) != j8) {
                    j = j8;
                    tw12 = tw12.m7010b(i + j3);
                } else {
                    j = j8;
                }
                i++;
                j8 = j;
            }
        }
        long j9 = j8;
        if (j5 != j9) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j5) != j9) {
                    tw12 = tw12.m7010b(i2 + j3 + 64);
                }
            }
        }
        return tw12;
    }

    /* renamed from: b */
    public final TW1 m7010b(long j) {
        long[] jArr;
        int m1097l;
        long[] jArr2;
        long j2 = j - this.f14747c;
        long j3 = 0;
        if (AbstractC10379bz0.m10870v(j2, j3) >= 0 && AbstractC10379bz0.m10870v(j2, 64) < 0) {
            long j4 = 1 << ((int) j2);
            long j5 = this.f14746b;
            if ((j5 & j4) != 0) {
                return new TW1(this.f14745a, j5 & (~j4), this.f14747c, this.f14748d);
            }
        } else if (AbstractC10379bz0.m10870v(j2, 64) >= 0 && AbstractC10379bz0.m10870v(j2, 128) < 0) {
            long j6 = 1 << (((int) j2) - 64);
            long j7 = this.f14745a;
            if ((j7 & j6) != 0) {
                return new TW1(j7 & (~j6), this.f14746b, this.f14747c, this.f14748d);
            }
        } else if (AbstractC10379bz0.m10870v(j2, j3) < 0 && (jArr = this.f14748d) != null && (m1097l = C90.m1097l(jArr, j)) >= 0) {
            int length = jArr.length;
            int i = length - 1;
            if (i == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i];
                if (m1097l > 0) {
                    AbstractC7626li.m32290i0(jArr, jArr3, 0, 0, m1097l);
                }
                if (m1097l < i) {
                    AbstractC7626li.m32290i0(jArr, jArr3, m1097l, m1097l + 1, length);
                }
                jArr2 = jArr3;
            }
            return new TW1(this.f14745a, this.f14746b, this.f14747c, jArr2);
        }
        return this;
    }

    /* renamed from: d */
    public final boolean m7011d(long j) {
        long[] jArr;
        long j2 = j - this.f14747c;
        long j3 = 0;
        return (AbstractC10379bz0.m10870v(j2, j3) < 0 || AbstractC10379bz0.m10870v(j2, (long) 64) >= 0) ? (AbstractC10379bz0.m10870v(j2, (long) 64) < 0 || AbstractC10379bz0.m10870v(j2, (long) 128) >= 0) ? AbstractC10379bz0.m10870v(j2, j3) <= 0 && (jArr = this.f14748d) != null && C90.m1097l(jArr, j) >= 0 : ((1 << (((int) j2) - 64)) & this.f14745a) != 0 : ((1 << ((int) j2)) & this.f14746b) != 0;
    }

    /* renamed from: f */
    public final TW1 m7012f(TW1 tw1) {
        TW1 tw12;
        TW1 tw13;
        long[] jArr;
        TW1 tw14 = f14744e;
        if (tw1 == tw14) {
            return this;
        }
        if (this == tw14) {
            return tw1;
        }
        long j = tw1.f14747c;
        long j2 = tw1.f14747c;
        long[] jArr2 = tw1.f14748d;
        long j3 = tw1.f14746b;
        long j4 = tw1.f14745a;
        long j5 = this.f14747c;
        long j6 = this.f14746b;
        long j7 = this.f14745a;
        if (j == j5 && jArr2 == (jArr = this.f14748d)) {
            return new TW1(j7 | j4, j6 | j3, j5, jArr);
        }
        int i = 0;
        long[] jArr3 = this.f14748d;
        if (jArr3 != null) {
            if (jArr2 != null) {
                tw12 = this;
                for (long j8 : jArr2) {
                    tw12 = tw12.m7013j(j8);
                }
            } else {
                tw12 = this;
            }
            if (j3 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j3) != 0) {
                        tw12 = tw12.m7013j(i2 + j2);
                    }
                }
            }
            if (j4 != 0) {
                while (i < 64) {
                    if (((1 << i) & j4) != 0) {
                        tw12 = tw12.m7013j(i + j2 + 64);
                    }
                    i++;
                }
            }
            return tw12;
        }
        if (jArr3 != null) {
            tw13 = tw1;
            for (long j9 : jArr3) {
                tw13 = tw13.m7013j(j9);
            }
        } else {
            tw13 = tw1;
        }
        long j10 = this.f14747c;
        if (j6 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j6) != 0) {
                    tw13 = tw13.m7013j(i3 + j10);
                }
            }
        }
        if (j7 != 0) {
            while (i < 64) {
                if (((1 << i) & j7) != 0) {
                    tw13 = tw13.m7013j(i + j10 + 64);
                }
                i++;
            }
        }
        return tw13;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return AbstractC10379bz0.m10831N(new SW1(this, null));
    }

    /* renamed from: j */
    public final TW1 m7013j(long j) {
        long[] jArr;
        long j2;
        long[] jArr2;
        long[] jArr3;
        long[] jArr4;
        long j3 = this.f14747c;
        long j4 = j - j3;
        long j5 = 0;
        int m10870v = AbstractC10379bz0.m10870v(j4, j5);
        long j6 = this.f14746b;
        int i = 64;
        long j7 = 0;
        if (m10870v < 0 || AbstractC10379bz0.m10870v(j4, 64) >= 0) {
            long j8 = 64;
            int m10870v2 = AbstractC10379bz0.m10870v(j4, j8);
            long j9 = this.f14745a;
            if (m10870v2 < 0 || AbstractC10379bz0.m10870v(j4, 128) >= 0) {
                long j10 = 128;
                int m10870v3 = AbstractC10379bz0.m10870v(j4, j10);
                long[] jArr5 = this.f14748d;
                if (m10870v3 < 0) {
                    if (jArr5 == null) {
                        return new TW1(this.f14745a, this.f14746b, this.f14747c, new long[]{j});
                    }
                    int m1097l = C90.m1097l(jArr5, j);
                    if (m1097l < 0) {
                        int i2 = -(m1097l + 1);
                        int length = jArr5.length;
                        long[] jArr6 = new long[length + 1];
                        AbstractC7626li.m32290i0(jArr5, jArr6, 0, 0, i2);
                        AbstractC7626li.m32290i0(jArr5, jArr6, i2 + 1, i2, length);
                        jArr6[i2] = j;
                        return new TW1(this.f14745a, this.f14746b, this.f14747c, jArr6);
                    }
                } else if (!m7011d(j)) {
                    long j11 = 1;
                    long j12 = ((j + j11) / j8) * j8;
                    if (AbstractC10379bz0.m10870v(j12, j5) < 0) {
                        j12 = (Long.MAX_VALUE - j10) + j11;
                    }
                    long j13 = j3;
                    long j14 = j9;
                    C0941O5 c0941o5 = null;
                    while (true) {
                        if (AbstractC10379bz0.m10870v(j13, j12) >= 0) {
                            jArr = jArr5;
                            j2 = j13;
                            j7 = j6;
                            break;
                        }
                        if (j6 != 0) {
                            if (c0941o5 == null) {
                                c0941o5 = new C0941O5(jArr5);
                            }
                            int i3 = 0;
                            while (i3 < i) {
                                if ((j6 & (1 << i3)) != 0) {
                                    jArr4 = jArr5;
                                    ((C13493v31) c0941o5.f10640b).m35047a(i3 + j13);
                                } else {
                                    jArr4 = jArr5;
                                }
                                i3++;
                                jArr5 = jArr4;
                                i = 64;
                            }
                        }
                        long[] jArr7 = jArr5;
                        if (j14 == 0) {
                            j2 = j12;
                            jArr = jArr7;
                            break;
                        }
                        j13 += j8;
                        jArr5 = jArr7;
                        j6 = j14;
                        i = 64;
                        j14 = 0;
                    }
                    if (c0941o5 != null) {
                        C13493v31 c13493v31 = (C13493v31) c0941o5.f10640b;
                        int i4 = c13493v31.f58827b;
                        if (i4 == 0) {
                            jArr3 = null;
                        } else {
                            long[] jArr8 = new long[i4];
                            long[] jArr9 = c13493v31.f58826a;
                            for (int i5 = 0; i5 < i4; i5++) {
                                jArr8[i5] = jArr9[i5];
                            }
                            jArr3 = jArr8;
                        }
                        if (jArr3 != null) {
                            jArr2 = jArr3;
                            return new TW1(j14, j7, j2, jArr2).m7013j(j);
                        }
                    }
                    jArr2 = jArr;
                    return new TW1(j14, j7, j2, jArr2).m7013j(j);
                }
            } else {
                long j15 = 1 << (((int) j4) - 64);
                if ((j9 & j15) == 0) {
                    return new TW1(j9 | j15, this.f14746b, this.f14747c, this.f14748d);
                }
            }
        } else {
            long j16 = 1 << ((int) j4);
            if ((j6 & j16) == 0) {
                return new TW1(this.f14745a, j6 | j16, this.f14747c, this.f14748d);
            }
        }
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) obj.toString());
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
