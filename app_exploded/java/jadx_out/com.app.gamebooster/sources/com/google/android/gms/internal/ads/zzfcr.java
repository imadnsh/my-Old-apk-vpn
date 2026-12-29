package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfcr implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;

    private zzfcr(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar3;
        this.zzc = zzipoVar4;
    }

    public static zzfcr zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        return new zzfcr(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfcp zzb() {
        return new zzfcp(((zzcox) this.zza).zza(), zzfpl.zzc(), ((zzddt) this.zzb).zza(), ((zzcpn) this.zzc).zza());
    }
}
