package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzeoz implements zzend {
    private final Context zza;
    private final zzdxt zzb;
    private final zzdor zzc;
    private final zzfmj zzd;
    private final Executor zze;
    private final VersionInfoParcel zzf;
    private final zzbqv zzg;
    private final boolean zzh = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkB)).booleanValue();
    private final zzemc zzi;
    private final zzear zzj;
    private final zzeaw zzk;

    public zzeoz(Context context, VersionInfoParcel versionInfoParcel, zzfmj zzfmjVar, Executor executor, zzdor zzdorVar, zzdxt zzdxtVar, zzbqv zzbqvVar, zzemc zzemcVar, zzear zzearVar, zzeaw zzeawVar) {
        this.zza = context;
        this.zzd = zzfmjVar;
        this.zzc = zzdorVar;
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
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeow
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzeoz.this.zzc(zzflqVar, zzfmbVar, zzdxxVar, obj);
            }
        };
        Executor executor = this.zze;
        ListenableFuture zzj = zzheh.zzj(zza, zzhdoVar, executor);
        zzj.addListener(new Runnable(zzdxxVar) { // from class: com.google.android.gms.internal.ads.zzeoy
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
        zzdor zzdorVar = this.zzc;
        zzczo zzczoVar = new zzczo(zzfmbVar, zzflqVar, null);
        Context context = this.zza;
        VersionInfoParcel versionInfoParcel = this.zzf;
        boolean z = this.zzh;
        zzbqv zzbqvVar = this.zzg;
        final zzdnl zzd = zzdorVar.zzd(zzczoVar, new zzdno(new zzeox(context, versionInfoParcel, zzchaVar, zzflqVar, zza, zzfmjVar, z, zzbqvVar, this.zzi, this.zzk), zza));
        zzchaVar.zzc(zzd);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_AD_COMPONENT_CREATION_END.zza(), this.zzj);
        }
        zzd.zzd().zzq(new zzdew() { // from class: com.google.android.gms.internal.ads.zzeou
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
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && zzd.zzl().zza(true)) {
            str = zzcnq.zza(str, zzcnq.zzb(zzflqVar));
        }
        zzdxs zzk = zzd.zzk();
        zzbqv zzbqvVar2 = true != z ? null : zzbqvVar;
        zzear zzearVar = this.zzj;
        zzk.zzi(zza, true, zzbqvVar2, zzearVar);
        zzd.zzk();
        return zzheh.zzk(zzdxs.zzj(zza, zzflvVar.zzb, str, zzearVar, zzdorVar.zzc()), new zzgvq(this) { // from class: com.google.android.gms.internal.ads.zzeov
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj2) {
                zzcly zzclyVar = zza;
                if (zzflqVar.zzM) {
                    zzclyVar.zzav();
                }
                zzdnl zzdnlVar = zzd;
                zzclyVar.zzJ();
                zzclyVar.onPause();
                return zzdnlVar.zzh();
            }
        }, this.zze);
    }
}
