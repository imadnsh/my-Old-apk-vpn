package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbpz implements zzbqs {
    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcly zzclyVar = (zzcly) obj;
        if (zzclyVar.zzaz() != null) {
            zzclyVar.zzaz().zzK();
        }
        com.google.android.gms.ads.internal.overlay.zzm zzL = zzclyVar.zzL();
        if (zzL != null) {
            zzL.zza();
            return;
        }
        com.google.android.gms.ads.internal.overlay.zzm zzM = zzclyVar.zzM();
        if (zzM != null) {
            zzM.zza();
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("A GMSG tried to close something that wasn't an overlay.");
        }
    }
}
