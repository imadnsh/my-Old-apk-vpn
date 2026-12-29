package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzghp implements zzipf {
    private final zzipo zza;

    private zzghp(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzghp zza(zzipo zzipoVar) {
        return new zzghp(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzghx((ExecutorService) this.zza.zzb());
    }
}
