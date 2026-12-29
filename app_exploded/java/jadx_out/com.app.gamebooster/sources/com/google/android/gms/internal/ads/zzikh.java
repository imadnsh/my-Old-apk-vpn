package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzikh extends zzihc implements zziij {
    private static final zzikh zzd;
    private int zza;
    private String zzb = "";
    private zzihk zzc = zzihc.zzbD();

    static {
        zzikh zzikhVar = new zzikh();
        zzd = zzikhVar;
        zzihc.zzbv(zzikh.class, zzikhVar);
    }

    private zzikh() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\f\u0002Ȉ\u0003'", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzikh();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzikg(bArr);
    }
}
