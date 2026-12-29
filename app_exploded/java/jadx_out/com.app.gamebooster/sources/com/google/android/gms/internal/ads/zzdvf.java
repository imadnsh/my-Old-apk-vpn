package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdvf {
    private final zzfmj zza;
    private final Executor zzb;
    private final zzdxt zzc;
    private final zzdwo zzd;
    private final Context zze;
    private final zzeaw zzf;
    private final zzftx zzg;
    private final zzelr zzh;
    private final zzdct zzi;
    private final zzear zzj;
    private final zzebz zzk;

    public zzdvf(zzfmj zzfmjVar, Executor executor, zzdxt zzdxtVar, Context context, zzeaw zzeawVar, zzftx zzftxVar, zzelr zzelrVar, zzdwo zzdwoVar, zzear zzearVar, zzebz zzebzVar, zzdct zzdctVar) {
        this.zza = zzfmjVar;
        this.zzb = executor;
        this.zzc = zzdxtVar;
        this.zze = context;
        this.zzf = zzeawVar;
        this.zzg = zzftxVar;
        this.zzh = zzelrVar;
        this.zzd = zzdwoVar;
        this.zzj = zzearVar;
        this.zzk = zzebzVar;
        this.zzi = zzdctVar;
    }

    private final void zzh(zzcly zzclyVar, zzcgz zzcgzVar) {
        com.google.android.gms.ads.internal.client.zzfw zzfwVar = this.zza.zza;
        if (zzfwVar != null && zzclyVar.zzh() != null) {
            zzclyVar.zzh().zzb(zzfwVar);
        }
        zzcgzVar.zzb();
    }

    private final void zzi(zzcly zzclyVar, com.google.android.gms.ads.internal.zzb zzbVar, zzcer zzcerVar) {
        zzebz zzebzVar;
        zzj(zzclyVar);
        zzclyVar.zzab("/video", zzbqr.zzl);
        zzclyVar.zzab("/videoMeta", zzbqr.zzm);
        zzclyVar.zzab("/precache", new zzckf());
        zzclyVar.zzab("/delayPageLoaded", zzbqr.zzp);
        zzclyVar.zzab("/instrument", zzbqr.zzn);
        zzclyVar.zzab("/log", zzbqr.zzg);
        zzclyVar.zzab("/click", zzbqr.zzb(null, null));
        if (this.zza.zzb != null) {
            zzclyVar.zzP().zzT(true);
            zzclyVar.zzab("/open", new zzbrg(true != ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpJ)).booleanValue() ? null : zzbVar, null, null, null, null, null, this.zzi));
        } else {
            zzclyVar.zzP().zzT(false);
        }
        if (com.google.android.gms.ads.internal.zzt.zzD().zzb(zzclyVar.getContext())) {
            Map hashMap = new HashMap();
            if (zzclyVar.zzC() != null) {
                hashMap = zzclyVar.zzC().zzaw;
            }
            zzclyVar.zzab("/logScionEvent", new zzbqy(zzclyVar.getContext(), hashMap));
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpJ)).booleanValue()) {
            zzclyVar.zzP().zzi(zzbVar);
            zzclyVar.zzP().zzj(zzcerVar);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziX)).booleanValue() || (zzebzVar = this.zzk) == null) {
            return;
        }
        zzclyVar.zzab("/onDeviceStorageEvent", new zzbra(zzebzVar));
    }

    private static final void zzj(zzcly zzclyVar) {
        zzclyVar.zzab("/videoClicked", zzbqr.zzh);
        zzclyVar.zzP().zzR(true);
        zzclyVar.zzab("/getNativeAdViewSignals", zzbqr.zzs);
        zzclyVar.zzab("/getNativeClickMeta", zzbqr.zzt);
    }

    public final ListenableFuture zza(final JSONObject jSONObject, final com.google.android.gms.ads.internal.zzb zzbVar, final zzcer zzcerVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            MA2.m4665n(zzeaf.NATIVE_ASSETS_LOADING_VIDEO_START.zza(), this.zzj);
        }
        ListenableFuture zza = zzheh.zza(null);
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzdva
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzdvf.this.zze(zzbVar, zzcerVar, obj);
            }
        };
        Executor executor = this.zzb;
        return zzheh.zzj(zzheh.zzj(zza, zzhdoVar, executor), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzdve
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzdvf.this.zzc(jSONObject, (zzcly) obj);
            }
        }, executor);
    }

    public final ListenableFuture zzb(final String str, final String str2, final zzflq zzflqVar, final zzflt zzfltVar, final com.google.android.gms.ads.internal.client.zzr zzrVar, final com.google.android.gms.ads.internal.zzb zzbVar, final zzcer zzcerVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            MA2.m4665n(zzeaf.NATIVE_ASSETS_LOADING_VIDEO_COMPOSITION_START.zza(), this.zzj);
        }
        return zzheh.zzj(zzheh.zza(null), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzduz
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzdvf.this.zzd(zzrVar, zzflqVar, zzfltVar, zzbVar, zzcerVar, str, str2, obj);
            }
        }, this.zzb);
    }

    public final /* synthetic */ ListenableFuture zzc(JSONObject jSONObject, final zzcly zzclyVar) {
        zzbtf zzbtfVar = this.zza.zzb;
        final zzcgz zza = zzcgz.zza(zzclyVar);
        if (zzbtfVar != null) {
            zzclyVar.zzaf(zzcoj.zze());
        } else {
            zzclyVar.zzaf(zzcoj.zzd());
        }
        zzclyVar.zzP().zzG(new zzcnv() { // from class: com.google.android.gms.internal.ads.zzdvd
            @Override // com.google.android.gms.internal.ads.zzcnv
            public final /* synthetic */ void zza(boolean z, int i, String str, String str2) {
                zzdvf.this.zzg(zzclyVar, zza, z, i, str, str2);
            }
        });
        zzclyVar.zzb("google.afma.nativeAds.renderVideo", jSONObject);
        return zza;
    }

    public final /* synthetic */ ListenableFuture zzd(com.google.android.gms.ads.internal.client.zzr zzrVar, zzflq zzflqVar, zzflt zzfltVar, com.google.android.gms.ads.internal.zzb zzbVar, zzcer zzcerVar, String str, String str2, Object obj) {
        final zzcly zza = this.zzc.zza(zzrVar, zzflqVar, zzfltVar);
        final zzcgz zza2 = zzcgz.zza(zza);
        if (this.zza.zzb != null) {
            zzi(zza, zzbVar, zzcerVar);
            zza.zzaf(zzcoj.zze());
        } else {
            zzdwl zza3 = this.zzd.zza();
            zzcnx zzP = zza.zzP();
            zzbji zzbjiVar = zzbjr.zzpJ;
            zzP.zzab(zza3, zza3, zza3, zza3, zza3, false, null, !((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue() ? new com.google.android.gms.ads.internal.zzb(this.zze, null, null) : zzbVar, null, true != ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue() ? null : zzcerVar, this.zzh, this.zzg, this.zzf, null, zza3, null, null, null, null, this.zzk, null, null, this.zzi);
            zzj(zza);
        }
        zza.zzP().zzG(new zzcnv() { // from class: com.google.android.gms.internal.ads.zzdvc
            @Override // com.google.android.gms.internal.ads.zzcnv
            public final /* synthetic */ void zza(boolean z, int i, String str3, String str4) {
                zzdvf.this.zzf(zza, zza2, z, i, str3, str4);
            }
        });
        zza.zzau(str, str2, null);
        return zza2;
    }

    public final /* synthetic */ ListenableFuture zze(com.google.android.gms.ads.internal.zzb zzbVar, zzcer zzcerVar, Object obj) {
        zzcly zza = this.zzc.zza(com.google.android.gms.ads.internal.client.zzr.zzb(), null, null);
        final zzcgz zza2 = zzcgz.zza(zza);
        zzi(zza, zzbVar, zzcerVar);
        zza.zzP().zzH(new zzcnw() { // from class: com.google.android.gms.internal.ads.zzdvb
            @Override // com.google.android.gms.internal.ads.zzcnw
            public final /* synthetic */ void zza() {
                zzcgz.this.zzb();
            }
        });
        zza.loadUrl((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeU));
        return zza2;
    }

    public final /* synthetic */ void zzf(zzcly zzclyVar, zzcgz zzcgzVar, boolean z, int i, String str, String str2) {
        if (z) {
            com.google.android.gms.ads.internal.client.zzfw zzfwVar = this.zza.zza;
            if (zzfwVar != null && zzclyVar.zzh() != null) {
                zzclyVar.zzh().zzb(zzfwVar);
            }
            zzcgzVar.zzb();
            return;
        }
        int length = String.valueOf(i).length();
        StringBuilder sb = new StringBuilder(length + 63 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
        MA2.m4664m(i, "Html video Web View failed to load. Error code: ", ", Description: ", str, sb);
        zzcgzVar.zzd(new zzeqs(1, AbstractC0804Lz.m4595l(", Failing URL: ", str2, sb)));
    }

    public final /* synthetic */ void zzg(zzcly zzclyVar, zzcgz zzcgzVar, boolean z, int i, String str, String str2) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfd)).booleanValue()) {
            zzh(zzclyVar, zzcgzVar);
            return;
        }
        if (z) {
            zzh(zzclyVar, zzcgzVar);
            return;
        }
        int length = String.valueOf(i).length();
        StringBuilder sb = new StringBuilder(length + 64 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
        MA2.m4664m(i, "Native Video WebView failed to load. Error code: ", ", Description: ", str, sb);
        zzcgzVar.zzd(new zzeqs(1, AbstractC0804Lz.m4595l(", Failing URL: ", str2, sb)));
    }
}
