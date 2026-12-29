package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzekb {
    private final zzcca zza;

    public zzekb(zzcca zzccaVar) {
        this.zza = zzccaVar;
    }

    public final void zza() {
        ListenableFuture zza = this.zza.zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziT)).booleanValue()) {
            zzcgy.zzb(zza, "persistFlags");
        } else {
            zzcgy.zza(zza, "persistFlags", zzcgv.zzh);
        }
    }
}
