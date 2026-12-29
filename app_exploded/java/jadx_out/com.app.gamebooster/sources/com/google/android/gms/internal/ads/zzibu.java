package com.google.android.gms.internal.ads;

import com.adapty.internal.utils.HashingHelper;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPublicKeySpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzibu implements zzhhb {
    private static final byte[] zza = new byte[0];
    private static final byte[] zzb = {0};
    private final RSAPublicKey zzc;
    private final String zzd;
    private final PSSParameterSpec zze;
    private final byte[] zzf;
    private final byte[] zzg;
    private final Provider zzh;

    private zzibu(RSAPublicKey rSAPublicKey, zzhzq zzhzqVar, zzhzq zzhzqVar2, int i, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzhnn.zza(2)) {
            throw new GeneralSecurityException("Cannot use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        if (!zzhzqVar.equals(zzhzqVar2)) {
            throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
        }
        zzidv.zzc(rSAPublicKey.getModulus().bitLength());
        zzidv.zzd(rSAPublicKey.getPublicExponent());
        this.zzc = rSAPublicKey;
        this.zzd = zzc(zzhzqVar);
        this.zze = zzd(zzhzqVar, zzhzqVar2, i);
        this.zzf = bArr;
        this.zzg = bArr2;
        this.zzh = provider;
    }

    public static Provider zzb() {
        if (zzhqq.zza()) {
            zzhqq.zzb().getClass();
        }
        return zzhnr.zza();
    }

    public static String zzc(zzhzq zzhzqVar) {
        if (zzhzqVar == zzhzq.zza) {
            return "SHA256withRSA/PSS";
        }
        if (zzhzqVar == zzhzq.zzb) {
            return "SHA384withRSA/PSS";
        }
        if (zzhzqVar == zzhzq.zzc) {
            return "SHA512withRSA/PSS";
        }
        throw new IllegalArgumentException("Unsupported hash: ".concat(String.valueOf(zzhzqVar)));
    }

    public static PSSParameterSpec zzd(zzhzq zzhzqVar, zzhzq zzhzqVar2, int i) {
        String str;
        MGF1ParameterSpec mGF1ParameterSpec;
        zzhzq zzhzqVar3 = zzhzq.zza;
        if (zzhzqVar == zzhzqVar3) {
            str = HashingHelper.SHA_256;
        } else if (zzhzqVar == zzhzq.zzb) {
            str = "SHA-384";
        } else {
            if (zzhzqVar != zzhzq.zzc) {
                throw new IllegalArgumentException("Unsupported MD hash: ".concat(String.valueOf(zzhzqVar)));
            }
            str = "SHA-512";
        }
        if (zzhzqVar2 == zzhzqVar3) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA256;
        } else if (zzhzqVar2 == zzhzq.zzb) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA384;
        } else {
            if (zzhzqVar2 != zzhzq.zzc) {
                throw new IllegalArgumentException("Unsupported MGF1 hash: ".concat(String.valueOf(zzhzqVar2)));
            }
            mGF1ParameterSpec = MGF1ParameterSpec.SHA512;
        }
        return new PSSParameterSpec(str, "MGF1", mGF1ParameterSpec, i, 1);
    }

    public static zzhhb zze(zzhzw zzhzwVar) throws GeneralSecurityException {
        Provider zzb2 = zzb();
        if (zzb2 == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA", zzb2).generatePublic(new RSAPublicKeySpec(zzhzwVar.zzd(), zzhzwVar.zzf().zzd()));
        zzhzs zzf = zzhzwVar.zzf();
        return new zzibu(rSAPublicKey, zzf.zzf(), zzf.zzg(), zzf.zzh(), zzhzwVar.zze().zzc(), zzhzwVar.zzf().zze().equals(zzhzr.zzc) ? zzb : zza, zzb2);
    }

    @Override // com.google.android.gms.internal.ads.zzhhb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzf;
        if (!zzhqq.zzc(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        String str = this.zzd;
        Provider provider = this.zzh;
        RSAPublicKey rSAPublicKey = this.zzc;
        Signature signature = Signature.getInstance(str, provider);
        signature.initVerify(rSAPublicKey);
        signature.setParameter(this.zze);
        signature.update(bArr2);
        byte[] bArr4 = this.zzg;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        int length = bArr.length;
        int length2 = bArr3.length;
        if (!signature.verify(bArr, length2, length - length2)) {
            throw new GeneralSecurityException("signature verification failed");
        }
    }
}
