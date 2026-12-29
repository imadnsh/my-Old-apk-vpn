package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzibk implements zzhha {
    private static final byte[] zzb = new byte[0];
    private static final byte[] zzc = {0};
    private static final byte[] zzd = {1, 2, 3};
    Provider zza;
    private final RSAPrivateCrtKey zze;
    private final String zzf;
    private final byte[] zzg;
    private final byte[] zzh;
    private final zzhhb zzi;

    private zzibk(RSAPrivateCrtKey rSAPrivateCrtKey, zzhze zzhzeVar, byte[] bArr, byte[] bArr2, zzhhb zzhhbVar, Provider provider) throws GeneralSecurityException {
        if (!zzhnn.zza(2)) {
            throw new GeneralSecurityException("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        }
        if (zzhzeVar != zzhze.zza && zzhzeVar != zzhze.zzb && zzhzeVar != zzhze.zzc) {
            throw new GeneralSecurityException("Unsupported hash: ".concat(String.valueOf(zzhzeVar)));
        }
        zzidv.zzc(rSAPrivateCrtKey.getModulus().bitLength());
        zzidv.zzd(rSAPrivateCrtKey.getPublicExponent());
        this.zze = rSAPrivateCrtKey;
        this.zzf = zzibl.zzc(zzhzeVar);
        this.zzg = bArr;
        this.zzh = bArr2;
        this.zzi = zzhhbVar;
        this.zza = provider;
    }

    public static zzhha zzb(zzhzi zzhziVar) throws GeneralSecurityException {
        Provider zzb2 = zzibl.zzb();
        zzibk zzibkVar = new zzibk((RSAPrivateCrtKey) (zzb2 != null ? KeyFactory.getInstance("RSA", zzb2) : (KeyFactory) zzicx.zzf.zzb("RSA")).generatePrivate(new RSAPrivateCrtKeySpec(zzhziVar.zze().zzd(), zzhziVar.zzd().zzd(), zzhziVar.zzi().zzb(zzhga.zza()), zzhziVar.zzf().zzb(zzhga.zza()), zzhziVar.zzh().zzb(zzhga.zza()), zzhziVar.zzj().zzb(zzhga.zza()), zzhziVar.zzk().zzb(zzhga.zza()), zzhziVar.zzl().zzb(zzhga.zza()))), zzhziVar.zzd().zzf(), zzhziVar.zze().zze().zzc(), zzhziVar.zzd().zze().equals(zzhzf.zzc) ? zzc : zzb, zzb2 != null ? zzibl.zze(zzhziVar.zze(), zzb2) : zzidp.zzb(zzhziVar.zze()), zzb2);
        zzibkVar.zza(zzd);
        return zzibkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhha
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        Signature signature;
        Provider provider = this.zza;
        if (provider != null) {
            signature = Signature.getInstance(this.zzf, provider);
        } else {
            signature = (Signature) zzicx.zzc.zzb(this.zzf);
        }
        signature.initSign(this.zze);
        signature.update(bArr);
        byte[] bArr2 = this.zzh;
        if (bArr2.length > 0) {
            signature.update(bArr2);
        }
        byte[] sign = signature.sign();
        byte[] bArr3 = this.zzg;
        if (bArr3.length > 0) {
            sign = zzicj.zza(bArr3, sign);
        }
        try {
            this.zzi.zza(sign, bArr);
            return sign;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("RSA signature computation error", e);
        }
    }
}
