package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcty implements zzcsy {
    private final com.google.android.gms.ads.internal.util.zzg zza;

    public zzcty(com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zza = zzgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcsy
    public final void zza(Map map) {
        int intValue;
        String str = (String) map.get("total_inflight_ad_limit");
        if (str == null || (intValue = Float.valueOf(str).intValue()) <= 0) {
            return;
        }
        this.zza.zzS(intValue);
    }
}
