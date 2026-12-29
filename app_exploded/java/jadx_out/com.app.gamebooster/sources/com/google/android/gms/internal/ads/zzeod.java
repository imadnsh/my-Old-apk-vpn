package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzeod implements zzend {
    private final zzcxv zza;
    private final Context zzb;
    private final zzdxt zzc;
    private final zzfmj zzd;
    private final Executor zze;
    private final zzgvq zzf;
    private final zzear zzg;

    public zzeod(zzcxv zzcxvVar, Context context, Executor executor, zzdxt zzdxtVar, zzfmj zzfmjVar, zzgvq zzgvqVar, zzear zzearVar) {
        this.zzb = context;
        this.zza = zzcxvVar;
        this.zze = executor;
        this.zzc = zzdxtVar;
        this.zzd = zzfmjVar;
        this.zzf = zzgvqVar;
        this.zzg = zzearVar;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        zzflv zzflvVar = zzflqVar.zzs;
        return (zzflvVar == null || zzflvVar.zza == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final ListenableFuture zzb(final zzfmb zzfmbVar, final zzflq zzflqVar) {
        return zzheh.zzj(zzheh.zza(null), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeoc
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzeod.this.zzc(zzfmbVar, zzflqVar, obj);
            }
        }, this.zze);
    }

    public final /* synthetic */ ListenableFuture zzc(zzfmb zzfmbVar, zzflq zzflqVar, Object obj) {
        zzbji zzbjiVar = zzbjr.zzcY;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_WEBVIEW_CREATION_START.zza(), this.zzg);
        }
        Context context = this.zzb;
        com.google.android.gms.ads.internal.client.zzr zza = zzfmp.zza(context, zzflqVar.zzu);
        final zzcly zza2 = this.zzc.zza(zza, zzflqVar, zzfmbVar.zzb.zzb);
        zza2.zzaw(zzflqVar.zzW);
        View zza3 = (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjm)).booleanValue() && zzflqVar.zzag) ? zzcyk.zza(context, zza2.zzE(), zzflqVar) : new zzdxw(context, zza2.zzE(), (com.google.android.gms.ads.internal.util.zzat) this.zzf.apply(zzflqVar));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_WEBVIEW_CREATION_END.zza(), this.zzg);
        }
        zzcxv zzcxvVar = this.zza;
        final zzcwr zzf = zzcxvVar.zzf(new zzczo(zzfmbVar, zzflqVar, null), new zzcwx(zza3, zza2, new zzcyw() { // from class: com.google.android.gms.internal.ads.zzeny
            @Override // com.google.android.gms.internal.ads.zzcyw
            public final /* synthetic */ com.google.android.gms.ads.internal.client.zzea zza() {
                return zzcly.this.zzh();
            }
        }, zzfmp.zzb(zza)));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_AD_COMPONENT_CREATION_END.zza(), this.zzg);
        }
        zzdxs zzj = zzf.zzj();
        zzear zzearVar = this.zzg;
        zzj.zzi(zza2, false, null, zzearVar);
        zzdeu zzd = zzf.zzd();
        zzdew zzdewVar = new zzdew() { // from class: com.google.android.gms.internal.ads.zzenz
            @Override // com.google.android.gms.internal.ads.zzdew
            public final /* synthetic */ void zzds() {
                zzcly zzclyVar = zzcly.this;
                if (zzclyVar.zzP() != null) {
                    zzclyVar.zzP().zzq();
                }
            }
        };
        zzher zzherVar = zzcgv.zzh;
        zzd.zzq(zzdewVar, zzherVar);
        zzflv zzflvVar = zzflqVar.zzs;
        String str = zzflvVar.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && zzf.zzm().zza(true)) {
            str = zzcnq.zza(str, zzcnq.zzb(zzflqVar));
        }
        zzf.zzj();
        ListenableFuture zzj2 = zzdxs.zzj(zza2, zzflvVar.zzb, str, zzearVar, zzcxvVar.zze());
        if (zzflqVar.zzM) {
            zzj2.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzenx
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcly.this.zzav();
                }
            }, this.zze);
        }
        zzj2.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeoa
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzeod.this.zzd(zza2);
            }
        }, this.zze);
        return zzheh.zzk(zzj2, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzeob
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj2) {
                return zzcwr.this.zzi();
            }
        }, zzherVar);
    }

    public final /* synthetic */ void zzd(zzcly zzclyVar) {
        zzclyVar.zzJ();
        zzfmj zzfmjVar = this.zzd;
        zzcnf zzh = zzclyVar.zzh();
        com.google.android.gms.ads.internal.client.zzfw zzfwVar = zzfmjVar.zza;
        if (zzfwVar != null && zzh != null) {
            zzh.zzb(zzfwVar);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcc)).booleanValue() || zzclyVar.isAttachedToWindow()) {
            return;
        }
        zzclyVar.onPause();
        zzclyVar.zzaG(true);
    }
}
