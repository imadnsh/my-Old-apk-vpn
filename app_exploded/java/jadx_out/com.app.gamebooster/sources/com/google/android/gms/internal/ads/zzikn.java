package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzikn extends zzihc implements zziij {
    private static final zzikn zzd;
    private int zza;
    private long zzb;
    private long zzc;

    static {
        zzikn zziknVar = new zzikn();
        zzd = zziknVar;
        zzihc.zzbv(zzikn.class, zziknVar);
    }

    private zzikn() {
    }

    public static zzikm zzc() {
        return (zzikm) zzd.zzbn();
    }

    public final /* synthetic */ void zzd(int i) {
        this.zza = i;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0002\u0003\u0002", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzikn();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzikm(bArr);
    }

    public final /* synthetic */ void zze(long j) {
        this.zzb = j;
    }

    public final /* synthetic */ void zzg(long j) {
        this.zzc = j;
    }
}
