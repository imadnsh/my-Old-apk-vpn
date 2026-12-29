package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhuf extends zzihc implements zziij {
    private static final zzhuf zzc;
    private int zza;
    private int zzb;

    static {
        zzhuf zzhufVar = new zzhuf();
        zzc = zzhufVar;
        zzihc.zzbv(zzhuf.class, zzhufVar);
    }

    private zzhuf() {
    }

    public static zzhuf zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhuf) zzihc.zzbU(zzc, zzifxVar, zzigmVar);
    }

    public static zzhue zzd() {
        return (zzhue) zzc.zzbn();
    }

    public final int zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zzb", "zza"});
        }
        if (ordinal == 3) {
            return new zzhuf();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhue(bArr);
    }

    public final /* synthetic */ void zze(int i) {
        this.zza = i;
    }
}
