package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzepc implements zzdoz {
    final /* synthetic */ zzeng zza;
    final /* synthetic */ zzflq zzb;
    final /* synthetic */ zzepd zzc;

    public zzepc(zzepd zzepdVar, zzeng zzengVar, zzflq zzflqVar) {
        this.zza = zzengVar;
        this.zzb = zzflqVar;
        Objects.requireNonNull(zzepdVar);
        this.zzc = zzepdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final void zza(boolean z, Context context, zzdep zzdepVar) throws zzdoy {
        try {
            zzfnh zzfnhVar = (zzfnh) this.zza.zzb;
            zzfnhVar.zzs(z);
            if (this.zzc.zzc().clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbA)).intValue()) {
                zzfnhVar.zzd();
            } else {
                zzfnhVar.zze(context);
            }
        } catch (zzfmq e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Cannot show interstitial.");
            throw new zzdoy(e.getCause());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final zzflq zzb() {
        return this.zzb;
    }
}
