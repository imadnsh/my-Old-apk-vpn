package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdnp implements zzipf {
    private final zzipo zza;

    private zzdnp(zzdno zzdnoVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdnp zza(zzdno zzdnoVar, zzipo zzipoVar) {
        return new zzdnp(zzdnoVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set singleton = Collections.singleton(new zzdmb((zzdcr) this.zza.zzb(), zzcgv.zzh));
        zzipn.zzb(singleton);
        return singleton;
    }
}
