package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzieb extends zzihc implements zziij {
    private static final zzieb zzf;
    private int zza;
    private zzifx zzb = zzifx.zza;
    private String zzc = "";
    private zziho zzd = zzihc.zzbN();
    private boolean zze;

    static {
        zzieb zziebVar = new zzieb();
        zzf = zziebVar;
        zzihc.zzbv(zzieb.class, zziebVar);
    }

    private zzieb() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ည\u0000\u0002\u001c\u0003ဇ\u0002\u0004ဈ\u0001", new Object[]{"zza", "zzb", "zzd", "zze", "zzc"});
        }
        if (ordinal == 3) {
            return new zzieb();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zziea(bArr);
    }
}
