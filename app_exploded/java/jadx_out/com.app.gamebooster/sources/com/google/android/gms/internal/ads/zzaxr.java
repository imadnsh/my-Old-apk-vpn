package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzaxr extends zzihc implements zziij {
    private static final zzaxr zzd;
    private int zza;
    private String zzb = "";
    private String zzc = "";

    static {
        zzaxr zzaxrVar = new zzaxr();
        zzd = zzaxrVar;
        zzihc.zzbv(zzaxr.class, zzaxrVar);
    }

    private zzaxr() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzaxr();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzaxq(bArr);
    }
}
