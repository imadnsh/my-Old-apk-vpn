package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzenw implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzenw(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzenw zzc(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzenw(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzenv zzb() {
        return new zzenv((Context) this.zza.zzb(), (zzcwe) this.zzb.zzb());
    }
}
