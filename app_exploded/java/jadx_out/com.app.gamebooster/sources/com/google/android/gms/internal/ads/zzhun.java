package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhun extends zzihc implements zziij {
    private static final zzhun zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        zzhun zzhunVar = new zzhun();
        zzd = zzhunVar;
        zzihc.zzbv(zzhun.class, zzhunVar);
    }

    private zzhun() {
    }

    public static zzhum zzb() {
        return (zzhum) zzd.zzbn();
    }

    public static zzhun zzc() {
        return zzd;
    }

    public final zzhuy zza() {
        zzhuy zzb = zzhuy.zzb(this.zza);
        return zzb == null ? zzhuy.UNRECOGNIZED : zzb;
    }

    public final /* synthetic */ void zzd(zzhuy zzhuyVar) {
        this.zza = zzhuyVar.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzhun();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhum(bArr);
    }

    public final int zzg() {
        int i = this.zzb;
        int i2 = i != 0 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? 0 : 7 : 6 : 5 : 4 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final int zzh() {
        int i = this.zzc;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : 4 : 3 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final /* synthetic */ void zzi(int i) {
        this.zzb = i - 2;
    }

    public final /* synthetic */ void zzj(int i) {
        this.zzc = i - 2;
    }
}
