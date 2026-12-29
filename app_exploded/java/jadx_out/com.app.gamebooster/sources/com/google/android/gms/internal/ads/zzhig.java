package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final /* synthetic */ class zzhig implements zzhoj {
    static final /* synthetic */ zzhig zza = new zzhig();

    private /* synthetic */ zzhig() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) {
        zzhik zzhikVar = (zzhik) zzhgtVar;
        int i = zzhih.zza;
        if (zzhikVar.zzc() == 24) {
            throw new GeneralSecurityException("192 bit AES EAX Parameters are not valid");
        }
        zzhid zzhidVar = new zzhid(null);
        zzhidVar.zza(zzhikVar);
        zzhidVar.zzc(num);
        zzhidVar.zzb(zzidz.zzb(zzhikVar.zzc()));
        return zzhidVar.zzd();
    }
}
