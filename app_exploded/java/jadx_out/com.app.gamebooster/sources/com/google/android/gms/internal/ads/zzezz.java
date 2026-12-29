package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzezz implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;

    private zzezz(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
    }

    public static zzezz zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        return new zzezz(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfbg zzb = ((zzfbi) this.zza).zzb();
        zzeyj zzeyjVar = (zzeyj) this.zzb.zzb();
        List list = (List) this.zzc.zzb();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.zzd.zzb();
        if (list.contains("60")) {
            return new zzfch(zzeyjVar, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoJ)).intValue(), scheduledExecutorService);
        }
        return new zzfch(zzb, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoJ)).intValue(), scheduledExecutorService);
    }
}
