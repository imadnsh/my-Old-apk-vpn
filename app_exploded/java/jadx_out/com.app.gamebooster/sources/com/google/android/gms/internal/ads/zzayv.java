package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzayv extends zzihc implements zziij {
    private static final zzayv zzc;
    private int zza;
    private long zzb = -1;

    static {
        zzayv zzayvVar = new zzayv();
        zzc = zzayvVar;
        zzihc.zzbv(zzayv.class, zzayvVar);
    }

    private zzayv() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဂ\u0000", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zzayv();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzayu(bArr);
    }
}
