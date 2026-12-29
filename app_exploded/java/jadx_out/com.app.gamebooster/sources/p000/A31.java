package p000;

import com.applovin.impl.sdk.utils.JsonUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class A31 {

    /* renamed from: a */
    public long[] f37a;

    /* renamed from: b */
    public Object[] f38b;

    /* renamed from: c */
    public int[] f39c;

    /* renamed from: d */
    public int f40d;

    /* renamed from: e */
    public int f41e;

    /* renamed from: f */
    public int f42f;

    public A31(int i) {
        this.f37a = XL1.f17624a;
        this.f38b = AbstractC1609YI.f18462k;
        this.f39c = AbstractC8970Fx0.f4654a;
        if (i >= 0) {
            m72e(XL1.m8197d(i));
        } else {
            FB1.m2131F0("Capacity must be a positive value.");
            throw null;
        }
    }

    /* renamed from: a */
    public final void m68a() {
        this.f41e = 0;
        long[] jArr = this.f37a;
        if (jArr != XL1.f17624a) {
            AbstractC7626li.m32300s0(jArr, -9187201950435737472L);
            long[] jArr2 = this.f37a;
            int i = this.f40d;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        AbstractC7626li.m32298q0(0, this.f40d, null, this.f38b);
        this.f42f = XL1.m8194a(this.f40d) - this.f41e;
    }

    /* renamed from: b */
    public final int m69b(int i) {
        int i2 = this.f40d;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.f37a;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    /* renamed from: c */
    public final int m70c(Object obj) {
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        Object[] objArr;
        int i2 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this.f40d;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr3 = this.f37a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = ((jArr3[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr3[i9] >>> i10);
            long j5 = i5;
            int i11 = i5;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L);
            while (j7 != 0) {
                int numberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j7) >> 3)) & i6;
                int i12 = i2;
                if (AbstractC10379bz0.m10859k(this.f38b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
                j7 &= j7 - 1;
                i2 = i12;
            }
            int i13 = i2;
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int m69b = m69b(i4);
                long j8 = 255;
                if (this.f42f != 0 || ((this.f37a[m69b >> 3] >> ((m69b & 7) << 3)) & 255) == 254) {
                    j = 255;
                    j2 = j5;
                    j3 = 128;
                } else {
                    int i14 = this.f40d;
                    if (i14 > 8) {
                        int i15 = 8;
                        if (Long.compareUnsigned(this.f41e * 32, i14 * 25) <= 0) {
                            long[] jArr4 = this.f37a;
                            int i16 = this.f40d;
                            Object[] objArr2 = this.f38b;
                            int[] iArr = this.f39c;
                            j3 = 128;
                            int i17 = (i16 + 7) >> 3;
                            int i18 = 0;
                            while (i18 < i17) {
                                long j9 = j8;
                                long j10 = jArr4[i18] & (-9187201950435737472L);
                                jArr4[i18] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
                                i18++;
                                i15 = i15;
                                j5 = j5;
                                j8 = j9;
                            }
                            j = j8;
                            j2 = j5;
                            int i19 = i15;
                            int m32306y0 = AbstractC7626li.m32306y0(jArr4);
                            int i20 = m32306y0 - 1;
                            long j11 = 72057594037927935L;
                            jArr4[i20] = (jArr4[i20] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[m32306y0] = jArr4[0];
                            int i21 = 0;
                            while (i21 != i16) {
                                int i22 = i21 >> 3;
                                int i23 = (i21 & 7) << 3;
                                long j12 = (jArr4[i22] >> i23) & j;
                                if (j12 != 128 && j12 == 254) {
                                    Object obj2 = objArr2[i21];
                                    int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i13;
                                    int i24 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                    int m69b2 = m69b(i24);
                                    int i25 = i24 & i16;
                                    long j13 = j11;
                                    if (((m69b2 - i25) & i16) / 8 == ((i21 - i25) & i16) / i19) {
                                        jArr4[i22] = ((r8 & 127) << i23) | (jArr4[i22] & (~(j << i23)));
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j13) | Long.MIN_VALUE;
                                        i21++;
                                        i19 = i19;
                                        j11 = j13;
                                    } else {
                                        int i26 = i19;
                                        int i27 = m69b2 >> 3;
                                        long j14 = jArr4[i27];
                                        int i28 = (m69b2 & 7) << 3;
                                        if (((j14 >> i28) & j) == 128) {
                                            i = i16;
                                            objArr = objArr2;
                                            jArr4[i27] = ((~(j << i28)) & j14) | ((r8 & 127) << i28);
                                            jArr4[i22] = (jArr4[i22] & (~(j << i23))) | (128 << i23);
                                            objArr[m69b2] = objArr[i21];
                                            objArr[i21] = null;
                                            iArr[m69b2] = iArr[i21];
                                            iArr[i21] = 0;
                                        } else {
                                            i = i16;
                                            objArr = objArr2;
                                            jArr4[i27] = ((r8 & 127) << i28) | ((~(j << i28)) & j14);
                                            Object obj3 = objArr[m69b2];
                                            objArr[m69b2] = objArr[i21];
                                            objArr[i21] = obj3;
                                            int i29 = iArr[m69b2];
                                            iArr[m69b2] = iArr[i21];
                                            iArr[i21] = i29;
                                            i21--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j13) | Long.MIN_VALUE;
                                        i21++;
                                        i16 = i;
                                        i19 = i26;
                                        j11 = j13;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i21++;
                                }
                            }
                            this.f42f = XL1.m8194a(this.f40d) - this.f41e;
                            m69b = m69b(i4);
                        }
                    }
                    j = 255;
                    j2 = j5;
                    j3 = 128;
                    int m8195b = XL1.m8195b(this.f40d);
                    long[] jArr5 = this.f37a;
                    Object[] objArr3 = this.f38b;
                    int[] iArr2 = this.f39c;
                    int i30 = this.f40d;
                    m72e(m8195b);
                    long[] jArr6 = this.f37a;
                    Object[] objArr4 = this.f38b;
                    int[] iArr3 = this.f39c;
                    int i31 = this.f40d;
                    int i32 = 0;
                    while (i32 < i30) {
                        if (((jArr5[i32 >> 3] >> ((i32 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr3[i32];
                            int hashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i13;
                            int i33 = hashCode3 ^ (hashCode3 << 16);
                            int m69b3 = m69b(i33 >>> 7);
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j15 = i33 & 127;
                            int i34 = m69b3 >> 3;
                            int i35 = (m69b3 & 7) << 3;
                            long j16 = (jArr[i34] & (~(255 << i35))) | (j15 << i35);
                            jArr[i34] = j16;
                            jArr[(((m69b3 - 7) & i31) + (i31 & 7)) >> 3] = j16;
                            objArr4[m69b3] = obj4;
                            iArr3[m69b3] = iArr2[i32];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i32++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    m69b = m69b(i4);
                }
                this.f41e++;
                int i36 = this.f42f;
                long[] jArr7 = this.f37a;
                int i37 = m69b >> 3;
                long j17 = jArr7[i37];
                int i38 = (m69b & 7) << 3;
                this.f42f = i36 - (((j17 >> i38) & j) == j3 ? 1 : 0);
                int i39 = this.f40d;
                long j18 = (j17 & (~(j << i38))) | (j2 << i38);
                jArr7[i37] = j18;
                jArr7[(((m69b - 7) & i39) + (i39 & 7)) >> 3] = j18;
                return ~m69b;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
            i2 = i13;
        }
    }

    /* renamed from: d */
    public final int m71d(Object obj) {
        int i = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.f40d;
        int i5 = i2 >>> 7;
        while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.f37a;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (i3 * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (AbstractC10379bz0.m10859k(this.f38b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i += 8;
            i5 = i6 + i;
        }
    }

    /* renamed from: e */
    public final void m72e(int i) {
        long[] jArr;
        int max = i > 0 ? Math.max(7, XL1.m8196c(i)) : 0;
        this.f40d = max;
        if (max == 0) {
            jArr = XL1.f17624a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC7626li.m32300s0(jArr, -9187201950435737472L);
        }
        this.f37a = jArr;
        int i2 = max >> 3;
        long j = 255 << ((max & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        this.f42f = XL1.m8194a(this.f40d) - this.f41e;
        this.f38b = new Object[max];
        this.f39c = new int[max];
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof A31)) {
            return false;
        }
        A31 a31 = (A31) obj;
        if (a31.f41e != this.f41e) {
            return false;
        }
        Object[] objArr = this.f38b;
        int[] iArr = this.f39c;
        long[] jArr = this.f37a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        loop0: while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                int i3 = 0;
                while (i3 < i2) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = objArr[i4];
                        int i5 = iArr[i4];
                        int m71d = a31.m71d(obj2);
                        if (m71d < 0) {
                            break loop0;
                        }
                        z2 = z3;
                        if (i5 != a31.f39c[m71d]) {
                            break loop0;
                        }
                    } else {
                        z2 = z3;
                    }
                    j >>= 8;
                    i3++;
                    z3 = z2;
                }
                z = z3;
                if (i2 != 8) {
                    return z;
                }
            } else {
                z = z3;
            }
            if (i == length) {
                return z;
            }
            i++;
            z3 = z;
        }
        return false;
    }

    /* renamed from: f */
    public final void m73f(int i) {
        this.f41e--;
        long[] jArr = this.f37a;
        int i2 = this.f40d;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.f38b[i] = null;
    }

    /* renamed from: g */
    public final void m74g(int i, Object obj) {
        int m70c = m70c(obj);
        if (m70c < 0) {
            m70c = ~m70c;
        }
        this.f38b[m70c] = obj;
        this.f39c[m70c] = i;
    }

    public final int hashCode() {
        Object[] objArr = this.f38b;
        int[] iArr = this.f39c;
        long[] jArr = this.f37a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j) < 128) {
                        int i5 = (i << 3) + i4;
                        Object obj = objArr[i5];
                        i2 += Integer.hashCode(iArr[i5]) ^ (obj != null ? obj.hashCode() : 0);
                    }
                    j >>= 8;
                }
                if (i3 != 8) {
                    return i2;
                }
            }
            if (i == length) {
                return i2;
            }
            i++;
        }
    }

    public final String toString() {
        if (this.f41e == 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f38b;
        int[] iArr = this.f39c;
        long[] jArr = this.f37a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            Object obj = objArr[i5];
                            int i6 = iArr[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(i6);
                            i2++;
                            if (i2 < this.f41e) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    public /* synthetic */ A31() {
        this(6);
    }
}
