package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzebk implements zzipf {
    private final zzipo zza;

    private zzebk(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzebk zza(zzipo zzipoVar) {
        return new zzebk(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzebj((Clock) this.zza.zzb());
    }
}
