package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfrb implements zzdlo, zzdes, zzdls {
    private final zzfrt zza;
    private final zzfrj zzb;

    public zzfrb(Context context, zzfrt zzfrtVar) {
        this.zza = zzfrtVar;
        this.zzb = zzfrj.zzn(context, 13);
    }

    @Override // com.google.android.gms.internal.ads.zzdls
    public final void zza() {
        if (((Boolean) zzbll.zzd.zze()).booleanValue()) {
            zzfrt zzfrtVar = this.zza;
            zzfrj zzfrjVar = this.zzb;
            zzfrjVar.zzd(true);
            zzfrtVar.zza(zzfrjVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdls
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.ads.zzdlo
    public final void zzg() {
    }

    @Override // com.google.android.gms.internal.ads.zzdlo
    public final void zzh() {
        if (((Boolean) zzbll.zzd.zze()).booleanValue()) {
            this.zzb.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzj(com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (((Boolean) zzbll.zzd.zze()).booleanValue()) {
            zzfrt zzfrtVar = this.zza;
            zzfrj zzfrjVar = this.zzb;
            zzfrjVar.zzk(zzeVar.zza().toString());
            zzfrjVar.zzd(false);
            zzfrtVar.zza(zzfrjVar);
        }
    }
}
