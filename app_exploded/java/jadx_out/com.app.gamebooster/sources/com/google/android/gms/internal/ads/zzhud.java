package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhud extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhud zzd;
    private int zzb;
    private zzifx zzc = zzifx.zza;

    static {
        zzhud zzhudVar = new zzhud();
        zzd = zzhudVar;
        zzihc.zzbv(zzhud.class, zzhudVar);
    }

    private zzhud() {
    }

    public static zzhud zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhud) zzihc.zzbU(zzd, zzifxVar, zzigmVar);
    }

    public static zzhuc zzd() {
        return (zzhuc) zzd.zzbn();
    }

    public final int zza() {
        return this.zzb;
    }

    public final zzifx zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzhud();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhuc(bArr);
    }

    public final /* synthetic */ void zze(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzc = zzifxVar;
    }
}
