package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcxh implements zzipf {
    private final zzcwx zza;
    private final zzipo zzb;

    private zzcxh(zzcwx zzcwxVar, zzipo zzipoVar) {
        this.zza = zzcwxVar;
        this.zzb = zzipoVar;
    }

    public static zzcxh zza(zzcwx zzcwxVar, zzipo zzipoVar) {
        return new zzcxh(zzcwxVar, zzipoVar);
    }

    public static Set zzc(zzcwx zzcwxVar, zzcyn zzcynVar) {
        Set singleton = Collections.singleton(new zzdmb(zzcynVar, zzcgv.zzh));
        zzipn.zzb(singleton);
        return singleton;
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc(this.zza, (zzcyn) this.zzb.zzb());
    }
}
