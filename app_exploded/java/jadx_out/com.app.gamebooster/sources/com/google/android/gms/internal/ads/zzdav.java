package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzdav implements zzipf {
    private final zzipo zza;

    private zzdav(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
    }

    public static zzdav zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzdav(zzipoVar, zzipoVar2);
    }

    public static zzdmb zzc(zzcva zzcvaVar, Executor executor) {
        return new zzdmb(zzcvaVar, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc((zzcva) this.zza.zzb(), zzfpl.zzc());
    }
}
