package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzdqp implements zzhed {
    final /* synthetic */ String zza = "Google";
    final /* synthetic */ zzdqz zzb;

    public zzdqp(zzdqz zzdqzVar, String str, boolean z) {
        Objects.requireNonNull(zzdqzVar);
        this.zzb = zzdqzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgF)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.zzh().zzi(th, "omid native display exp");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzdqz zzdqzVar = this.zzb;
        zzdqzVar.zzZ().zzo((zzcly) obj);
        String str = this.zza;
        zzcha zzY = zzdqzVar.zzZ().zzY();
        zzemy zzL = zzdqzVar.zzL(str, true);
        if (zzL != null && zzY != null) {
            zzY.zzc(zzL);
        } else if (zzY != null) {
            zzY.cancel(false);
        }
    }
}
