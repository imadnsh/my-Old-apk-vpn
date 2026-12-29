package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzayr extends zzihc implements zziij {
    private static final zzayr zzf;
    private int zza;
    private int zzb = 1000;
    private int zzc = 1000;
    private int zzd = 1000;
    private int zze = 1000;

    static {
        zzayr zzayrVar = new zzayr();
        zzf = zzayrVar;
        zzihc.zzbv(zzayr.class, zzayrVar);
    }

    private zzayr() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            zzihi zzihiVar = zzazu.zza;
            return zzihc.zzbx(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003", new Object[]{"zza", "zzb", zzihiVar, "zzc", zzihiVar, "zzd", zzihiVar, "zze", zzihiVar});
        }
        if (ordinal == 3) {
            return new zzayr();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzayq(bArr);
    }
}
