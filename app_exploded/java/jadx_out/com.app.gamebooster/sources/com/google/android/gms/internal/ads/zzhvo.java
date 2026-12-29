package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhvo extends zzihc implements zziij {
    private static final zzhvo zzf;
    private int zza;
    private zzhvg zzb;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        zzhvo zzhvoVar = new zzhvo();
        zzf = zzhvoVar;
        zzihc.zzbv(zzhvo.class, zzhvoVar);
    }

    private zzhvo() {
    }

    public static zzhvn zzc() {
        return (zzhvn) zzf.zzbn();
    }

    public final zzhvg zza() {
        zzhvg zzhvgVar = this.zzb;
        return zzhvgVar == null ? zzhvg.zzd() : zzhvgVar;
    }

    public final int zzb() {
        return this.zzd;
    }

    public final /* synthetic */ void zzd(zzhvg zzhvgVar) {
        Objects.requireNonNull(zzhvgVar);
        this.zzb = zzhvgVar;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzf, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (ordinal == 3) {
            return new zzhvo();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhvn(bArr);
    }

    public final /* synthetic */ void zze(int i) {
        this.zzd = i;
    }

    public final int zzh() {
        int i = this.zzc;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? 0 : 5 : 4 : 3 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final int zzi() {
        int zza = zzhwc.zza(this.zze);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }

    public final /* synthetic */ void zzj(int i) {
        this.zzc = zzhvh.zza(i);
    }

    public final /* synthetic */ void zzk(int i) {
        this.zze = i - 2;
    }
}
