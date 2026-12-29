package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzczi implements zzhed {
    final /* synthetic */ zzhed zza;
    final /* synthetic */ zzczn zzb;

    public zzczi(zzczn zzcznVar, zzhed zzhedVar) {
        this.zza = zzhedVar;
        Objects.requireNonNull(zzcznVar);
        this.zzb = zzcznVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        this.zzb.zzf();
        this.zza.zza(th);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zzb.zzf();
        this.zza.zzb((zzcyy) obj);
    }
}
