package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zziay {
    private static final zzhpu zza = zzhpu.zzc(zziax.zza, zzhxu.class);
    private static final zzhpr zzb = zzhpr.zzc(zzias.zza, "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");
    private static final zzhoq zzc = zzhoq.zzc(zziat.zza, zzhyb.class);
    private static final zzhon zzd = zzhon.zzc(zziau.zza, "type.googleapis.com/google.crypto.tink.Ed25519PublicKey");
    private static final zzhoq zze = zzhoq.zzc(zziav.zza, zzhxv.class);
    private static final zzhon zzf = zzhon.zzc(zziaw.zza, "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");

    public static void zza(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
        zzhpnVar.zzb(zze);
        zzhpnVar.zzc(zzf);
    }

    public static zzhgz zzb(zzhxu zzhxuVar) throws GeneralSecurityException {
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", zzh(zzhxuVar.zzc()), zzhut.zzc().zzaM());
    }

    public static zzhgx zzc(zzhyb zzhybVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", zzj(zzhybVar).zzaM(), zzhgv.zzd, zzh(zzhybVar.zzf().zzc()), zzhybVar.zzb());
    }

    public static zzhgx zzd(zzhxv zzhxvVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhuu zze2 = zzhuv.zze();
        zze2.zzb(zzj(zzhxvVar.zze()));
        byte[] zzc2 = zzhxvVar.zzf().zzc(zzhhgVar);
        zze2.zza(zzifx.zzt(zzc2, 0, zzc2.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", ((zzhuv) zze2.zzbu()).zzaM(), zzhgv.zzc, zzh(zzhxvVar.zzd().zzc()), zzhxvVar.zze().zzb());
    }

    public static zzhxu zze(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to Ed25519ProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            if (zzhut.zzb(zzhgzVar.zzd(), zzigm.zzb()).zza() == 0) {
                return zzhxu.zzb(zzi(zzhgzVar.zzb()));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing Ed25519Parameters failed: ", e);
        }
    }

    public static zzhyb zzf(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.Ed25519PublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to Ed25519ProtoSerialization.parsePublicKey: ".concat(String.valueOf(zzhgxVar.zzb())));
        }
        try {
            zzhux zzc2 = zzhux.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzc2.zza() == 0) {
                return zzhyb.zzc(zzi(zzhgxVar.zze()), zzidx.zza(zzc2.zzb().zzA()), zzhgxVar.zzf());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (zzihu unused) {
            throw new GeneralSecurityException("Parsing Ed25519PublicKey failed");
        }
    }

    public static zzhxv zzg(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to Ed25519ProtoSerialization.parsePrivateKey: ".concat(String.valueOf(zzhgxVar.zzb())));
        }
        try {
            zzhuv zzd2 = zzhuv.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzd2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhux zzc2 = zzd2.zzc();
            if (zzc2.zza() == 0) {
                return zzhxv.zzc(zzhyb.zzc(zzi(zzhgxVar.zze()), zzidx.zza(zzc2.zzb().zzA()), zzhgxVar.zzf()), zzidz.zza(zzd2.zzb().zzA(), zzhhgVar));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (zzihu unused) {
            throw new GeneralSecurityException("Parsing Ed25519PrivateKey failed");
        }
    }

    private static zzhgw zzh(zzhxt zzhxtVar) throws GeneralSecurityException {
        if (zzhxtVar.equals(zzhxt.zzd)) {
            return zzhgw.zzd;
        }
        if (zzhxtVar.equals(zzhxt.zza)) {
            return zzhgw.zzb;
        }
        if (zzhxtVar.equals(zzhxt.zzb)) {
            return zzhgw.zze;
        }
        if (zzhxtVar.equals(zzhxt.zzc)) {
            return zzhgw.zzc;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzhxtVar.toString()));
    }

    private static zzhxt zzi(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzd) {
            return zzhxt.zzd;
        }
        if (zzhgwVar == zzhgw.zzb) {
            return zzhxt.zza;
        }
        if (zzhgwVar == zzhgw.zze) {
            return zzhxt.zzb;
        }
        if (zzhgwVar == zzhgw.zzc) {
            return zzhxt.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhux zzj(zzhyb zzhybVar) {
        zzhuw zzd2 = zzhux.zzd();
        byte[] zzc2 = zzhybVar.zzd().zzc();
        zzd2.zza(zzifx.zzt(zzc2, 0, zzc2.length));
        return (zzhux) zzd2.zzbu();
    }
}
