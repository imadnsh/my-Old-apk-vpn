package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhtp extends zzihc implements zziij {
    private static final zzhtp zzd;
    private int zza;
    private zzhtr zzb;
    private int zzc;

    static {
        zzhtp zzhtpVar = new zzhtp();
        zzd = zzhtpVar;
        zzihc.zzbv(zzhtp.class, zzhtpVar);
    }

    private zzhtp() {
    }

    public static zzhto zzc() {
        return (zzhto) zzd.zzbn();
    }

    public static zzhtp zzd() {
        return zzd;
    }

    public final zzhtr zza() {
        zzhtr zzhtrVar = this.zzb;
        return zzhtrVar == null ? zzhtr.zzc() : zzhtrVar;
    }

    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzhtp();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhto(bArr);
    }

    public final /* synthetic */ void zze(zzhtr zzhtrVar) {
        Objects.requireNonNull(zzhtrVar);
        this.zzb = zzhtrVar;
        this.zza |= 1;
    }

    public final /* synthetic */ void zzg(int i) {
        this.zzc = i;
    }
}
