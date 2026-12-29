package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.preload.PreloadCallback;
import com.google.android.gms.ads.preload.PreloadConfiguration;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzen extends zzca {
    final /* synthetic */ PreloadCallback zza;

    public zzen(zzeu zzeuVar, PreloadCallback preloadCallback) {
        this.zza = preloadCallback;
        Objects.requireNonNull(zzeuVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzcb
    public final void zze(zzfp zzfpVar) {
        PreloadConfiguration zzt = com.google.android.gms.ads.internal.util.client.zzf.zzt(zzfpVar);
        if (zzt != null) {
            this.zza.onAdsAvailable(zzt);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzcb
    public final void zzf(zzfp zzfpVar) {
        PreloadConfiguration zzt = com.google.android.gms.ads.internal.util.client.zzf.zzt(zzfpVar);
        if (zzt != null) {
            this.zza.onAdsExhausted(zzt);
        }
    }
}
