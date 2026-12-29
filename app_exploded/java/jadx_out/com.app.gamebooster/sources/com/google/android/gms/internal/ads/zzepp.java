package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5115lf;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzepp implements zzepj {
    private final zzdpn zza;
    private final zzher zzb;
    private final zzdty zzc;
    private final zzfni zzd;
    private final zzdwo zze;
    private final zzear zzf;
    private final VersionInfoParcel zzg;
    private final Context zzh;
    private final zzcen zzi;

    public zzepp(zzdpn zzdpnVar, zzher zzherVar, zzdty zzdtyVar, zzfni zzfniVar, zzdwo zzdwoVar, zzear zzearVar, VersionInfoParcel versionInfoParcel, Context context, zzcen zzcenVar) {
        this.zzg = versionInfoParcel;
        this.zzh = context;
        this.zzi = zzcenVar;
        this.zza = zzdpnVar;
        this.zzb = zzherVar;
        this.zzc = zzdtyVar;
        this.zzd = zzfniVar;
        this.zze = zzdwoVar;
        this.zzf = zzearVar;
    }

    private final ListenableFuture zzg(final zzfmb zzfmbVar, final zzflq zzflqVar, final JSONObject jSONObject) {
        com.google.android.gms.ads.internal.zzb zzbVar;
        zzcer zzcerVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcY)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_WEBVIEW_CREATION_START.zza(), this.zzf);
        }
        final ListenableFuture zzb = this.zzd.zzb();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpJ)).booleanValue()) {
            Context context = this.zzh;
            zzcer zza = zzddx.zza(context, this.zzg, zzflqVar, this.zzi);
            zzbVar = new com.google.android.gms.ads.internal.zzb(context, zza, null);
            zzcerVar = zza;
        } else {
            zzbVar = new com.google.android.gms.ads.internal.zzb(this.zzh, null, null);
            zzcerVar = null;
        }
        final com.google.android.gms.ads.internal.zzb zzbVar2 = zzbVar;
        final zzcer zzcerVar2 = zzcerVar;
        final ListenableFuture zza2 = this.zzc.zza(zzfmbVar, zzflqVar, jSONObject, zzbVar2, zzcerVar2);
        return zzheh.zzo(zzb, zza2).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzepn
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzepp.this.zzf(zza2, zzb, zzfmbVar, zzflqVar, jSONObject, zzbVar2, zzcerVar2);
            }
        }, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        zzflv zzflvVar = zzflqVar.zzs;
        return (zzflvVar == null || zzflvVar.zzc == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final ListenableFuture zzb(final zzfmb zzfmbVar, final zzflq zzflqVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcX)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_NATIVE_ADS_NATIVE_JS_WEBVIEW_START.zza(), this.zzf);
        }
        ListenableFuture zzb = this.zzd.zzb();
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzepo
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzepp.this.zzc(zzflqVar, (zzdwi) obj);
            }
        };
        zzher zzherVar = this.zzb;
        return zzheh.zzj(zzheh.zzj(zzb, zzhdoVar, zzherVar), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzepk
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzepp.this.zzd(zzfmbVar, zzflqVar, (JSONArray) obj);
            }
        }, zzherVar);
    }

    public final /* synthetic */ ListenableFuture zzc(zzflq zzflqVar, final zzdwi zzdwiVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcX)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_NATIVE_ADS_PREPROCESS_START.zza(), this.zzf);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isNonagon", true);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzki)).booleanValue() && PlatformVersion.isAtLeastR()) {
            jSONObject.put("skipDeepLinkValidation", true);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(C5115lf.f35640n, zzflqVar.zzs.zzc);
        jSONObject2.put("sdk_params", jSONObject);
        return zzheh.zzj(zzdwiVar.zzc("google.afma.nativeAds.preProcessJson", jSONObject2), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzepl
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzepp.this.zze(zzdwiVar, (JSONObject) obj);
            }
        }, this.zzb);
    }

    public final /* synthetic */ ListenableFuture zzd(zzfmb zzfmbVar, zzflq zzflqVar, JSONArray jSONArray) {
        if (jSONArray.length() == 0) {
            return zzheh.zzc(new zzefo(3));
        }
        int i = zzfmbVar.zza.zza.zzl;
        if (i <= 1) {
            return zzheh.zzk(zzg(zzfmbVar, zzflqVar, jSONArray.getJSONObject(0)), zzepm.zza, this.zzb);
        }
        int length = jSONArray.length();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcZ)).booleanValue()) {
            this.zzf.zzd("nsl", String.valueOf(length));
        }
        this.zzd.zza(Math.min(length, i));
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < length) {
                arrayList.add(zzg(zzfmbVar, zzflqVar, jSONArray.getJSONObject(i2)));
            } else {
                arrayList.add(zzheh.zzc(new zzefo(3)));
            }
        }
        return zzheh.zza(arrayList);
    }

    public final /* synthetic */ ListenableFuture zze(zzdwi zzdwiVar, JSONObject jSONObject) {
        this.zzd.zzc(zzheh.zza(zzdwiVar));
        if (!jSONObject.optBoolean("success")) {
            throw new zzbvb("process json failed");
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcX)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_NATIVE_ADS_PREPROCESS_END.zza(), this.zzf);
        }
        return zzheh.zza(jSONObject.getJSONObject("json").getJSONArray("ads"));
    }

    public final /* synthetic */ zzdqz zzf(ListenableFuture listenableFuture, ListenableFuture listenableFuture2, zzfmb zzfmbVar, zzflq zzflqVar, JSONObject jSONObject, com.google.android.gms.ads.internal.zzb zzbVar, zzcer zzcerVar) {
        zzdre zzdreVar = (zzdre) listenableFuture.get();
        zzdwi zzdwiVar = (zzdwi) listenableFuture2.get();
        zzbji zzbjiVar = zzbjr.zzcY;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_WEBVIEW_CREATION_END.zza(), this.zzf);
        }
        zzdrf zzd = this.zza.zzd(new zzczo(zzfmbVar, zzflqVar, null), new zzdrp(zzdreVar), new zzdqa(jSONObject, zzdwiVar, zzbVar, zzcerVar));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            long currentTimeMillis = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
            zzear zzearVar = this.zzf;
            zzearVar.zzf(zzeaf.RENDERING_AD_COMPONENT_CREATION_END.zza(), currentTimeMillis);
            zzearVar.zzf(zzeaf.RENDERING_CONFIGURE_WEBVIEW_START.zza(), currentTimeMillis);
        }
        zzd.zzi().zzb();
        zzd.zzj().zza(zzdwiVar);
        zzd.zzk().zza(zzdreVar.zzT());
        zzd.zzl().zza(this.zze, zzdreVar.zzU());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_CONFIGURE_WEBVIEW_END.zza(), this.zzf);
        }
        return zzd.zzh();
    }
}
