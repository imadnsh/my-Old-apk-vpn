package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzddy implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;

    private zzddy(zzddx zzddxVar, zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
    }

    public static zzddy zza(zzddx zzddxVar, zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        return new zzddy(zzddxVar, zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzddx.zza((Context) this.zza.zzb(), ((zzcpn) this.zzb).zza(), ((zzczp) this.zzc).zza(), zzcro.zzc());
    }
}
