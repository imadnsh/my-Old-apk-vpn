package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzagy {
    public static zzap zza(zzagp zzagpVar, boolean z, boolean z2) throws IOException {
        zzap zza = new zzahj().zza(zzagpVar, !z ? zzakf.zza : null, 0);
        if (zza == null || zza.zza() == 0) {
            return null;
        }
        return zza;
    }

    public static boolean zzb(zzagp zzagpVar, zzagx zzagxVar, boolean z) throws IOException {
        zzagpVar.zzl();
        zzet zzetVar = new zzet(new byte[4], 4);
        zzagpVar.zzi(zzetVar.zza, 0, 4);
        boolean zzi = zzetVar.zzi();
        int zzj = zzetVar.zzj(7);
        int zzj2 = zzetVar.zzj(24) + 4;
        if (zzj == 0) {
            byte[] bArr = new byte[38];
            zzagpVar.zzc(bArr, 0, 38);
            zzagxVar.zza = new zzahb(bArr, 4);
            return zzi;
        }
        zzahb zzahbVar = zzagxVar.zza;
        if (zzahbVar == null) {
            throw new IllegalArgumentException();
        }
        if (zzj == 3) {
            zzey zzeyVar = new zzey(zzj2);
            zzagpVar.zzc(zzeyVar.zzi(), 0, zzj2);
            zzagxVar.zza = zzahbVar.zze(zzc(zzeyVar));
            return zzi;
        }
        if (zzj == 4) {
            zzey zzeyVar2 = new zzey(zzj2);
            zzagpVar.zzc(zzeyVar2.zzi(), 0, zzj2);
            zzeyVar2.zzk(4);
            zzagxVar.zza = new zzahb(zzahbVar.zza, zzahbVar.zzb, zzahbVar.zzc, zzahbVar.zzd, zzahbVar.zze, zzahbVar.zzg, zzahbVar.zzh, zzahbVar.zzj, zzahbVar.zzk, zzahbVar.zzd(zzaic.zzb(Arrays.asList(zzhl.zzb(zzeyVar2, false, false).zza))));
            return zzi;
        }
        if (zzj != 6) {
            zzagpVar.zzf(zzj2);
            return zzi;
        }
        zzey zzeyVar3 = new zzey(zzj2);
        zzagpVar.zzc(zzeyVar3.zzi(), 0, zzj2);
        zzeyVar3.zzk(4);
        zzagxVar.zza = new zzahb(zzahbVar.zza, zzahbVar.zzb, zzahbVar.zzc, zzahbVar.zzd, zzahbVar.zze, zzahbVar.zzg, zzahbVar.zzh, zzahbVar.zzj, zzahbVar.zzk, zzahbVar.zzd(new zzap(zzgzb.zzj(zzaju.zzb(zzeyVar3)))));
        return zzi;
    }

    public static zzaha zzc(zzey zzeyVar) {
        zzeyVar.zzk(1);
        int zzx = zzeyVar.zzx();
        long zzg = zzeyVar.zzg();
        long j = zzx;
        int i = zzx / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long zzD = zzeyVar.zzD();
            if (zzD == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = zzD;
            jArr2[i2] = zzeyVar.zzD();
            zzeyVar.zzk(2);
            i2++;
        }
        zzeyVar.zzk((int) ((zzg + j) - zzeyVar.zzg()));
        return new zzaha(jArr, jArr2);
    }
}
