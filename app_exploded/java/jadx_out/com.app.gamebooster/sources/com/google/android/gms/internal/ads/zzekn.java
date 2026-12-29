package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzekn implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzekn(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzekn zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzekn(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzekm(((zzeky) this.zza).zzb(), ((zzcor) this.zzb).zzb());
    }
}
