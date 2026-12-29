package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfgf implements zzipf {
    private final zzfga zza;

    private zzfgf(zzfga zzfgaVar) {
        this.zza = zzfgaVar;
    }

    public static zzfgf zzc(zzfga zzfgaVar) {
        return new zzfgf(zzfgaVar);
    }

    public static String zzd(zzfga zzfgaVar) {
        String zze = zzfgaVar.zze();
        zzipn.zzb(zze);
        return zze;
    }

    public final String zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
