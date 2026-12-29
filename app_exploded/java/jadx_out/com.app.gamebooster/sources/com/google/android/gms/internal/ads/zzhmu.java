package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhmu {
    public static zzhfw zza(zzhgo zzhgoVar, zzhqg zzhqgVar) throws GeneralSecurityException {
        zzhoy zzhoyVar;
        zzhoy zzhoyVar2;
        zzidx zzd;
        if (!zzhqq.zzd(zzhgoVar)) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        zzhpw zzhpwVar = new zzhpw();
        for (int i = 0; i < zzhgoVar.zzd(); i++) {
            zzhgl zze = ((zzhgn) zzhgoVar).zze(i);
            if (zze.zzb().equals(zzhge.zza)) {
                zzhgc zza = zze.zza();
                if (zza instanceof zzhhp) {
                    zzd = ((zzhhp) zza).zzc();
                } else {
                    if (!(zza instanceof zzhou)) {
                        String name = zza.getClass().getName();
                        String valueOf = String.valueOf(zza.zza());
                        throw new GeneralSecurityException(AbstractC8432xM.m35722h(new StringBuilder(name.length() + 59 + valueOf.length()), "Cannot get output prefix for key of class ", name, " with parameters ", valueOf));
                    }
                    zzd = ((zzhou) zza).zzd();
                }
                zzhpwVar.zza(zzd, new zzhms((zzhfw) zzhqgVar.zza(zze), zze.zzc()));
            }
        }
        zzhox zzhoxVar = (zzhox) zzhgoVar.zzf(zzhox.class);
        if (zzhoxVar == null || zzhoxVar.zza()) {
            zzhoyVar = zzhpb.zza;
            zzhoyVar2 = zzhoyVar;
        } else {
            zzhoz zzb = zzhph.zza().zzb();
            zzhoy zza2 = zzb.zza(zzhgoVar, zzhoxVar, "aead", "encrypt");
            zzhoyVar2 = zzb.zza(zzhgoVar, zzhoxVar, "aead", "decrypt");
            zzhoyVar = zza2;
        }
        zzhgn zzhgnVar = (zzhgn) zzhgoVar;
        return new zzhmt(new zzhms((zzhfw) zzhqgVar.zza(zzhgnVar.zzc()), zzhgnVar.zzc().zzc()), zzhpwVar.zzb(), zzhoyVar, zzhoyVar2, null);
    }
}
