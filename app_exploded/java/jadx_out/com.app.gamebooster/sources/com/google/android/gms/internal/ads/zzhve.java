package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhve extends zzihc implements zziij {
    private static final zzhve zzc;
    private int zza;
    private int zzb;

    static {
        zzhve zzhveVar = new zzhve();
        zzc = zzhveVar;
        zzihc.zzbv(zzhve.class, zzhveVar);
    }

    private zzhve() {
    }

    public static zzhvd zzc() {
        return (zzhvd) zzc.zzbn();
    }

    public static zzhve zzd() {
        return zzc;
    }

    public final zzhuy zza() {
        zzhuy zzb = zzhuy.zzb(this.zza);
        return zzb == null ? zzhuy.UNRECOGNIZED : zzb;
    }

    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zzhve();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhvd(bArr);
    }

    public final /* synthetic */ void zze(zzhuy zzhuyVar) {
        this.zza = zzhuyVar.zza();
    }

    public final /* synthetic */ void zzg(int i) {
        this.zzb = i;
    }
}
