package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zziap {
    private static final zzhpu zza = zzhpu.zzc(zziao.zza, zzhxk.class);
    private static final zzhpr zzb = zzhpr.zzc(zziaj.zza, "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");
    private static final zzhoq zzc = zzhoq.zzc(zziak.zza, zzhxo.class);
    private static final zzhon zzd = zzhon.zzc(zzial.zza, "type.googleapis.com/google.crypto.tink.EcdsaPublicKey");
    private static final zzhoq zze = zzhoq.zzc(zziam.zza, zzhxm.class);
    private static final zzhon zzf = zzhon.zzc(zzian.zza, "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");

    public static zzhgz zza(zzhxk zzhxkVar) throws GeneralSecurityException {
        zzhgw zzh = zzh(zzhxkVar.zzf());
        zzhuk zzc2 = zzhul.zzc();
        zzc2.zza(zzl(zzhxkVar));
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", zzh, ((zzhul) zzc2.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhxo zzhxoVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", zzm(zzhxoVar).zzaM(), zzhgv.zzd, zzh(zzhxoVar.zzf().zzf()), zzhxoVar.zzb());
    }

    public static zzhgx zzc(zzhxm zzhxmVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        int zzk = zzk(zzhxmVar.zzd().zzd());
        zzhuo zze2 = zzhup.zze();
        zze2.zza(zzm(zzhxmVar.zze()));
        byte[] zzb2 = zzhnq.zzb(zzhxmVar.zzf().zzb(zzhhgVar), zzk);
        zzifx zzifxVar = zzifx.zza;
        zze2.zzb(zzifx.zzt(zzb2, 0, zzb2.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", ((zzhup) zze2.zzbu()).zzaM(), zzhgv.zzc, zzh(zzhxmVar.zzd().zzf()), zzhxmVar.zze().zzb());
    }

    public static zzhxk zzd(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            zzhul zzb2 = zzhul.zzb(zzhgzVar.zzd(), zzigm.zzb());
            zzhxf zzb3 = zzhxk.zzb();
            zzb3.zzc(zzi(zzb2.zza().zza()));
            zzb3.zza(zzo(zzb2.zza().zzh()));
            zzb3.zzb(zzn(zzb2.zza().zzg()));
            zzb3.zzd(zzj(zzhgzVar.zzb()));
            return zzb3.zze();
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing EcdsaParameters failed: ", e);
        }
    }

    public static zzhxo zze(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.EcdsaPublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: ".concat(String.valueOf(zzhgxVar.zzb())));
        }
        try {
            zzhur zze2 = zzhur.zze(zzhgxVar.zzc(), zzigm.zzb());
            if (zze2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhxf zzb2 = zzhxk.zzb();
            zzb2.zzc(zzi(zze2.zzb().zza()));
            zzb2.zza(zzo(zze2.zzb().zzh()));
            zzb2.zzb(zzn(zze2.zzb().zzg()));
            zzb2.zzd(zzj(zzhgxVar.zze()));
            zzhxk zze3 = zzb2.zze();
            zzhxn zzc2 = zzhxo.zzc();
            zzc2.zza(zze3);
            zzc2.zzb(new ECPoint(new BigInteger(1, zze2.zzc().zzA()), new BigInteger(1, zze2.zzd().zzA())));
            zzc2.zzc(zzhgxVar.zzf());
            return zzc2.zzd();
        } catch (zzihu | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing EcdsaPublicKey failed");
        }
    }

    public static zzhxm zzf(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parsePrivateKey: ".concat(String.valueOf(zzhgxVar.zzb())));
        }
        try {
            zzhup zzd2 = zzhup.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzd2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhur zzb2 = zzd2.zzb();
            if (zzb2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhxf zzb3 = zzhxk.zzb();
            zzb3.zzc(zzi(zzb2.zzb().zza()));
            zzb3.zza(zzo(zzb2.zzb().zzh()));
            zzb3.zzb(zzn(zzb2.zzb().zzg()));
            zzb3.zzd(zzj(zzhgxVar.zze()));
            zzhxk zze2 = zzb3.zze();
            zzhxn zzc2 = zzhxo.zzc();
            zzc2.zza(zze2);
            zzc2.zzb(new ECPoint(new BigInteger(1, zzb2.zzc().zzA()), new BigInteger(1, zzb2.zzd().zzA())));
            zzc2.zzc(zzhgxVar.zzf());
            zzhxo zzd3 = zzc2.zzd();
            zzhxl zzc3 = zzhxm.zzc();
            zzc3.zza(zzd3);
            zzc3.zzb(zzidy.zza(new BigInteger(1, zzd2.zzc().zzA()), zzhhgVar));
            return zzc3.zzc();
        } catch (zzihu | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing EcdsaPrivateKey failed");
        }
    }

    public static void zzg(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
        zzhpnVar.zzb(zze);
        zzhpnVar.zzc(zzf);
    }

    private static zzhgw zzh(zzhxj zzhxjVar) throws GeneralSecurityException {
        if (zzhxjVar.equals(zzhxj.zza)) {
            return zzhgw.zzb;
        }
        if (zzhxjVar.equals(zzhxj.zzb)) {
            return zzhgw.zze;
        }
        if (zzhxjVar.equals(zzhxj.zzd)) {
            return zzhgw.zzd;
        }
        if (zzhxjVar.equals(zzhxj.zzc)) {
            return zzhgw.zzc;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzhxjVar.toString()));
    }

    private static zzhxh zzi(zzhuy zzhuyVar) throws GeneralSecurityException {
        int ordinal = zzhuyVar.ordinal();
        if (ordinal == 2) {
            return zzhxh.zzb;
        }
        if (ordinal == 3) {
            return zzhxh.zza;
        }
        if (ordinal == 4) {
            return zzhxh.zzc;
        }
        int zza2 = zzhuyVar.zza();
        throw new GeneralSecurityException(AbstractC13186t92.m34591i(zza2, "Unable to parse HashType: ", new StringBuilder(String.valueOf(zza2).length() + 26)));
    }

    private static zzhxj zzj(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar.equals(zzhgw.zzb)) {
            return zzhxj.zza;
        }
        if (zzhgwVar.equals(zzhgw.zze)) {
            return zzhxj.zzb;
        }
        if (zzhgwVar.equals(zzhgw.zzc)) {
            return zzhxj.zzc;
        }
        if (zzhgwVar.equals(zzhgw.zzd)) {
            return zzhxj.zzd;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static int zzk(zzhxg zzhxgVar) throws GeneralSecurityException {
        if (zzhxgVar.equals(zzhxg.zza)) {
            return 33;
        }
        if (zzhxgVar.equals(zzhxg.zzb)) {
            return 49;
        }
        if (zzhxgVar.equals(zzhxg.zzc)) {
            return 67;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType ".concat(zzhxgVar.toString()));
    }

    private static zzhun zzl(zzhxk zzhxkVar) throws GeneralSecurityException {
        zzhuy zzhuyVar;
        int i;
        zzhum zzb2 = zzhun.zzb();
        zzhxh zze2 = zzhxkVar.zze();
        if (zze2.equals(zzhxh.zza)) {
            zzhuyVar = zzhuy.SHA256;
        } else if (zze2.equals(zzhxh.zzb)) {
            zzhuyVar = zzhuy.SHA384;
        } else {
            if (!zze2.equals(zzhxh.zzc)) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(zze2.toString()));
            }
            zzhuyVar = zzhuy.SHA512;
        }
        zzb2.zza(zzhuyVar);
        zzhxg zzd2 = zzhxkVar.zzd();
        int i2 = 4;
        if (zzd2.equals(zzhxg.zza)) {
            i = 4;
        } else if (zzd2.equals(zzhxg.zzb)) {
            i = 5;
        } else {
            if (!zzd2.equals(zzhxg.zzc)) {
                throw new GeneralSecurityException("Unable to serialize CurveType ".concat(zzd2.toString()));
            }
            i = 6;
        }
        zzb2.zzb(i);
        zzhxi zzc2 = zzhxkVar.zzc();
        if (zzc2.equals(zzhxi.zza)) {
            i2 = 3;
        } else if (!zzc2.equals(zzhxi.zzb)) {
            throw new GeneralSecurityException("Unable to serialize SignatureEncoding ".concat(zzc2.toString()));
        }
        zzb2.zzc(i2);
        return (zzhun) zzb2.zzbu();
    }

    private static zzhur zzm(zzhxo zzhxoVar) throws GeneralSecurityException {
        int zzk = zzk(zzhxoVar.zzf().zzd());
        ECPoint zzd2 = zzhxoVar.zzd();
        zzhuq zzg = zzhur.zzg();
        zzg.zza(zzl(zzhxoVar.zzf()));
        byte[] zzb2 = zzhnq.zzb(zzd2.getAffineX(), zzk);
        zzifx zzifxVar = zzifx.zza;
        zzg.zzb(zzifx.zzt(zzb2, 0, zzb2.length));
        byte[] zzb3 = zzhnq.zzb(zzd2.getAffineY(), zzk);
        zzg.zzc(zzifx.zzt(zzb3, 0, zzb3.length));
        return (zzhur) zzg.zzbu();
    }

    private static zzhxg zzn(int i) throws GeneralSecurityException {
        int i2 = i - 2;
        if (i2 == 2) {
            return zzhxg.zza;
        }
        if (i2 == 3) {
            return zzhxg.zzb;
        }
        if (i2 == 4) {
            return zzhxg.zzc;
        }
        if (i == 1) {
            i2 = zzihp.zza();
        }
        throw new GeneralSecurityException(AbstractC13186t92.m34591i(i2, "Unable to parse EllipticCurveType: ", new StringBuilder(String.valueOf(i2).length() + 35)));
    }

    private static zzhxi zzo(int i) throws GeneralSecurityException {
        int i2 = i - 2;
        if (i2 == 1) {
            return zzhxi.zza;
        }
        if (i2 == 2) {
            return zzhxi.zzb;
        }
        if (i == 1) {
            i2 = zzihp.zza();
        }
        throw new GeneralSecurityException(AbstractC13186t92.m34591i(i2, "Unable to parse EcdsaSignatureEncoding: ", new StringBuilder(String.valueOf(i2).length() + 40)));
    }
}
