package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zziok extends zzihc implements zziij {
    private static final zziok zzd;
    private int zza;
    private String zzb = "";
    private zziho zzc = zzihc.zzbN();

    static {
        zziok zziokVar = new zziok();
        zzd = zziokVar;
        zzihc.zzbv(zziok.class, zziokVar);
    }

    private zziok() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zza", "zzb", "zzc", zzioi.class});
        }
        if (ordinal == 3) {
            return new zziok();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzioj(bArr);
    }
}
