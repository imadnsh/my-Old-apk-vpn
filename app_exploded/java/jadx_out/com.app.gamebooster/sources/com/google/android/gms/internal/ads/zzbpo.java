package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbpo implements zzbqs {
    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        JSONObject zzd;
        zzcly zzclyVar = (zzcly) obj;
        zzbmt zzar = zzclyVar.zzar();
        if (zzar == null || (zzd = zzar.zzd()) == null) {
            zzclyVar.zzd("nativeClickMetaReady", new JSONObject());
        } else {
            zzclyVar.zzd("nativeClickMetaReady", zzd);
        }
    }
}
