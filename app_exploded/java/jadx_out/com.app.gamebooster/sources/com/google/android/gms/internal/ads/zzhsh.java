package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhsh implements zzhra {
    public zzhsh(zzhqs zzhqsVar) {
    }

    public static zzhra zza(zzhqs zzhqsVar) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode.");
        }
        Provider zza = zzhnr.zza();
        if (zza != null) {
            try {
                return zzhsg.zza(zzhqsVar, zza);
            } catch (GeneralSecurityException unused) {
            }
        }
        return new zzhsh(zzhqsVar);
    }
}
