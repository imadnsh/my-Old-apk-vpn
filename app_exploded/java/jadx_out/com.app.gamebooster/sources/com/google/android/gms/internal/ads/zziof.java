package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zziof extends zzihc implements zziij {
    private static final zziof zzf;
    private int zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private zziho zze = zzihc.zzbN();

    static {
        zziof zziofVar = new zziof();
        zzf = zziofVar;
        zzihc.zzbv(zziof.class, zziofVar);
    }

    private zziof() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004\u001a", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (ordinal == 3) {
            return new zziof();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzioe(bArr);
    }
}
