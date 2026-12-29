package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzcuu implements zzhed {
    final /* synthetic */ String zza;
    final /* synthetic */ zzcva zzb;

    public zzcuu(zzcva zzcvaVar, String str) {
        this.zza = str;
        Objects.requireNonNull(zzcvaVar);
        this.zzb = zzcvaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzcva zzcvaVar = this.zzb;
        zzcvaVar.zzu().zza(zzcvaVar.zzt().zza(zzcvaVar.zzr(), zzcvaVar.zzs(), false, this.zza, null, zzcvaVar.zzp(), zzcvaVar.zzw(), zzcvaVar.zzx()), null);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        String str = this.zza;
        String str2 = (String) obj;
        zzcva zzcvaVar = this.zzb;
        zzcvaVar.zzu().zza(zzcvaVar.zzt().zza(zzcvaVar.zzr(), zzcvaVar.zzs(), false, str, str2, zzcvaVar.zzp(), zzcvaVar.zzw(), zzcvaVar.zzx()), zzcvaVar.zzv());
    }
}
