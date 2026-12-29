package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzdqq implements zzhed {
    final /* synthetic */ View zza;
    final /* synthetic */ zzdqz zzb;

    public zzdqq(zzdqz zzdqzVar, View view) {
        this.zza = view;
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
        this.zzb.zzY(this.zza, (zzemy) obj);
    }
}
