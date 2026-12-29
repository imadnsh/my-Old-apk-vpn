package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdwv implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzdwv(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzdwv zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzdwv(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdwu((zzdfj) this.zza.zzb(), ((zzczp) this.zzb).zza());
    }
}
