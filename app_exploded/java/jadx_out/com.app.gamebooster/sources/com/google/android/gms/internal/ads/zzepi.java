package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzepi implements zzenf {
    private final zzdyn zza;

    public zzepi(zzdyn zzdynVar) {
        this.zza = zzdynVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenf
    public final zzeng zza(String str, JSONObject jSONObject) throws zzfmq {
        return new zzeng(this.zza.zza(str, jSONObject), new zzeos(), str);
    }
}
