package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhvx extends zzihc implements zziij {
    private static final zzhvx zzb;
    private String zza = "";

    static {
        zzhvx zzhvxVar = new zzhvx();
        zzb = zzhvxVar;
        zzihc.zzbv(zzhvx.class, zzhvxVar);
    }

    private zzhvx() {
    }

    public static zzhvx zzb(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhvx) zzihc.zzbU(zzb, zzifxVar, zzigmVar);
    }

    public static zzhvw zzc() {
        return (zzhvw) zzb.zzbn();
    }

    public static zzhvx zzd() {
        return zzb;
    }

    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int ordinal = zzihbVar.ordinal();
        if (ordinal == 2) {
            return zzihc.zzbx(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zza"});
        }
        if (ordinal == 3) {
            return new zzhvx();
        }
        byte[] bArr = null;
        if (ordinal != 4) {
            return null;
        }
        return new zzhvw(bArr);
    }

    public final /* synthetic */ void zze(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }
}
