package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhtf extends zzihc implements zziij {
    private static final zzhtf zzd;
    private int zza;
    private int zzb;
    private zzhth zzc;

    static {
        zzhtf zzhtfVar = new zzhtf();
        zzd = zzhtfVar;
        zzihc.zzbv(zzhtf.class, zzhtfVar);
    }

    private zzhtf() {
    }

    public static zzhtf zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhtf) zzihc.zzbU(zzd, zzifxVar, zzigmVar);
    }

    public static zzhte zzd() {
        return (zzhte) zzd.zzbn();
    }

    public final int zza() {
        return this.zzb;
    }

    public final zzhth zzb() {
        zzhth zzhthVar = this.zzc;
        return zzhthVar == null ? zzhth.zzc() : zzhthVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzhtf();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhte(bArr);
    }

    public final /* synthetic */ void zze(int i) {
        this.zzb = i;
    }

    public final /* synthetic */ void zzg(zzhth zzhthVar) {
        Objects.requireNonNull(zzhthVar);
        this.zzc = zzhthVar;
        this.zza |= 1;
    }
}
