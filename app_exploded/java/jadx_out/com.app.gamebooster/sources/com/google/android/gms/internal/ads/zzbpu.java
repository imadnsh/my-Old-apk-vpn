package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbpu implements zzbqs {
    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcly zzclyVar = (zzcly) obj;
        try {
            zzgfc.zzh(zzclyVar.getContext()).zzk();
            zzgfd.zzh(zzclyVar.getContext()).zzj();
            zzgfe.zza(zzclyVar.getContext()).zzb(null);
        } catch (IOException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "DefaultGmsgHandlers.ResetPaid");
        }
    }
}
