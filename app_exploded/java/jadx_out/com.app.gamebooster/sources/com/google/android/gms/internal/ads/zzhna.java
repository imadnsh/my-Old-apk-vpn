package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhna {
    private static final zzhpu zza = zzhpu.zzc(zzhmz.zza, zzhkx.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhmw.zza, "type.googleapis.com/google.crypto.tink.XAesGcmKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhmx.zza, zzhks.class);
    private static final zzhon zzd = zzhon.zzc(zzhmy.zza, "type.googleapis.com/google.crypto.tink.XAesGcmKey");

    public static zzhgz zza(zzhkx zzhkxVar) throws GeneralSecurityException {
        zzhgw zzf = zzf(zzhkxVar.zzc());
        zzhwx zzd2 = zzhwy.zzd();
        zzhwz zzb2 = zzhxa.zzb();
        zzb2.zza(zzhkxVar.zzd());
        zzd2.zza((zzhxa) zzb2.zzbu());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.XAesGcmKey", zzf, ((zzhwy) zzd2.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhks zzhksVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhwv zze = zzhww.zze();
        byte[] zzc2 = zzhksVar.zze().zzc(zzhhgVar);
        zze.zzb(zzifx.zzt(zzc2, 0, zzc2.length));
        zzhwz zzb2 = zzhxa.zzb();
        zzb2.zza(zzhksVar.zzf().zzd());
        zze.zza((zzhxa) zzb2.zzbu());
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.XAesGcmKey", ((zzhww) zze.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhksVar.zzf().zzc()), zzhksVar.zzb());
    }

    public static zzhkx zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            zzhwy zzc2 = zzhwy.zzc(zzhgzVar.zzd(), zzigm.zzb());
            if (zzc2.zza() == 0) {
                return zzhkx.zzb(zzg(zzhgzVar.zzb()), zzc2.zzb().zza());
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e);
        }
    }

    public static zzhks zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
        }
        try {
            zzhww zzd2 = zzhww.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzd2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (zzd2.zzc().zzb() == 32) {
                return zzhks.zzd(zzhkx.zzb(zzg(zzhgxVar.zze()), zzd2.zzb().zza()), zzidz.zza(zzd2.zzc().zzA(), zzhhgVar), zzhgxVar.zzf());
            }
            throw new GeneralSecurityException("Only 32 byte key size is accepted");
        } catch (zzihu unused) {
            throw new GeneralSecurityException("Parsing XAesGcmKey failed");
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhkw zzhkwVar) throws GeneralSecurityException {
        if (Objects.equals(zzhkwVar, zzhkw.zza)) {
            return zzhgw.zzb;
        }
        if (Objects.equals(zzhkwVar, zzhkw.zzb)) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzhkwVar.toString()));
    }

    private static zzhkw zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhkw.zza;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhkw.zzb;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
