package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzeqq {
    private final zzfnc zza;
    private final zzdyk zzb;
    private final zzeaw zzc;

    public zzeqq(zzfnc zzfncVar, zzdyk zzdykVar, zzeaw zzeawVar) {
        this.zza = zzfncVar;
        this.zzb = zzdykVar;
        this.zzc = zzeawVar;
    }

    public final void zza(zzflt zzfltVar, zzflq zzflqVar, int i, zzenh zzenhVar, long j) {
        zzdyj zzdyjVar;
        zzeav zza = this.zzc.zza();
        zza.zza(zzfltVar);
        zza.zzb(zzflqVar);
        zza.zzc("action", "adapter_status");
        zza.zzc("adapter_l", String.valueOf(j));
        zza.zzc("sc", Integer.toString(i));
        if (zzenhVar != null) {
            zza.zzc("arec", Integer.toString(zzenhVar.zzb().zza));
            String zza2 = this.zza.zza(zzenhVar.getMessage());
            if (zza2 != null) {
                zza.zzc("areec", zza2);
            }
        }
        zzdyk zzdykVar = this.zzb;
        Iterator it = zzflqVar.zzt.iterator();
        while (true) {
            if (!it.hasNext()) {
                zzdyjVar = null;
                break;
            } else {
                zzdyjVar = zzdykVar.zzc((String) it.next());
                if (zzdyjVar != null) {
                    break;
                }
            }
        }
        if (zzdyjVar != null) {
            zza.zzc("ancn", zzdyjVar.zza);
            zzbyu zzbyuVar = zzdyjVar.zzb;
            if (zzbyuVar != null) {
                zza.zzc("adapter_v", zzbyuVar.toString());
            }
            zzbyu zzbyuVar2 = zzdyjVar.zzc;
            if (zzbyuVar2 != null) {
                zza.zzc("adapter_sv", zzbyuVar2.toString());
            }
        }
        zza.zzd();
    }
}
