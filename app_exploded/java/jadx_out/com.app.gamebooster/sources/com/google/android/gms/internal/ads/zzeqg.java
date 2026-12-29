package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.ViewGroup;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzeqg extends zzeqd {
    private final zzcoo zza;
    private final zzddl zzb;
    private final zzest zzc;
    private final zzdkc zzd;
    private final zzdpi zze;
    private final zzdhd zzf;
    private final ViewGroup zzg;
    private final zzdji zzh;
    private final zzeqo zzi;
    private final zzeni zzj;

    public zzeqg(zzcoo zzcooVar, zzddl zzddlVar, zzest zzestVar, zzdkc zzdkcVar, zzdpi zzdpiVar, zzdhd zzdhdVar, ViewGroup viewGroup, zzdji zzdjiVar, zzeqo zzeqoVar, zzeni zzeniVar) {
        this.zza = zzcooVar;
        this.zzb = zzddlVar;
        this.zzc = zzestVar;
        this.zzd = zzdkcVar;
        this.zze = zzdpiVar;
        this.zzf = zzdhdVar;
        this.zzg = viewGroup;
        this.zzh = zzdjiVar;
        this.zzi = zzeqoVar;
        this.zzj = zzeniVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeqd
    public final ListenableFuture zzc(zzfmj zzfmjVar, Bundle bundle, zzflq zzflqVar, zzfmb zzfmbVar) {
        zzddl zzddlVar = this.zzb;
        zzddlVar.zzb(zzfmjVar);
        zzddlVar.zzc(bundle);
        zzddlVar.zzd(new zzddf(zzfmbVar, zzflqVar, this.zzi));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeK)).booleanValue()) {
            zzddlVar.zzg(this.zzj);
        }
        zzcxu zzi = this.zza.zzi();
        zzi.zzl(zzddlVar.zze());
        zzi.zzm(this.zzd);
        zzi.zzk(this.zzc);
        zzi.zzd(this.zze);
        zzi.zzg(new zzcyq(this.zzf, this.zzh));
        zzi.zze(new zzcwn(this.zzg));
        zzdac zzc = zzi.zzh().zzc();
        return zzc.zzc(zzc.zzb());
    }
}
