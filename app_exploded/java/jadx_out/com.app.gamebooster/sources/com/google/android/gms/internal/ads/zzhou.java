package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhou extends zzhgc {
    private final zzhgx zza;

    public zzhou(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zze(zzhgxVar, zzhhgVar);
        this.zza = zzhgxVar;
    }

    private static void zze(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (zzhgxVar.zzd().equals(zzhgv.zzb)) {
            return;
        }
        zzhgv zzd = zzhgxVar.zzd();
        zzhgv zzhgvVar = zzhgv.zza;
        zzd.getClass();
    }

    @Override // com.google.android.gms.internal.ads.zzhgc
    public final zzhgt zza() {
        zzhgx zzhgxVar = this.zza;
        return new zzhot(zzhgxVar.zzb(), zzhgxVar.zze(), null);
    }

    @Override // com.google.android.gms.internal.ads.zzhgc
    public final Integer zzb() {
        return this.zza.zzf();
    }

    public final zzhgx zzc(zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhgx zzhgxVar = this.zza;
        zze(zzhgxVar, zzhhgVar);
        return zzhgxVar;
    }

    public final zzidx zzd() throws GeneralSecurityException {
        zzhgx zzhgxVar = this.zza;
        if (zzhgxVar.zze().equals(zzhgw.zzd)) {
            return zzidx.zza(new byte[0]);
        }
        if (zzhgxVar.zze().equals(zzhgw.zzb)) {
            return zzhpo.zzb(zzhgxVar.zzf().intValue());
        }
        if (zzhgxVar.zze().equals(zzhgw.zzc) || zzhgxVar.zze().equals(zzhgw.zze)) {
            return zzhpo.zza(zzhgxVar.zzf().intValue());
        }
        throw new GeneralSecurityException("Unknown output prefix type");
    }
}
