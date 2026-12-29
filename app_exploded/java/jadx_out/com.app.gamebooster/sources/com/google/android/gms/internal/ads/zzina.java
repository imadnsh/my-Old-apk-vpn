package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzina extends zzihc implements zziij {
    private static final zzina zzd;
    private int zza;
    private String zzb = "";
    private String zzc = "";

    static {
        zzina zzinaVar = new zzina();
        zzd = zzinaVar;
        zzihc.zzbv(zzina.class, zzinaVar);
    }

    private zzina() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (ordinal == 3) {
            return new zzina();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzimz(bArr);
    }
}
