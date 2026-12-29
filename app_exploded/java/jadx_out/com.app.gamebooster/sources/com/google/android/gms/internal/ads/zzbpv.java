package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbpv implements zzbqs {
    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcly zzclyVar = (zzcly) obj;
        try {
            String str = (String) map.get("enabled");
            zzbqs zzbqsVar = zzbqr.zza;
            if (!zzgvh.zze("true", str) && !zzgvh.zze("false", str)) {
                return;
            }
            zzgez.zza(zzclyVar.getContext()).zzd(Boolean.parseBoolean(str));
        } catch (IOException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled");
        }
    }
}
