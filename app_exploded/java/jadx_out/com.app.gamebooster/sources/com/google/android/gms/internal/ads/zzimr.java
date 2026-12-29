package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzimr extends zzihc implements zziij {
    private static final zzimr zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        zzimr zzimrVar = new zzimr();
        zzd = zzimrVar;
        zzihc.zzbv(zzimr.class, zzimrVar);
    }

    private zzimr() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            zzihi zzihiVar = zzimq.zza;
            return zzihc.zzbx(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", zzihiVar, "zzc", zzihiVar});
        }
        if (ordinal == 3) {
            return new zzimr();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzimp(bArr);
    }
}
