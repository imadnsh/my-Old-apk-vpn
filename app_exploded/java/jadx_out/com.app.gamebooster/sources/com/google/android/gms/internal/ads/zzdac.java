package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzdac {
    private final zzehd zza;
    private final zzfmj zzb;
    private final zzfqv zzc;
    private final zzcsw zzd;
    private final zzeqv zze;
    private final zzdjr zzf;
    private zzfmb zzg;
    private final zzeio zzh;
    private final zzddh zzi;
    private final Executor zzj;
    private final zzehz zzk;
    private final zzeni zzl;

    public zzdac(zzehd zzehdVar, zzfmj zzfmjVar, zzfqv zzfqvVar, zzcsw zzcswVar, zzeqv zzeqvVar, zzdjr zzdjrVar, zzfmb zzfmbVar, zzeio zzeioVar, zzddh zzddhVar, Executor executor, zzehz zzehzVar, zzeni zzeniVar) {
        this.zza = zzehdVar;
        this.zzb = zzfmjVar;
        this.zzc = zzfqvVar;
        this.zzd = zzcswVar;
        this.zze = zzeqvVar;
        this.zzf = zzdjrVar;
        this.zzg = zzfmbVar;
        this.zzh = zzeioVar;
        this.zzi = zzddhVar;
        this.zzj = executor;
        this.zzk = zzehzVar;
        this.zzl = zzeniVar;
    }

    public final ListenableFuture zza(ListenableFuture listenableFuture) {
        if (this.zzg != null) {
            zzfqv zzfqvVar = this.zzc;
            zzfqp zzfqpVar = zzfqp.SERVER_TRANSACTION;
            Objects.requireNonNull(zzfqvVar);
            return zzfqg.zza(zzheh.zza(this.zzg), zzfqpVar, zzfqvVar).zzi();
        }
        com.google.android.gms.ads.internal.zzt.zzj().zzb();
        zzfqm zza = this.zzc.zza(zzfqp.SERVER_TRANSACTION, listenableFuture);
        final zzehz zzehzVar = this.zzk;
        Objects.requireNonNull(zzehzVar);
        return zza.zzc(new zzhdo() { // from class: com.google.android.gms.internal.ads.zzdab
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzehz.this.zza((zzcch) obj);
            }
        }).zzi();
    }

    public final ListenableFuture zzb() {
        zzfmj zzfmjVar = this.zzb;
        if (!zzfmjVar.zzv) {
            com.google.android.gms.ads.internal.client.zzm zzmVar = zzfmjVar.zzd;
            if (zzmVar.zzx != null || zzmVar.zzs != null) {
                zzfqv zzfqvVar = this.zzc;
                zzfqp zzfqpVar = zzfqp.PRELOADED_LOADER;
                Objects.requireNonNull(zzfqvVar);
                return zzfqg.zza(this.zza.zza(), zzfqpVar, zzfqvVar).zzi();
            }
        }
        return zza(this.zzi.zzb());
    }

    public final ListenableFuture zzc(ListenableFuture listenableFuture) {
        zzfqm zzc = this.zzc.zza(zzfqp.RENDERER, listenableFuture).zzb(new zzfpv() { // from class: com.google.android.gms.internal.ads.zzdaa
            @Override // com.google.android.gms.internal.ads.zzfpv
            public final /* synthetic */ Object zza(Object obj) {
                zzfmb zzfmbVar = (zzfmb) obj;
                zzdac.this.zzi(zzfmbVar);
                return zzfmbVar;
            }
        }).zzc(this.zze);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgP)).booleanValue()) {
            zzc = zzc.zzh(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgQ)).intValue(), TimeUnit.SECONDS);
        }
        return zzc.zzi();
    }

    public final zzdjr zzd() {
        return this.zzf;
    }

    public final ListenableFuture zze(final zzfof zzfofVar) {
        zzfqc zzi = this.zzc.zza(zzfqp.GET_CACHE_KEY, this.zzi.zzb()).zzc(new zzhdo() { // from class: com.google.android.gms.internal.ads.zzczz
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzdac.this.zzj(zzfofVar, (zzcch) obj);
            }
        }).zzi();
        zzheh.zzs(zzi, new zzczx(this), this.zzj);
        return zzi;
    }

    public final ListenableFuture zzf(zzcch zzcchVar) {
        zzfqc zzi = this.zzc.zza(zzfqp.NOTIFY_CACHE_HIT, this.zzh.zzb(zzcchVar)).zzi();
        zzheh.zzs(zzi, new zzczy(this), this.zzj);
        return zzi;
    }

    public final com.google.android.gms.ads.internal.client.zze zzg(Throwable th) {
        return zzfnl.zzb(th, this.zzl);
    }

    public final void zzh(zzfmb zzfmbVar) {
        this.zzg = zzfmbVar;
    }

    public final /* synthetic */ zzfmb zzi(zzfmb zzfmbVar) {
        this.zzd.zza(zzfmbVar);
        return zzfmbVar;
    }

    public final /* synthetic */ ListenableFuture zzj(zzfof zzfofVar, zzcch zzcchVar) {
        zzcchVar.zzi = zzfofVar;
        return this.zzh.zza(zzcchVar);
    }

    public final /* synthetic */ zzdjr zzk() {
        return this.zzf;
    }
}
