package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzekt implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzekt(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzekt zzc(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzekt(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeks zzb() {
        return new zzeks(((zzekl) this.zza).zzb(), ((zzcor) this.zzb).zzb());
    }
}
