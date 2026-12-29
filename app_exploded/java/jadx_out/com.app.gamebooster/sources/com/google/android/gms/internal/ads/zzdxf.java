package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbiw;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdxf implements zzipf {
    private final zzipo zza;

    private zzdxf(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdxf zza(zzipo zzipoVar) {
        return new zzdxf(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbiw.zza.EnumC8616zza enumC8616zza = ((zzddt) this.zza).zza().zzp.zza == 3 ? zzbiw.zza.EnumC8616zza.REWARDED_INTERSTITIAL : zzbiw.zza.EnumC8616zza.REWARD_BASED_VIDEO_AD;
        zzipn.zzb(enumC8616zza);
        return enumC8616zza;
    }
}
