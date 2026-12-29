package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdyb implements zzdex {
    private final zzcly zza;

    public zzdyb(zzcly zzclyVar) {
        this.zza = zzclyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zza(Context context) {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzclyVar.onPause();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zzb(Context context) {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzclyVar.onResume();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zzc(Context context) {
        zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            zzclyVar.destroy();
        }
    }
}
