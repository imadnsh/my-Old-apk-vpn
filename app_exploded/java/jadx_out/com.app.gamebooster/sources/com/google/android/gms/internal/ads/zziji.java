package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zziji extends zzihc implements zziij {
    private static final zziji zzc;
    private long zza;
    private int zzb;

    static {
        zziji zzijiVar = new zziji();
        zzc = zzijiVar;
        zzihc.zzbv(zziji.class, zzijiVar);
    }

    private zziji() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zziji();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzijh(bArr);
    }
}
