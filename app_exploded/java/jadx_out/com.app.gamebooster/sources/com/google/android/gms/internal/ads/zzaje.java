package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzaje implements zzago {
    private zzagr zzb;
    private zzajp zzc;
    private zzagp zzd;
    private zzahw zze;
    private zzamx zzf;
    private int zzh;
    private long zzi;
    private int zzj;
    private final zzey zza = new zzey(16);
    private long zzk = -1;
    private int zzg = 0;

    private final void zzh() {
        zzagr zzagrVar = this.zzb;
        zzagrVar.getClass();
        zzagrVar.zzw();
        this.zzb.zzx(new zzahq(C1848C.TIME_UNSET, 0L));
        this.zzg = 4;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        return zzajg.zza(zzagpVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzb = zzagrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        while (true) {
            int i = this.zzg;
            if (i == 0) {
                if (this.zzj == 0) {
                    zzey zzeyVar = this.zza;
                    if (!zzagpVar.zzb(zzeyVar.zzi(), 0, 8, true)) {
                        zzh();
                        return -1;
                    }
                    this.zzj = 8;
                    zzeyVar.zzh(0);
                    this.zzi = zzeyVar.zzz();
                    this.zzh = zzeyVar.zzB();
                }
                long j = this.zzi;
                if (j == 1) {
                    zzey zzeyVar2 = this.zza;
                    zzagpVar.zzc(zzeyVar2.zzi(), 8, 8);
                    this.zzj += 8;
                    j = zzeyVar2.zzJ();
                    this.zzi = j;
                }
                if (this.zzh == 1836086884) {
                    long zzn = zzagpVar.zzn();
                    this.zzk = zzn;
                    long j2 = this.zzj;
                    zzajp zzajpVar = new zzajp(0L, zzn - j2, C1848C.TIME_UNSET, zzn, j - j2);
                    this.zzc = zzajpVar;
                    zzagr zzagrVar = this.zzb;
                    zzagrVar.getClass();
                    zzaia zzt = zzagrVar.zzt(1024, 4);
                    zzt zztVar = new zzt();
                    zztVar.zzn(MimeTypes.IMAGE_HEIC);
                    zztVar.zzl(new zzap(C1848C.TIME_UNSET, zzajpVar));
                    zzt.zzD(zztVar.zzQ());
                    this.zzg = 2;
                } else {
                    this.zzg = 1;
                }
            } else if (i == 1) {
                zzagpVar.zzf((int) (this.zzi - this.zzj));
                this.zzj = 0;
                this.zzg = 0;
            } else {
                if (i != 2) {
                    if (i != 3) {
                        return -1;
                    }
                    if (this.zze == null || zzagpVar != this.zzd) {
                        this.zzd = zzagpVar;
                        this.zze = new zzahw(zzagpVar, this.zzk);
                    }
                    zzamx zzamxVar = this.zzf;
                    zzamxVar.getClass();
                    int zzd = zzamxVar.zzd(this.zze, zzahoVar);
                    if (zzd == 1) {
                        zzahoVar.zza += this.zzk;
                    }
                    return zzd;
                }
                if (this.zzf == null) {
                    this.zzf = new zzamx(zzaof.zza, 8);
                }
                zzahw zzahwVar = new zzahw(zzagpVar, this.zzk);
                this.zze = zzahwVar;
                if (this.zzf.zza(zzahwVar)) {
                    zzamx zzamxVar2 = this.zzf;
                    long j3 = this.zzk;
                    zzagr zzagrVar2 = this.zzb;
                    zzagrVar2.getClass();
                    zzamxVar2.zzc(new zzahy(j3, zzagrVar2));
                    this.zzg = 3;
                } else {
                    zzh();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        if (j != 0) {
            if (this.zzg == 3) {
                zzamx zzamxVar = this.zzf;
                zzamxVar.getClass();
                zzamxVar.zze(j, j2);
                return;
            }
            return;
        }
        this.zzg = 0;
        this.zzj = 0;
        this.zzk = -1L;
        if (this.zzf != null) {
            this.zzf = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
        if (this.zzf != null) {
            this.zzf = null;
        }
    }
}
