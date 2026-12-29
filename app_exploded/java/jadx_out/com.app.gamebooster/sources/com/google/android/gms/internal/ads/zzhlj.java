package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhlj {
    private static final zzhpu zza = zzhpu.zzc(zzhli.zza, zzhic.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhlf.zza, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhlg.zza, zzhhu.class);
    private static final zzhon zzd = zzhon.zzc(zzhlh.zza, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");

    public static zzhgz zza(zzhic zzhicVar) throws GeneralSecurityException {
        zzhgw zzf = zzf(zzhicVar.zzg());
        zzhtk zzd2 = zzhtl.zzd();
        zzhto zzc2 = zzhtp.zzc();
        zzhtq zzb2 = zzhtr.zzb();
        zzb2.zza(zzhicVar.zzf());
        zzc2.zza((zzhtr) zzb2.zzbu());
        zzc2.zzb(zzhicVar.zzc());
        zzd2.zza((zzhtp) zzc2.zzbu());
        zzhvb zze = zzhvc.zze();
        zze.zza(zzi(zzhicVar));
        zze.zzb(zzhicVar.zzd());
        zzd2.zzb((zzhvc) zze.zzbu());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", zzf, ((zzhtl) zzd2.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhhu zzhhuVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhti zze = zzhtj.zze();
        zzhtm zzd2 = zzhtn.zzd();
        zzhtq zzb2 = zzhtr.zzb();
        zzb2.zza(zzhhuVar.zzg().zzf());
        zzd2.zza((zzhtr) zzb2.zzbu());
        byte[] zzc2 = zzhhuVar.zze().zzc(zzhhgVar);
        zzd2.zzb(zzifx.zzt(zzc2, 0, zzc2.length));
        zze.zza((zzhtn) zzd2.zzbu());
        zzhuz zze2 = zzhva.zze();
        zze2.zza(zzi(zzhhuVar.zzg()));
        byte[] zzc3 = zzhhuVar.zzf().zzc(zzhhgVar);
        zze2.zzb(zzifx.zzt(zzc3, 0, zzc3.length));
        zze.zzb((zzhva) zze2.zzbu());
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((zzhtj) zze.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhhuVar.zzg().zzg()), zzhhuVar.zzb());
    }

    public static zzhic zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            zzhtl zzc2 = zzhtl.zzc(zzhgzVar.zzd(), zzigm.zzb());
            if (zzc2.zzb().zzc() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhhz zzb2 = zzhic.zzb();
            zzb2.zza(zzc2.zza().zzb());
            zzb2.zzb(zzc2.zzb().zzb());
            zzb2.zzc(zzc2.zza().zza().zza());
            zzb2.zzd(zzc2.zzb().zza().zzb());
            zzb2.zzf(zzh(zzc2.zzb().zza().zza()));
            zzb2.zze(zzg(zzhgzVar.zzb()));
            return zzb2.zzg();
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e);
        }
    }

    public static zzhhu zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
        }
        try {
            zzhtj zzd2 = zzhtj.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzd2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (zzd2.zzb().zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
            }
            if (zzd2.zzc().zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
            }
            zzhhz zzb2 = zzhic.zzb();
            zzb2.zza(zzd2.zzb().zzc().zzb());
            zzb2.zzb(zzd2.zzc().zzc().zzb());
            zzb2.zzc(zzd2.zzb().zzb().zza());
            zzb2.zzd(zzd2.zzc().zzb().zzb());
            zzb2.zzf(zzh(zzd2.zzc().zzb().zza()));
            zzb2.zze(zzg(zzhgxVar.zze()));
            zzhic zzg = zzb2.zzg();
            zzhht zzd3 = zzhhu.zzd();
            zzd3.zza(zzg);
            zzd3.zzb(zzidz.zza(zzd2.zzb().zzc().zzA(), zzhhgVar));
            zzd3.zzc(zzidz.zza(zzd2.zzc().zzc().zzA(), zzhhgVar));
            zzd3.zzd(zzhgxVar.zzf());
            return zzd3.zze();
        } catch (zzihu unused) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhib zzhibVar) throws GeneralSecurityException {
        if (zzhibVar.equals(zzhib.zza)) {
            return zzhgw.zzb;
        }
        if (zzhibVar.equals(zzhib.zzb)) {
            return zzhgw.zze;
        }
        if (zzhibVar.equals(zzhib.zzc)) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhibVar)));
    }

    private static zzhib zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhib.zza;
        }
        if (zzhgwVar == zzhgw.zze || zzhgwVar == zzhgw.zzc) {
            return zzhib.zzb;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhib.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhia zzh(zzhuy zzhuyVar) throws GeneralSecurityException {
        int ordinal = zzhuyVar.ordinal();
        if (ordinal == 1) {
            return zzhia.zza;
        }
        if (ordinal == 2) {
            return zzhia.zzd;
        }
        if (ordinal == 3) {
            return zzhia.zzc;
        }
        if (ordinal == 4) {
            return zzhia.zze;
        }
        if (ordinal == 5) {
            return zzhia.zzb;
        }
        int zza2 = zzhuyVar.zza();
        throw new GeneralSecurityException(AbstractC13186t92.m34591i(zza2, "Unable to parse HashType: ", new StringBuilder(String.valueOf(zza2).length() + 26)));
    }

    private static zzhve zzi(zzhic zzhicVar) throws GeneralSecurityException {
        zzhuy zzhuyVar;
        zzhvd zzc2 = zzhve.zzc();
        zzc2.zzb(zzhicVar.zze());
        zzhia zzh = zzhicVar.zzh();
        if (zzh.equals(zzhia.zza)) {
            zzhuyVar = zzhuy.SHA1;
        } else if (zzh.equals(zzhia.zzb)) {
            zzhuyVar = zzhuy.SHA224;
        } else if (zzh.equals(zzhia.zzc)) {
            zzhuyVar = zzhuy.SHA256;
        } else if (zzh.equals(zzhia.zzd)) {
            zzhuyVar = zzhuy.SHA384;
        } else {
            if (!zzh.equals(zzhia.zze)) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(zzh)));
            }
            zzhuyVar = zzhuy.SHA512;
        }
        zzc2.zza(zzhuyVar);
        return (zzhve) zzc2.zzbu();
    }
}
