package com.google.android.gms.internal.ads;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzben extends zzihc implements zziij {
    private static final zzben zzd;
    private int zza;
    private zzbey zzb;
    private zzihk zzc = zzihc.zzbD();

    static {
        zzben zzbenVar = new zzben();
        zzd = zzbenVar;
        zzihc.zzbv(zzben.class, zzbenVar);
    }

    private zzben() {
    }

    public static zzben zzc(byte[] bArr, zzigm zzigmVar) throws zzihu {
        return (zzben) zzihc.zzbW(zzd, bArr, zzigmVar);
    }

    public final zzbey zza() {
        zzbey zzbeyVar = this.zzb;
        return zzbeyVar == null ? zzbey.zze() : zzbeyVar;
    }

    public final List zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002'", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzben();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzbem(bArr);
    }
}
