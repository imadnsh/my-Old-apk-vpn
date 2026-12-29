package p000;

import android.media.MediaCodec;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: kL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11743kL1 {

    /* renamed from: a */
    public final C1091QM f50777a;

    /* renamed from: b */
    public final int f50778b;

    /* renamed from: c */
    public final ParsableByteArray f50779c;

    /* renamed from: d */
    public C11580jL1 f50780d;

    /* renamed from: e */
    public C11580jL1 f50781e;

    /* renamed from: f */
    public C11580jL1 f50782f;

    /* renamed from: g */
    public long f50783g;

    public C11743kL1(C1091QM c1091qm) {
        this.f50777a = c1091qm;
        int i = c1091qm.f12420b;
        this.f50778b = i;
        this.f50779c = new ParsableByteArray(32);
        C11580jL1 c11580jL1 = new C11580jL1(0L, i);
        this.f50780d = c11580jL1;
        this.f50781e = c11580jL1;
        this.f50782f = c11580jL1;
    }

    /* renamed from: d */
    public static C11580jL1 m31911d(C11580jL1 c11580jL1, long j, ByteBuffer byteBuffer, int i) {
        while (j >= c11580jL1.f49950b) {
            c11580jL1 = c11580jL1.f49952d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (c11580jL1.f49950b - j));
            C8417x7 c8417x7 = c11580jL1.f49951c;
            byteBuffer.put(c8417x7.f60135a, ((int) (j - c11580jL1.f49949a)) + c8417x7.f60136b, min);
            i -= min;
            j += min;
            if (j == c11580jL1.f49950b) {
                c11580jL1 = c11580jL1.f49952d;
            }
        }
        return c11580jL1;
    }

    /* renamed from: e */
    public static C11580jL1 m31912e(C11580jL1 c11580jL1, long j, byte[] bArr, int i) {
        while (j >= c11580jL1.f49950b) {
            c11580jL1 = c11580jL1.f49952d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (c11580jL1.f49950b - j));
            C8417x7 c8417x7 = c11580jL1.f49951c;
            System.arraycopy(c8417x7.f60135a, ((int) (j - c11580jL1.f49949a)) + c8417x7.f60136b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == c11580jL1.f49950b) {
                c11580jL1 = c11580jL1.f49952d;
            }
        }
        return c11580jL1;
    }

    /* renamed from: f */
    public static C11580jL1 m31913f(C11580jL1 c11580jL1, C0616JM c0616jm, C1131Qu c1131Qu, ParsableByteArray parsableByteArray) {
        if (c0616jm.m7988i(1073741824)) {
            long j = c1131Qu.f12765a;
            int i = 1;
            parsableByteArray.reset(1);
            C11580jL1 m31912e = m31912e(c11580jL1, j, parsableByteArray.getData(), 1);
            long j2 = j + 1;
            byte b = parsableByteArray.getData()[0];
            boolean z = (b & 128) != 0;
            int i2 = b & Byte.MAX_VALUE;
            C0611JH c0611jh = c0616jm.f7064d;
            byte[] bArr = c0611jh.f6999a;
            if (bArr == null) {
                c0611jh.f6999a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            c11580jL1 = m31912e(m31912e, j2, c0611jh.f6999a, i2);
            long j3 = j2 + i2;
            if (z) {
                parsableByteArray.reset(2);
                c11580jL1 = m31912e(c11580jL1, j3, parsableByteArray.getData(), 2);
                j3 += 2;
                i = parsableByteArray.readUnsignedShort();
            }
            int[] iArr = c0611jh.f7002d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = c0611jh.f7003e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                parsableByteArray.reset(i3);
                c11580jL1 = m31912e(c11580jL1, j3, parsableByteArray.getData(), i3);
                j3 += i3;
                parsableByteArray.setPosition(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = parsableByteArray.readUnsignedShort();
                    iArr2[i4] = parsableByteArray.readUnsignedIntToInt();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = c1131Qu.f12766b - ((int) (j3 - c1131Qu.f12765a));
            }
            Xc2 xc2 = (Xc2) Util.castNonNull((Xc2) c1131Qu.f12767c);
            byte[] bArr2 = xc2.f17795b;
            byte[] bArr3 = c0611jh.f6999a;
            int i5 = xc2.f17794a;
            int i6 = xc2.f17796c;
            int i7 = xc2.f17797d;
            c0611jh.f7004f = i;
            c0611jh.f7002d = iArr;
            c0611jh.f7003e = iArr2;
            c0611jh.f7000b = bArr2;
            c0611jh.f6999a = bArr3;
            c0611jh.f7001c = i5;
            c0611jh.f7005g = i6;
            c0611jh.f7006h = i7;
            MediaCodec.CryptoInfo cryptoInfo = c0611jh.f7007i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i5;
            if (Util.SDK_INT >= 24) {
                C0547IH c0547ih = (C0547IH) Assertions.checkNotNull(c0611jh.f7008j);
                MediaCodec.CryptoInfo.Pattern pattern = c0547ih.f6266b;
                pattern.set(i6, i7);
                c0547ih.f6265a.setPattern(pattern);
            }
            long j4 = c1131Qu.f12765a;
            int i8 = (int) (j3 - j4);
            c1131Qu.f12765a = j4 + i8;
            c1131Qu.f12766b -= i8;
        }
        if (!c0616jm.m7988i(268435456)) {
            c0616jm.m3792v(c1131Qu.f12766b);
            return m31911d(c11580jL1, c1131Qu.f12765a, c0616jm.f7065e, c1131Qu.f12766b);
        }
        parsableByteArray.reset(4);
        C11580jL1 m31912e2 = m31912e(c11580jL1, c1131Qu.f12765a, parsableByteArray.getData(), 4);
        int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        c1131Qu.f12765a += 4;
        c1131Qu.f12766b -= 4;
        c0616jm.m3792v(readUnsignedIntToInt);
        C11580jL1 m31911d = m31911d(m31912e2, c1131Qu.f12765a, c0616jm.f7065e, readUnsignedIntToInt);
        c1131Qu.f12765a += readUnsignedIntToInt;
        int i9 = c1131Qu.f12766b - readUnsignedIntToInt;
        c1131Qu.f12766b = i9;
        ByteBuffer byteBuffer = c0616jm.f7068h;
        if (byteBuffer == null || byteBuffer.capacity() < i9) {
            c0616jm.f7068h = ByteBuffer.allocate(i9);
        } else {
            c0616jm.f7068h.clear();
        }
        return m31911d(m31911d, c1131Qu.f12765a, c0616jm.f7068h, c1131Qu.f12766b);
    }

    /* renamed from: a */
    public final void m31914a(C11580jL1 c11580jL1) {
        if (c11580jL1.f49951c == null) {
            return;
        }
        C1091QM c1091qm = this.f50777a;
        synchronized (c1091qm) {
            C11580jL1 c11580jL12 = c11580jL1;
            while (c11580jL12 != null) {
                try {
                    C8417x7[] c8417x7Arr = c1091qm.f12424f;
                    int i = c1091qm.f12423e;
                    c1091qm.f12423e = i + 1;
                    c8417x7Arr[i] = (C8417x7) Assertions.checkNotNull(c11580jL12.f49951c);
                    c1091qm.f12422d--;
                    c11580jL12 = c11580jL12.f49952d;
                    if (c11580jL12 == null || c11580jL12.f49951c == null) {
                        c11580jL12 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c1091qm.notifyAll();
        }
        c11580jL1.f49951c = null;
        c11580jL1.f49952d = null;
    }

    /* renamed from: b */
    public final void m31915b(long j) {
        C11580jL1 c11580jL1;
        if (j == -1) {
            return;
        }
        while (true) {
            c11580jL1 = this.f50780d;
            if (j < c11580jL1.f49950b) {
                break;
            }
            C1091QM c1091qm = this.f50777a;
            C8417x7 c8417x7 = c11580jL1.f49951c;
            synchronized (c1091qm) {
                C8417x7[] c8417x7Arr = c1091qm.f12424f;
                int i = c1091qm.f12423e;
                c1091qm.f12423e = i + 1;
                c8417x7Arr[i] = c8417x7;
                c1091qm.f12422d--;
                c1091qm.notifyAll();
            }
            C11580jL1 c11580jL12 = this.f50780d;
            c11580jL12.f49951c = null;
            C11580jL1 c11580jL13 = c11580jL12.f49952d;
            c11580jL12.f49952d = null;
            this.f50780d = c11580jL13;
        }
        if (this.f50781e.f49949a < c11580jL1.f49949a) {
            this.f50781e = c11580jL1;
        }
    }

    /* renamed from: c */
    public final int m31916c(int i) {
        C8417x7 c8417x7;
        C11580jL1 c11580jL1 = this.f50782f;
        if (c11580jL1.f49951c == null) {
            C1091QM c1091qm = this.f50777a;
            synchronized (c1091qm) {
                try {
                    int i2 = c1091qm.f12422d + 1;
                    c1091qm.f12422d = i2;
                    int i3 = c1091qm.f12423e;
                    if (i3 > 0) {
                        C8417x7[] c8417x7Arr = c1091qm.f12424f;
                        int i4 = i3 - 1;
                        c1091qm.f12423e = i4;
                        c8417x7 = (C8417x7) Assertions.checkNotNull(c8417x7Arr[i4]);
                        c1091qm.f12424f[c1091qm.f12423e] = null;
                    } else {
                        C8417x7 c8417x72 = new C8417x7(new byte[c1091qm.f12420b], 0);
                        C8417x7[] c8417x7Arr2 = c1091qm.f12424f;
                        if (i2 > c8417x7Arr2.length) {
                            c1091qm.f12424f = (C8417x7[]) Arrays.copyOf(c8417x7Arr2, c8417x7Arr2.length * 2);
                        }
                        c8417x7 = c8417x72;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C11580jL1 c11580jL12 = new C11580jL1(this.f50782f.f49950b, this.f50778b);
            c11580jL1.f49951c = c8417x7;
            c11580jL1.f49952d = c11580jL12;
        }
        return Math.min(i, (int) (this.f50782f.f49950b - this.f50783g));
    }
}
