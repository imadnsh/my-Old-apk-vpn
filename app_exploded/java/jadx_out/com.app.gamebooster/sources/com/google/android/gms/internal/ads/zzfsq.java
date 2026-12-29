package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfsq extends zzihc implements zziij {
    private static final zzfsq zzb;
    private boolean zza;

    static {
        zzfsq zzfsqVar = new zzfsq();
        zzb = zzfsqVar;
        zzihc.zzbv(zzfsq.class, zzfsqVar);
    }

    private zzfsq() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"zza"});
        }
        if (ordinal == 3) {
            return new zzfsq();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzfsp(bArr);
    }
}
