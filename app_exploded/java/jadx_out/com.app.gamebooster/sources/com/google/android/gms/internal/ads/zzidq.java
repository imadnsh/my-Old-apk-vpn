package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.interfaces.RSAPrivateCrtKey;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzidq implements zzhha {
    public /* synthetic */ zzidq(RSAPrivateCrtKey rSAPrivateCrtKey, zzidg zzidgVar, zzidg zzidgVar2, int i, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (zzhno.zza()) {
            throw new GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        zzidv.zzb(zzidgVar);
        if (!zzidgVar.equals(zzidgVar2)) {
            throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
        }
        zzidv.zzc(rSAPrivateCrtKey.getModulus().bitLength());
        zzidv.zzd(rSAPrivateCrtKey.getPublicExponent());
    }

    @Override // com.google.android.gms.internal.ads.zzhha
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
