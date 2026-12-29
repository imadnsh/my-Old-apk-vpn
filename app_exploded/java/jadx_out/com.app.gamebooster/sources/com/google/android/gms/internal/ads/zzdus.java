package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdus {
    private final Executor zza;
    private final zzdun zzb;
    private final zzear zzc;

    public zzdus(Executor executor, zzdun zzdunVar, zzear zzearVar) {
        this.zza = executor;
        this.zzb = zzdunVar;
        this.zzc = zzearVar;
    }

    public final ListenableFuture zza(JSONObject jSONObject, String str) {
        ListenableFuture zza;
        JSONArray optJSONArray = jSONObject.optJSONArray("custom_assets");
        if (optJSONArray == null) {
            return zzheh.zza(Collections.EMPTY_LIST);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            MA2.m4665n(zzeaf.NATIVE_ASSETS_LOADING_CUSTOM_START.zza(), this.zzc);
        }
        ArrayList arrayList = new ArrayList();
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject == null) {
                zza = zzheh.zza(null);
            } else {
                final String optString = optJSONObject.optString("name");
                if (optString == null) {
                    zza = zzheh.zza(null);
                } else {
                    String optString2 = optJSONObject.optString("type");
                    zza = "string".equals(optString2) ? zzheh.zza(new zzdup(optString, optJSONObject.optString("string_value"))) : "image".equals(optString2) ? zzheh.zzk(this.zzb.zza(optJSONObject, "image_value", null), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzduq
                        @Override // com.google.android.gms.internal.ads.zzgvq
                        public final /* synthetic */ Object apply(Object obj) {
                            return new zzdup(optString, (zzbmr) obj);
                        }
                    }, this.zza) : zzheh.zza(null);
                }
            }
            arrayList.add(zza);
        }
        return zzheh.zzk(zzheh.zzm(arrayList), zzdur.zza, this.zza);
    }
}
