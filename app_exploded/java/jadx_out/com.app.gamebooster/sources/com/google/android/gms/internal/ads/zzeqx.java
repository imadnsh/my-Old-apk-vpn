package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzeqx {
    private zzeqo zza;

    public zzeqx() {
    }

    public static zzeqx zza(zzeqo zzeqoVar) {
        return new zzeqx(zzeqoVar);
    }

    public final zzeqo zzb(Clock clock, zzeqq zzeqqVar, zzeni zzeniVar, zzftx zzftxVar) {
        zzeqo zzeqoVar = this.zza;
        return zzeqoVar != null ? zzeqoVar : new zzeqo(clock, zzeqqVar, zzeniVar, zzftxVar);
    }

    private zzeqx(zzeqo zzeqoVar) {
        this.zza = zzeqoVar;
    }
}
