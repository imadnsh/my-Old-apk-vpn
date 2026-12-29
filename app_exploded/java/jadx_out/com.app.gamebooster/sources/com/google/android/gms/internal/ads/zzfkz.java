package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzfkz implements zzhed {
    final /* synthetic */ zzevc zza;
    final /* synthetic */ zzfrt zzb;
    final /* synthetic */ zzfrj zzc;
    final /* synthetic */ zzflc zzd;
    final /* synthetic */ zzfld zze;

    public zzfkz(zzfld zzfldVar, zzevc zzevcVar, zzfrt zzfrtVar, zzfrj zzfrjVar, zzflc zzflcVar) {
        this.zza = zzevcVar;
        this.zzb = zzfrtVar;
        this.zzc = zzfrjVar;
        this.zzd = zzflcVar;
        Objects.requireNonNull(zzfldVar);
        this.zze = zzfldVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzfrt zzfrtVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgY)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zzb("Rewarded ad failed to load", th);
        }
        zzfld zzfldVar = this.zze;
        zzdxc zzdxcVar = (zzdxc) zzfldVar.zzh().zzd();
        final com.google.android.gms.ads.internal.client.zze zzb = zzdxcVar == null ? zzfnl.zzb(th, null) : zzdxcVar.zza().zzg(th);
        synchronized (zzfldVar) {
            try {
                if (zzdxcVar != null) {
                    zzdxcVar.zze().zzdK(zzb);
                    zzfldVar.zzf().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfky
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzfkz.this.zze.zzg().zzdK(zzb);
                        }
                    });
                } else {
                    zzfldVar.zzg().zzdK(zzb);
                    zzfldVar.zze(this.zzd).zzh().zza().zzd().zzo();
                }
                zzfng.zza(zzb.zza, th, "RewardedAdLoader.onFailure");
                this.zza.zza();
                if (!((Boolean) zzbll.zzc.zze()).booleanValue() || (zzfrtVar = this.zzb) == null) {
                    zzfrw zzi = zzfldVar.zzi();
                    zzfrj zzfrjVar = this.zzc;
                    zzfrjVar.zzh(zzb);
                    zzfrjVar.zzj(th);
                    zzfrjVar.zzd(false);
                    zzi.zzb(zzfrjVar.zzm());
                } else {
                    zzfrtVar.zzf(zzb);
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
        zzfld zzfldVar = this.zze;
        zzdwx zzdwxVar = (zzdwx) obj;
        synchronized (zzfldVar) {
            if (zzdwxVar != null) {
                try {
                    zzdwxVar.zzt();
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzdwxVar.zzq().zzd(zzfldVar.zzg());
            this.zza.zzb(zzdwxVar);
            Executor zzf = zzfldVar.zzf();
            final zzfku zzg = zzfldVar.zzg();
            Objects.requireNonNull(zzg);
            zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfkx
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzfku.this.zzg();
                }
            });
            zzfldVar.zzg().onAdMetadataChanged();
            if (!((Boolean) zzbll.zzc.zze()).booleanValue() || (zzfrtVar = this.zzb) == null) {
                zzfrw zzi = zzfldVar.zzi();
                zzfrj zzfrjVar = this.zzc;
                zzfrjVar.zzg(zzdwxVar.zzr().zzb);
                zzfrjVar.zzi(zzdwxVar.zzn().zze());
                zzfrjVar.zzd(true);
                zzi.zzb(zzfrjVar.zzm());
            } else {
                zzfrtVar.zze(zzdwxVar.zzr().zzb);
                zzfrtVar.zzg(zzdwxVar.zzn().zze());
                zzfrj zzfrjVar2 = this.zzc;
                zzfrjVar2.zzd(true);
                zzfrtVar.zza(zzfrjVar2);
                zzfrtVar.zzh();
            }
        }
    }
}
