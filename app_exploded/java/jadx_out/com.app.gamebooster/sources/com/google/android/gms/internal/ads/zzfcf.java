package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfcf implements zzipf {
    private final zzipo zza;

    private zzfcf(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar2;
    }

    public static zzfcf zzc(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzfcf(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfcd zzb() {
        return new zzfcd(zzfpl.zzc(), (zzebz) this.zza.zzb());
    }
}
