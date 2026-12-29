package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdsk implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzdsk(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzdsk zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzdsk(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdsj(((zzdqf) this.zza).zza(), (Clock) this.zzb.zzb());
    }
}
