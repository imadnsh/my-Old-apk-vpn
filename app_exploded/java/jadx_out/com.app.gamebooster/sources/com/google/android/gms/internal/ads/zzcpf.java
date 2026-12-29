package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzcpf implements zzipf {
    private final zzipo zza;

    private zzcpf(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
    }

    public static zzcpf zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzcpf(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set singleton = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcw)).booleanValue() ? Collections.singleton(new zzdmb((zzedj) this.zza.zzb(), zzfpl.zzc())) : Collections.EMPTY_SET;
        zzipn.zzb(singleton);
        return singleton;
    }
}
