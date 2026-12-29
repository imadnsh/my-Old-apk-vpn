package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzile extends zzihc implements zziij {
    private static final zzile zzc;
    private int zza;
    private zzifx zzb = zzifx.zza;

    static {
        zzile zzileVar = new zzile();
        zzc = zzileVar;
        zzihc.zzbv(zzile.class, zzileVar);
    }

    private zzile() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ည\u0000", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zzile();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzild(bArr);
    }
}
