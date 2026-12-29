package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaov implements zzaoh {
    private final zzey zza = new zzey();
    private final zzey zzb = new zzey();
    private final zzaou zzc = new zzaou();
    private Inflater zzd;

    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i, int i2, zzaog zzaogVar, zzdu zzduVar) {
        zzey zzeyVar = this.zza;
        zzeyVar.zzb(bArr, i2 + i);
        zzeyVar.zzh(i);
        if (this.zzd == null) {
            this.zzd = new Inflater();
        }
        zzey zzeyVar2 = this.zzb;
        if (zzfq.zzQ(zzeyVar, zzeyVar2, this.zzd)) {
            zzeyVar.zzb(zzeyVar2.zzi(), zzeyVar2.zze());
        }
        zzaou zzaouVar = this.zzc;
        zzaouVar.zzb();
        ArrayList arrayList = new ArrayList();
        while (zzeyVar.zzd() >= 3) {
            int zze = zzeyVar.zze();
            int zzs = zzeyVar.zzs();
            int zzt = zzeyVar.zzt();
            int zzg = zzeyVar.zzg() + zzt;
            zzcy zzcyVar = null;
            if (zzg > zze) {
                zzeyVar.zzh(zze);
            } else {
                if (zzs != 128) {
                    switch (zzs) {
                        case 20:
                            zzaouVar.zzc(zzeyVar, zzt);
                            break;
                        case 21:
                            zzaouVar.zzd(zzeyVar, zzt);
                            break;
                        case 22:
                            zzaouVar.zze(zzeyVar, zzt);
                            break;
                    }
                } else {
                    zzcyVar = zzaouVar.zza();
                    zzaouVar.zzb();
                }
                zzeyVar.zzh(zzg);
            }
            if (zzcyVar != null) {
                arrayList.add(zzcyVar);
            }
        }
        zzduVar.zza(new zzanz(arrayList, C1848C.TIME_UNSET, C1848C.TIME_UNSET));
    }
}
