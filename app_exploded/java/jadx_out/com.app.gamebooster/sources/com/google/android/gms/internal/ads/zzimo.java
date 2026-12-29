package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzimo extends zzihc implements zziij {
    private static final zzimo zzf;
    private int zza;
    private String zzb = "";
    private zziho zzc = zzihc.zzbN();
    private zziho zzd = zzihc.zzbN();
    private String zze = "";

    static {
        zzimo zzimoVar = new zzimo();
        zzf = zzimoVar;
        zzihc.zzbv(zzimo.class, zzimoVar);
    }

    private zzimo() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001a\u0003\u001a\u0004ဈ\u0001", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (ordinal == 3) {
            return new zzimo();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzimn(bArr);
    }
}
