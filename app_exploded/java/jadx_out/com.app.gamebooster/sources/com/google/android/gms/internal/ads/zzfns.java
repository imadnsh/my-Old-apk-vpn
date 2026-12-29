package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfns implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzfns(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzfns zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzfns(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzfnr(((zzcox) this.zza).zza(), ((zzcpq) this.zzb).zzb());
    }
}
