package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzebp implements zzipf {
    private final zzebl zza;
    private final zzipo zzb;

    private zzebp(zzebl zzeblVar, zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzeblVar;
        this.zzb = zzipoVar;
    }

    public static zzebp zza(zzebl zzeblVar, zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzebp(zzeblVar, zzipoVar, zzipoVar2);
    }

    public static Set zzc(zzebl zzeblVar, zzebv zzebvVar, Executor executor) {
        Set zzd = zzebl.zzd(zzebvVar, executor);
        zzipn.zzb(zzd);
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc(this.zza, (zzebv) this.zzb.zzb(), zzfpl.zzc());
    }
}
