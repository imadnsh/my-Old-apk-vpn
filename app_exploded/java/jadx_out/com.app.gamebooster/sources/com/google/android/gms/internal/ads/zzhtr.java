package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhtr extends zzihc implements zziij {
    private static final zzhtr zzb;
    private int zza;

    static {
        zzhtr zzhtrVar = new zzhtr();
        zzb = zzhtrVar;
        zzihc.zzbv(zzhtr.class, zzhtrVar);
    }

    private zzhtr() {
    }

    public static zzhtq zzb() {
        return (zzhtq) zzb.zzbn();
    }

    public static zzhtr zzc() {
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
            return new zzhtr();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhtq(bArr);
    }
}
