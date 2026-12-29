package com.google.android.gms.internal.ads;

import com.adapty.internal.utils.HashingHelper;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzidu {
    public static String zza(zzidg zzidgVar) throws GeneralSecurityException {
        zzidv.zzb(zzidgVar);
        return zzidgVar.toString().concat("withECDSA");
    }

    public static String zzb(zzidg zzidgVar) throws GeneralSecurityException {
        int ordinal = zzidgVar.ordinal();
        if (ordinal == 0) {
            return AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1;
        }
        if (ordinal == 1) {
            return "SHA-224";
        }
        if (ordinal == 2) {
            return HashingHelper.SHA_256;
        }
        if (ordinal == 3) {
            return "SHA-384";
        }
        if (ordinal == 4) {
            return "SHA-512";
        }
        throw new GeneralSecurityException("Unsupported hash ".concat(zzidgVar.toString()));
    }
}
