package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbey extends zzihc implements zziij {
    private static final zzbey zzd;
    private int zza;
    private zzbfa zzb;
    private zzifx zzc = zzifx.zza;

    static {
        zzbey zzbeyVar = new zzbey();
        zzd = zzbeyVar;
        zzihc.zzbv(zzbey.class, zzbeyVar);
    }

    private zzbey() {
    }

    public static zzbey zze() {
        return zzd;
    }

    public final boolean zza() {
        return (this.zza & 1) != 0;
    }

    public final zzbfa zzb() {
        zzbfa zzbfaVar = this.zzb;
        return zzbfaVar == null ? zzbfa.zzd() : zzbfaVar;
    }

    public final boolean zzc() {
        return (this.zza & 2) != 0;
    }

    public final zzifx zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzbey();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzbex(bArr);
    }
}
