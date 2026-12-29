package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzifm {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i, zzifl zziflVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzb(b, bArr, i2, zziflVar);
        }
        zziflVar.zza = b;
        return i2;
    }

    public static int zzb(int i, byte[] bArr, int i2, zzifl zziflVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zziflVar.zza = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zziflVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zziflVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zziflVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zziflVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int zzc(byte[] bArr, int i, int i2, zzifl zziflVar) throws zzihu {
        int zza2 = zza(bArr, i, zziflVar);
        int i3 = zziflVar.zza;
        if (i3 < 0) {
            throw new zzihu("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i3 <= i2 - zza2) {
            return zza2;
        }
        throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzd(byte[] bArr, int i, zzifl zziflVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zziflVar.zzb = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & Byte.MAX_VALUE) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        zziflVar.zzb = j2;
        return i3;
    }

    public static int zze(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static long zzf(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static int zzg(byte[] bArr, int i, zzifl zziflVar) throws zzihu {
        int zzc = zzc(bArr, i, bArr.length, zziflVar);
        int i2 = zziflVar.zza;
        if (i2 == 0) {
            zziflVar.zzc = "";
            return zzc;
        }
        zziflVar.zzc = zzijw.zze(bArr, zzc, i2);
        return zzc + i2;
    }

    public static int zzh(byte[] bArr, int i, zzifl zziflVar) throws zzihu {
        int zzc = zzc(bArr, i, bArr.length, zziflVar);
        int i2 = zziflVar.zza;
        if (i2 == 0) {
            zziflVar.zzc = zzifx.zza;
            return zzc;
        }
        zziflVar.zzc = zzifx.zzt(bArr, zzc, i2);
        return zzc + i2;
    }

    public static int zzi(zziiz zziizVar, byte[] bArr, int i, int i2, zzifl zziflVar) throws IOException {
        Object zza2 = zziizVar.zza();
        int zzk = zzk(zza2, zziizVar, bArr, i, i2, zziflVar);
        zziizVar.zzk(zza2);
        zziflVar.zzc = zza2;
        return zzk;
    }

    public static int zzj(zziiz zziizVar, byte[] bArr, int i, int i2, int i3, zzifl zziflVar) throws IOException {
        Object zza2 = zziizVar.zza();
        int zzl = zzl(zza2, zziizVar, bArr, i, i2, i3, zziflVar);
        zziizVar.zzk(zza2);
        zziflVar.zzc = zza2;
        return zzl;
    }

    public static int zzk(Object obj, zziiz zziizVar, byte[] bArr, int i, int i2, zzifl zziflVar) throws IOException {
        int zzc = zzc(bArr, i, i2, zziflVar);
        int i3 = zziflVar.zza;
        int i4 = zziflVar.zze + 1;
        zziflVar.zze = i4;
        zzr(i4);
        int i5 = i3 + zzc;
        zziizVar.zzj(obj, bArr, zzc, i5, zziflVar);
        zziflVar.zze--;
        zziflVar.zzc = obj;
        return i5;
    }

    public static int zzl(Object obj, zziiz zziizVar, byte[] bArr, int i, int i2, int i3, zzifl zziflVar) throws IOException {
        int i4 = zziflVar.zze + 1;
        zziflVar.zze = i4;
        zzr(i4);
        int zzi = ((zziil) zziizVar).zzi(obj, bArr, i, i2, i3, zziflVar);
        zziflVar.zze--;
        zziflVar.zzc = obj;
        return zzi;
    }

    public static int zzm(int i, byte[] bArr, int i2, int i3, zziho zzihoVar, zzifl zziflVar) {
        zzihd zzihdVar = (zzihd) zzihoVar;
        int zza2 = zza(bArr, i2, zziflVar);
        zzihdVar.zzi(zziflVar.zza);
        while (zza2 < i3) {
            int zza3 = zza(bArr, zza2, zziflVar);
            if (i != zziflVar.zza) {
                break;
            }
            zza2 = zza(bArr, zza3, zziflVar);
            zzihdVar.zzi(zziflVar.zza);
        }
        return zza2;
    }

    public static int zzn(byte[] bArr, int i, zziho zzihoVar, zzifl zziflVar) throws IOException {
        zzihd zzihdVar = (zzihd) zzihoVar;
        int zzc = zzc(bArr, i, bArr.length, zziflVar);
        int i2 = zziflVar.zza + zzc;
        while (zzc < i2) {
            zzc = zza(bArr, zzc, zziflVar);
            zzihdVar.zzi(zziflVar.zza);
        }
        if (zzc == i2) {
            return zzc;
        }
        throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzo(zziiz zziizVar, int i, byte[] bArr, int i2, int i3, zziho zzihoVar, zzifl zziflVar) throws IOException {
        int zzi = zzi(zziizVar, bArr, i2, i3, zziflVar);
        zzihoVar.add(zziflVar.zzc);
        while (zzi < i3) {
            int zza2 = zza(bArr, zzi, zziflVar);
            if (i != zziflVar.zza) {
                break;
            }
            zzi = zzi(zziizVar, bArr, zza2, i3, zziflVar);
            zzihoVar.add(zziflVar.zzc);
        }
        return zzi;
    }

    public static int zzp(int i, byte[] bArr, int i2, int i3, zzijl zzijlVar, zzifl zziflVar) throws zzihu {
        if ((i >>> 3) == 0) {
            throw new zzihu("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int zzd = zzd(bArr, i2, zziflVar);
            zzijlVar.zzk(i, Long.valueOf(zziflVar.zzb));
            return zzd;
        }
        if (i4 == 1) {
            zzijlVar.zzk(i, Long.valueOf(zzf(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int zzc = zzc(bArr, i2, bArr.length, zziflVar);
            int i5 = zziflVar.zza;
            if (i5 == 0) {
                zzijlVar.zzk(i, zzifx.zza);
            } else {
                zzijlVar.zzk(i, zzifx.zzt(bArr, zzc, i5));
            }
            return zzc + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzihu("Protocol message contained an invalid tag (zero).");
            }
            zzijlVar.zzk(i, Integer.valueOf(zze(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzijl zzb2 = zzijl.zzb();
        int i7 = zziflVar.zze + 1;
        zziflVar.zze = i7;
        zzr(i7);
        int i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int zza2 = zza(bArr, i2, zziflVar);
            int i9 = zziflVar.zza;
            if (i9 == i6) {
                i8 = i9;
                i2 = zza2;
                break;
            }
            i2 = zzp(i9, bArr, zza2, i3, zzb2, zziflVar);
            i8 = i9;
        }
        zziflVar.zze--;
        if (i2 > i3 || i8 != i6) {
            throw new zzihu("Failed to parse the message.");
        }
        zzijlVar.zzk(i, zzb2);
        return i2;
    }

    public static int zzq(int i, byte[] bArr, int i2, int i3, zzifl zziflVar) throws zzihu {
        if ((i >>> 3) == 0) {
            throw new zzihu("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return zzd(bArr, i2, zziflVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return zzc(bArr, i2, bArr.length, zziflVar) + zziflVar.zza;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new zzihu("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = zziflVar.zze + 1;
        zziflVar.zze = i6;
        zzr(i6);
        int i7 = 0;
        while (i2 < i3) {
            i2 = zza(bArr, i2, zziflVar);
            i7 = zziflVar.zza;
            if (i7 == i5) {
                break;
            }
            i2 = zzq(i7, bArr, i2, i3, zziflVar);
        }
        zziflVar.zze--;
        if (i2 > i3 || i7 != i5) {
            throw new zzihu("Failed to parse the message.");
        }
        return i2;
    }

    private static void zzr(int i) throws zzihu {
        if (i >= zzb) {
            throw new zzihu("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
