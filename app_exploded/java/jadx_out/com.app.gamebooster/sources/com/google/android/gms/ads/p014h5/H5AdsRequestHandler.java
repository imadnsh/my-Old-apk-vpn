package com.google.android.gms.ads.p014h5;

import android.content.Context;
import com.google.android.gms.internal.ads.zzbsb;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class H5AdsRequestHandler {
    private final zzbsb zza;

    public H5AdsRequestHandler(Context context, OnH5AdsEventListener onH5AdsEventListener) {
        this.zza = new zzbsb(context, onH5AdsEventListener);
    }

    public void clearAdObjects() {
        this.zza.zzb();
    }

    public boolean handleH5AdsRequest(String str) {
        return this.zza.zza(str);
    }

    public boolean shouldInterceptRequest(String str) {
        return zzbsb.zzc(str);
    }
}
