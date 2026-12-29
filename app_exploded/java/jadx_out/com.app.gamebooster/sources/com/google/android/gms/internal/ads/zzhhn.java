package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzhhn implements zzhfz {
    @Override // com.google.android.gms.internal.ads.zzhfz
    public final Object zza(zzhgo zzhgoVar, Class cls) throws GeneralSecurityException {
        if (cls == zzhfw.class) {
            return cls.cast(zzhmu.zza(zzhgoVar, zzhhm.zza));
        }
        throw new GeneralSecurityException("AeadConfigurationV1 can only create AEADs");
    }
}
