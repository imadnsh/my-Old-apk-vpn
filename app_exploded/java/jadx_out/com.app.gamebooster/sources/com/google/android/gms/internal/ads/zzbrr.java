package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.p014h5.OnH5AdsEventListener;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbrr extends zzbrt {
    private final OnH5AdsEventListener zza;

    public zzbrr(OnH5AdsEventListener onH5AdsEventListener) {
        this.zza = onH5AdsEventListener;
    }

    @Override // com.google.android.gms.internal.ads.zzbru
    public final void zza(String str) {
        this.zza.onH5AdsEvent(str);
    }
}
