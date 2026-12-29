package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdvl implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzdvl(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzdvl zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzdvl(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdvk((zzdqz) this.zza.zzb(), ((zzdrw) this.zzb).zza());
    }
}
