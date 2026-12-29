package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhso implements zzhgs {
    private zzhso(zzhgs zzhgsVar, int i, byte[] bArr) {
    }

    public static zzhgs zza(zzhou zzhouVar) throws GeneralSecurityException {
        zzhgx zzc = zzhouVar.zzc(zzhga.zza());
        zzhgs zzhgsVar = (zzhgs) zzhok.zza().zzc(zzc.zzb(), zzhgs.class).zza(zzc.zzc());
        zzhgw zze = zzc.zze();
        return new zzhso(zzhgsVar, zzhqi.zze(zze), zzhqi.zza(zze, zzhouVar.zzb()).zzc());
    }
}
