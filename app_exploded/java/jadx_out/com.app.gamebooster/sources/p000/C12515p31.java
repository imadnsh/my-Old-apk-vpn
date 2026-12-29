package p000;

/* renamed from: p31, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12515p31 extends AbstractC13800wx0 {

    /* renamed from: f */
    public int f54543f;

    public C12515p31(int i) {
        this.f60031a = XL1.f17624a;
        this.f60032b = AbstractC8970Fx0.f4654a;
        this.f60033c = AbstractC1609YI.f18462k;
        if (i >= 0) {
            m33134f(XL1.m8197d(i));
        } else {
            FB1.m2131F0("Capacity must be a positive value.");
            throw null;
        }
    }

    /* renamed from: c */
    public final void m33131c() {
        this.f60035e = 0;
        long[] jArr = this.f60031a;
        if (jArr != XL1.f17624a) {
            AbstractC7626li.m32300s0(jArr, -9187201950435737472L);
            long[] jArr2 = this.f60031a;
            int i = this.f60034d;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        AbstractC7626li.m32298q0(0, this.f60034d, null, this.f60033c);
        this.f54543f = XL1.m8194a(this.f60034d) - this.f60035e;
    }

    /* renamed from: d */
    public final int m33132d(int i) {
        long j;
        long j2;
        int i2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int[] iArr;
        Object[] objArr;
        int i3;
        int i4 = -862048943;
        int hashCode = Integer.hashCode(i) * (-862048943);
        int i5 = hashCode ^ (hashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.f60034d;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr3 = this.f60031a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            int i13 = 1;
            long j4 = ((jArr3[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr3[i11] >>> i12);
            long j5 = i7;
            int i14 = i10;
            int i15 = 0;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L);
            while (j7 != 0) {
                int numberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j7) >> 3)) & i8;
                int i16 = i4;
                int i17 = i15;
                if (this.f60032b[numberOfTrailingZeros] == i) {
                    return numberOfTrailingZeros;
                }
                j7 &= j7 - 1;
                i4 = i16;
                i15 = i17;
            }
            int i18 = i4;
            int i19 = i15;
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int m33133e = m33133e(i6);
                long j8 = 255;
                if (this.f54543f != 0 || ((this.f60031a[m33133e >> 3] >> ((m33133e & 7) << 3)) & 255) == 254) {
                    j = 255;
                    j2 = j5;
                    i2 = 1;
                    j3 = 128;
                } else {
                    int i20 = this.f60034d;
                    if (i20 > 8) {
                        j3 = 128;
                        if (Long.compareUnsigned(this.f60035e * 32, i20 * 25) <= 0) {
                            long[] jArr4 = this.f60031a;
                            int i21 = this.f60034d;
                            int[] iArr2 = this.f60032b;
                            Object[] objArr2 = this.f60033c;
                            int i22 = (i21 + 7) >> 3;
                            int i23 = i19;
                            while (i23 < i22) {
                                long j9 = j8;
                                long j10 = jArr4[i23] & (-9187201950435737472L);
                                jArr4[i23] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
                                i23++;
                                j5 = j5;
                                j8 = j9;
                            }
                            j = j8;
                            j2 = j5;
                            int m32306y0 = AbstractC7626li.m32306y0(jArr4);
                            int i24 = m32306y0 - 1;
                            long j11 = 72057594037927935L;
                            jArr4[i24] = (jArr4[i24] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[m32306y0] = jArr4[i19];
                            int i25 = i19;
                            while (i25 != i21) {
                                int i26 = i25 >> 3;
                                int i27 = (i25 & 7) << 3;
                                long j12 = (jArr4[i26] >> i27) & j;
                                if (j12 != 128 && j12 == 254) {
                                    int hashCode2 = Integer.hashCode(iArr2[i25]) * i18;
                                    int i28 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                    int m33133e2 = m33133e(i28);
                                    int i29 = i28 & i21;
                                    if (((m33133e2 - i29) & i21) / 8 == ((i25 - i29) & i21) / 8) {
                                        long j13 = j11;
                                        jArr4[i26] = ((r8 & 127) << i27) | ((~(j << i27)) & jArr4[i26]);
                                        jArr4[jArr4.length - i13] = (jArr4[i19] & j13) | Long.MIN_VALUE;
                                        i25++;
                                        j11 = j13;
                                    } else {
                                        long j14 = j11;
                                        int i30 = m33133e2 >> 3;
                                        long j15 = jArr4[i30];
                                        int i31 = (m33133e2 & 7) << 3;
                                        if (((j15 >> i31) & j) == 128) {
                                            i3 = i13;
                                            iArr = iArr2;
                                            objArr = objArr2;
                                            jArr4[i30] = ((~(j << i31)) & j15) | ((r8 & 127) << i31);
                                            jArr4[i26] = (jArr4[i26] & (~(j << i27))) | (128 << i27);
                                            iArr[m33133e2] = iArr[i25];
                                            iArr[i25] = i19;
                                            objArr[m33133e2] = objArr[i25];
                                            objArr[i25] = null;
                                        } else {
                                            iArr = iArr2;
                                            objArr = objArr2;
                                            i3 = i13;
                                            jArr4[i30] = ((r8 & 127) << i31) | ((~(j << i31)) & j15);
                                            int i32 = iArr[m33133e2];
                                            iArr[m33133e2] = iArr[i25];
                                            iArr[i25] = i32;
                                            Object obj = objArr[m33133e2];
                                            objArr[m33133e2] = objArr[i25];
                                            objArr[i25] = obj;
                                            i25--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[i19] & j14) | Long.MIN_VALUE;
                                        i25++;
                                        j11 = j14;
                                        i13 = i3;
                                        iArr2 = iArr;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i25++;
                                }
                            }
                            i2 = i13;
                            this.f54543f = XL1.m8194a(this.f60034d) - this.f60035e;
                            m33133e = m33133e(i6);
                        }
                    } else {
                        j3 = 128;
                    }
                    j = 255;
                    j2 = j5;
                    i2 = 1;
                    int m8195b = XL1.m8195b(this.f60034d);
                    long[] jArr5 = this.f60031a;
                    int[] iArr3 = this.f60032b;
                    Object[] objArr3 = this.f60033c;
                    int i33 = this.f60034d;
                    m33134f(m8195b);
                    long[] jArr6 = this.f60031a;
                    int[] iArr4 = this.f60032b;
                    Object[] objArr4 = this.f60033c;
                    int i34 = this.f60034d;
                    int i35 = i19;
                    while (i35 < i33) {
                        if (((jArr5[i35 >> 3] >> ((i35 & 7) << 3)) & 255) < j3) {
                            int i36 = iArr3[i35];
                            int hashCode3 = Integer.hashCode(i36) * i18;
                            int i37 = hashCode3 ^ (hashCode3 << 16);
                            int m33133e3 = m33133e(i37 >>> 7);
                            long j16 = i37 & 127;
                            int i38 = m33133e3 >> 3;
                            int i39 = (m33133e3 & 7) << 3;
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j17 = (jArr6[i38] & (~(255 << i39))) | (j16 << i39);
                            jArr[i38] = j17;
                            jArr[(((m33133e3 - 7) & i34) + (i34 & 7)) >> 3] = j17;
                            iArr4[m33133e3] = i36;
                            objArr4[m33133e3] = objArr3[i35];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i35++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    m33133e = m33133e(i6);
                }
                this.f60035e++;
                int i40 = this.f54543f;
                long[] jArr7 = this.f60031a;
                int i41 = m33133e >> 3;
                long j18 = jArr7[i41];
                int i42 = (m33133e & 7) << 3;
                if (((j18 >> i42) & j) != j3) {
                    i2 = i19;
                }
                this.f54543f = i40 - i2;
                int i43 = this.f60034d;
                long j19 = (j18 & (~(j << i42))) | (j2 << i42);
                jArr7[i41] = j19;
                jArr7[(((m33133e - 7) & i43) + (i43 & 7)) >> 3] = j19;
                return m33133e;
            }
            i10 = i14 + 8;
            i9 = (i9 + i10) & i8;
            i4 = i18;
        }
    }

    /* renamed from: e */
    public final int m33133e(int i) {
        int i2 = this.f60034d;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.f60031a;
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

    /* renamed from: f */
    public final void m33134f(int i) {
        long[] jArr;
        int max = i > 0 ? Math.max(7, XL1.m8196c(i)) : 0;
        this.f60034d = max;
        if (max == 0) {
            jArr = XL1.f17624a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC7626li.m32300s0(jArr, -9187201950435737472L);
        }
        this.f60031a = jArr;
        int i2 = max >> 3;
        long j = 255 << ((max & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        this.f54543f = XL1.m8194a(this.f60034d) - this.f60035e;
        this.f60032b = new int[max];
        this.f60033c = new Object[max];
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        r10 = -1;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33135g(int r14) {
        /*
            r13 = this;
            int r0 = java.lang.Integer.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.f60034d
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.f60031a
            int r5 = r0 >> 3
            r6 = r0 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r9 = r4[r5]
            int r4 = 64 - r6
            long r4 = r9 << r4
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r1
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L3f:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L5a
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            int[] r11 = r13.f60032b
            r11 = r11[r10]
            if (r11 != r14) goto L54
            goto L64
        L54:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3f
        L5a:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L6d
            r10 = -1
        L64:
            if (r10 < 0) goto L6b
            java.lang.Object r14 = r13.m33136h(r10)
            return r14
        L6b:
            r14 = 0
            return r14
        L6d:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12515p31.m33135g(int):java.lang.Object");
    }

    /* renamed from: h */
    public final Object m33136h(int i) {
        this.f60035e--;
        long[] jArr = this.f60031a;
        int i2 = this.f60034d;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        Object[] objArr = this.f60033c;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    /* renamed from: i */
    public final void m33137i(int i, Object obj) {
        int m33132d = m33132d(i);
        this.f60032b[m33132d] = i;
        this.f60033c[m33132d] = obj;
    }

    public /* synthetic */ C12515p31() {
        this(6);
    }
}
