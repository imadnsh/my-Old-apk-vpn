package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzash {
    private final List zza;
    private final String zzb = MimeTypes.VIDEO_MP2T;
    private final zzaia[] zzc;
    private final zzhg zzd;

    public zzash(List list, String str) {
        this.zza = list;
        this.zzc = new zzaia[list.size()];
        zzhg zzhgVar = new zzhg(new zzhf() { // from class: com.google.android.gms.internal.ads.zzasg
            @Override // com.google.android.gms.internal.ads.zzhf
            public final /* synthetic */ void zza(long j, zzey zzeyVar) {
                zzash.this.zzc(j, zzeyVar);
            }
        });
        this.zzd = zzhgVar;
        zzhgVar.zza(3);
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
            zzt zztVar = new zzt();
            zztVar.zza(zzasdVar.zzc());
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

    public final void zzb(long j, zzey zzeyVar) {
        if (zzeyVar.zzd() < 9) {
            return;
        }
        int zzB = zzeyVar.zzB();
        int zzB2 = zzeyVar.zzB();
        int zzs = zzeyVar.zzs();
        if (zzB == 434 && zzB2 == 1195456820 && zzs == 3) {
            this.zzd.zzc(j, zzeyVar);
        }
    }

    public final /* synthetic */ void zzc(long j, zzey zzeyVar) {
        zzagb.zzb(j, zzeyVar, this.zzc);
    }
}
