package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhuj extends zzihc implements zziij {
    private static final zzhuj zza;

    static {
        zzhuj zzhujVar = new zzhuj();
        zza = zzhujVar;
        zzihc.zzbv(zzhuj.class, zzhujVar);
    }

    private zzhuj() {
    }

    public static zzhuj zza(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhuj) zzihc.zzbU(zza, zzifxVar, zzigmVar);
    }

    public static zzhuj zzb() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        byte[] bArr = null;
        if (ordinal == 2) {
            return zzihc.zzbx(zza, "\u0000\u0000", null);
        }
        if (ordinal == 3) {
            return new zzhuj();
        }
        if (ordinal != 4) {
            return null;
        }
        return new zzhui(bArr);
    }
}
