package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzilo extends zzihc implements zziij {
    private static final zzilo zze;
    private int zza;
    private zzifx zzb;
    private zzifx zzc;
    private zzifx zzd;

    static {
        zzilo zziloVar = new zzilo();
        zze = zziloVar;
        zzihc.zzbv(zzilo.class, zziloVar);
    }

    private zzilo() {
        zzifx zzifxVar = zzifx.zza;
        this.zzb = zzifxVar;
        this.zzc = zzifxVar;
        this.zzd = zzifxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (ordinal == 3) {
            return new zzilo();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zziln(bArr);
    }
}
