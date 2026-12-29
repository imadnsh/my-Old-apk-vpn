package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzeno implements zzend {
    private final zzcwe zza;
    private final zzdxt zzb;
    private final zzfmj zzc;
    private final Executor zzd;
    private final VersionInfoParcel zze;
    private final zzbqv zzf;
    private final boolean zzg = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkB)).booleanValue();
    private final zzemc zzh;
    private final zzear zzi;
    private final zzeaw zzj;

    public zzeno(zzcwe zzcweVar, Context context, Executor executor, zzdxt zzdxtVar, zzfmj zzfmjVar, VersionInfoParcel versionInfoParcel, zzbqv zzbqvVar, zzemc zzemcVar, zzear zzearVar, zzeaw zzeawVar) {
        this.zza = zzcweVar;
        this.zzd = executor;
        this.zzb = zzdxtVar;
        this.zzc = zzfmjVar;
        this.zze = versionInfoParcel;
        this.zzf = zzbqvVar;
        this.zzh = zzemcVar;
        this.zzi = zzearVar;
        this.zzj = zzeawVar;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        zzflv zzflvVar = zzflqVar.zzs;
        return (zzflvVar == null || zzflvVar.zza == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final ListenableFuture zzb(final zzfmb zzfmbVar, final zzflq zzflqVar) {
        final zzdxx zzdxxVar = new zzdxx();
        ListenableFuture zza = zzheh.zza(null);
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzenm
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzeno.this.zzc(zzflqVar, zzfmbVar, zzdxxVar, obj);
            }
        };
        Executor executor = this.zzd;
        ListenableFuture zzj = zzheh.zzj(zza, zzhdoVar, executor);
        zzj.addListener(new Runnable(zzdxxVar) { // from class: com.google.android.gms.internal.ads.zzenn
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
            }
        }, executor);
        return zzj;
    }

    public final /* synthetic */ ListenableFuture zzc(final zzflq zzflqVar, zzfmb zzfmbVar, zzdxx zzdxxVar, Object obj) {
        zzbji zzbjiVar = zzbjr.zzcY;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_WEBVIEW_CREATION_START.zza(), this.zzi);
        }
        zzdxt zzdxtVar = this.zzb;
        zzfmj zzfmjVar = this.zzc;
        final zzcly zza = zzdxtVar.zza(zzfmjVar.zzf, zzflqVar, zzfmbVar.zzb.zzb);
        zza.zzaw(zzflqVar.zzW);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_WEBVIEW_CREATION_END.zza(), this.zzi);
        }
        zzcha zzchaVar = new zzcha();
        zzcwe zzcweVar = this.zza;
        zzczo zzczoVar = new zzczo(zzfmbVar, zzflqVar, null);
        VersionInfoParcel versionInfoParcel = this.zze;
        boolean z = this.zzg;
        zzbqv zzbqvVar = this.zzf;
        final zzcwb zzf = zzcweVar.zzf(zzczoVar, new zzdno(new zzenq(versionInfoParcel, zzchaVar, zzflqVar, zza, zzfmjVar, z, zzbqvVar, this.zzh, this.zzj), zza), new zzcwc(zzflqVar.zzaa));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_AD_COMPONENT_CREATION_END.zza(), this.zzi);
        }
        zzdxs zzi = zzf.zzi();
        zzbqv zzbqvVar2 = true == z ? zzbqvVar : null;
        zzear zzearVar = this.zzi;
        zzi.zzi(zza, false, zzbqvVar2, zzearVar);
        zzchaVar.zzc(zzf);
        zzf.zzd().zzq(new zzdew() { // from class: com.google.android.gms.internal.ads.zzenk
            @Override // com.google.android.gms.internal.ads.zzdew
            public final /* synthetic */ void zzds() {
                zzcly zzclyVar = zzcly.this;
                if (zzclyVar.zzP() != null) {
                    zzclyVar.zzP().zzq();
                }
            }
        }, zzcgv.zzh);
        zzflv zzflvVar = zzflqVar.zzs;
        String str = zzflvVar.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && zzf.zzk().zza(true)) {
            str = zzcnq.zza(str, zzcnq.zzb(zzflqVar));
        }
        zzf.zzi();
        return zzheh.zzk(zzdxs.zzj(zza, zzflvVar.zzb, str, zzearVar, zzcweVar.zzd()), new zzgvq(this) { // from class: com.google.android.gms.internal.ads.zzenl
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj2) {
                zzcly zzclyVar = zza;
                if (zzflqVar.zzM) {
                    zzclyVar.zzav();
                }
                zzcwb zzcwbVar = zzf;
                zzclyVar.zzJ();
                zzclyVar.onPause();
                return zzcwbVar.zzh();
            }
        }, this.zzd);
    }
}
