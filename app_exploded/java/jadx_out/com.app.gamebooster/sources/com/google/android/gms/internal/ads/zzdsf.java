package com.google.android.gms.internal.ads;

import android.view.View;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdsf {
    private final zzeaw zza;

    public zzdsf(zzeaw zzeawVar) {
        this.zza = zzeawVar;
    }

    public final void zza(View view, zzflq zzflqVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoX)).booleanValue() || view == null) {
            return;
        }
        String str = true != com.google.android.gms.ads.internal.util.zzab.zza(view) ? "0" : "1";
        zzeav zza = this.zza.zza();
        zza.zzc("action", "hcp");
        zza.zzc("hcp", str);
        zza.zzb(zzflqVar);
        zza.zzd();
    }
}
