package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzecm implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzecm(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzecm zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzecm(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzecl((zzeco) this.zza.zzb(), ((zzeck) this.zzb).zzb());
    }
}
