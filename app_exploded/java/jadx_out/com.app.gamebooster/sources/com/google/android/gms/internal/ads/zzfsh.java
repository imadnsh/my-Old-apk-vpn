package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfsh extends zzihc implements zziij {
    private static final zzfsh zzc;
    private int zza;
    private String zzb = "";

    static {
        zzfsh zzfshVar = new zzfsh();
        zzc = zzfshVar;
        zzihc.zzbv(zzfsh.class, zzfshVar);
    }

    private zzfsh() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002Ȉ", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zzfsh();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzfsg(bArr);
    }
}
