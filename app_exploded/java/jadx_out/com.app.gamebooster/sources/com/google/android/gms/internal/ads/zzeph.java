package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzeph implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzeph(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzeph zzc(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzeph(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzepg zzb() {
        return new zzepg((Context) this.zza.zzb(), (zzdor) this.zzb.zzb());
    }
}
