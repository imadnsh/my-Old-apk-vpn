package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzeri implements zzenf {
    private final Map zza = new HashMap();
    private final zzdyn zzb;

    public zzeri(zzdyn zzdynVar) {
        this.zzb = zzdynVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenf
    public final zzeng zza(String str, JSONObject jSONObject) throws zzfmq {
        zzeng zzengVar;
        synchronized (this) {
            try {
                Map map = this.zza;
                zzengVar = (zzeng) map.get(str);
                if (zzengVar == null) {
                    zzengVar = new zzeng(this.zzb.zza(str, jSONObject), new zzeot(), str);
                    map.put(str, zzengVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzengVar;
    }
}
