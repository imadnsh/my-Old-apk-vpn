package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzaxv extends zzihc implements zziij {
    private static final zzaxv zzd;
    private int zza;
    private zzaxx zzb;
    private zzaya zzc;

    static {
        zzaxv zzaxvVar = new zzaxv();
        zzd = zzaxvVar;
        zzihc.zzbv(zzaxv.class, zzaxvVar);
    }

    private zzaxv() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzaxv();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzaxu(bArr);
    }
}
