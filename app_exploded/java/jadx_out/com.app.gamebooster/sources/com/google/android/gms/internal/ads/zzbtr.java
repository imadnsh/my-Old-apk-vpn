package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface zzbtr extends zzbuc, zzbtq {
    @Override // com.google.android.gms.internal.ads.zzbuc
    void zza(String str);

    @Override // com.google.android.gms.internal.ads.zzbuc
    default void zzb(String str, JSONObject jSONObject) {
        zzc(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    default void zzc(String str, String str2) {
        zza(AbstractC8432xM.m35722h(new StringBuilder(MA2.m4656e(1, String.valueOf(str2).length(), str) + 2), str, "(", str2, ");"));
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    default void zzd(String str, JSONObject jSONObject) {
        StringBuilder m34593k = AbstractC13186t92.m34593k("(window.AFMA_ReceiveMessage || function() {})('", str, "',", jSONObject.toString(), ");");
        String sb = m34593k.toString();
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzd("Dispatching AFMA event: ".concat(sb));
        zza(m34593k.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzbtq
    default void zze(String str, Map map) {
        try {
            zzd(str, com.google.android.gms.ads.internal.client.zzay.zza().zzm(map));
        } catch (JSONException unused) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not convert parameters to JSON.");
        }
    }
}
