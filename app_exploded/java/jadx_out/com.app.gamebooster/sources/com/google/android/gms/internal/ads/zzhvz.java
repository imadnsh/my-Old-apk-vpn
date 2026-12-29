package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhvz extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhvz zze;
    private int zzb;
    private int zzc;
    private zzhwb zzd;

    static {
        zzhvz zzhvzVar = new zzhvz();
        zze = zzhvzVar;
        zzihc.zzbv(zzhvz.class, zzhvzVar);
    }

    private zzhvz() {
    }

    public static zzhvz zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhvz) zzihc.zzbU(zze, zzifxVar, zzigmVar);
    }

    public static zzhvy zzd() {
        return (zzhvy) zze.zzbn();
    }

    public final int zza() {
        return this.zzc;
    }

    public final zzhwb zzb() {
        zzhwb zzhwbVar = this.zzd;
        return zzhwbVar == null ? zzhwb.zze() : zzhwbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zze, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzb", "zzc", "zzd"});
        }
        if (ordinal == 3) {
            return new zzhvz();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhvy(bArr);
    }

    public final /* synthetic */ void zze(zzhwb zzhwbVar) {
        Objects.requireNonNull(zzhwbVar);
        this.zzd = zzhwbVar;
        this.zzb |= 1;
    }
}
