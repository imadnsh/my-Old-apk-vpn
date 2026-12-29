package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzesp implements com.google.android.gms.ads.internal.zzg {
    final /* synthetic */ zzcha zza;
    final /* synthetic */ zzfmb zzb;
    final /* synthetic */ zzflq zzc;
    final /* synthetic */ zzesw zzd;
    final /* synthetic */ zzesr zze;

    public zzesp(zzesr zzesrVar, zzcha zzchaVar, zzfmb zzfmbVar, zzflq zzflqVar, zzesw zzeswVar) {
        this.zza = zzchaVar;
        this.zzb = zzfmbVar;
        this.zzc = zzflqVar;
        this.zzd = zzeswVar;
        Objects.requireNonNull(zzesrVar);
        this.zze = zzesrVar;
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zza(View view) {
        zzesw zzeswVar = this.zzd;
        this.zza.zzc(this.zze.zzd().zza(this.zzb, this.zzc, view, zzeswVar));
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzb() {
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzc() {
    }
}
