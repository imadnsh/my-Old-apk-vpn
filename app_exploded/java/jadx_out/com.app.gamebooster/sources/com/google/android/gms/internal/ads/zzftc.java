package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzftc extends zzihc implements zziij {
    private static final zzftc zzb;
    private zziho zza = zzihc.zzbN();

    static {
        zzftc zzftcVar = new zzftc();
        zzb = zzftcVar;
        zzihc.zzbv(zzftc.class, zzftcVar);
    }

    private zzftc() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", zzfta.class});
        }
        if (ordinal == 3) {
            return new zzftc();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzftb(bArr);
    }
}
