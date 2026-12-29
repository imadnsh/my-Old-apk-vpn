package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzftg extends zzihc implements zziij {
    private static final zzftg zzc;
    private boolean zza;
    private boolean zzb;

    static {
        zzftg zzftgVar = new zzftg();
        zzc = zzftgVar;
        zzihc.zzbv(zzftg.class, zzftgVar);
    }

    private zzftg() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u0007", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zzftg();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzftf(bArr);
    }
}
