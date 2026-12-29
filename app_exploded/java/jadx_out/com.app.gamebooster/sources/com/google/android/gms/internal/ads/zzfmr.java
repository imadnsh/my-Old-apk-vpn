package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzfmr implements zzhed {
    final /* synthetic */ zzcly zza;
    final /* synthetic */ zzcuo zzb;
    final /* synthetic */ zzftx zzc;
    final /* synthetic */ zzelr zzd;

    public zzfmr(zzcly zzclyVar, zzcuo zzcuoVar, zzftx zzftxVar, zzelr zzelrVar) {
        this.zza = zzclyVar;
        this.zzb = zzcuoVar;
        this.zzc = zzftxVar;
        this.zzd = zzelrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcuo zzcuoVar;
        String str = (String) obj;
        zzcly zzclyVar = this.zza;
        zzflq zzC = zzclyVar.zzC();
        if (zzC != null && !zzC.zzai) {
            com.google.android.gms.ads.internal.util.client.zzv zzvVar = zzC.zzax;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlO)).booleanValue() && (zzcuoVar = this.zzb) != null && zzcuo.zzc(str)) {
                zzcuoVar.zza(str, this.zzc, com.google.android.gms.ads.internal.client.zzay.zzh(), zzvVar);
                return;
            } else {
                this.zzc.zzb(str, zzvVar, null, null);
                return;
            }
        }
        zzflt zzaC = zzclyVar.zzaC();
        if (zzaC == null) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(new IllegalArgumentException("Common configuration cannot be null"), "BufferingGmsgHandlers.getBufferingClickGmsgHandler");
            return;
        }
        long currentTimeMillis = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
        boolean zzt = com.google.android.gms.ads.internal.zzt.zzh().zzt(zzclyVar.getContext());
        boolean z = false;
        boolean z2 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhw)).booleanValue() && zzC != null && zzC.zzS;
        if (zzC != null && zzC.zzad != null) {
            z = true;
        }
        this.zzd.zze(new zzelt(currentTimeMillis, zzaC.zzb, str, (zzt || z2 || z) ? 2 : 1));
    }
}
