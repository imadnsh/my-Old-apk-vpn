package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfbs implements zzfdt {
    public final zzflp zza;

    public zzfbs(zzflp zzflpVar) {
        this.zza = zzflpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdt
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        zzflp zzflpVar = this.zza;
        if (zzflpVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznO)).booleanValue()) {
                return;
            }
            bundle.putBoolean("render_in_browser", zzflpVar.zzb());
            bundle.putBoolean("disable_ml", zzflpVar.zzc());
        }
    }
}
