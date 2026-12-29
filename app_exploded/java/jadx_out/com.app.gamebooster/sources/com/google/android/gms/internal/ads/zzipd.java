package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzipd implements zzipf {
    private zzipo zza;

    public static void zza(zzipo zzipoVar, zzipo zzipoVar2) {
        zzipd zzipdVar = (zzipd) zzipoVar;
        if (zzipdVar.zza != null) {
            throw new IllegalStateException();
        }
        zzipdVar.zza = zzipoVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final Object zzb() {
        zzipo zzipoVar = this.zza;
        if (zzipoVar != null) {
            return zzipoVar.zzb();
        }
        throw new IllegalStateException();
    }
}
