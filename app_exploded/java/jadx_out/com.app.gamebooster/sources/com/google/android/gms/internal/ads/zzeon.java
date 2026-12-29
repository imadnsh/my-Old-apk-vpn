package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzeon implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzeon(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzeon zzc(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzeon(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeom zzb() {
        return new zzeom((Context) this.zza.zzb(), (zzcxv) this.zzb.zzb());
    }
}
