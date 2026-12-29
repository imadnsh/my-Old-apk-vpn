package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzimu extends zzihc implements zziij {
    private static final zzimu zzd;
    private int zza;
    private String zzb = "";
    private zzifx zzc = zzifx.zza;

    static {
        zzimu zzimuVar = new zzimu();
        zzd = zzimuVar;
        zzihc.zzbv(zzimu.class, zzimuVar);
    }

    private zzimu() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzimu();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzimt(bArr);
    }
}
