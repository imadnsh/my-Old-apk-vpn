package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdqn implements zzipf {
    private final zzipo zza;

    private zzdqn(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdqn zzc(zzipo zzipoVar) {
        return new zzdqn(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdqm zzb() {
        return new zzdqm(((zzdrw) this.zza).zza());
    }
}
