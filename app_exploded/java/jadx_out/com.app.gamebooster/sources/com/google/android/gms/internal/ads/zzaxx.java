package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzaxx extends zzihc implements zziij {
    private static final zzaxx zzc;
    private int zza;
    private int zzb = 2;

    static {
        zzaxx zzaxxVar = new zzaxx();
        zzc = zzaxxVar;
        zzihc.zzbv(zzaxx.class, zzaxxVar);
    }

    private zzaxx() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0004\u0001\u0000\u0001\u001b\u001b\u0001\u0000\u0000\u0000\u001b᠌\u0000", new Object[]{"zza", "zzb", zzaxy.zza});
        }
        if (ordinal == 3) {
            return new zzaxx();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzaxw(bArr);
    }
}
