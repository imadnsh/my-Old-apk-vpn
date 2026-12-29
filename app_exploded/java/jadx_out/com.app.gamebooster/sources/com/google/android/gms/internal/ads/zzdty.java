package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.GD0;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdty {
    private final zzher zza;
    private final zzdun zzb;
    private final zzdus zzc;
    private final zzear zzd;

    public zzdty(zzher zzherVar, zzdun zzdunVar, zzdus zzdusVar, zzear zzearVar) {
        this.zza = zzherVar;
        this.zzb = zzdunVar;
        this.zzc = zzdusVar;
        this.zzd = zzearVar;
    }

    private final ListenableFuture zze(ListenableFuture listenableFuture, zzeaf zzeafVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            zzheh.zzs(listenableFuture, new zzdtv(this, zzeafVar), this.zza);
        }
        return listenableFuture;
    }

    private static final boolean zzf(JSONObject jSONObject) {
        return jSONObject.optInt("template_id") == 3;
    }

    public final ListenableFuture zza(final zzfmb zzfmbVar, final zzflq zzflqVar, final JSONObject jSONObject, com.google.android.gms.ads.internal.zzb zzbVar, zzcer zzcerVar) {
        ListenableFuture zza;
        JSONArray optJSONArray;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcX)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_NATIVE_ASSETS_LOADING_START.zza(), this.zzd);
        }
        final ListenableFuture submit = this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzdtx
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzdty.this.zzb(zzfmbVar, zzflqVar, jSONObject);
            }
        });
        zze(submit, zzeaf.NATIVE_ASSETS_LOADING_BASIC_END);
        zzdun zzdunVar = this.zzb;
        final ListenableFuture zzb = zzdunVar.zzb(jSONObject, "images", zzeaf.NATIVE_ASSETS_LOADING_IMAGE_START);
        zze(zzb, zzeaf.NATIVE_ASSETS_LOADING_IMAGE_END);
        zzflt zzfltVar = zzfmbVar.zzb.zzb;
        final ListenableFuture zzc = zzdunVar.zzc(jSONObject, "images", zzflqVar, zzfltVar, zzbVar, zzcerVar);
        zze(zzc, zzeaf.NATIVE_ASSETS_LOADING_IMAGE_COMPOSITION_END);
        final ListenableFuture zza2 = zzdunVar.zza(jSONObject, "secondary_image", zzeaf.NATIVE_ASSETS_LOADING_LOGO_START);
        zze(zza2, zzeaf.NATIVE_ASSETS_LOADING_LOGO_END);
        final ListenableFuture zza3 = zzdunVar.zza(jSONObject, "app_icon", zzeaf.NATIVE_ASSETS_LOADING_ICON_START);
        zze(zza3, zzeaf.NATIVE_ASSETS_LOADING_ICON_END);
        final ListenableFuture zzd = zzdunVar.zzd(jSONObject, "attribution", zzeaf.NATIVE_ASSETS_LOADING_ATTRIBUTION_START);
        zze(zzd, zzeaf.NATIVE_ASSETS_LOADING_ATTRIBUTION_END);
        final ListenableFuture zzg = zzdunVar.zzg(jSONObject, zzflqVar, zzfltVar, zzbVar, zzcerVar);
        zze(zzg, zzeaf.NATIVE_ASSETS_LOADING_VIDEO_END);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpb)).booleanValue() && jSONObject.has("video")) {
            JSONObject optJSONObject = jSONObject.optJSONObject("video");
            if (optJSONObject.has(HandleInvocationsFromAdViewer.KEY_FLAGS) && (optJSONArray = optJSONObject.optJSONArray(HandleInvocationsFromAdViewer.KEY_FLAGS)) != null) {
                int i = 0;
                while (true) {
                    if (i >= optJSONArray.length()) {
                        break;
                    }
                    JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                    if (optJSONObject2 == null || !optJSONObject2.optString("key").equals("afma_video_player_type")) {
                        i++;
                    } else {
                        try {
                            if (Integer.parseInt(optJSONObject2.optString("value")) == 3) {
                                zza = this.zzb.zzf(zzg);
                                zze(zza, zzeaf.NATIVE_ASSETS_LOADING_MEDIA_END);
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
            }
        }
        zza = zzheh.zza(new Bundle());
        final ListenableFuture zza4 = this.zzc.zza(jSONObject, "custom_assets");
        zze(zza4, zzeaf.NATIVE_ASSETS_LOADING_CUSTOM_END);
        final ListenableFuture zze = this.zzb.zze(jSONObject, zzbVar, zzcerVar);
        zze(zze, zzeaf.NATIVE_ASSETS_LOADING_OMID_END);
        ArrayList arrayList = new ArrayList();
        arrayList.add(submit);
        arrayList.add(zzb);
        arrayList.add(zzc);
        arrayList.add(zza2);
        arrayList.add(zza3);
        arrayList.add(zzd);
        arrayList.add(zzg);
        arrayList.add(zza);
        arrayList.add(zza4);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgE)).booleanValue() || zzf(jSONObject)) {
            arrayList.add(zze);
        }
        final ListenableFuture listenableFuture = zza;
        return zzheh.zzn(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzdtw
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzdty.this.zzc(submit, zzb, zza3, zza2, zzd, jSONObject, zzg, listenableFuture, zzc, zze, zza4);
            }
        }, this.zza);
    }

    public final /* synthetic */ zzdre zzb(zzfmb zzfmbVar, zzflq zzflqVar, JSONObject jSONObject) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            MA2.m4665n(zzeaf.NATIVE_ASSETS_LOADING_BASIC_START.zza(), this.zzd);
        }
        zzdre zzdreVar = new zzdre();
        zzdreVar.zza(jSONObject.optInt("template_id", -1));
        zzdreVar.zzl(jSONObject.optString("custom_template_id"));
        JSONObject optJSONObject = jSONObject.optJSONObject("omid_settings");
        zzdreVar.zzv(optJSONObject != null ? optJSONObject.optString("omid_partner_name") : null);
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        if (!zzfmjVar.zzh.contains(Integer.toString(zzdreVar.zzx()))) {
            int zzx = zzdreVar.zzx();
            throw new zzeqs(1, AbstractC13186t92.m34591i(zzx, "Invalid template ID: ", new StringBuilder(String.valueOf(zzx).length() + 21)));
        }
        if (zzdreVar.zzx() == 3) {
            if (zzdreVar.zzS() == null) {
                throw new zzeqs(1, "No custom template id for custom template ad response.");
            }
            if (!zzfmjVar.zzi.contains(zzdreVar.zzS())) {
                throw new zzeqs(1, "Unexpected custom template id in the response.");
            }
        }
        zzdreVar.zzi(jSONObject.optDouble("rating", -1.0d));
        String optString = jSONObject.optString("headline", null);
        if (zzflqVar.zzM) {
            com.google.android.gms.ads.internal.zzt.zzc();
            String zzB = com.google.android.gms.ads.internal.util.zzs.zzB();
            optString = GD0.m2530l(zzB, " : ", new StringBuilder(MA2.m4657f(3, zzB) + String.valueOf(optString).length()), optString);
        }
        zzdreVar.zzs("headline", optString);
        zzdreVar.zzs("body", jSONObject.optString("body", null));
        zzdreVar.zzs("call_to_action", jSONObject.optString("call_to_action", null));
        zzdreVar.zzs(C5126m4.i.f35951X, jSONObject.optString(C5126m4.i.f35951X, null));
        zzdreVar.zzs("price", jSONObject.optString("price", null));
        zzdreVar.zzs(C5126m4.i.f35929I0, jSONObject.optString(C5126m4.i.f35929I0, null));
        return zzdreVar;
    }

    public final /* synthetic */ zzdre zzc(ListenableFuture listenableFuture, ListenableFuture listenableFuture2, ListenableFuture listenableFuture3, ListenableFuture listenableFuture4, ListenableFuture listenableFuture5, JSONObject jSONObject, ListenableFuture listenableFuture6, ListenableFuture listenableFuture7, ListenableFuture listenableFuture8, ListenableFuture listenableFuture9, ListenableFuture listenableFuture10) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcX)).booleanValue()) {
            MA2.m4665n(zzeaf.RENDERING_NATIVE_ASSETS_LOADING_END.zza(), this.zzd);
        }
        zzdre zzdreVar = (zzdre) listenableFuture.get();
        zzdreVar.zzd((List) listenableFuture2.get());
        zzdreVar.zzj((zzbng) listenableFuture3.get());
        zzdreVar.zzk((zzbng) listenableFuture4.get());
        zzdreVar.zzc((zzbmz) listenableFuture5.get());
        zzdreVar.zze(zzdun.zzl(jSONObject));
        zzdreVar.zzf(zzdun.zzk(jSONObject));
        zzcly zzclyVar = (zzcly) listenableFuture6.get();
        if (zzclyVar != null) {
            zzdreVar.zzm(zzclyVar);
            zzdreVar.zzg(zzclyVar.zzE());
            zzdreVar.zzb(zzclyVar.zzh());
        }
        zzdreVar.zzH().putAll((Bundle) listenableFuture7.get());
        zzcly zzclyVar2 = (zzcly) listenableFuture8.get();
        if (zzclyVar2 != null) {
            zzdreVar.zzn(zzclyVar2);
            zzdreVar.zzh(zzclyVar2.zzE());
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgE)).booleanValue() || zzf(jSONObject)) {
            zzcly zzclyVar3 = (zzcly) listenableFuture9.get();
            if (zzclyVar3 != null) {
                zzdreVar.zzo(zzclyVar3);
            }
        } else {
            zzdreVar.zzp(listenableFuture9);
            zzdreVar.zzr(new zzcha());
        }
        for (zzdup zzdupVar : (List) listenableFuture10.get()) {
            if (zzdupVar.zza != 1) {
                zzdreVar.zzt(zzdupVar.zzb, zzdupVar.zzd);
            } else {
                zzdreVar.zzs(zzdupVar.zzb, zzdupVar.zzc);
            }
        }
        return zzdreVar;
    }

    public final /* synthetic */ zzear zzd() {
        return this.zzd;
    }
}
