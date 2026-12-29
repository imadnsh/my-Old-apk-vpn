package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhxs {
    private static final zzhqb zza = zzhqb.zzd(zzhxq.zza, zzhxm.class, zzhha.class);
    private static final zzhqb zzb = zzhqb.zzd(zzhxr.zza, zzhxo.class, zzhhb.class);
    private static final zzhgu zzc;
    private static final zzhgd zzd;
    private static final zzhoj zze;
    private static final int zzf;

    static {
        int i = zzhup.zza;
        zzc = zzhos.zze("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", zzhha.class, zzihc.zzbt(zzhup.class));
        int i2 = zzhur.zza;
        zzd = zzhos.zzf("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", zzhhb.class, 5, zzihc.zzbt(zzhur.class));
        zze = zzhxp.zza;
        zzf = 2;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        int i = zzf;
        if (!zzhnn.zza(i)) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto module is not available.");
        }
        zziap.zzg(zzhpn.zza());
        zzhpi zza2 = zzhpi.zza();
        HashMap hashMap = new HashMap();
        hashMap.put("ECDSA_P256", zzhyy.zza);
        hashMap.put("ECDSA_P256_IEEE_P1363", zzhyy.zzd);
        zzhxf zzhxfVar = new zzhxf(null);
        zzhxfVar.zzc(zzhxh.zza);
        zzhxfVar.zzb(zzhxg.zza);
        zzhxfVar.zza(zzhxi.zza);
        zzhxfVar.zzd(zzhxj.zzd);
        hashMap.put("ECDSA_P256_RAW", zzhxfVar.zze());
        hashMap.put("ECDSA_P256_IEEE_P1363_WITHOUT_PREFIX", zzhyy.zzf);
        hashMap.put("ECDSA_P384", zzhyy.zzb);
        hashMap.put("ECDSA_P384_IEEE_P1363", zzhyy.zze);
        zzhxf zzhxfVar2 = new zzhxf(null);
        zzhxfVar2.zzc(zzhxh.zzc);
        zzhxg zzhxgVar = zzhxg.zzb;
        zzhxfVar2.zzb(zzhxgVar);
        zzhxi zzhxiVar = zzhxi.zzb;
        zzhxfVar2.zza(zzhxiVar);
        zzhxj zzhxjVar = zzhxj.zza;
        zzhxfVar2.zzd(zzhxjVar);
        hashMap.put("ECDSA_P384_SHA512", zzhxfVar2.zze());
        zzhxf zzhxfVar3 = new zzhxf(null);
        zzhxfVar3.zzc(zzhxh.zzb);
        zzhxfVar3.zzb(zzhxgVar);
        zzhxfVar3.zza(zzhxiVar);
        zzhxfVar3.zzd(zzhxjVar);
        hashMap.put("ECDSA_P384_SHA384", zzhxfVar3.zze());
        hashMap.put("ECDSA_P521", zzhyy.zzc);
        hashMap.put("ECDSA_P521_IEEE_P1363", zzhyy.zzg);
        zza2.zzd(Collections.unmodifiableMap(hashMap));
        zzhpj.zza().zzb(zza);
        zzhpj.zza().zzb(zzb);
        zzhpd.zza().zzb(zze, zzhxk.class);
        zzhok.zza().zzf(zzc, i, true);
        zzhok.zza().zzf(zzd, i, false);
    }
}
