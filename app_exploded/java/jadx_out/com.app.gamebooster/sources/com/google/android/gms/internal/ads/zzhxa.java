package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhxa extends zzihc implements zziij {
    private static final zzhxa zzb;
    private int zza;

    static {
        zzhxa zzhxaVar = new zzhxa();
        zzb = zzhxaVar;
        zzihc.zzbv(zzhxa.class, zzhxaVar);
    }

    private zzhxa() {
    }

    public static zzhwz zzb() {
        return (zzhwz) zzb.zzbn();
    }

    public static zzhxa zzc() {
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
            return new zzhxa();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhwz(bArr);
    }
}
