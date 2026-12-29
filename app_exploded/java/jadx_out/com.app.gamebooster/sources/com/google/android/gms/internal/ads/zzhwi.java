package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhwi extends zzihc implements zziij {
    private static final zzhwi zzb;
    private int zza;

    static {
        zzhwi zzhwiVar = new zzhwi();
        zzb = zzhwiVar;
        zzihc.zzbv(zzhwi.class, zzhwiVar);
    }

    private zzhwi() {
    }

    public static zzhwh zzb() {
        return (zzhwh) zzb.zzbn();
    }

    public static zzhwi zzc() {
        return zzb;
    }

    public final zzhuy zza() {
        zzhuy zzb2 = zzhuy.zzb(this.zza);
        return zzb2 == null ? zzhuy.UNRECOGNIZED : zzb2;
    }

    public final /* synthetic */ void zzd(zzhuy zzhuyVar) {
        this.zza = zzhuyVar.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zza"});
        }
        if (ordinal == 3) {
            return new zzhwi();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhwh(bArr);
    }
}
