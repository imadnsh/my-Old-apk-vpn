package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzanm extends zzanv {
    private zzahb zza;
    private zzanl zzb;

    private static boolean zzd(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final void zza(boolean z) {
        super.zza(z);
        if (z) {
            this.zza = null;
            this.zzb = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final long zzb(zzey zzeyVar) {
        if (!zzd(zzeyVar.zzi())) {
            return -1L;
        }
        int i = (zzeyVar.zzi()[2] & 255) >> 4;
        if (i != 6) {
            if (i == 7) {
                i = 7;
            }
            int zzc = zzagw.zzc(zzeyVar, i);
            zzeyVar.zzh(0);
            return zzc;
        }
        zzeyVar.zzk(4);
        zzeyVar.zzO();
        int zzc2 = zzagw.zzc(zzeyVar, i);
        zzeyVar.zzh(0);
        return zzc2;
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final boolean zzc(zzey zzeyVar, long j, zzant zzantVar) {
        byte[] zzi = zzeyVar.zzi();
        zzahb zzahbVar = this.zza;
        if (zzahbVar == null) {
            zzahb zzahbVar2 = new zzahb(zzi, 17);
            this.zza = zzahbVar2;
            zzt zza = zzahbVar2.zzc(Arrays.copyOfRange(zzi, 9, zzeyVar.zze()), null).zza();
            zza.zzn(MimeTypes.AUDIO_OGG);
            zzantVar.zza = zza.zzQ();
            return true;
        }
        if ((zzi[0] & Byte.MAX_VALUE) == 3) {
            zzaha zzc = zzagy.zzc(zzeyVar);
            zzahb zze = zzahbVar.zze(zzc);
            this.zza = zze;
            this.zzb = new zzanl(zze, zzc);
            return true;
        }
        if (!zzd(zzi)) {
            return true;
        }
        zzanl zzanlVar = this.zzb;
        if (zzanlVar != null) {
            zzanlVar.zzd(j);
            zzantVar.zzb = this.zzb;
        }
        zzantVar.zza.getClass();
        return false;
    }
}
