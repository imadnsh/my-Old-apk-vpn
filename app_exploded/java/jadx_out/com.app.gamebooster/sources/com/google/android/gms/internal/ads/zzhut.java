package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhut extends zzihc implements zziij {
    private static final zzhut zzb;
    private int zza;

    static {
        zzhut zzhutVar = new zzhut();
        zzb = zzhutVar;
        zzihc.zzbv(zzhut.class, zzhutVar);
    }

    private zzhut() {
    }

    public static zzhut zzb(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhut) zzihc.zzbU(zzb, zzifxVar, zzigmVar);
    }

    public static zzhut zzc() {
        return zzb;
    }

    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zza"});
        }
        if (ordinal == 3) {
            return new zzhut();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhus(bArr);
    }
}
