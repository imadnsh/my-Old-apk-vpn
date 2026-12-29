package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaqz implements zzaqp {
    private zzaia zzc;
    private boolean zzd;
    private int zzf;
    private int zzg;
    private final String zza = MimeTypes.VIDEO_MP2T;
    private final zzey zzb = new zzey(10);
    private long zze = C1848C.TIME_UNSET;

    public zzaqz(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzd = false;
        this.zze = C1848C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        zzaia zzt = zzagrVar.zzt(zzasdVar.zzb(), 5);
        this.zzc = zzt;
        zzt zztVar = new zzt();
        zztVar.zza(zzasdVar.zzc());
        zztVar.zzn(this.zza);
        zztVar.zzo(MimeTypes.APPLICATION_ID3);
        zzt.zzD(zztVar.zzQ());
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.zzd = true;
        this.zze = j;
        this.zzf = 0;
        this.zzg = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        this.zzc.getClass();
        if (this.zzd) {
            int zzd = zzeyVar.zzd();
            int i = this.zzg;
            if (i < 10) {
                int min = Math.min(zzd, 10 - i);
                byte[] zzi = zzeyVar.zzi();
                int zzg = zzeyVar.zzg();
                zzey zzeyVar2 = this.zzb;
                System.arraycopy(zzi, zzg, zzeyVar2.zzi(), this.zzg, min);
                if (this.zzg + min == 10) {
                    zzeyVar2.zzh(0);
                    if (zzeyVar2.zzs() != 73 || zzeyVar2.zzs() != 68 || zzeyVar2.zzs() != 51) {
                        zzeh.zzc("Id3Reader", "Discarding invalid ID3 tag");
                        this.zzd = false;
                        return;
                    } else {
                        zzeyVar2.zzk(3);
                        this.zzf = zzeyVar2.zzG() + 10;
                    }
                }
            }
            int min2 = Math.min(zzd, this.zzf - this.zzg);
            this.zzc.zzc(zzeyVar, min2);
            this.zzg += min2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzf() {
        int i;
        this.zzc.getClass();
        if (this.zzd && (i = this.zzf) != 0 && this.zzg == i) {
            zzgvz.zzh(this.zze != C1848C.TIME_UNSET);
            this.zzc.zze(this.zze, 1, this.zzf, 0, null);
            this.zzd = false;
        }
    }
}
