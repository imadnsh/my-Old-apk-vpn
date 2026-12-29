package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final /* synthetic */ class zzhio implements zzhoj {
    static final /* synthetic */ zzhio zza = new zzhio();

    private /* synthetic */ zzhio() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) {
        zzhit zzhitVar = (zzhit) zzhgtVar;
        int i = zzhiq.zza;
        if (zzhitVar.zzc() == 24) {
            throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
        }
        zzhil zzhilVar = new zzhil(null);
        zzhilVar.zza(zzhitVar);
        zzhilVar.zzc(num);
        zzhilVar.zzb(zzidz.zzb(zzhitVar.zzc()));
        return zzhilVar.zzd();
    }
}
