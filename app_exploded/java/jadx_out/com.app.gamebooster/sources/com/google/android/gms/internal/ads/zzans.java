package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.util.Arrays;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzans extends zzanv {
    private static final byte[] zza = {79, 112, 117, 115, 72, 101, 97, 100};
    private static final byte[] zzb = {79, 112, 117, 115, 84, 97, 103, 115};
    private boolean zzc;

    public static boolean zzd(zzey zzeyVar) {
        return zzk(zzeyVar, zza);
    }

    private static boolean zzk(zzey zzeyVar, byte[] bArr) {
        if (zzeyVar.zzd() < 8) {
            return false;
        }
        int zzg = zzeyVar.zzg();
        byte[] bArr2 = new byte[8];
        zzeyVar.zzm(bArr2, 0, 8);
        zzeyVar.zzh(zzg);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final void zza(boolean z) {
        super.zza(z);
        if (z) {
            this.zzc = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final long zzb(zzey zzeyVar) {
        return zzi(zzhc.zzd(zzeyVar.zzi()));
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final boolean zzc(zzey zzeyVar, long j, zzant zzantVar) throws zzat {
        if (zzk(zzeyVar, zza)) {
            byte[] copyOf = Arrays.copyOf(zzeyVar.zzi(), zzeyVar.zze());
            int i = copyOf[9] & 255;
            List zza2 = zzhc.zza(copyOf);
            if (zzantVar.zza != null) {
                return true;
            }
            zzt zztVar = new zzt();
            zztVar.zzn(MimeTypes.AUDIO_OGG);
            zztVar.zzo(MimeTypes.AUDIO_OPUS);
            zztVar.zzH(i);
            zztVar.zzJ(48000);
            zztVar.zzr(zza2);
            zzantVar.zza = zztVar.zzQ();
            return true;
        }
        if (!zzk(zzeyVar, zzb)) {
            zzantVar.zza.getClass();
            return false;
        }
        zzantVar.zza.getClass();
        if (this.zzc) {
            return true;
        }
        this.zzc = true;
        zzeyVar.zzk(8);
        zzap zzb2 = zzaic.zzb(zzgzb.zzq(zzhl.zzb(zzeyVar, false, false).zza));
        if (zzb2 == null) {
            return true;
        }
        zzt zza3 = zzantVar.zza.zza();
        zza3.zzl(zzb2.zzf(zzantVar.zza.zzl));
        zzantVar.zza = zza3.zzQ();
        return true;
    }
}
