package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzazo extends zzihc implements zziij {
    private static final zzazo zzc;
    private zzihn zza = zzihc.zzbF();
    private zzihn zzb = zzihc.zzbF();

    static {
        zzazo zzazoVar = new zzazo();
        zzc = zzazoVar;
        zzihc.zzbv(zzazo.class, zzazoVar);
    }

    private zzazo() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzc, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001%\u0002%", new Object[]{"zza", "zzb"});
        }
        if (ordinal == 3) {
            return new zzazo();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzazn(bArr);
    }
}
