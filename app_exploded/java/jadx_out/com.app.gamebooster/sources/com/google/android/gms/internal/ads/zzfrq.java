package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzfrq implements zzhed {
    final /* synthetic */ zzfrt zza;
    final /* synthetic */ zzfrj zzb;

    public zzfrq(zzfrt zzfrtVar, zzfrj zzfrjVar) {
        this.zza = zzfrtVar;
        this.zzb = zzfrjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzfrj zzfrjVar = this.zzb;
        zzfrjVar.zzj(th);
        zzfrjVar.zzd(false);
        this.zza.zza(zzfrjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zzb(Object obj) {
    }
}
