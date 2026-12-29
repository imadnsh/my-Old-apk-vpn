package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhlv {
    private static final zzhpu zza = zzhpu.zzc(zzhlu.zza, zzhit.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhlr.zza, "type.googleapis.com/google.crypto.tink.AesGcmKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhls.zza, zzhim.class);
    private static final zzhon zzd = zzhon.zzc(zzhlt.zza, "type.googleapis.com/google.crypto.tink.AesGcmKey");

    public static zzhgz zza(zzhit zzhitVar) throws GeneralSecurityException {
        zzhgw zzf = zzf(zzhitVar.zzd());
        zzhua zzd2 = zzhub.zzd();
        zzd2.zza(zzhitVar.zzc());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.AesGcmKey", zzf, ((zzhub) zzd2.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhim zzhimVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhty zzd2 = zzhtz.zzd();
        byte[] zzc2 = zzhimVar.zze().zzc(zzhhgVar);
        zzd2.zza(zzifx.zzt(zzc2, 0, zzc2.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.AesGcmKey", ((zzhtz) zzd2.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhimVar.zzf().zzd()), zzhimVar.zzb());
    }

    public static zzhit zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            zzhub zzc2 = zzhub.zzc(zzhgzVar.zzd(), zzigm.zzb());
            if (zzc2.zzb() != 0) {
                throw new GeneralSecurityException("Only version 0 parameters are accepted");
            }
            zzhir zzb2 = zzhit.zzb();
            zzb2.zza(zzc2.zza());
            zzb2.zzb(12);
            zzb2.zzc(16);
            zzb2.zzd(zzg(zzhgzVar.zzb()));
            return zzb2.zze();
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e);
        }
    }

    public static zzhim zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
        }
        try {
            zzhtz zzc2 = zzhtz.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzc2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhir zzb2 = zzhit.zzb();
            zzb2.zza(zzc2.zzb().zzb());
            zzb2.zzb(12);
            zzb2.zzc(16);
            zzb2.zzd(zzg(zzhgxVar.zze()));
            zzhit zze = zzb2.zze();
            zzhil zzd2 = zzhim.zzd();
            zzd2.zza(zze);
            zzd2.zzb(zzidz.zza(zzc2.zzb().zzA(), zzhhgVar));
            zzd2.zzc(zzhgxVar.zzf());
            return zzd2.zzd();
        } catch (zzihu unused) {
            throw new GeneralSecurityException("Parsing AesGcmKey failed");
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhis zzhisVar) throws GeneralSecurityException {
        if (zzhisVar.equals(zzhis.zza)) {
            return zzhgw.zzb;
        }
        if (zzhisVar.equals(zzhis.zzb)) {
            return zzhgw.zze;
        }
        if (zzhisVar.equals(zzhis.zzc)) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhisVar)));
    }

    private static zzhis zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhis.zza;
        }
        if (zzhgwVar == zzhgw.zze || zzhgwVar == zzhgw.zzc) {
            return zzhis.zzb;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhis.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
