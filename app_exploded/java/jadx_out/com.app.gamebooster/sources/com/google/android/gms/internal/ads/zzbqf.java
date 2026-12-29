package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbqf implements zzbqs {
    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcly zzclyVar = (zzcly) obj;
        if (map.containsKey("start")) {
            zzclyVar.zzP().zzr();
        } else if (map.containsKey("stop")) {
            zzclyVar.zzP().zzs();
        } else if (map.containsKey("cancel")) {
            zzclyVar.zzP().zzt();
        }
    }
}
