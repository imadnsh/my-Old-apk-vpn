package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhqw {
    private static final zzhoj zza = zzhqv.zza;
    private static final zzhqb zzb = zzhqb.zzd(zzhqt.zza, zzhqs.class, zzhra.class);
    private static final zzhqb zzc = zzhqb.zzd(zzhqu.zza, zzhqs.class, zzhgs.class);
    private static final zzhgd zzd;

    static {
        int i = zzhtd.zza;
        zzd = zzhos.zzf("type.googleapis.com/google.crypto.tink.AesCmacKey", zzhgs.class, 3, zzihc.zzbt(zzhtd.class));
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            throw new GeneralSecurityException("Registering AES CMAC is not supported in FIPS mode");
        }
        zzhse.zze(zzhpn.zza());
        zzhpd.zza().zzb(zza, zzhqz.class);
        zzhpj.zza().zzb(zzb);
        zzhpj.zza().zzb(zzc);
        zzhpi zza2 = zzhpi.zza();
        HashMap hashMap = new HashMap();
        zzhqz zzhqzVar = zzhrz.zzc;
        hashMap.put("AES_CMAC", zzhqzVar);
        hashMap.put("AES256_CMAC", zzhqzVar);
        zzhqx zzhqxVar = new zzhqx(null);
        zzhqxVar.zza(32);
        zzhqxVar.zzb(16);
        zzhqxVar.zzc(zzhqy.zzd);
        hashMap.put("AES256_CMAC_RAW", zzhqxVar.zzd());
        zza2.zzd(Collections.unmodifiableMap(hashMap));
        zzhok.zza().zzb(zzd, true);
    }

    public static /* synthetic */ zzhqs zzb(zzhqz zzhqzVar, Integer num) {
        zze(zzhqzVar);
        zzhqr zzhqrVar = new zzhqr(null);
        zzhqrVar.zza(zzhqzVar);
        zzhqrVar.zzb(zzidz.zzb(zzhqzVar.zzc()));
        zzhqrVar.zzc(num);
        return zzhqrVar.zzd();
    }

    public static /* synthetic */ zzhra zzc(zzhqs zzhqsVar) {
        zze(zzhqsVar.zzf());
        return zzhsh.zza(zzhqsVar);
    }

    public static /* synthetic */ zzhgs zzd(zzhqs zzhqsVar) {
        zze(zzhqsVar.zzf());
        return zzidn.zza(zzhqsVar);
    }

    private static void zze(zzhqz zzhqzVar) throws GeneralSecurityException {
        if (zzhqzVar.zzc() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }
}
