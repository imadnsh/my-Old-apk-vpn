package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzeru implements zzdoz {
    final /* synthetic */ zzeng zza;
    final /* synthetic */ zzflq zzb;

    public zzeru(zzerw zzerwVar, zzeng zzengVar, zzflq zzflqVar) {
        this.zza = zzengVar;
        this.zzb = zzflqVar;
        Objects.requireNonNull(zzerwVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final void zza(boolean z, Context context, zzdep zzdepVar) throws zzdoy {
        try {
            zzfnh zzfnhVar = (zzfnh) this.zza.zzb;
            zzfnhVar.zzs(z);
            zzfnhVar.zzm();
        } catch (zzfmq e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Cannot show rewarded video.", e);
            throw new zzdoy(e.getCause());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final zzflq zzb() {
        return this.zzb;
    }
}
