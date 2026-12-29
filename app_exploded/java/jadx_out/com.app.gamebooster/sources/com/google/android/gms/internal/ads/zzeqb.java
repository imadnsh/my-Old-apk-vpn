package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzeqb extends zzeqd {
    private final zzcoo zza;
    private final zzdpi zzb;
    private final zzddl zzc;
    private final zzdkc zzd;
    private final zzeqo zze;
    private final zzeni zzf;

    public zzeqb(zzcoo zzcooVar, zzdpi zzdpiVar, zzddl zzddlVar, zzdkc zzdkcVar, zzeqo zzeqoVar, zzeni zzeniVar) {
        this.zza = zzcooVar;
        this.zzb = zzdpiVar;
        this.zzc = zzddlVar;
        this.zzd = zzdkcVar;
        this.zze = zzeqoVar;
        this.zzf = zzeniVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeqd
    public final ListenableFuture zzc(zzfmj zzfmjVar, Bundle bundle, zzflq zzflqVar, zzfmb zzfmbVar) {
        zzddl zzddlVar = this.zzc;
        zzddlVar.zzb(zzfmjVar);
        zzddlVar.zzc(bundle);
        zzddlVar.zzd(new zzddf(zzfmbVar, zzflqVar, this.zze));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeK)).booleanValue()) {
            zzddlVar.zzg(this.zzf);
        }
        zzdpm zzo = this.zza.zzo();
        zzo.zzf(zzddlVar.zze());
        zzo.zzg(this.zzd);
        zzo.zze(this.zzb);
        zzo.zzd(new zzcwn(null));
        zzdac zza = zzo.zzh().zza();
        return zza.zzc(zza.zzb());
    }
}
