package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Tk2 extends AbstractC13263th0 {

    /* renamed from: p */
    public final /* synthetic */ int f14977p;

    public /* synthetic */ Tk2(int i) {
        this.f14977p = i;
    }

    /* renamed from: e0 */
    public static int m7095e0(long j, byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            AbstractC13263th0 abstractC13263th0 = Yk2.f18805a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 == 1) {
            return Yk2.m8676c(i, AbstractC10663dk2.m28873g(j, bArr));
        }
        if (i2 == 2) {
            return Yk2.m8677d(i, AbstractC10663dk2.m28873g(j, bArr), AbstractC10663dk2.m28873g(j + 1, bArr));
        }
        throw new AssertionError();
    }

    @Override // p000.AbstractC13263th0
    /* renamed from: M */
    public final int mo7096M(int i, byte[] bArr, int i2) {
        int i3;
        long j;
        int i4 = i;
        switch (this.f14977p) {
            case 0:
                break;
            default:
                if ((i4 | i2 | (bArr.length - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i2)));
                }
                long j2 = i4;
                int i5 = (int) (i2 - j2);
                long j3 = 1;
                if (i5 < 16) {
                    i3 = 0;
                } else {
                    int i6 = 8 - (((int) j2) & 7);
                    long j4 = j2;
                    i3 = 0;
                    while (true) {
                        if (i3 < i6) {
                            long j5 = j4 + 1;
                            if (AbstractC10663dk2.m28873g(j4, bArr) >= 0) {
                                i3++;
                                j4 = j5;
                            }
                        } else {
                            while (true) {
                                int i7 = i3 + 8;
                                if (i7 <= i5) {
                                    if ((AbstractC10663dk2.f43578c.m9359h(AbstractC10663dk2.f43581f + j4, bArr) & (-9187201950435737472L)) == 0) {
                                        j4 += 8;
                                        i3 = i7;
                                    }
                                }
                            }
                            while (true) {
                                if (i3 < i5) {
                                    long j6 = j4 + 1;
                                    if (AbstractC10663dk2.m28873g(j4, bArr) >= 0) {
                                        i3++;
                                        j4 = j6;
                                    }
                                } else {
                                    i3 = i5;
                                }
                            }
                        }
                    }
                }
                int i8 = i5 - i3;
                long j7 = j2 + i3;
                while (true) {
                    byte b = 0;
                    while (true) {
                        if (i8 > 0) {
                            long j8 = j7 + j3;
                            b = AbstractC10663dk2.m28873g(j7, bArr);
                            if (b >= 0) {
                                i8--;
                                j7 = j8;
                            } else {
                                j7 = j8;
                            }
                        }
                    }
                    if (i8 == 0) {
                        return 0;
                    }
                    int i9 = i8 - 1;
                    if (b < -32) {
                        if (i9 == 0) {
                            return b;
                        }
                        i8 -= 2;
                        if (b >= -62) {
                            long j9 = j7 + j3;
                            if (AbstractC10663dk2.m28873g(j7, bArr) <= -65) {
                                j = j3;
                                j7 = j9;
                                j3 = j;
                            }
                        }
                    } else if (b >= -16) {
                        j = j3;
                        if (i9 < 3) {
                            return m7095e0(j7, bArr, b, i9);
                        }
                        i8 -= 4;
                        long j10 = j7 + j;
                        byte m28873g = AbstractC10663dk2.m28873g(j7, bArr);
                        if (m28873g <= -65) {
                            if ((((m28873g + 112) + (b << 28)) >> 30) == 0) {
                                long j11 = 2 + j7;
                                if (AbstractC10663dk2.m28873g(j10, bArr) <= -65) {
                                    j7 += 3;
                                    if (AbstractC10663dk2.m28873g(j11, bArr) <= -65) {
                                        j3 = j;
                                    }
                                }
                            }
                        }
                    } else {
                        if (i9 < 2) {
                            return m7095e0(j7, bArr, b, i9);
                        }
                        i8 -= 3;
                        j = j3;
                        long j12 = j7 + j;
                        byte m28873g2 = AbstractC10663dk2.m28873g(j7, bArr);
                        if (m28873g2 <= -65 && ((b != -32 || m28873g2 >= -96) && (b != -19 || m28873g2 < -96))) {
                            j7 += 2;
                            if (AbstractC10663dk2.m28873g(j12, bArr) <= -65) {
                                j3 = j;
                            }
                        }
                    }
                }
                return -1;
        }
        while (i4 < i2 && bArr[i4] >= 0) {
            i4++;
        }
        if (i4 < i2) {
            while (i4 < i2) {
                int i10 = i4 + 1;
                byte b2 = bArr[i4];
                if (b2 < 0) {
                    if (b2 < -32) {
                        if (i10 >= i2) {
                            return b2;
                        }
                        if (b2 >= -62) {
                            i4 += 2;
                            if (bArr[i10] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b2 < -16) {
                        if (i10 >= i2 - 1) {
                            return Yk2.m8674a(i10, bArr, i2);
                        }
                        int i11 = i4 + 2;
                        byte b3 = bArr[i10];
                        if (b3 <= -65 && ((b2 != -32 || b3 >= -96) && (b2 != -19 || b3 < -96))) {
                            i4 += 3;
                            if (bArr[i11] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (i10 >= i2 - 2) {
                        return Yk2.m8674a(i10, bArr, i2);
                    }
                    int i12 = i4 + 2;
                    byte b4 = bArr[i10];
                    if (b4 <= -65) {
                        if ((((b4 + 112) + (b2 << 28)) >> 30) == 0) {
                            int i13 = i4 + 3;
                            if (bArr[i12] <= -65) {
                                i4 += 4;
                                if (bArr[i13] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
                i4 = i10;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    @Override // p000.AbstractC13263th0
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String mo7097n(int r11, byte[] r12, int r13) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Tk2.mo7097n(int, byte[], int):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
    
        return r27 + r3;
     */
    @Override // p000.AbstractC13263th0
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo7098q(java.lang.String r25, byte[] r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Tk2.mo7098q(java.lang.String, byte[], int, int):int");
    }
}
