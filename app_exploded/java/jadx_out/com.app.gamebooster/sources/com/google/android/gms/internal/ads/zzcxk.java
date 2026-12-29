package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcxk implements zzipf {
    private final zzipo zza;

    private zzcxk(zzcwx zzcwxVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzcxk zza(zzcwx zzcwxVar, zzipo zzipoVar) {
        return new zzcxk(zzcwxVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set singleton = Collections.singleton(new zzdmb((zzcyn) this.zza.zzb(), zzcgv.zzh));
        zzipn.zzb(singleton);
        return singleton;
    }
}
