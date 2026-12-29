package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhtt extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhtt zzf;
    private int zzb;
    private int zzc;
    private zzhtx zzd;
    private zzifx zze = zzifx.zza;

    static {
        zzhtt zzhttVar = new zzhtt();
        zzf = zzhttVar;
        zzihc.zzbv(zzhtt.class, zzhttVar);
    }

    private zzhtt() {
    }

    public static zzhtt zzd(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhtt) zzihc.zzbU(zzf, zzifxVar, zzigmVar);
    }

    public static zzhts zze() {
        return (zzhts) zzf.zzbn();
    }

    public final int zza() {
        return this.zzc;
    }

    public final zzhtx zzb() {
        zzhtx zzhtxVar = this.zzd;
        return zzhtxVar == null ? zzhtx.zzc() : zzhtxVar;
    }

    public final zzifx zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (ordinal == 3) {
            return new zzhtt();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhts(bArr);
    }

    public final /* synthetic */ void zzg(zzhtx zzhtxVar) {
        Objects.requireNonNull(zzhtxVar);
        this.zzd = zzhtxVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzh(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zze = zzifxVar;
    }
}
