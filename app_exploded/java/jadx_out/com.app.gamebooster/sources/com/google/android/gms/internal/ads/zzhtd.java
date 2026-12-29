package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhtd extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhtd zzf;
    private int zzb;
    private int zzc;
    private zzifx zzd = zzifx.zza;
    private zzhth zze;

    static {
        zzhtd zzhtdVar = new zzhtd();
        zzf = zzhtdVar;
        zzihc.zzbv(zzhtd.class, zzhtdVar);
    }

    private zzhtd() {
    }

    public static zzhtd zzd(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhtd) zzihc.zzbU(zzf, zzifxVar, zzigmVar);
    }

    public static zzhtc zze() {
        return (zzhtc) zzf.zzbn();
    }

    public final int zza() {
        return this.zzc;
    }

    public final zzifx zzb() {
        return this.zzd;
    }

    public final zzhth zzc() {
        zzhth zzhthVar = this.zze;
        return zzhthVar == null ? zzhth.zzc() : zzhthVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (ordinal == 3) {
            return new zzhtd();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhtc(bArr);
    }

    public final /* synthetic */ void zzg(zzifx zzifxVar) {
        Objects.requireNonNull(zzifxVar);
        this.zzd = zzifxVar;
    }

    public final /* synthetic */ void zzh(zzhth zzhthVar) {
        Objects.requireNonNull(zzhthVar);
        this.zze = zzhthVar;
        this.zzb |= 1;
    }
}
