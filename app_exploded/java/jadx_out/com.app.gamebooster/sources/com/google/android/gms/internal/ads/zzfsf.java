package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfsf extends zzihc implements zziij {
    private static final zzfsf zzb;
    private String zza = "";

    static {
        zzfsf zzfsfVar = new zzfsf();
        zzb = zzfsfVar;
        zzihc.zzbv(zzfsf.class, zzfsfVar);
    }

    private zzfsf() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zza"});
        }
        if (ordinal == 3) {
            return new zzfsf();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzfse(bArr);
    }
}
