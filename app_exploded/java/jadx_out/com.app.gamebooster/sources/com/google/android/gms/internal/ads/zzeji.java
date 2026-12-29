package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final /* synthetic */ class zzeji implements zzfpv {
    static final /* synthetic */ zzeji zza = new zzeji();

    private /* synthetic */ zzeji() {
    }

    @Override // com.google.android.gms.internal.ads.zzfpv
    public final /* synthetic */ Object zza(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        com.google.android.gms.ads.internal.util.zze.zza("Ad request signals:");
        com.google.android.gms.ads.internal.util.zze.zza(jSONObject.toString(2));
        return jSONObject;
    }
}
