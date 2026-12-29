package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzczs implements zzipf {
    private final zzczo zza;

    private zzczs(zzczo zzczoVar) {
        this.zza = zzczoVar;
    }

    public static zzczs zzc(zzczo zzczoVar) {
        return new zzczs(zzczoVar);
    }

    public static zzfmb zzd(zzczo zzczoVar) {
        zzfmb zza = zzczoVar.zza();
        zzipn.zzb(zza);
        return zza;
    }

    public final zzfmb zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
