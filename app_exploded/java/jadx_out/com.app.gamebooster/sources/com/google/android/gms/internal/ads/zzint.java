package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzint extends zzihc implements zziij {
    private static final zzint zzd;
    private int zza;
    private String zzb = "";
    private int zzc;

    static {
        zzint zzintVar = new zzint();
        zzd = zzintVar;
        zzihc.zzbv(zzint.class, zzintVar);
    }

    private zzint() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", "zzc", zziog.zza});
        }
        if (ordinal == 3) {
            return new zzint();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzins(bArr);
    }
}
