package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzcut implements zzhed {
    final /* synthetic */ zzcva zza;

    public zzcut(zzcva zzcvaVar) {
        Objects.requireNonNull(zzcvaVar);
        this.zza = zzcvaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcva zzcvaVar = this.zza;
        zzcvaVar.zzu().zzb(zzcvaVar.zzt().zza(zzcvaVar.zzr(), zzcvaVar.zzs(), false, "", (String) obj, zzcvaVar.zzs().zzc, null, null), true == com.google.android.gms.ads.internal.zzt.zzh().zzt(zzcvaVar.zzq()) ? 2 : 1);
    }
}
