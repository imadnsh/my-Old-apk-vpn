package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfrg extends zzihc implements zziij {
    private static final zzfrg zzc;
    private int zza;
    private long zzb;

    static {
        zzfrg zzfrgVar = new zzfrg();
        zzc = zzfrgVar;
        zzihc.zzbv(zzfrg.class, zzfrgVar);
    }

    private zzfrg() {
    }

    public static zzfrf zza() {
        return (zzfrf) zzc.zzbn();
    }

    public final /* synthetic */ void zzb(long j) {
        this.zzb = j;
    }

    public final /* synthetic */ void zzd(int i) {
        this.zza = i - 2;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u0002", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zzfrg();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzfrf(bArr);
    }
}
