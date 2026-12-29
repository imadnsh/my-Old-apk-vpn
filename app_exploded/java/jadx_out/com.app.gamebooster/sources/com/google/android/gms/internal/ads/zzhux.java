package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhux extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhux zzd;
    private int zzb;
    private zzifx zzc = zzifx.zza;

    static {
        zzhux zzhuxVar = new zzhux();
        zzd = zzhuxVar;
        zzihc.zzbv(zzhux.class, zzhuxVar);
    }

    private zzhux() {
    }

    public static zzhux zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhux) zzihc.zzbU(zzd, zzifxVar, zzigmVar);
    }

    public static zzhuw zzd() {
        return (zzhuw) zzd.zzbn();
    }

    public static zzhux zze() {
        return zzd;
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
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzhux();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhuw(bArr);
    }

    public final /* synthetic */ void zzg(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzc = zzifxVar;
    }
}
