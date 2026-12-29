package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhqi {
    public static zzidx zza(zzhgw zzhgwVar, Integer num) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzd) {
            if (num == null) {
                return zzhpo.zza;
            }
            throw new GeneralSecurityException("RAW output prefix type cannot have an id requirement");
        }
        if (num == null) {
            String zzhgwVar2 = zzhgwVar.toString();
            throw new GeneralSecurityException(GD0.m2530l("idRequirement must be non-null for ", zzhgwVar2, new StringBuilder(zzhgwVar2.length() + 40), " type"));
        }
        if (zzhgwVar == zzhgw.zzb) {
            return zzhpo.zzb(num.intValue());
        }
        if (zzhgwVar == zzhgw.zzc || zzhgwVar == zzhgw.zze) {
            return zzhpo.zza(num.intValue());
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    public static int zzb(zzhgv zzhgvVar) throws GeneralSecurityException {
        if (zzhgvVar.equals(zzhgv.zza)) {
            return 2;
        }
        if (zzhgvVar.equals(zzhgv.zzb)) {
            return 3;
        }
        if (zzhgvVar.equals(zzhgv.zzc)) {
            return 4;
        }
        if (zzhgvVar.equals(zzhgv.zzd)) {
            return 5;
        }
        if (zzhgvVar.equals(zzhgv.zze)) {
            return 6;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(zzhgvVar.toString()));
    }

    public static zzhgv zzc(int i) throws GeneralSecurityException {
        int i2 = i - 2;
        if (i2 == 0) {
            return zzhgv.zza;
        }
        if (i2 == 1) {
            return zzhgv.zzb;
        }
        if (i2 == 2) {
            return zzhgv.zzc;
        }
        if (i2 == 3) {
            return zzhgv.zzd;
        }
        if (i2 == 4) {
            return zzhgv.zze;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(Integer.toString(i2)));
    }

    public static zzhgw zzd(int i) throws GeneralSecurityException {
        int i2 = i - 2;
        if (i2 == 0) {
            return zzhgw.zza;
        }
        if (i2 == 1) {
            return zzhgw.zzb;
        }
        if (i2 == 2) {
            return zzhgw.zzc;
        }
        if (i2 == 3) {
            return zzhgw.zzd;
        }
        if (i2 == 4) {
            return zzhgw.zze;
        }
        if (i2 == 5) {
            return zzhgw.zzf;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(Integer.toString(i2)));
    }

    public static int zze(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar.equals(zzhgw.zza)) {
            return 2;
        }
        if (zzhgwVar.equals(zzhgw.zzb)) {
            return 3;
        }
        if (zzhgwVar.equals(zzhgw.zzc)) {
            return 4;
        }
        if (zzhgwVar.equals(zzhgw.zzd)) {
            return 5;
        }
        if (zzhgwVar.equals(zzhgw.zze)) {
            return 6;
        }
        if (zzhgwVar.equals(zzhgw.zzf)) {
            return 7;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
