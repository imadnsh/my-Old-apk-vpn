package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzibl implements zzhhb {
    private static final byte[] zza = new byte[0];
    private static final byte[] zzb = {0};
    private final RSAPublicKey zzc;
    private final String zzd;
    private final byte[] zze;
    private final byte[] zzf;
    private final Provider zzg;

    private zzibl(RSAPublicKey rSAPublicKey, zzhze zzhzeVar, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzhnn.zza(2)) {
            throw new GeneralSecurityException("Can not use RSA-PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        }
        zzidv.zzc(rSAPublicKey.getModulus().bitLength());
        zzidv.zzd(rSAPublicKey.getPublicExponent());
        this.zzc = rSAPublicKey;
        this.zzd = zzc(zzhzeVar);
        this.zze = bArr;
        this.zzf = bArr2;
        this.zzg = provider;
    }

    public static Provider zzb() {
        if (zzhqq.zza()) {
            zzhqq.zzb().getClass();
        }
        return zzhnr.zza();
    }

    public static String zzc(zzhze zzhzeVar) throws GeneralSecurityException {
        if (zzhzeVar == zzhze.zza) {
            return "SHA256withRSA";
        }
        if (zzhzeVar == zzhze.zzb) {
            return "SHA384withRSA";
        }
        if (zzhzeVar == zzhze.zzc) {
            return "SHA512withRSA";
        }
        throw new GeneralSecurityException("unknown hash type");
    }

    public static zzhhb zzd(zzhzk zzhzkVar) throws GeneralSecurityException {
        Provider zzb2 = zzb();
        if (zzb2 != null) {
            return zze(zzhzkVar, zzb2);
        }
        throw new NoSuchProviderException("RSA-PKCS1.5 using Conscrypt is not supported.");
    }

    public static zzhhb zze(zzhzk zzhzkVar, Provider provider) throws GeneralSecurityException {
        return new zzibl((RSAPublicKey) KeyFactory.getInstance("RSA", provider).generatePublic(new RSAPublicKeySpec(zzhzkVar.zzd(), zzhzkVar.zzf().zzd())), zzhzkVar.zzf().zzf(), zzhzkVar.zze().zzc(), zzhzkVar.zzf().zze().equals(zzhzf.zzc) ? zzb : zza, provider);
    }

    @Override // com.google.android.gms.internal.ads.zzhhb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zze;
        if (!zzhqq.zzc(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        String str = this.zzd;
        Provider provider = this.zzg;
        RSAPublicKey rSAPublicKey = this.zzc;
        Signature signature = Signature.getInstance(str, provider);
        signature.initVerify(rSAPublicKey);
        signature.update(bArr2);
        byte[] bArr4 = this.zzf;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        try {
            if (signature.verify(Arrays.copyOfRange(bArr, bArr3.length, bArr.length))) {
                return;
            }
        } catch (RuntimeException unused) {
        }
        throw new GeneralSecurityException("Invalid signature");
    }
}
