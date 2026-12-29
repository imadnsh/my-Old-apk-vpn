package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcom implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzcom(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzcom zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzcom(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcol((zzcny) this.zza.zzb(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
