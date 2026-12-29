package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhhd implements zzhfz {
    @Override // com.google.android.gms.internal.ads.zzhfz
    public final Object zza(zzhgo zzhgoVar, Class cls) throws GeneralSecurityException {
        return zzhpj.zza().zze(zzhgoVar, cls);
    }

    @Override // com.google.android.gms.internal.ads.zzhfz
    public final Object zzb(Class cls) {
        zzhhe zzhheVar;
        if (cls.equals(zzhgy.class)) {
            zzhheVar = zzhhf.zza;
            return cls.cast(zzhheVar);
        }
        if (!cls.equals(zzhqn.class) || zzhnl.zza.zza()) {
            return null;
        }
        return cls.cast(new zzhhc(this));
    }
}
