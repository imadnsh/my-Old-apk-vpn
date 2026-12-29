package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzesz implements com.google.android.gms.ads.internal.zzg {
    final /* synthetic */ zzdnl zza;

    public zzesz(zzeta zzetaVar, zzdnl zzdnlVar) {
        this.zza = zzdnlVar;
        Objects.requireNonNull(zzetaVar);
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zza(View view) {
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzb() {
        this.zza.zzc().onAdClicked();
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzc() {
        zzdnl zzdnlVar = this.zza;
        zzdnlVar.zzd().zza();
        zzdnlVar.zze().zza();
    }
}
