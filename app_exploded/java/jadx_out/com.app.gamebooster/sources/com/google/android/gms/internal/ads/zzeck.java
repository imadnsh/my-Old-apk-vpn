package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzeck implements zzipf {
    private final zzipo zza;

    private zzeck(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzeck zzc(zzipo zzipoVar) {
        return new zzeck(zzipoVar);
    }

    public static zzecj zzd(zzbru zzbruVar) {
        return new zzecj(zzbruVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzecj zzb() {
        return new zzecj((zzbru) this.zza.zzb());
    }
}
