package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzikj extends zzihc implements zziij {
    private static final zzikj zzc;
    private zzihk zza = zzihc.zzbD();
    private zzihk zzb = zzihc.zzbD();

    static {
        zzikj zzikjVar = new zzikj();
        zzc = zzikjVar;
        zzihc.zzbv(zzikj.class, zzikjVar);
    }

    private zzikj() {
    }

    public static zzikj zzc(byte[] bArr, zzigm zzigmVar) throws zzihu {
        return (zzikj) zzihc.zzbW(zzc, bArr, zzigmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0004\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0002\u0000\u0001\u0016\u0003\u0016", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zzikj();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zziki(bArr);
    }
}
