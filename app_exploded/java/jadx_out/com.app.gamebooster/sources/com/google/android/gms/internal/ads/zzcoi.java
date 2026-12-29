package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzcoi implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzcoi(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzcoi zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzcoi(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcoh((zzcny) this.zza.zzb(), (zzeaw) this.zzb.zzb());
    }
}
