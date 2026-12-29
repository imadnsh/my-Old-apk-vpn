package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhub extends zzihc implements zziij {
    private static final zzhub zzc;
    private int zza;
    private int zzb;

    static {
        zzhub zzhubVar = new zzhub();
        zzc = zzhubVar;
        zzihc.zzbv(zzhub.class, zzhubVar);
    }

    private zzhub() {
    }

    public static zzhub zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhub) zzihc.zzbU(zzc, zzifxVar, zzigmVar);
    }

    public static zzhua zzd() {
        return (zzhua) zzc.zzbn();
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
            return zzihc.zzbx(zzc, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zzhub();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhua(bArr);
    }

    public final /* synthetic */ void zze(int i) {
        this.zza = i;
    }
}
