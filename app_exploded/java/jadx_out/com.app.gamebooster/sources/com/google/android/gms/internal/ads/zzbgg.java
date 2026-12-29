package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AppEventListener;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbgg extends com.google.android.gms.ads.internal.client.zzck {
    private final AppEventListener zza;

    public zzbgg(AppEventListener appEventListener) {
        this.zza = appEventListener;
    }

    @Override // com.google.android.gms.ads.internal.client.zzcl
    public final void zza(String str, String str2) {
        this.zza.onAppEvent(str, str2);
    }

    public final AppEventListener zzb() {
        return this.zza;
    }
}
