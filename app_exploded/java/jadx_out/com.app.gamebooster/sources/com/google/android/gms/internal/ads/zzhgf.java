package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzhgf {
    private final zzhgt zza;

    private zzhgf(zzhgt zzhgtVar) {
        this.zza = zzhgtVar;
    }

    public static zzhgf zza(zzhgt zzhgtVar) throws GeneralSecurityException {
        return new zzhgf(zzhgtVar);
    }

    public final zzhvj zzb() {
        try {
            zzhgt zzhgtVar = this.zza;
            zzhgz zzb = zzhgtVar instanceof zzhov ? ((zzhov) zzhgtVar).zzb() : zzhpn.zza().zzk(zzhgtVar);
            zzhvi zzd = zzhvj.zzd();
            zzd.zza(zzb.zzc());
            zzd.zzb(zzb.zzd());
            zzd.zzc(zzhqi.zze(zzb.zzb()));
            return (zzhvj) zzd.zzbu();
        } catch (GeneralSecurityException e) {
            throw new zzhqp("Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat(String.valueOf(this.zza)), e);
        }
    }

    public final zzhgt zzc() throws GeneralSecurityException {
        zzhgt zzhgtVar = this.zza;
        return zzhgtVar != null ? zzhgtVar : zzhhj.zzb(zzb().zzaN(), zzhhf.zza());
    }
}
