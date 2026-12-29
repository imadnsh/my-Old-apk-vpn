package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final /* synthetic */ class zzhpc implements zzhoj {
    static final /* synthetic */ zzhpc zza = new zzhpc();

    private /* synthetic */ zzhpc() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) {
        int i = zzhpd.zza;
        zzhgz zzb = ((zzhov) zzhgtVar).zzb();
        zzhgd zzd = zzhok.zza().zzd(zzb.zzc());
        if (!zzhok.zza().zze(zzb.zzc())) {
            throw new GeneralSecurityException("Creating new keys is not allowed.");
        }
        zzhvg zzd2 = zzd.zzd(zzb.zzd());
        return new zzhou(zzhgx.zza(zzd2.zza(), zzd2.zzb(), zzhqi.zzc(zzd2.zzi()), zzb.zzb(), num), zzhga.zza());
    }
}
