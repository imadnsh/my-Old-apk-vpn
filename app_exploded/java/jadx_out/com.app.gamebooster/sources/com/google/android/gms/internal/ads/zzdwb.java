package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzdwb implements zzhed {
    final /* synthetic */ zzflq zza;
    final /* synthetic */ zzflt zzb;
    final /* synthetic */ zzcuo zzc;
    final /* synthetic */ zzdwi zzd;

    public zzdwb(zzdwi zzdwiVar, zzflq zzflqVar, zzflt zzfltVar, zzcuo zzcuoVar) {
        this.zza = zzflqVar;
        this.zzb = zzfltVar;
        this.zzc = zzcuoVar;
        Objects.requireNonNull(zzdwiVar);
        this.zzd = zzdwiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcly zzclyVar = (zzcly) obj;
        zzflq zzflqVar = this.zza;
        zzclyVar.zzaD(zzflqVar, this.zzb);
        zzcnx zzP = zzclyVar.zzP();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlS)).booleanValue() && zzP != null) {
            zzcuo zzcuoVar = this.zzc;
            zzdwi zzdwiVar = this.zzd;
            zzP.zzd(zzcuoVar, zzdwiVar.zzm(), zzdwiVar.zzn());
            zzP.zze(zzcuoVar, zzdwiVar.zzm(), zzdwiVar.zzl());
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpd)).booleanValue() || zzP == null) {
            return;
        }
        zzP.zzb(zzflqVar);
    }
}
