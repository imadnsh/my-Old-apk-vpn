package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhsg implements zzhra {
    private zzhsg(zzhqs zzhqsVar, Provider provider) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode.");
        }
        try {
            Mac.getInstance("AESCMAC", provider);
            zzhqsVar.zze().zzc();
            zzhqsVar.zzf();
            new SecretKeySpec(zzhqsVar.zzd().zzc(zzhga.zza()), "AES");
        } catch (NoSuchAlgorithmException e) {
            throw new GeneralSecurityException("AES-CMAC not available.", e);
        }
    }

    public static zzhra zza(zzhqs zzhqsVar, Provider provider) throws GeneralSecurityException {
        return new zzhsg(zzhqsVar, provider);
    }
}
