package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzhzo {
    private static final zzhqb zza = zzhqb.zzd(zzhzm.zza, zzhzi.class, zzhha.class);
    private static final zzhqb zzb = zzhqb.zzd(zzhzn.zza, zzhzk.class, zzhhb.class);
    private static final zzhgu zzc;
    private static final zzhgd zzd;
    private static final zzhoj zze;
    private static final int zzf;

    static {
        int i = zzhwk.zza;
        zzc = zzhos.zze("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", zzhha.class, zzihc.zzbt(zzhwk.class));
        int i2 = zzhwm.zza;
        zzd = zzhos.zzf("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", zzhhb.class, 5, zzihc.zzbt(zzhwm.class));
        zze = zzhzl.zza;
        zzf = 2;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        int i = zzf;
        if (!zzhnn.zza(i)) {
            throw new GeneralSecurityException("Can not use RSA SSA PKCS1 in FIPS-mode, as BoringCrypto module is not available.");
        }
        int i2 = zzibj.zza;
        zzibj.zzg(zzhpn.zza());
        zzhpi zza2 = zzhpi.zza();
        HashMap hashMap = new HashMap();
        hashMap.put("RSA_SSA_PKCS1_3072_SHA256_F4", zzhyy.zzh);
        BigInteger bigInteger = zzhzg.zza;
        zzhzd zzhzdVar = new zzhzd(null);
        zzhzdVar.zzd(zzhze.zza);
        zzhzdVar.zza(3072);
        BigInteger bigInteger2 = zzhzg.zza;
        zzhzdVar.zzb(bigInteger2);
        zzhzf zzhzfVar = zzhzf.zzd;
        zzhzdVar.zzc(zzhzfVar);
        hashMap.put("RSA_SSA_PKCS1_3072_SHA256_F4_RAW", zzhzdVar.zze());
        hashMap.put("RSA_SSA_PKCS1_3072_SHA256_F4_WITHOUT_PREFIX", zzhyy.zzi);
        hashMap.put("RSA_SSA_PKCS1_4096_SHA512_F4", zzhyy.zzj);
        zzhzd zzhzdVar2 = new zzhzd(null);
        zzhzdVar2.zzd(zzhze.zzc);
        zzhzdVar2.zza(4096);
        zzhzdVar2.zzb(bigInteger2);
        zzhzdVar2.zzc(zzhzfVar);
        hashMap.put("RSA_SSA_PKCS1_4096_SHA512_F4_RAW", zzhzdVar2.zze());
        zza2.zzd(hashMap);
        zzhpj.zza().zzb(zza);
        zzhpj.zza().zzb(zzb);
        zzhpd.zza().zzb(zze, zzhzg.class);
        zzhok.zza().zzf(zzc, i, true);
        zzhok.zza().zzf(zzd, i, false);
    }
}
