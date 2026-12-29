package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzhfr extends zzihc implements zziij {
    private static final zzhfr zzd;
    private int zza;
    private long zzb;
    private int zzc;

    static {
        zzhfr zzhfrVar = new zzhfr();
        zzd = zzhfrVar;
        zzihc.zzbv(zzhfr.class, zzhfrVar);
    }

    private zzhfr() {
    }

    public static zzhfq zza() {
        return (zzhfq) zzd.zzbn();
    }

    public final /* synthetic */ void zzb(long j) {
        this.zza |= 1;
        this.zzb = j;
    }

    public final /* synthetic */ void zzd(int i) {
        this.zzc = i - 1;
        this.zza |= 2;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", "zzc", zzhfo.zza});
        }
        if (ordinal == 3) {
            return new zzhfr();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhfq(bArr);
    }
}
