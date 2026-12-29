package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzelb implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzelb(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzelb zzc(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzelb(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzela zzb() {
        return new zzela((zzeko) this.zza.zzb(), ((zzekt) this.zzb).zzb());
    }
}
