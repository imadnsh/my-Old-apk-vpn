package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhlo {
    private static final zzhpu zza = zzhpu.zzc(zzhln.zza, zzhik.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhlk.zza, "type.googleapis.com/google.crypto.tink.AesEaxKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhll.zza, zzhie.class);
    private static final zzhon zzd = zzhon.zzc(zzhlm.zza, "type.googleapis.com/google.crypto.tink.AesEaxKey");

    public static zzhgz zza(zzhik zzhikVar) throws GeneralSecurityException {
        zzhgw zzf = zzf(zzhikVar.zze());
        zzhtu zzd2 = zzhtv.zzd();
        zzd2.zza(zzh(zzhikVar));
        zzd2.zzb(zzhikVar.zzc());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.AesEaxKey", zzf, ((zzhtv) zzd2.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhie zzhieVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhts zze = zzhtt.zze();
        zze.zza(zzh(zzhieVar.zzf()));
        byte[] zzc2 = zzhieVar.zze().zzc(zzhhgVar);
        zze.zzb(zzifx.zzt(zzc2, 0, zzc2.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.AesEaxKey", ((zzhtt) zze.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhieVar.zzf().zze()), zzhieVar.zzb());
    }

    public static zzhik zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            zzhtv zzc2 = zzhtv.zzc(zzhgzVar.zzd(), zzigm.zzb());
            zzhii zzb2 = zzhik.zzb();
            zzb2.zza(zzc2.zzb());
            zzb2.zzb(zzc2.zza().zza());
            zzb2.zzc(16);
            zzb2.zzd(zzg(zzhgzVar.zzb()));
            return zzb2.zze();
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e);
        }
    }

    public static zzhie zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
        }
        try {
            zzhtt zzd2 = zzhtt.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzd2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhii zzb2 = zzhik.zzb();
            zzb2.zza(zzd2.zzc().zzb());
            zzb2.zzb(zzd2.zzb().zza());
            zzb2.zzc(16);
            zzb2.zzd(zzg(zzhgxVar.zze()));
            zzhik zze = zzb2.zze();
            zzhid zzd3 = zzhie.zzd();
            zzd3.zza(zze);
            zzd3.zzb(zzidz.zza(zzd2.zzc().zzA(), zzhhgVar));
            zzd3.zzc(zzhgxVar.zzf());
            return zzd3.zzd();
        } catch (zzihu unused) {
            throw new GeneralSecurityException("Parsing AesEaxKey failed");
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhij zzhijVar) throws GeneralSecurityException {
        if (zzhijVar.equals(zzhij.zza)) {
            return zzhgw.zzb;
        }
        if (zzhijVar.equals(zzhij.zzb)) {
            return zzhgw.zze;
        }
        if (zzhijVar.equals(zzhij.zzc)) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhijVar)));
    }

    private static zzhij zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhij.zza;
        }
        if (zzhgwVar == zzhgw.zze || zzhgwVar == zzhgw.zzc) {
            return zzhij.zzb;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhij.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhtx zzh(zzhik zzhikVar) throws GeneralSecurityException {
        zzhtw zzb2 = zzhtx.zzb();
        zzb2.zza(zzhikVar.zzd());
        return (zzhtx) zzb2.zzbu();
    }
}
