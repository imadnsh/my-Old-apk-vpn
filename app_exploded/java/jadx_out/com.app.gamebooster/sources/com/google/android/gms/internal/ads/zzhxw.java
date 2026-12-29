package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final /* synthetic */ class zzhxw implements zzhoj {
    static final /* synthetic */ zzhxw zza = new zzhxw();

    private /* synthetic */ zzhxw() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) {
        zzhxu zzhxuVar = (zzhxu) zzhgtVar;
        if (zzhno.zza()) {
            throw new GeneralSecurityException("Cannot create a new Ed25519 Key as FIPS mode is enabled.");
        }
        zzicl zzc = zzicl.zzc();
        return zzhxv.zzc(zzhyb.zzc(zzhxuVar.zzc(), zzidx.zza(zzc.zza()), num), zzidz.zza(zzc.zzb(), zzhga.zza()));
    }
}
