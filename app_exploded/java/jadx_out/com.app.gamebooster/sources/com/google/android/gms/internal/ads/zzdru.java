package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdru implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;

    private zzdru(zzdrp zzdrpVar, zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
    }

    public static zzdru zzc(zzdrp zzdrpVar, zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzdru(zzdrpVar, zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcfa zzb() {
        return new zzcfa(((zzcox) this.zza).zza(), ((zzddt) this.zzb).zza().zzg);
    }
}
