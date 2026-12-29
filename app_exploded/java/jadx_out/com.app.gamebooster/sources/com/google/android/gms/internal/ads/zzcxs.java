package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcxs implements zzdew {
    private final zzcly zza;
    private final zzeaw zzb;
    private final zzflq zzc;

    public zzcxs(zzcly zzclyVar, zzeaw zzeawVar, zzflq zzflqVar) {
        this.zza = zzclyVar;
        this.zzb = zzeawVar;
        this.zzc = zzflqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final void zzds() {
        zzcly zzclyVar;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoX)).booleanValue() || (zzclyVar = this.zza) == null) {
            return;
        }
        String str = true != com.google.android.gms.ads.internal.util.zzab.zza(zzclyVar.zzE()) ? "0" : "1";
        zzeav zza = this.zzb.zza();
        zza.zzc("action", "hcp");
        zza.zzc("hcp", str);
        zza.zzb(this.zzc);
        zza.zzd();
    }
}
