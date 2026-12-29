package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdxg implements zzipf {
    private final zzipo zza;

    private zzdxg(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdxg zza(zzipo zzipoVar) {
        return new zzdxg(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return ((zzddt) this.zza).zza().zzp.zza == 3 ? "rewarded_interstitial" : "rewarded";
    }
}
