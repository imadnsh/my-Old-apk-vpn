package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhwy extends zzihc implements zziij {
    private static final zzhwy zzd;
    private int zza;
    private int zzb;
    private zzhxa zzc;

    static {
        zzhwy zzhwyVar = new zzhwy();
        zzd = zzhwyVar;
        zzihc.zzbv(zzhwy.class, zzhwyVar);
    }

    private zzhwy() {
    }

    public static zzhwy zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhwy) zzihc.zzbU(zzd, zzifxVar, zzigmVar);
    }

    public static zzhwx zzd() {
        return (zzhwx) zzd.zzbn();
    }

    public final int zza() {
        return this.zzb;
    }

    public final zzhxa zzb() {
        zzhxa zzhxaVar = this.zzc;
        return zzhxaVar == null ? zzhxa.zzc() : zzhxaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003ဉ\u0000", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzhwy();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhwx(bArr);
    }

    public final /* synthetic */ void zze(zzhxa zzhxaVar) {
        Objects.requireNonNull(zzhxaVar);
        this.zzc = zzhxaVar;
        this.zza |= 1;
    }
}
