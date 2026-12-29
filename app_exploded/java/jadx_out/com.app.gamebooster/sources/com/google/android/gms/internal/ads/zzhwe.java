package com.google.android.gms.internal.ads;

@Deprecated
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhwe extends zzihc implements zziij {
    public static final /* synthetic */ int zza = 0;
    private static final zzhwe zzd;
    private String zzb = "";
    private zziho zzc = zzihc.zzbN();

    static {
        zzhwe zzhweVar = new zzhwe();
        zzd = zzhweVar;
        zzihc.zzbv(zzhwe.class, zzhweVar);
    }

    private zzhwe() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzb", "zzc", zzhvl.class});
        }
        if (ordinal == 3) {
            return new zzhwe();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhwd(bArr);
    }
}
