package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbfa extends zzihc implements zziij {
    private static final zzbfa zzf;
    private int zza;
    private zzbfe zzb;
    private zzifx zzc = zzifx.zza;
    private long zzd;
    private long zze;

    static {
        zzbfa zzbfaVar = new zzbfa();
        zzf = zzbfaVar;
        zzihc.zzbv(zzbfa.class, zzbfaVar);
    }

    private zzbfa() {
    }

    public static zzbfa zzd() {
        return zzf;
    }

    public final zzbfe zza() {
        zzbfe zzbfeVar = this.zzb;
        return zzbfeVar == null ? zzbfe.zzc() : zzbfeVar;
    }

    public final zzifx zzb() {
        return this.zzc;
    }

    public final long zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzf, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (ordinal == 3) {
            return new zzbfa();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzbez(bArr);
    }
}
