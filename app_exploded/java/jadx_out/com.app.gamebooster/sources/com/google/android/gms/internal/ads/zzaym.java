package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzaym extends zzihc implements zziij {
    private static final zzaym zzc;
    private int zza;
    private int zzb;

    static {
        zzaym zzaymVar = new zzaym();
        zzc = zzaymVar;
        zzihc.zzbv(zzaym.class, zzaymVar);
    }

    private zzaym() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zza", "zzb", zzayp.zza});
        }
        if (ordinal == 3) {
            return new zzaym();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzayl(bArr);
    }
}
