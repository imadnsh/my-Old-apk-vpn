package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcyj implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzcyj(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzcyj zzc(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzcyj(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcyi zzb() {
        return new zzcyi(((zzcxo) this.zza).zza(), (Executor) this.zzb.zzb());
    }
}
