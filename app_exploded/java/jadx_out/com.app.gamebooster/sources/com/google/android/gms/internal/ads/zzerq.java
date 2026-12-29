package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzerq implements zzend {
    private final Context zza;
    private final zzdxt zzb;
    private final zzdxc zzc;
    private final zzfmj zzd;
    private final Executor zze;
    private final VersionInfoParcel zzf;
    private final zzbqv zzg;
    private final boolean zzh = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkB)).booleanValue();
    private final zzemc zzi;
    private final zzear zzj;
    private final zzeaw zzk;

    public zzerq(Context context, VersionInfoParcel versionInfoParcel, zzfmj zzfmjVar, Executor executor, zzdxc zzdxcVar, zzdxt zzdxtVar, zzbqv zzbqvVar, zzemc zzemcVar, zzear zzearVar, zzeaw zzeawVar) {
        this.zza = context;
        this.zzd = zzfmjVar;
        this.zzc = zzdxcVar;
        this.zze = executor;
        this.zzf = versionInfoParcel;
        this.zzb = zzdxtVar;
        this.zzg = zzbqvVar;
        this.zzi = zzemcVar;
        this.zzj = zzearVar;
        this.zzk = zzeawVar;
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
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzerp
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzerq.this.zzc(zzflqVar, zzfmbVar, zzdxxVar, obj);
            }
        };
        Executor executor = this.zze;
        ListenableFuture zzj = zzheh.zzj(zza, zzhdoVar, executor);
        zzj.addListener(new Runnable(zzdxxVar) { // from class: com.google.android.gms.internal.ads.zzerj
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
            }
        }, executor);
        return zzj;
    }

    public final /* synthetic */ ListenableFuture zzc(final zzflq zzflqVar, zzfmb zzfmbVar, zzdxx zzdxxVar, Object obj) {
        zzbji zzbjiVar = zzbjr.zzcY;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_WEBVIEW_CREATION_START.zza(), this.zzj);
        }
        zzdxt zzdxtVar = this.zzb;
        zzfmj zzfmjVar = this.zzd;
        final zzcly zza = zzdxtVar.zza(zzfmjVar.zzf, zzflqVar, zzfmbVar.zzb.zzb);
        zza.zzaw(zzflqVar.zzW);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_WEBVIEW_CREATION_END.zza(), this.zzj);
        }
        zzcha zzchaVar = new zzcha();
        zzdxc zzdxcVar = this.zzc;
        zzczo zzczoVar = new zzczo(zzfmbVar, zzflqVar, null);
        Context context = this.zza;
        VersionInfoParcel versionInfoParcel = this.zzf;
        zzbqv zzbqvVar = this.zzg;
        boolean z = this.zzh;
        zzemc zzemcVar = this.zzi;
        zzear zzearVar = this.zzj;
        final zzdwy zzf = zzdxcVar.zzf(zzczoVar, new zzdwz(new zzerm(context, zzdxtVar, zzfmjVar, versionInfoParcel, zzflqVar, zzchaVar, zza, zzbqvVar, z, zzemcVar, zzearVar, this.zzk), zza));
        zzchaVar.zzc(zzf);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_AD_COMPONENT_CREATION_END.zza(), zzearVar);
        }
        zzbrn.zzb(zza, zzf.zzk());
        zzf.zzd().zzq(new zzdew() { // from class: com.google.android.gms.internal.ads.zzern
            @Override // com.google.android.gms.internal.ads.zzdew
            public final /* synthetic */ void zzds() {
                zzcly zzclyVar = zzcly.this;
                if (zzclyVar.zzP() != null) {
                    zzclyVar.zzP().zzq();
                }
            }
        }, zzcgv.zzh);
        zzf.zzl().zzi(zza, true, true != z ? null : zzbqvVar, zzearVar);
        zzflv zzflvVar = zzflqVar.zzs;
        String str = zzflvVar.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && zzf.zzo().zza(true)) {
            str = zzcnq.zza(str, zzcnq.zzb(zzflqVar));
        }
        zzf.zzl();
        return zzheh.zzk(zzdxs.zzj(zza, zzflvVar.zzb, str, zzearVar, zzdxcVar.zzd()), new zzgvq(this) { // from class: com.google.android.gms.internal.ads.zzero
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj2) {
                zzcly zzclyVar = zza;
                if (zzflqVar.zzM) {
                    zzclyVar.zzav();
                }
                zzdwy zzdwyVar = zzf;
                zzclyVar.zzJ();
                zzclyVar.onPause();
                return zzdwyVar.zzh();
            }
        }, this.zze);
    }
}
