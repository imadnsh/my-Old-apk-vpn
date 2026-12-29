package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzczh implements zzhed {
    final /* synthetic */ zzhed zza;
    final /* synthetic */ zzczn zzb;

    public zzczh(zzczn zzcznVar, zzhed zzhedVar) {
        this.zza = zzhedVar;
        Objects.requireNonNull(zzcznVar);
        this.zzb = zzcznVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        this.zza.zza(th);
        this.zzb.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zzb.zze(((zzczg) obj).zza, this.zza);
    }
}
