package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzegk implements zzipf {
    private final zzipo zza;

    private zzegk(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
    }

    public static zzegk zzc(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzegk(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzehg zzb() {
        return new zzehg((Context) this.zza.zzb(), zzfpl.zzc());
    }
}
