package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECPrivateKeySpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zziaq implements zzhha {
    private static final byte[] zza = new byte[0];
    private static final byte[] zzb = {0};

    private zziaq(ECPrivateKey eCPrivateKey, zzidg zzidgVar, zzicq zzicqVar, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzhnn.zza(2)) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        }
        zzidu.zza(zzidgVar);
    }

    public static zzhha zzb(zzhxm zzhxmVar) throws GeneralSecurityException {
        Provider zza2 = zzhnr.zza();
        return new zziaq((ECPrivateKey) (zza2 != null ? KeyFactory.getInstance("EC", zza2) : (KeyFactory) zzicx.zzf.zzb("EC")).generatePrivate(new ECPrivateKeySpec(zzhxmVar.zzf().zzb(zzhga.zza()), zzicr.zzb((zzicp) zziar.zzc.zzb(zzhxmVar.zzd().zzd())))), (zzidg) zziar.zza.zzb(zzhxmVar.zzd().zze()), (zzicq) zziar.zzb.zzb(zzhxmVar.zzd().zzc()), zzhxmVar.zze().zze().zzc(), zzhxmVar.zzd().zzf().equals(zzhxj.zzc) ? zzb : zza, zza2);
    }

    @Override // com.google.android.gms.internal.ads.zzhha
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
