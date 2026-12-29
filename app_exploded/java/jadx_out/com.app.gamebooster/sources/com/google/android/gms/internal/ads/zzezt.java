package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzezt implements zzipf {
    private final zzipo zza;

    private zzezt(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar2;
    }

    public static zzezt zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzezt(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgzl zzh;
        zzeyl zzc = zzeyn.zzc();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.zza.zzb();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfn)).booleanValue()) {
            zzh = zzgzl.zzi(new zzfch(zzc, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfo)).intValue(), scheduledExecutorService));
        } else {
            zzh = zzgzl.zzh();
        }
        zzipn.zzb(zzh);
        return zzh;
    }
}
