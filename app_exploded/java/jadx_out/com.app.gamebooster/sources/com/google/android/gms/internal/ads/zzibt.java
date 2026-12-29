package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzibt implements zzhha {
    private static final byte[] zza = new byte[0];
    private static final byte[] zzb = {0};

    private zzibt(RSAPrivateCrtKey rSAPrivateCrtKey, zzhzq zzhzqVar, zzhzq zzhzqVar2, int i, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzhnn.zza(2)) {
            throw new GeneralSecurityException("Cannot use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        zzidv.zzc(rSAPrivateCrtKey.getModulus().bitLength());
        zzidv.zzd(rSAPrivateCrtKey.getPublicExponent());
        zzibu.zzc(zzhzqVar);
        zzibu.zzd(zzhzqVar, zzhzqVar2, i);
    }

    public static zzhha zzb(zzhzu zzhzuVar) throws GeneralSecurityException {
        Provider zzb2 = zzibu.zzb();
        if (zzb2 == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", zzb2);
        zzhzs zzd = zzhzuVar.zzd();
        return new zzibt((RSAPrivateCrtKey) keyFactory.generatePrivate(new RSAPrivateCrtKeySpec(zzhzuVar.zze().zzd(), zzd.zzd(), zzhzuVar.zzi().zzb(zzhga.zza()), zzhzuVar.zzf().zzb(zzhga.zza()), zzhzuVar.zzh().zzb(zzhga.zza()), zzhzuVar.zzj().zzb(zzhga.zza()), zzhzuVar.zzk().zzb(zzhga.zza()), zzhzuVar.zzl().zzb(zzhga.zza()))), zzd.zzf(), zzd.zzg(), zzd.zzh(), zzhzuVar.zze().zze().zzc(), zzd.zze().equals(zzhzr.zzc) ? zzb : zza, zzb2);
    }

    @Override // com.google.android.gms.internal.ads.zzhha
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
