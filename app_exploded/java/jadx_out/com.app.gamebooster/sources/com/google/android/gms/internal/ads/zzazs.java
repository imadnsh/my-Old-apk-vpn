package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzazs extends zzihc implements zziij {
    private static final zzazs zze;
    private int zza;
    private long zzb;
    private long zzc;
    private long zzd;

    static {
        zzazs zzazsVar = new zzazs();
        zze = zzazsVar;
        zzihc.zzbv(zzazs.class, zzazsVar);
    }

    private zzazs() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (ordinal == 3) {
            return new zzazs();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzazr(bArr);
    }
}
