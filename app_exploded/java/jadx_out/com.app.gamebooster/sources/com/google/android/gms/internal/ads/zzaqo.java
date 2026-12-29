package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaqo implements zzaqp {
    private final List zza;
    private final zzaia[] zzc;
    private boolean zzd;
    private int zze;
    private int zzf;
    private final String zzb = MimeTypes.VIDEO_MP2T;
    private long zzg = C1848C.TIME_UNSET;

    public zzaqo(List list, String str) {
        this.zza = list;
        this.zzc = new zzaia[list.size()];
    }

    private final boolean zzg(zzey zzeyVar, int i) {
        if (zzeyVar.zzd() == 0) {
            return false;
        }
        if (zzeyVar.zzs() != i) {
            this.zzd = false;
        }
        this.zze--;
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzd = false;
        this.zzg = C1848C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        int i = 0;
        while (true) {
            zzaia[] zzaiaVarArr = this.zzc;
            if (i >= zzaiaVarArr.length) {
                return;
            }
            zzasa zzasaVar = (zzasa) this.zza.get(i);
            zzasdVar.zza();
            zzaia zzt = zzagrVar.zzt(zzasdVar.zzb(), 3);
            zzt zztVar = new zzt();
            zztVar.zza(zzasdVar.zzc());
            zztVar.zzn(this.zzb);
            zztVar.zzo(MimeTypes.APPLICATION_DVBSUBS);
            zztVar.zzr(Collections.singletonList(zzasaVar.zzb));
            zztVar.zze(zzasaVar.zza);
            zzt.zzD(zztVar.zzQ());
            zzaiaVarArr[i] = zzt;
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.zzd = true;
        this.zzg = j;
        this.zzf = 0;
        this.zze = 2;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        if (this.zzd) {
            if (this.zze != 2 || zzg(zzeyVar, 32)) {
                if (this.zze != 1 || zzg(zzeyVar, 0)) {
                    int zzg = zzeyVar.zzg();
                    int zzd = zzeyVar.zzd();
                    for (zzaia zzaiaVar : this.zzc) {
                        zzeyVar.zzh(zzg);
                        zzaiaVar.zzc(zzeyVar, zzd);
                    }
                    this.zzf += zzd;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzf() {
        if (this.zzd) {
            zzgvz.zzh(this.zzg != C1848C.TIME_UNSET);
            for (zzaia zzaiaVar : this.zzc) {
                zzaiaVar.zze(this.zzg, 1, this.zzf, 0, null);
            }
            this.zzd = false;
        }
    }
}
