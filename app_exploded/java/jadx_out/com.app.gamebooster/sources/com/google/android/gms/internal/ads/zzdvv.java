package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Map;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdvv implements zzbqs {
    private final zzboh zza;
    private final zzdwi zzb;
    private final zzioz zzc;

    public zzdvv(zzdro zzdroVar, zzdre zzdreVar, zzdwi zzdwiVar, zzioz zziozVar) {
        this.zza = zzdroVar.zzg(zzdreVar.zzS());
        this.zzb = zzdwiVar;
        this.zzc = zziozVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final void zza(Object obj, Map map) {
        String str = (String) map.get("asset");
        try {
            this.zza.zze((zzbnx) this.zzc.zzb(), str);
        } catch (RemoteException e) {
            String m2530l = GD0.m2530l("Failed to call onCustomClick for asset ", str, new StringBuilder(String.valueOf(str).length() + 40), ".");
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj(m2530l, e);
        }
    }

    public final void zzb() {
        if (this.zza == null) {
            return;
        }
        this.zzb.zzd("/nativeAdCustomClick", this);
    }
}
