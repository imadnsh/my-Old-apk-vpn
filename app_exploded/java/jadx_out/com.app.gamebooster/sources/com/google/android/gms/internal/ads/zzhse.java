package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhse {
    private static final zzhpu zza = zzhpu.zzc(zzhsd.zza, zzhqz.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhsa.zza, "type.googleapis.com/google.crypto.tink.AesCmacKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhsb.zza, zzhqs.class);
    private static final zzhon zzd = zzhon.zzc(zzhsc.zza, "type.googleapis.com/google.crypto.tink.AesCmacKey");

    public static zzhgz zza(zzhqz zzhqzVar) throws GeneralSecurityException {
        zzhgw zzf = zzf(zzhqzVar.zzf());
        zzhte zzd2 = zzhtf.zzd();
        zzd2.zzb(zzh(zzhqzVar));
        zzd2.zza(zzhqzVar.zzc());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.AesCmacKey", zzf, ((zzhtf) zzd2.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhqs zzhqsVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhtc zze = zzhtd.zze();
        zze.zzb(zzh(zzhqsVar.zzf()));
        byte[] zzc2 = zzhqsVar.zzd().zzc(zzhhgVar);
        zze.zza(zzifx.zzt(zzc2, 0, zzc2.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.AesCmacKey", ((zzhtd) zze.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhqsVar.zzf().zzf()), zzhqsVar.zzb());
    }

    public static zzhqz zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            zzhtf zzc2 = zzhtf.zzc(zzhgzVar.zzd(), zzigm.zzb());
            zzhqx zzb2 = zzhqz.zzb();
            zzb2.zza(zzc2.zza());
            zzb2.zzb(zzc2.zzb().zza());
            zzb2.zzc(zzg(zzhgzVar.zzb()));
            return zzb2.zzd();
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e);
        }
    }

    public static zzhqs zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
        }
        try {
            zzhtd zzd2 = zzhtd.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzd2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhqx zzb2 = zzhqz.zzb();
            zzb2.zza(zzd2.zzb().zzb());
            zzb2.zzb(zzd2.zzc().zza());
            zzb2.zzc(zzg(zzhgxVar.zze()));
            zzhqz zzd3 = zzb2.zzd();
            zzhqr zzc2 = zzhqs.zzc();
            zzc2.zza(zzd3);
            zzc2.zzb(zzidz.zza(zzd2.zzb().zzA(), zzhhgVar));
            zzc2.zzc(zzhgxVar.zzf());
            return zzc2.zzd();
        } catch (zzihu | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhqy zzhqyVar) throws GeneralSecurityException {
        if (zzhqyVar.equals(zzhqy.zza)) {
            return zzhgw.zzb;
        }
        if (zzhqyVar.equals(zzhqy.zzb)) {
            return zzhgw.zze;
        }
        if (zzhqyVar.equals(zzhqy.zzd)) {
            return zzhgw.zzd;
        }
        if (zzhqyVar.equals(zzhqy.zzc)) {
            return zzhgw.zzc;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhqyVar)));
    }

    private static zzhqy zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhqy.zza;
        }
        if (zzhgwVar == zzhgw.zze) {
            return zzhqy.zzb;
        }
        if (zzhgwVar == zzhgw.zzc) {
            return zzhqy.zzc;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhqy.zzd;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhth zzh(zzhqz zzhqzVar) {
        zzhtg zzb2 = zzhth.zzb();
        zzb2.zza(zzhqzVar.zzd());
        return (zzhth) zzb2.zzbu();
    }
}
