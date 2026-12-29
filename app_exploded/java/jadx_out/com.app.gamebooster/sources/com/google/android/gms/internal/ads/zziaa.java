package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zziaa {
    private static final zzhqb zza = zzhqb.zzd(zzhzy.zza, zzhzu.class, zzhha.class);
    private static final zzhqb zzb = zzhqb.zzd(zzhzz.zza, zzhzw.class, zzhhb.class);
    private static final zzhgu zzc;
    private static final zzhgd zzd;
    private static final zzhoj zze;
    private static final int zzf;

    static {
        int i = zzhws.zza;
        zzc = zzhos.zze("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", zzhha.class, zzihc.zzbt(zzhws.class));
        int i2 = zzhwu.zza;
        zzd = zzhos.zzf("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", zzhhb.class, 5, zzihc.zzbt(zzhwu.class));
        zze = zzhzx.zza;
        zzf = 2;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        int i = zzf;
        if (!zzhnn.zza(i)) {
            throw new GeneralSecurityException("Can not use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        int i2 = zzibs.zza;
        zzibs.zzg(zzhpn.zza());
        zzhpi zza2 = zzhpi.zza();
        HashMap hashMap = new HashMap();
        BigInteger bigInteger = zzhzs.zza;
        zzhzp zzhzpVar = new zzhzp(null);
        zzhzq zzhzqVar = zzhzq.zza;
        zzhzpVar.zzd(zzhzqVar);
        zzhzpVar.zze(zzhzqVar);
        zzhzpVar.zzf(32);
        zzhzpVar.zza(3072);
        BigInteger bigInteger2 = zzhzs.zza;
        zzhzpVar.zzb(bigInteger2);
        zzhzr zzhzrVar = zzhzr.zza;
        zzhzpVar.zzc(zzhzrVar);
        hashMap.put("RSA_SSA_PSS_3072_SHA256_F4", zzhzpVar.zzg());
        zzhzp zzhzpVar2 = new zzhzp(null);
        zzhzpVar2.zzd(zzhzqVar);
        zzhzpVar2.zze(zzhzqVar);
        zzhzpVar2.zzf(32);
        zzhzpVar2.zza(3072);
        zzhzpVar2.zzb(bigInteger2);
        zzhzr zzhzrVar2 = zzhzr.zzd;
        zzhzpVar2.zzc(zzhzrVar2);
        hashMap.put("RSA_SSA_PSS_3072_SHA256_F4_RAW", zzhzpVar2.zzg());
        hashMap.put("RSA_SSA_PSS_3072_SHA256_SHA256_32_F4", zzhyy.zzk);
        zzhzp zzhzpVar3 = new zzhzp(null);
        zzhzq zzhzqVar2 = zzhzq.zzc;
        zzhzpVar3.zzd(zzhzqVar2);
        zzhzpVar3.zze(zzhzqVar2);
        zzhzpVar3.zzf(64);
        zzhzpVar3.zza(4096);
        zzhzpVar3.zzb(bigInteger2);
        zzhzpVar3.zzc(zzhzrVar);
        hashMap.put("RSA_SSA_PSS_4096_SHA512_F4", zzhzpVar3.zzg());
        zzhzp zzhzpVar4 = new zzhzp(null);
        zzhzpVar4.zzd(zzhzqVar2);
        zzhzpVar4.zze(zzhzqVar2);
        zzhzpVar4.zzf(64);
        zzhzpVar4.zza(4096);
        zzhzpVar4.zzb(bigInteger2);
        zzhzpVar4.zzc(zzhzrVar2);
        hashMap.put("RSA_SSA_PSS_4096_SHA512_F4_RAW", zzhzpVar4.zzg());
        hashMap.put("RSA_SSA_PSS_4096_SHA512_SHA512_64_F4", zzhyy.zzl);
        zza2.zzd(Collections.unmodifiableMap(hashMap));
        zzhpj.zza().zzb(zza);
        zzhpj.zza().zzb(zzb);
        zzhpd.zza().zzb(zze, zzhzs.class);
        zzhok.zza().zzf(zzc, i, true);
        zzhok.zza().zzf(zzd, i, false);
    }
}
