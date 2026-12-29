package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzcuh implements zzhed {
    final /* synthetic */ zzftx zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzv zzc;
    final /* synthetic */ zzcuo zzd;

    public zzcuh(zzcuo zzcuoVar, zzftx zzftxVar, String str, com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        this.zza = zzftxVar;
        this.zzb = str;
        this.zzc = zzvVar;
        Objects.requireNonNull(zzcuoVar);
        this.zzd = zzcuoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(final Throwable th) {
        final zzftx zzftxVar = this.zza;
        final String str = this.zzb;
        final com.google.android.gms.ads.internal.util.client.zzv zzvVar = this.zzc;
        this.zzd.zzj().submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcug
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                boolean booleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmc)).booleanValue();
                Throwable th2 = th;
                zzcuh zzcuhVar = zzcuh.this;
                if (booleanValue) {
                    zzcuo zzcuoVar = zzcuhVar.zzd;
                    zzcbe zzc = zzcbc.zzc(zzcuoVar.zzi());
                    zzcuoVar.zzb = zzc;
                    zzc.zzh(th2, "AttributionReporting.registerSourceAndPingClickUrl");
                } else {
                    zzcuo zzcuoVar2 = zzcuhVar.zzd;
                    zzcbe zza = zzcbc.zza(zzcuoVar2.zzi());
                    zzcuoVar2.zza = zza;
                    zza.zzh(th2, "AttributionReportingSampled.registerSourceAndPingClickUrl");
                }
                com.google.android.gms.ads.internal.util.client.zzv zzvVar2 = zzvVar;
                zzftxVar.zzb(str, zzvVar2, null, null);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        final zzftx zzftxVar = this.zza;
        final String str = (String) obj;
        final com.google.android.gms.ads.internal.util.client.zzv zzvVar = this.zzc;
        this.zzd.zzj().submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcuf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzftx.this.zzb(str, zzvVar, null, null);
            }
        });
    }
}
