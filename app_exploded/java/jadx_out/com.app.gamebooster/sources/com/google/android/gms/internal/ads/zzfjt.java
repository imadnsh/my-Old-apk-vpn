package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfjt implements zzevd {
    private final Context zza;
    private final Executor zzb;
    private final zzcoo zzc;
    private final zzeun zzd;
    private final zzfku zze;
    private zzbkm zzf;
    private final zzfrw zzg;
    private final zzfmi zzh;
    private ListenableFuture zzi;

    public zzfjt(Context context, Executor executor, zzcoo zzcooVar, zzeun zzeunVar, zzfku zzfkuVar, zzfmi zzfmiVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzcooVar;
        this.zzd = zzeunVar;
        this.zzh = zzfmiVar;
        this.zze = zzfkuVar;
        this.zzg = zzcooVar.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zza(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzevb zzevbVar, zzevc zzevcVar) {
        zzdor zzh;
        zzfrt zzfrtVar;
        if (str == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Ad unit ID should not be null for interstitial ad.");
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfjs
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzfjt.this.zzd();
                }
            });
            return false;
        }
        if (zzb()) {
            return false;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdq)).booleanValue()) {
            com.google.android.gms.ads.internal.client.zzay.zzc();
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkC)).booleanValue() && zzmVar.zzf) {
            this.zzc.zzw().zzc(true);
        }
        com.google.android.gms.ads.internal.client.zzr zzrVar = ((zzfjm) zzevbVar).zza;
        Bundle zza = zzeah.zza(new Pair(zzeaf.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar.zzz)), new Pair(zzeaf.DYNAMITE_ENTER.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis())));
        zzfmi zzfmiVar = this.zzh;
        zzfmiVar.zzg(str);
        zzfmiVar.zzc(zzrVar);
        zzfmiVar.zza(zzmVar);
        zzfmiVar.zzv(zza);
        Context context = this.zza;
        zzfmj zzB = zzfmiVar.zzB();
        zzfrj zzo = zzfrj.zzo(context, zzfrs.zzg(zzB), 4, zzmVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjJ)).booleanValue()) {
            zzdoq zzm = this.zzc.zzm();
            zzddl zzddlVar = new zzddl();
            zzddlVar.zza(context);
            zzddlVar.zzb(zzB);
            zzm.zze(zzddlVar.zze());
            zzdkb zzdkbVar = new zzdkb();
            zzeun zzeunVar = this.zzd;
            Executor executor = this.zzb;
            zzdkbVar.zzm(zzeunVar, executor);
            zzdkbVar.zze(zzeunVar, executor);
            zzm.zzf(zzdkbVar.zzn());
            zzm.zzd(new zzest(this.zzf));
            zzh = zzm.zzh();
        } else {
            zzdkb zzdkbVar2 = new zzdkb();
            zzfku zzfkuVar = this.zze;
            if (zzfkuVar != null) {
                Executor executor2 = this.zzb;
                zzdkbVar2.zza(zzfkuVar, executor2);
                zzdkbVar2.zzb(zzfkuVar, executor2);
                zzdkbVar2.zzc(zzfkuVar, executor2);
            }
            zzdoq zzm2 = this.zzc.zzm();
            zzddl zzddlVar2 = new zzddl();
            zzddlVar2.zza(context);
            zzddlVar2.zzb(zzB);
            zzm2.zze(zzddlVar2.zze());
            zzeun zzeunVar2 = this.zzd;
            Executor executor3 = this.zzb;
            zzdkbVar2.zzm(zzeunVar2, executor3);
            zzdkbVar2.zza(zzeunVar2, executor3);
            zzdkbVar2.zzb(zzeunVar2, executor3);
            zzdkbVar2.zzc(zzeunVar2, executor3);
            zzdkbVar2.zzf(zzeunVar2, executor3);
            zzdkbVar2.zzg(zzeunVar2, executor3);
            zzdkbVar2.zze(zzeunVar2, executor3);
            zzdkbVar2.zzk(zzeunVar2, executor3);
            zzdkbVar2.zzd(zzeunVar2, executor3);
            zzm2.zzf(zzdkbVar2.zzn());
            zzm2.zzd(new zzest(this.zzf));
            zzh = zzm2.zzh();
        }
        zzdor zzdorVar = zzh;
        if (((Boolean) zzbll.zzc.zze()).booleanValue()) {
            zzfrtVar = zzdorVar.zzc();
            zzfrtVar.zzi(4);
            zzfrtVar.zzc(zzmVar.zzp);
            zzfrtVar.zzd(zzmVar.zzm);
        } else {
            zzfrtVar = null;
        }
        zzfrt zzfrtVar2 = zzfrtVar;
        zzdac zzb = zzdorVar.zzb();
        ListenableFuture zzc = zzb.zzc(zzb.zzb());
        this.zzi = zzc;
        zzheh.zzs(zzc, new zzfjr(this, zzevcVar, zzfrtVar2, zzo, zzdorVar), this.zzb);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzevd
    public final boolean zzb() {
        ListenableFuture listenableFuture = this.zzi;
        return (listenableFuture == null || listenableFuture.isDone()) ? false : true;
    }

    public final void zzc(zzbkm zzbkmVar) {
        this.zzf = zzbkmVar;
    }

    public final /* synthetic */ void zzd() {
        this.zzd.zzdK(zzfnl.zzd(6, null, null));
    }

    public final /* synthetic */ Executor zze() {
        return this.zzb;
    }

    public final /* synthetic */ zzeun zzf() {
        return this.zzd;
    }

    public final /* synthetic */ zzfku zzg() {
        return this.zze;
    }

    public final /* synthetic */ zzfrw zzh() {
        return this.zzg;
    }

    public final /* synthetic */ void zzi(ListenableFuture listenableFuture) {
        this.zzi = null;
    }
}
