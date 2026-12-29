package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdut implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzdut(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        this.zza = zzipoVar2;
        this.zzb = zzipoVar3;
    }

    public static zzdut zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3) {
        return new zzdut(zzipoVar, zzipoVar2, zzipoVar3);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdus zzb() {
        return new zzdus(zzfpl.zzc(), ((zzduo) this.zza).zzb(), (zzear) this.zzb.zzb());
    }
}
