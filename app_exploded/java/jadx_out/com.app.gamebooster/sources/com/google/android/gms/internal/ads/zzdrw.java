package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdrw implements zzipf {
    private final zzdrp zza;

    private zzdrw(zzdrp zzdrpVar) {
        this.zza = zzdrpVar;
    }

    public static zzdrw zzc(zzdrp zzdrpVar) {
        return new zzdrw(zzdrpVar);
    }

    public static zzdre zzd(zzdrp zzdrpVar) {
        zzdre zza = zzdrpVar.zza();
        zzipn.zzb(zza);
        return zza;
    }

    public final zzdre zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
