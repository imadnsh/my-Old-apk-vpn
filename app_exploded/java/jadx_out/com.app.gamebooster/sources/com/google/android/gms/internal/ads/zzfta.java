package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfta extends zzihc implements zziij {
    private static final zzfta zze;
    private int zza;
    private int zzc;
    private String zzb = "";
    private String zzd = "";

    static {
        zzfta zzftaVar = new zzfta();
        zze = zzftaVar;
        zzihc.zzbv(zzfta.class, zzftaVar);
    }

    private zzfta() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zze, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\f\u0004Ȉ", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (ordinal == 3) {
            return new zzfta();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzfsz(bArr);
    }
}
