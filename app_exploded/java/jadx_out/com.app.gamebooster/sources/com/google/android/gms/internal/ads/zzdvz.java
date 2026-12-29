package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzdvz implements zzhed {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbqs zzb;

    public zzdvz(zzdwi zzdwiVar, String str, zzbqs zzbqsVar) {
        this.zza = str;
        this.zzb = zzbqsVar;
        Objects.requireNonNull(zzdwiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        ((zzcly) obj).zzac(this.zza, this.zzb);
    }
}
