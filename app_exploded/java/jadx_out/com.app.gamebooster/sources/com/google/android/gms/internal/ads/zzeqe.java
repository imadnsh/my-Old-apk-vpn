package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzeqe extends zzeqd {
    private final zzcoo zza;
    private final zzddl zzb;
    private final zzdkc zzc;
    private final zzeqo zzd;
    private final zzeni zze;

    public zzeqe(zzcoo zzcooVar, zzddl zzddlVar, zzdkc zzdkcVar, zzeqo zzeqoVar, zzeni zzeniVar) {
        this.zza = zzcooVar;
        this.zzb = zzddlVar;
        this.zzc = zzdkcVar;
        this.zzd = zzeqoVar;
        this.zze = zzeniVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeqd
    public final ListenableFuture zzc(zzfmj zzfmjVar, Bundle bundle, zzflq zzflqVar, zzfmb zzfmbVar) {
        zzddl zzddlVar = this.zzb;
        zzddlVar.zzb(zzfmjVar);
        zzddlVar.zzc(bundle);
        zzddlVar.zzd(new zzddf(zzfmbVar, zzflqVar, this.zzd));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeK)).booleanValue()) {
            zzddlVar.zzg(this.zze);
        }
        zzcwd zzk = this.zza.zzk();
        zzk.zzd(zzddlVar.zze());
        zzk.zze(this.zzc);
        zzdac zza = zzk.zzh().zza();
        return zza.zzc(zza.zzb());
    }
}
