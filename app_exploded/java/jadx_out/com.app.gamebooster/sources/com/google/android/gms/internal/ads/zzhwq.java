package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhwq extends zzihc implements zziij {
    private static final zzhwq zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        zzhwq zzhwqVar = new zzhwq();
        zzd = zzhwqVar;
        zzihc.zzbv(zzhwq.class, zzhwqVar);
    }

    private zzhwq() {
    }

    public static zzhwp zzd() {
        return (zzhwp) zzd.zzbn();
    }

    public static zzhwq zze() {
        return zzd;
    }

    public final zzhuy zza() {
        zzhuy zzb = zzhuy.zzb(this.zza);
        return zzb == null ? zzhuy.UNRECOGNIZED : zzb;
    }

    public final zzhuy zzb() {
        zzhuy zzb = zzhuy.zzb(this.zzb);
        return zzb == null ? zzhuy.UNRECOGNIZED : zzb;
    }

    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\u0004", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzhwq();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhwp(bArr);
    }

    public final /* synthetic */ void zzg(zzhuy zzhuyVar) {
        this.zza = zzhuyVar.zza();
    }

    public final /* synthetic */ void zzh(zzhuy zzhuyVar) {
        this.zzb = zzhuyVar.zza();
    }

    public final /* synthetic */ void zzi(int i) {
        this.zzc = i;
    }
}
