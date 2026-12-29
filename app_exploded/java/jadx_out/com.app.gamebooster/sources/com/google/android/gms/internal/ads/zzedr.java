package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzedr implements zzipf {
    private final zzipo zza;

    private zzedr(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
    }

    public static zzedr zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzedr(zzipoVar, zzipoVar2);
    }

    public static zzdmb zzc(zzedq zzedqVar, Executor executor) {
        return new zzdmb(zzedqVar, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc((zzedq) this.zza.zzb(), zzfpl.zzc());
    }
}
