package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzibj {
    public static final /* synthetic */ int zza = 0;
    private static final zzhpu zzb = zzhpu.zzc(zzibi.zza, zzhzg.class);
    private static final zzhpr zzc = zzhpr.zzc(zzibd.zza, "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
    private static final zzhoq zzd = zzhoq.zzc(zzibe.zza, zzhzk.class);
    private static final zzhon zze = zzhon.zzc(zzibf.zza, "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey");
    private static final zzhoq zzf = zzhoq.zzc(zzibg.zza, zzhzi.class);
    private static final zzhon zzg = zzhon.zzc(zzibh.zza, "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
    private static final zzhoe zzh;

    static {
        zzhod zza2 = zzhoe.zza();
        zza2.zza(zzhuy.SHA256, zzhze.zza);
        zza2.zza(zzhuy.SHA384, zzhze.zzb);
        zza2.zza(zzhuy.SHA512, zzhze.zzc);
        zzh = zza2.zzb();
    }

    public static zzhgz zza(zzhzg zzhzgVar) throws GeneralSecurityException {
        zzhgw zzh2 = zzh(zzhzgVar.zze());
        zzhwf zze2 = zzhwg.zze();
        zze2.zza(zzj(zzhzgVar));
        zze2.zzb(zzhzgVar.zzc());
        byte[] zza2 = zzhnq.zza(zzhzgVar.zzd());
        zzifx zzifxVar = zzifx.zza;
        zze2.zzc(zzifx.zzt(zza2, 0, zza2.length));
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", zzh2, ((zzhwg) zze2.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhzk zzhzkVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", zzk(zzhzkVar).zzaM(), zzhgv.zzd, zzh(zzhzkVar.zzf().zze()), zzhzkVar.zzb());
    }

    public static zzhgx zzc(zzhzi zzhziVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhwj zzk = zzhwk.zzk();
        zzk.zza(0);
        zzk.zzb(zzk(zzhziVar.zze()));
        byte[] zza2 = zzhnq.zza(zzhziVar.zzi().zzb(zzhhgVar));
        zzifx zzifxVar = zzifx.zza;
        zzk.zzc(zzifx.zzt(zza2, 0, zza2.length));
        byte[] zza3 = zzhnq.zza(zzhziVar.zzf().zzb(zzhhgVar));
        zzk.zzd(zzifx.zzt(zza3, 0, zza3.length));
        byte[] zza4 = zzhnq.zza(zzhziVar.zzh().zzb(zzhhgVar));
        zzk.zze(zzifx.zzt(zza4, 0, zza4.length));
        byte[] zza5 = zzhnq.zza(zzhziVar.zzj().zzb(zzhhgVar));
        zzk.zzf(zzifx.zzt(zza5, 0, zza5.length));
        byte[] zza6 = zzhnq.zza(zzhziVar.zzk().zzb(zzhhgVar));
        zzk.zzg(zzifx.zzt(zza6, 0, zza6.length));
        byte[] zza7 = zzhnq.zza(zzhziVar.zzl().zzb(zzhhgVar));
        zzk.zzh(zzifx.zzt(zza7, 0, zza7.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", ((zzhwk) zzk.zzbu()).zzaM(), zzhgv.zzc, zzh(zzhziVar.zzd().zze()), zzhziVar.zze().zzb());
    }

    public static zzhzg zzd(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            zzhwg zzd2 = zzhwg.zzd(zzhgzVar.zzd(), zzigm.zzb());
            zzhzd zzb2 = zzhzg.zzb();
            zzb2.zzd((zzhze) zzh.zzc(zzd2.zza().zza()));
            zzb2.zzb(new BigInteger(1, zzd2.zzc().zzA()));
            zzb2.zza(zzd2.zzb());
            zzb2.zzc(zzi(zzhgzVar.zzb()));
            return zzb2.zze();
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing RsaSsaPkcs1Parameters failed: ", e);
        }
    }

    public static zzhzk zze(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePublicKey: ".concat(String.valueOf(zzhgxVar.zzb())));
        }
        try {
            zzhwm zze2 = zzhwm.zze(zzhgxVar.zzc(), zzigm.zzb());
            if (zze2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigInteger = new BigInteger(1, zze2.zzc().zzA());
            int bitLength = bigInteger.bitLength();
            zzhzd zzb2 = zzhzg.zzb();
            zzb2.zzd((zzhze) zzh.zzc(zze2.zzb().zza()));
            zzb2.zzb(new BigInteger(1, zze2.zzd().zzA()));
            zzb2.zza(bitLength);
            zzb2.zzc(zzi(zzhgxVar.zze()));
            zzhzg zze3 = zzb2.zze();
            zzhzj zzc2 = zzhzk.zzc();
            zzc2.zza(zze3);
            zzc2.zzb(bigInteger);
            zzc2.zzc(zzhgxVar.zzf());
            return zzc2.zzd();
        } catch (zzihu | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing RsaSsaPkcs1PublicKey failed");
        }
    }

    public static zzhzi zzf(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePrivateKey: ".concat(String.valueOf(zzhgxVar.zzb())));
        }
        try {
            zzhwk zzj = zzhwk.zzj(zzhgxVar.zzc(), zzigm.zzb());
            if (zzj.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhwm zzb2 = zzj.zzb();
            if (zzb2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigInteger = new BigInteger(1, zzb2.zzc().zzA());
            int bitLength = bigInteger.bitLength();
            BigInteger bigInteger2 = new BigInteger(1, zzb2.zzd().zzA());
            zzhzd zzb3 = zzhzg.zzb();
            zzb3.zzd((zzhze) zzh.zzc(zzb2.zzb().zza()));
            zzb3.zzb(bigInteger2);
            zzb3.zza(bitLength);
            zzb3.zzc(zzi(zzhgxVar.zze()));
            zzhzg zze2 = zzb3.zze();
            zzhzj zzc2 = zzhzk.zzc();
            zzc2.zza(zze2);
            zzc2.zzb(bigInteger);
            zzc2.zzc(zzhgxVar.zzf());
            zzhzk zzd2 = zzc2.zzd();
            zzhzh zzc3 = zzhzi.zzc();
            zzc3.zza(zzd2);
            zzc3.zzb(zzl(zzj.zzd(), zzhhgVar), zzl(zzj.zze(), zzhhgVar));
            zzc3.zzc(zzl(zzj.zzc(), zzhhgVar));
            zzc3.zzd(zzl(zzj.zzg(), zzhhgVar), zzl(zzj.zzh(), zzhhgVar));
            zzc3.zze(zzl(zzj.zzi(), zzhhgVar));
            return zzc3.zzf();
        } catch (zzihu | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing RsaSsaPkcs1PrivateKey failed");
        }
    }

    public static void zzg(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zzb);
        zzhpnVar.zze(zzc);
        zzhpnVar.zzb(zzd);
        zzhpnVar.zzc(zze);
        zzhpnVar.zzb(zzf);
        zzhpnVar.zzc(zzg);
    }

    private static zzhgw zzh(zzhzf zzhzfVar) throws GeneralSecurityException {
        if (zzhzfVar.equals(zzhzf.zzd)) {
            return zzhgw.zzd;
        }
        if (zzhzfVar.equals(zzhzf.zza)) {
            return zzhgw.zzb;
        }
        if (zzhzfVar.equals(zzhzf.zzb)) {
            return zzhgw.zze;
        }
        if (zzhzfVar.equals(zzhzf.zzc)) {
            return zzhgw.zzc;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhzfVar)));
    }

    private static zzhzf zzi(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzd) {
            return zzhzf.zzd;
        }
        if (zzhgwVar == zzhgw.zzb) {
            return zzhzf.zza;
        }
        if (zzhgwVar == zzhgw.zze) {
            return zzhzf.zzb;
        }
        if (zzhgwVar == zzhgw.zzc) {
            return zzhzf.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhwi zzj(zzhzg zzhzgVar) throws GeneralSecurityException {
        zzhwh zzb2 = zzhwi.zzb();
        zzb2.zza((zzhuy) zzh.zzb(zzhzgVar.zzf()));
        return (zzhwi) zzb2.zzbu();
    }

    private static zzhwm zzk(zzhzk zzhzkVar) throws GeneralSecurityException {
        zzhwl zzg2 = zzhwm.zzg();
        zzg2.zza(zzj(zzhzkVar.zzf()));
        byte[] zza2 = zzhnq.zza(zzhzkVar.zzd());
        zzifx zzifxVar = zzifx.zza;
        zzg2.zzb(zzifx.zzt(zza2, 0, zza2.length));
        byte[] zza3 = zzhnq.zza(zzhzkVar.zzf().zzd());
        zzg2.zzc(zzifx.zzt(zza3, 0, zza3.length));
        return (zzhwm) zzg2.zzbu();
    }

    private static zzidy zzl(zzifx zzifxVar, zzhhg zzhhgVar) {
        return zzidy.zza(new BigInteger(1, zzifxVar.zzA()), zzhhgVar);
    }
}
