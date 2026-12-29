package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzfhz implements zzhed {
    final /* synthetic */ zzfrt zza;
    final /* synthetic */ zzfrj zzb;
    final /* synthetic */ zzcxv zzc;
    final /* synthetic */ zzfid zzd;

    public zzfhz(zzfid zzfidVar, zzfrt zzfrtVar, zzfrj zzfrjVar, zzcxv zzcxvVar) {
        this.zza = zzfrtVar;
        this.zzb = zzfrjVar;
        this.zzc = zzcxvVar;
        Objects.requireNonNull(zzfidVar);
        this.zzd = zzfidVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzfrt zzfrtVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgY)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zzb("Banner ad failed to load", th);
        }
        zzfid zzfidVar = this.zzd;
        synchronized (zzfidVar) {
            try {
                zzcxv zzcxvVar = this.zzc;
                com.google.android.gms.ads.internal.client.zze zzg = zzcxvVar.zzc().zzg(th);
                zzfidVar.zzs(zzg);
                zzcxvVar.zzb().zzdK(zzg);
                zzfng.zza(zzg.zza, th, "BannerAdLoader.onFailure");
                if (zzfidVar.zzr()) {
                    zzfidVar.zzn();
                    zzfidVar.zzo().zzd(zzfidVar.zzq().zzc());
                }
                if (!((Boolean) zzbll.zzc.zze()).booleanValue() || (zzfrtVar = this.zza) == null) {
                    zzfrw zzp = zzfidVar.zzp();
                    zzfrj zzfrjVar = this.zzb;
                    zzfrjVar.zzh(zzg);
                    zzfrjVar.zzj(th);
                    zzfrjVar.zzd(false);
                    zzp.zzb(zzfrjVar.zzm());
                } else {
                    zzfrtVar.zzf(zzg);
                    zzfrj zzfrjVar2 = this.zzb;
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
        zzfid zzfidVar = this.zzd;
        zzcwq zzcwqVar = (zzcwq) obj;
        synchronized (zzfidVar) {
            if (zzcwqVar != null) {
                try {
                    zzcwqVar.zzt();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (zzfidVar.zzr()) {
                zzfidVar.zzc();
            }
            if (!((Boolean) zzbll.zzc.zze()).booleanValue() || (zzfrtVar = this.zza) == null) {
                zzfrw zzp = zzfidVar.zzp();
                zzfrj zzfrjVar = this.zzb;
                zzfrjVar.zzg(zzcwqVar.zzr().zzb);
                zzfrjVar.zzi(zzcwqVar.zzn().zze());
                zzfrjVar.zzd(true);
                zzp.zzb(zzfrjVar.zzm());
            } else {
                zzfrtVar.zze(zzcwqVar.zzr().zzb);
                zzfrtVar.zzg(zzcwqVar.zzn().zze());
                zzfrj zzfrjVar2 = this.zzb;
                zzfrjVar2.zzd(true);
                zzfrtVar.zza(zzfrjVar2);
                zzfrtVar.zzh();
            }
        }
    }
}
