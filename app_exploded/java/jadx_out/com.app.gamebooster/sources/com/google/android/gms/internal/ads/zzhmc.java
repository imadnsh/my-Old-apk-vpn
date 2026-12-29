package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhmc {
    private static final zzhpu zza = zzhpu.zzc(zzhmb.zza, zzhjc.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhly.zza, "type.googleapis.com/google.crypto.tink.AesGcmSivKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhlz.zza, zzhiv.class);
    private static final zzhon zzd = zzhon.zzc(zzhma.zza, "type.googleapis.com/google.crypto.tink.AesGcmSivKey");

    public static zzhgz zza(zzhjc zzhjcVar) throws GeneralSecurityException {
        zzhgw zzf = zzf(zzhjcVar.zzd());
        zzhue zzd2 = zzhuf.zzd();
        zzd2.zza(zzhjcVar.zzc());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.AesGcmSivKey", zzf, ((zzhuf) zzd2.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhiv zzhivVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhuc zzd2 = zzhud.zzd();
        byte[] zzc2 = zzhivVar.zze().zzc(zzhhgVar);
        zzd2.zza(zzifx.zzt(zzc2, 0, zzc2.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((zzhud) zzd2.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhivVar.zzf().zzd()), zzhivVar.zzb());
    }

    public static zzhjc zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            zzhuf zzc2 = zzhuf.zzc(zzhgzVar.zzd(), zzigm.zzb());
            if (zzc2.zzb() != 0) {
                throw new GeneralSecurityException("Only version 0 parameters are accepted");
            }
            zzhja zzb2 = zzhjc.zzb();
            zzb2.zza(zzc2.zza());
            zzb2.zzb(zzg(zzhgzVar.zzb()));
            return zzb2.zzc();
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e);
        }
    }

    public static zzhiv zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
        }
        try {
            zzhud zzc2 = zzhud.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzc2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhja zzb2 = zzhjc.zzb();
            zzb2.zza(zzc2.zzb().zzb());
            zzb2.zzb(zzg(zzhgxVar.zze()));
            zzhjc zzc3 = zzb2.zzc();
            zzhiu zzd2 = zzhiv.zzd();
            zzd2.zza(zzc3);
            zzd2.zzb(zzidz.zza(zzc2.zzb().zzA(), zzhhgVar));
            zzd2.zzc(zzhgxVar.zzf());
            return zzd2.zzd();
        } catch (zzihu unused) {
            throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhjb zzhjbVar) throws GeneralSecurityException {
        if (zzhjbVar.equals(zzhjb.zza)) {
            return zzhgw.zzb;
        }
        if (zzhjbVar.equals(zzhjb.zzb)) {
            return zzhgw.zze;
        }
        if (zzhjbVar.equals(zzhjb.zzc)) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhjbVar)));
    }

    private static zzhjb zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhjb.zza;
        }
        if (zzhgwVar == zzhgw.zze || zzhgwVar == zzhgw.zzc) {
            return zzhjb.zzb;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhjb.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
