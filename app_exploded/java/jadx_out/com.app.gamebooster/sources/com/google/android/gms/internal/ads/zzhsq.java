package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhsq {
    public static zzhra zza(zzhgo zzhgoVar, zzhqg zzhqgVar) throws GeneralSecurityException {
        zzidx zzd;
        if (!zzhqq.zzd(zzhgoVar)) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        zzhgl zzc = ((zzhgn) zzhgoVar).zzc();
        zzhpw zzhpwVar = new zzhpw();
        for (int i = 0; i < zzhgoVar.zzd(); i++) {
            zzhgl zze = ((zzhgn) zzhgoVar).zze(i);
            if (zze.zzb().equals(zzhge.zza)) {
                zzhra zzhraVar = (zzhra) zzhqgVar.zza(zze);
                zzhgc zza = zze.zza();
                if (zza instanceof zzhro) {
                    zzd = ((zzhro) zza).zze();
                } else {
                    if (!(zza instanceof zzhou)) {
                        String name = zza.getClass().getName();
                        String valueOf = String.valueOf(zza.zza());
                        throw new GeneralSecurityException(AbstractC8432xM.m35722h(new StringBuilder(name.length() + 59 + valueOf.length()), "Cannot get output prefix for key of class ", name, " with parameters ", valueOf));
                    }
                    zzd = ((zzhou) zza).zzd();
                }
                zzhpwVar.zza(zzd, zzhraVar);
            }
        }
        return new zzhsp(zzhpwVar.zzb(), (zzhra) zzhqgVar.zza(zzc), null);
    }
}
