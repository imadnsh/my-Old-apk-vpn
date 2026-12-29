package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfqx implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzfqx(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        this.zza = zzipoVar2;
        this.zzb = zzipoVar3;
    }

    public static zzfqx zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        return new zzfqx(zzipoVar, zzipoVar2, zzipoVar3);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzfqv(zzfpl.zzc(), (ScheduledExecutorService) this.zza.zzb(), ((zzfqy) this.zzb).zzb());
    }
}
