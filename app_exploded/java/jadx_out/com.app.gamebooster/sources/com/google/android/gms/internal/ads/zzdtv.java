package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzdtv implements zzhed {
    final /* synthetic */ zzeaf zza;
    final /* synthetic */ zzdty zzb;

    public zzdtv(zzdty zzdtyVar, zzeaf zzeafVar) {
        this.zza = zzeafVar;
        Objects.requireNonNull(zzdtyVar);
        this.zzb = zzdtyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zzb(Object obj) {
        this.zzb.zzd().zzf(this.zza.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
    }
}
