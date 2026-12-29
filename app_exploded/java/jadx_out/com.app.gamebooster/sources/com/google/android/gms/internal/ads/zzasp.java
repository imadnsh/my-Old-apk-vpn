package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
import java.util.Arrays;
import p000.AbstractC13186t92;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzasp {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    private static final byte[] zzc = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean zza(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = new zzey(8);
        int i = zzaso.zza(zzagpVar, zzeyVar).zza;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        zzeyVar.zzh(0);
        int zzB = zzeyVar.zzB();
        if (zzB == 1463899717) {
            return true;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(zzB).length() + 23);
        sb.append("Unsupported form type: ");
        sb.append(zzB);
        zzeh.zze("WavHeaderReader", sb.toString());
        return false;
    }

    public static zzasn zzb(zzagp zzagpVar) throws IOException {
        byte[] bArr;
        int i;
        byte[] bArr2;
        int i2;
        zzey zzeyVar = new zzey(16);
        long j = zzd(1718449184, zzagpVar, zzeyVar).zzb;
        zzgvz.zzh(j >= 16);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 16);
        zzeyVar.zzh(0);
        int zzu = zzeyVar.zzu();
        int zzu2 = zzeyVar.zzu();
        int zzI = zzeyVar.zzI();
        int zzI2 = zzeyVar.zzI();
        int zzu3 = zzeyVar.zzu();
        int zzu4 = zzeyVar.zzu();
        int i3 = ((int) j) - 16;
        if (i3 > 0) {
            bArr = new byte[i3];
            zzagpVar.zzi(bArr, 0, i3);
            if (zzu == 65534) {
                if (i3 != 24) {
                    bArr2 = bArr;
                    i = 65534;
                    i2 = 0;
                    zzagpVar.zzf((int) (zzagpVar.zzm() - zzagpVar.zzn()));
                    return new zzasn(i, zzu2, zzI, zzI2, zzu3, zzu4, bArr2, i2);
                }
                zzey zzeyVar2 = new zzey(bArr);
                zzeyVar2.zzu();
                int zzu5 = zzeyVar2.zzu();
                if (zzu5 != 0 && zzu5 != zzu4) {
                    StringBuilder sb = new StringBuilder(String.valueOf(zzu4).length() + String.valueOf(zzu5).length() + 33 + 19);
                    AbstractC13186t92.m34598p(zzu5, zzu4, "validBits ( ", ")  != bitsPerSample( ", sb);
                    sb.append(") are not supported");
                    throw zzat.zzc(sb.toString());
                }
                int zzI3 = zzeyVar2.zzI();
                if (!zzfx.zza(zzI3, zzu2)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(zzI3).length() + 57 + String.valueOf(zzu2).length());
                    sb2.append("Channel mask ");
                    sb2.append(zzI3);
                    sb2.append(" is invalid or does not match channel count ");
                    sb2.append(zzu2);
                    throw zzat.zzc(sb2.toString());
                }
                int zzu6 = zzeyVar2.zzu();
                byte[] bArr3 = new byte[14];
                zzeyVar2.zzm(bArr3, 0, 14);
                if (!Arrays.equals(bArr3, zzb) && !Arrays.equals(bArr3, zzc)) {
                    throw zzat.zzc("invalid wav format extension guid");
                }
                i2 = zzI3;
                bArr2 = bArr;
                i = zzu6;
                zzagpVar.zzf((int) (zzagpVar.zzm() - zzagpVar.zzn()));
                return new zzasn(i, zzu2, zzI, zzI2, zzu3, zzu4, bArr2, i2);
            }
        } else {
            bArr = zzfq.zzb;
        }
        i = zzu;
        bArr2 = bArr;
        i2 = 0;
        zzagpVar.zzf((int) (zzagpVar.zzm() - zzagpVar.zzn()));
        return new zzasn(i, zzu2, zzI, zzI2, zzu3, zzu4, bArr2, i2);
    }

    public static Pair zzc(zzagp zzagpVar) throws IOException {
        zzagpVar.zzl();
        zzaso zzd = zzd(1684108385, zzagpVar, new zzey(8));
        zzagpVar.zzf(8);
        return Pair.create(Long.valueOf(zzagpVar.zzn()), Long.valueOf(zzd.zzb));
    }

    private static zzaso zzd(int i, zzagp zzagpVar, zzey zzeyVar) throws IOException {
        zzaso zza2 = zzaso.zza(zzagpVar, zzeyVar);
        while (true) {
            int i2 = zza2.zza;
            if (i2 == i) {
                return zza2;
            }
            MA2.m4669r(new StringBuilder(String.valueOf(i2).length() + 28), "Ignoring unknown WAV chunk: ", i2, "WavHeaderReader");
            long j = zza2.zzb;
            long j2 = 8 + j;
            if ((1 & j) != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 40);
                sb.append("Chunk is too large (~2GB+) to skip; id: ");
                sb.append(i2);
                throw zzat.zzc(sb.toString());
            }
            zzagpVar.zzf((int) j2);
            zza2 = zzaso.zza(zzagpVar, zzeyVar);
        }
    }
}
