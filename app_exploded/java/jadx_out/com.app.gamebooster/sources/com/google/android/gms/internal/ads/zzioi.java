package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzioi extends zzihc implements zziij {
    private static final zzioi zze;
    private int zza;
    private String zzb = "";
    private int zzc;
    private int zzd;

    static {
        zzioi zzioiVar = new zzioi();
        zze = zzioiVar;
        zzihc.zzbv(zzioi.class, zzioiVar);
    }

    private zzioi() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"zza", "zzb", "zzc", zziol.zza, "zzd"});
        }
        if (ordinal == 3) {
            return new zzioi();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzioh(bArr);
    }
}
