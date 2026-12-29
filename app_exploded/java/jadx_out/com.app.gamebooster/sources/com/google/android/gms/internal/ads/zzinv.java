package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzinv extends zzihc implements zziij {
    private static final zzinv zzc;
    private int zza;
    private zzint zzb;

    static {
        zzinv zzinvVar = new zzinv();
        zzc = zzinvVar;
        zzihc.zzbv(zzinv.class, zzinvVar);
    }

    private zzinv() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zzinv();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzinu(bArr);
    }
}
