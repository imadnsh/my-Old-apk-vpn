package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhtx extends zzihc implements zziij {
    private static final zzhtx zzb;
    private int zza;

    static {
        zzhtx zzhtxVar = new zzhtx();
        zzb = zzhtxVar;
        zzihc.zzbv(zzhtx.class, zzhtxVar);
    }

    private zzhtx() {
    }

    public static zzhtw zzb() {
        return (zzhtw) zzb.zzbn();
    }

    public static zzhtx zzc() {
        return zzb;
    }

    public final int zza() {
        return this.zza;
    }

    public final /* synthetic */ void zzd(int i) {
        this.zza = i;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zza"});
        }
        if (ordinal == 3) {
            return new zzhtx();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhtw(bArr);
    }
}
