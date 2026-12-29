package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzfjr implements zzhed {
    final /* synthetic */ zzevc zza;
    final /* synthetic */ zzfrt zzb;
    final /* synthetic */ zzfrj zzc;
    final /* synthetic */ zzdor zzd;
    final /* synthetic */ zzfjt zze;

    public zzfjr(zzfjt zzfjtVar, zzevc zzevcVar, zzfrt zzfrtVar, zzfrj zzfrjVar, zzdor zzdorVar) {
        this.zza = zzevcVar;
        this.zzb = zzfrtVar;
        this.zzc = zzfrjVar;
        this.zzd = zzdorVar;
        Objects.requireNonNull(zzfjtVar);
        this.zze = zzfjtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzfrt zzfrtVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgY)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zzb("Interstitial ad failed to load", th);
        }
        zzdor zzdorVar = this.zzd;
        final com.google.android.gms.ads.internal.client.zze zzg = zzdorVar.zzb().zzg(th);
        zzfjt zzfjtVar = this.zze;
        synchronized (zzfjtVar) {
            try {
                zzfjtVar.zzi(null);
                zzdorVar.zza().zzdK(zzg);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjJ)).booleanValue()) {
                    zzfjtVar.zze().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfjo
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzfjr.this.zze.zzf().zzdK(zzg);
                        }
                    });
                    zzfjtVar.zze().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfjp
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzfjr.this.zze.zzg().zzdK(zzg);
                        }
                    });
                }
                zzfng.zza(zzg.zza, th, "InterstitialAdLoader.onFailure");
                this.zza.zza();
                if (!((Boolean) zzbll.zzc.zze()).booleanValue() || (zzfrtVar = this.zzb) == null) {
                    zzfrw zzh = zzfjtVar.zzh();
                    zzfrj zzfrjVar = this.zzc;
                    zzfrjVar.zzh(zzg);
                    zzfrjVar.zzj(th);
                    zzfrjVar.zzd(false);
                    zzh.zzb(zzfrjVar.zzm());
                } else {
                    zzfrtVar.zzf(zzg);
                    zzfrj zzfrjVar2 = this.zzc;
                    zzfrjVar2.zzj(th);
                    zzfrjVar2.zzd(false);
                    zzfrtVar.zza(zzfrjVar2);
                    zzfrtVar.zzh();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfrt zzfrtVar;
        zzfjt zzfjtVar = this.zze;
        zzdnk zzdnkVar = (zzdnk) obj;
        synchronized (zzfjtVar) {
            if (zzdnkVar != null) {
                try {
                    zzdnkVar.zzt();
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzfjtVar.zzi(null);
            zzbji zzbjiVar = zzbjr.zzjJ;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
                zzdhs zzq = zzdnkVar.zzq();
                zzq.zza(zzfjtVar.zzf());
                zzq.zzd(zzfjtVar.zzg());
            }
            this.zza.zzb(zzdnkVar);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
                zzfjtVar.zze().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfjq
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzfjr.this.zze.zzf().zzg();
                    }
                });
                zzfjtVar.zze().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfjn
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzfjr.this.zze.zzg().zzg();
                    }
                });
            }
            if (!((Boolean) zzbll.zzc.zze()).booleanValue() || (zzfrtVar = this.zzb) == null) {
                zzfrw zzh = zzfjtVar.zzh();
                zzfrj zzfrjVar = this.zzc;
                zzfrjVar.zzg(zzdnkVar.zzr().zzb);
                zzfrjVar.zzi(zzdnkVar.zzn().zze());
                zzfrjVar.zzd(true);
                zzh.zzb(zzfrjVar.zzm());
            } else {
                zzfrtVar.zze(zzdnkVar.zzr().zzb);
                zzfrtVar.zzg(zzdnkVar.zzn().zze());
                zzfrj zzfrjVar2 = this.zzc;
                zzfrjVar2.zzd(true);
                zzfrtVar.zza(zzfrjVar2);
                zzfrtVar.zzh();
            }
        }
    }
}
