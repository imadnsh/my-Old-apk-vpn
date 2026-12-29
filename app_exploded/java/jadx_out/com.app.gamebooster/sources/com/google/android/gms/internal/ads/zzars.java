package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzars {
    private final List zza;
    private final zzaia[] zzc;
    private final String zzb = MimeTypes.VIDEO_MP2T;
    private final zzhg zzd = new zzhg(new zzhf() { // from class: com.google.android.gms.internal.ads.zzarr
        @Override // com.google.android.gms.internal.ads.zzhf
        public final /* synthetic */ void zza(long j, zzey zzeyVar) {
            zzars.this.zzf(j, zzeyVar);
        }
    });

    public zzars(List list, String str) {
        this.zza = list;
        this.zzc = new zzaia[list.size()];
    }

    public final void zza(zzagr zzagrVar, zzasd zzasdVar) {
        int i = 0;
        while (true) {
            zzaia[] zzaiaVarArr = this.zzc;
            if (i >= zzaiaVarArr.length) {
                return;
            }
            zzasdVar.zza();
            zzaia zzt = zzagrVar.zzt(zzasdVar.zzb(), 3);
            zzv zzvVar = (zzv) this.zza.get(i);
            String str = zzvVar.zzp;
            boolean z = true;
            if (!MimeTypes.APPLICATION_CEA608.equals(str) && !MimeTypes.APPLICATION_CEA708.equals(str)) {
                z = false;
            }
            zzgvz.zzf(z, "Invalid closed caption MIME type provided: %s", str);
            String str2 = zzvVar.zza;
            if (str2 == null) {
                str2 = zzasdVar.zzc();
            }
            zzt zztVar = new zzt();
            zztVar.zza(str2);
            zztVar.zzn(this.zzb);
            zztVar.zzo(str);
            zztVar.zzf(zzvVar.zze);
            zztVar.zze(zzvVar.zzd);
            zztVar.zzN(zzvVar.zzO);
            zztVar.zzr(zzvVar.zzs);
            zzt.zzD(zztVar.zzQ());
            zzaiaVarArr[i] = zzt;
            i++;
        }
    }

    public final void zzb(int i) {
        this.zzd.zza(i);
    }

    public final void zzc(long j, zzey zzeyVar) {
        this.zzd.zzc(j, zzeyVar);
    }

    public final void zzd() {
        this.zzd.zze();
    }

    public final void zze() {
        this.zzd.zze();
    }

    public final /* synthetic */ void zzf(long j, zzey zzeyVar) {
        zzagb.zza(j, zzeyVar, this.zzc);
    }
}
