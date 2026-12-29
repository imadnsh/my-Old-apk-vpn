package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzeqi extends zzeqd {
    private final zzcoo zza;
    private final zzddl zzb;
    private final zzest zzc;
    private final zzdkc zzd;
    private final zzeqo zze;
    private final zzeni zzf;

    public zzeqi(zzcoo zzcooVar, zzddl zzddlVar, zzest zzestVar, zzdkc zzdkcVar, zzeqo zzeqoVar, zzeni zzeniVar) {
        this.zza = zzcooVar;
        this.zzb = zzddlVar;
        this.zzc = zzestVar;
        this.zzd = zzdkcVar;
        this.zze = zzeqoVar;
        this.zzf = zzeniVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeqd
    public final ListenableFuture zzc(zzfmj zzfmjVar, Bundle bundle, zzflq zzflqVar, zzfmb zzfmbVar) {
        zzddl zzddlVar = this.zzb;
        zzddlVar.zzb(zzfmjVar);
        zzddlVar.zzc(bundle);
        zzddlVar.zzd(new zzddf(zzfmbVar, zzflqVar, this.zze));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeK)).booleanValue()) {
            zzddlVar.zzg(this.zzf);
        }
        zzdoq zzm = this.zza.zzm();
        zzm.zze(zzddlVar.zze());
        zzm.zzf(this.zzd);
        zzm.zzd(this.zzc);
        zzdac zzb = zzm.zzh().zzb();
        return zzb.zzc(zzb.zzb());
    }
}
