package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzica {
    public static zzhhb zza(zzhgo zzhgoVar, zzhqg zzhqgVar) throws GeneralSecurityException {
        zzidx zzd;
        zzhpw zzhpwVar = new zzhpw();
        for (int i = 0; i < zzhgoVar.zzd(); i++) {
            zzhgl zze = ((zzhgn) zzhgoVar).zze(i);
            if (zze.zzb().equals(zzhge.zza)) {
                zzhhb zzhhbVar = (zzhhb) zzhqgVar.zza(zze);
                zzhgc zza = zze.zza();
                if (zza instanceof zziae) {
                    zzd = ((zziae) zza).zze();
                } else {
                    if (!(zza instanceof zzhou)) {
                        String name = zza.getClass().getName();
                        String valueOf = String.valueOf(zza.zza());
                        throw new GeneralSecurityException(AbstractC8432xM.m35722h(new StringBuilder(name.length() + 59 + valueOf.length()), "Cannot get output prefix for key of class ", name, " with parameters ", valueOf));
                    }
                    zzd = ((zzhou) zza).zzd();
                }
                zzhpwVar.zza(zzd, new zzibz(zzhhbVar, zze.zzc()));
            }
        }
        zzhox zzhoxVar = (zzhox) zzhgoVar.zzf(zzhox.class);
        return new zziby(zzhpwVar.zzb(), (zzhoxVar == null || zzhoxVar.zza()) ? zzhpb.zza : zzhph.zza().zzb().zza(zzhgoVar, zzhoxVar, "public_key_verify", "verify"));
    }
}
