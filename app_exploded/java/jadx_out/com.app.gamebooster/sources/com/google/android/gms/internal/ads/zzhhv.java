package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final /* synthetic */ class zzhhv implements zzhoj {
    static final /* synthetic */ zzhhv zza = new zzhhv();

    private /* synthetic */ zzhhv() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) {
        zzhic zzhicVar = (zzhic) zzhgtVar;
        int i = zzhhy.zza;
        if (zzhicVar.zzc() != 16 && zzhicVar.zzc() != 32) {
            throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
        }
        zzhht zzhhtVar = new zzhht(null);
        zzhhtVar.zza(zzhicVar);
        zzhhtVar.zzd(num);
        zzhhtVar.zzb(zzidz.zzb(zzhicVar.zzc()));
        zzhhtVar.zzc(zzidz.zzb(zzhicVar.zzd()));
        return zzhhtVar.zze();
    }
}
