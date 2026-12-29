package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdpo implements zzipf {
    private final zzipo zza;

    private zzdpo(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdpo zza(zzipo zzipoVar) {
        return new zzdpo(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set singleton = ((zzdpl) this.zza).zza().zzd() != null ? Collections.singleton("banner") : Collections.EMPTY_SET;
        zzipn.zzb(singleton);
        return singleton;
    }
}
