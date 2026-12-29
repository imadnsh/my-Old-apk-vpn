package com.google.android.gms.internal.ads;

import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzebq implements zzipf {
    private final zzipo zza;

    private zzebq(zzebl zzeblVar, zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
    }

    public static zzebq zza(zzebl zzeblVar, zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzebq(zzeblVar, zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set zze = zzebl.zze((zzebv) this.zza.zzb(), zzfpl.zzc());
        zzipn.zzb(zze);
        return zze;
    }
}
