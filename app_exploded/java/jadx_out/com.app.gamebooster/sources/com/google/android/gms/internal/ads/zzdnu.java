package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdnu implements zzipf {
    private final zzipo zza;

    private zzdnu(zzdno zzdnoVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdnu zza(zzdno zzdnoVar, zzipo zzipoVar) {
        return new zzdnu(zzdnoVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set singleton = Collections.singleton(new zzdmb((zzdcr) this.zza.zzb(), zzcgv.zzh));
        zzipn.zzb(singleton);
        return singleton;
    }
}
