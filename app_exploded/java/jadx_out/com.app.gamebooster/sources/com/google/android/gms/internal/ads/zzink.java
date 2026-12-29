package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzink extends zzihc implements zziij {
    private static final zzink zzd;
    private int zza;
    private String zzb = "";
    private zzihk zzc = zzihc.zzbD();

    static {
        zzink zzinkVar = new zzink();
        zzd = zzinkVar;
        zzihc.zzbv(zzink.class, zzinkVar);
    }

    private zzink() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u0016", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzink();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzinj(bArr);
    }
}
