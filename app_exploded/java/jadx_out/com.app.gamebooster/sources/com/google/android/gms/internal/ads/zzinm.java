package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzinm extends zzihc implements zziij {
    private static final zzinm zzb;
    private zziho zza = zzihc.zzbN();

    static {
        zzinm zzinmVar = new zzinm();
        zzb = zzinmVar;
        zzihc.zzbv(zzinm.class, zzinmVar);
    }

    private zzinm() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", zzink.class});
        }
        if (ordinal == 3) {
            return new zzinm();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzinl(bArr);
    }
}
