package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzeqk extends zzeqd {
    private final zzcoo zza;
    private final zzddl zzb;
    private final zzdkc zzc;
    private final zzeqo zzd;
    private final zzfmc zze;
    private final zzeni zzf;

    public zzeqk(zzcoo zzcooVar, zzddl zzddlVar, zzdkc zzdkcVar, zzfmc zzfmcVar, zzeqo zzeqoVar, zzeni zzeniVar) {
        this.zza = zzcooVar;
        this.zzb = zzddlVar;
        this.zzc = zzdkcVar;
        this.zze = zzfmcVar;
        this.zzd = zzeqoVar;
        this.zzf = zzeniVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeqd
    public final ListenableFuture zzc(zzfmj zzfmjVar, Bundle bundle, zzflq zzflqVar, zzfmb zzfmbVar) {
        zzfmc zzfmcVar;
        zzddl zzddlVar = this.zzb;
        zzddlVar.zzb(zzfmjVar);
        zzddlVar.zzc(bundle);
        zzddlVar.zzd(new zzddf(zzfmbVar, zzflqVar, this.zzd));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeJ)).booleanValue() && (zzfmcVar = this.zze) != null) {
            zzddlVar.zzf(zzfmcVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeK)).booleanValue()) {
            zzddlVar.zzg(this.zzf);
        }
        zzdxb zzp = this.zza.zzp();
        zzp.zzd(zzddlVar.zze());
        zzp.zze(this.zzc);
        zzdac zza = zzp.zzh().zza();
        return zza.zzc(zza.zzb());
    }
}
