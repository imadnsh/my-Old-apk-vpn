package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcsw {
    private final Map zza;
    private final Map zzb;

    public zzcsw(Map map, Map map2) {
        this.zza = map;
        this.zzb = map2;
    }

    public final void zza(zzfmb zzfmbVar) throws Exception {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        for (zzflz zzflzVar : zzfmbVar.zzb.zzc) {
            Map map = this.zza;
            String str = zzflzVar.zza;
            if (!map.containsKey(str) || (jSONObject2 = zzflzVar.zzb) == null) {
                Map map2 = this.zzb;
                if (map2.containsKey(str) && (jSONObject = zzflzVar.zzb) != null) {
                    zzcsy zzcsyVar = (zzcsy) map2.get(str);
                    HashMap hashMap = new HashMap();
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String optString = jSONObject.optString(next);
                        if (optString != null) {
                            hashMap.put(next, optString);
                        }
                    }
                    zzcsyVar.zza(hashMap);
                }
            } else {
                ((zzcsz) map.get(str)).zza(jSONObject2);
            }
        }
    }
}
