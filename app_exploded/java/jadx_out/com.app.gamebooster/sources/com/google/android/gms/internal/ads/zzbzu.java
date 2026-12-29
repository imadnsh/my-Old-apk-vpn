package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nativead.NativeAd;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzbzu extends zzboq {
    private final NativeAd.OnNativeAdLoadedListener zza;

    public zzbzu(NativeAd.OnNativeAdLoadedListener onNativeAdLoadedListener) {
        this.zza = onNativeAdLoadedListener;
    }

    @Override // com.google.android.gms.internal.ads.zzbor
    public final void zze(zzbox zzboxVar) {
        this.zza.onNativeAdLoaded(new zzbzp(zzboxVar));
    }
}
