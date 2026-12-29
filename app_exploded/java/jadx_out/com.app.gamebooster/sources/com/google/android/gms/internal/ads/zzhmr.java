package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhmr {
    public static byte[] zza(byte[] bArr, byte[] bArr2) {
        long zzb = zzb(bArr, 0) & 67108863;
        int i = 3;
        long zzb2 = zzb(bArr, 3) >> 2;
        long zzb3 = zzb(bArr, 6) >> 4;
        long zzb4 = zzb(bArr, 9) >> 6;
        long zzb5 = zzb(bArr, 12) >> 8;
        byte[] bArr3 = new byte[17];
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        int i2 = 0;
        while (true) {
            int length = bArr2.length;
            if (i2 >= length) {
                long j6 = j + (j2 >> 26);
                long j7 = j6 & 67108863;
                long j8 = j3 + (j6 >> 26);
                long j9 = j8 & 67108863;
                long j10 = j4 + (j8 >> 26);
                long j11 = j10 & 67108863;
                long j12 = ((j10 >> 26) * 5) + j5;
                long j13 = j12 >> 26;
                long j14 = j12 & 67108863;
                long j15 = j14 + 5;
                long j16 = (j2 & 67108863) + j13;
                long j17 = j16 + (j15 >> 26);
                long j18 = j7 + (j17 >> 26);
                long j19 = j9 + (j18 >> 26);
                long j20 = (j11 + (j19 >> 26)) - 67108864;
                long j21 = j20 >> 63;
                long j22 = ~j21;
                long j23 = (j16 & j21) | (j17 & 67108863 & j22);
                long j24 = (j7 & j21) | (j18 & 67108863 & j22);
                long j25 = (j9 & j21) | (j19 & 67108863 & j22);
                long j26 = (j11 & j21) | (j20 & j22);
                long zzb6 = (((j15 & 67108863 & j22) | (j14 & j21) | (j23 << 26)) & 4294967295L) + zzb(bArr, 16);
                long zzb7 = (((j23 >> 6) | (j24 << 20)) & 4294967295L) + zzb(bArr, 20);
                long zzb8 = (((j25 << 14) | (j24 >> 12)) & 4294967295L) + zzb(bArr, 24);
                long zzb9 = (((j25 >> 18) | (j26 << 8)) & 4294967295L) + zzb(bArr, 28);
                byte[] bArr4 = new byte[16];
                zzc(bArr4, zzb6 & 4294967295L, 0);
                long j27 = zzb7 + (zzb6 >> 32);
                zzc(bArr4, j27 & 4294967295L, 4);
                long j28 = zzb8 + (j27 >> 32);
                zzc(bArr4, j28 & 4294967295L, 8);
                zzc(bArr4, (zzb9 + (j28 >> 32)) & 4294967295L, 12);
                return bArr4;
            }
            int min = Math.min(16, length - i2);
            System.arraycopy(bArr2, i2, bArr3, 0, min);
            bArr3[min] = 1;
            if (min != 16) {
                Arrays.fill(bArr3, min + 1, 17, (byte) 0);
            }
            long j29 = zzb5 & 1048575;
            long j30 = zzb4 & 66076671;
            long j31 = zzb3 & 67092735;
            long j32 = zzb2 & 67108611;
            long j33 = j29 * 5;
            long j34 = j30 * 5;
            long j35 = j31 * 5;
            long zzb10 = j5 + (zzb(bArr3, 0) & 67108863);
            long zzb11 = j2 + ((zzb(bArr3, i) >> 2) & 67108863);
            long zzb12 = j + ((zzb(bArr3, 6) >> 4) & 67108863);
            long zzb13 = j3 + (zzb(bArr3, 9) >> 6);
            long zzb14 = j4 + ((zzb(bArr3, 12) >> 8) | (bArr3[16] << 24));
            long j36 = zzb14 * zzb;
            long j37 = (j32 * 5 * zzb14) + (zzb13 * j35) + (zzb12 * j34) + (zzb11 * j33) + (zzb10 * zzb);
            long j38 = (j35 * zzb14) + (zzb13 * j34) + (zzb12 * j33) + (zzb10 * j32) + (zzb11 * zzb) + (j37 >> 26);
            long j39 = j34 * zzb14;
            long j40 = j39 + (zzb13 * j33) + (zzb11 * j32) + (zzb10 * j31) + (zzb12 * zzb) + (j38 >> 26);
            long j41 = (zzb14 * j33) + (zzb12 * j32) + (zzb11 * j31) + (zzb10 * j30) + (zzb13 * zzb) + (j40 >> 26);
            long j42 = zzb13 * j32;
            long j43 = j42 + (zzb12 * j31) + (zzb11 * j30) + (zzb10 * j29) + j36 + (j41 >> 26);
            long j44 = j43 & 67108863;
            long j45 = ((j43 >> 26) * 5) + (j37 & 67108863);
            j5 = j45 & 67108863;
            j2 = (j38 & 67108863) + (j45 >> 26);
            i2 += 16;
            j3 = j41 & 67108863;
            zzb2 = zzb2;
            i = 3;
            j4 = j44;
            j = j40 & 67108863;
        }
    }

    private static long zzb(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return (((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16)) & 4294967295L;
    }

    private static void zzc(byte[] bArr, long j, int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            bArr[i + i2] = (byte) (255 & j);
            j >>= 8;
        }
    }
}
