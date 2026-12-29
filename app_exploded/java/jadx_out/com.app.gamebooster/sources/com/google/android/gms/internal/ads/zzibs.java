package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzibs {
    public static final /* synthetic */ int zza = 0;
    private static final zzhpu zzb = zzhpu.zzc(zzibr.zza, zzhzs.class);
    private static final zzhpr zzc = zzhpr.zzc(zzibm.zza, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
    private static final zzhoq zzd = zzhoq.zzc(zzibn.zza, zzhzw.class);
    private static final zzhon zze = zzhon.zzc(zzibo.zza, "type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey");
    private static final zzhoq zzf = zzhoq.zzc(zzibp.zza, zzhzu.class);
    private static final zzhon zzg = zzhon.zzc(zzibq.zza, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
    private static final zzhoe zzh;

    static {
        zzhod zza2 = zzhoe.zza();
        zza2.zza(zzhuy.SHA256, zzhzq.zza);
        zza2.zza(zzhuy.SHA384, zzhzq.zzb);
        zza2.zza(zzhuy.SHA512, zzhzq.zzc);
        zzh = zza2.zzb();
    }

    public static zzhgz zza(zzhzs zzhzsVar) throws GeneralSecurityException {
        zzhgw zzh2 = zzh(zzhzsVar.zze());
        zzhwn zze2 = zzhwo.zze();
        zze2.zza(zzj(zzhzsVar));
        zze2.zzb(zzhzsVar.zzc());
        byte[] zza2 = zzhnq.zza(zzhzsVar.zzd());
        zzifx zzifxVar = zzifx.zza;
        zze2.zzc(zzifx.zzt(zza2, 0, zza2.length));
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", zzh2, ((zzhwo) zze2.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhzw zzhzwVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", zzk(zzhzwVar).zzaM(), zzhgv.zzd, zzh(zzhzwVar.zzf().zze()), zzhzwVar.zzb());
    }

    public static zzhgx zzc(zzhzu zzhzuVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhwr zzk = zzhws.zzk();
        zzk.zza(0);
        zzk.zzb(zzk(zzhzuVar.zze()));
        byte[] zza2 = zzhnq.zza(zzhzuVar.zzi().zzb(zzhhgVar));
        zzifx zzifxVar = zzifx.zza;
        zzk.zzc(zzifx.zzt(zza2, 0, zza2.length));
        byte[] zza3 = zzhnq.zza(zzhzuVar.zzf().zzb(zzhhgVar));
        zzk.zzd(zzifx.zzt(zza3, 0, zza3.length));
        byte[] zza4 = zzhnq.zza(zzhzuVar.zzh().zzb(zzhhgVar));
        zzk.zze(zzifx.zzt(zza4, 0, zza4.length));
        byte[] zza5 = zzhnq.zza(zzhzuVar.zzj().zzb(zzhhgVar));
        zzk.zzf(zzifx.zzt(zza5, 0, zza5.length));
        byte[] zza6 = zzhnq.zza(zzhzuVar.zzk().zzb(zzhhgVar));
        zzk.zzg(zzifx.zzt(zza6, 0, zza6.length));
        byte[] zza7 = zzhnq.zza(zzhzuVar.zzl().zzb(zzhhgVar));
        zzk.zzh(zzifx.zzt(zza7, 0, zza7.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", ((zzhws) zzk.zzbu()).zzaM(), zzhgv.zzc, zzh(zzhzuVar.zzd().zze()), zzhzuVar.zze().zzb());
    }

    public static zzhzs zzd(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPssProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            zzhwo zzd2 = zzhwo.zzd(zzhgzVar.zzd(), zzigm.zzb());
            zzhzp zzb2 = zzhzs.zzb();
            zzhoe zzhoeVar = zzh;
            zzb2.zzd((zzhzq) zzhoeVar.zzc(zzd2.zza().zza()));
            zzb2.zze((zzhzq) zzhoeVar.zzc(zzd2.zza().zzb()));
            zzb2.zzb(new BigInteger(1, zzd2.zzc().zzA()));
            zzb2.zza(zzd2.zzb());
            zzb2.zzf(zzd2.zza().zzc());
            zzb2.zzc(zzi(zzhgzVar.zzb()));
            return zzb2.zzg();
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing RsaSsaPssParameters failed: ", e);
        }
    }

    public static zzhzw zze(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePublicKey: ".concat(String.valueOf(zzhgxVar.zzb())));
        }
        try {
            zzhwu zze2 = zzhwu.zze(zzhgxVar.zzc(), zzigm.zzb());
            if (zze2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigInteger = new BigInteger(1, zze2.zzc().zzA());
            int bitLength = bigInteger.bitLength();
            zzhzp zzb2 = zzhzs.zzb();
            zzhoe zzhoeVar = zzh;
            zzb2.zzd((zzhzq) zzhoeVar.zzc(zze2.zzb().zza()));
            zzb2.zze((zzhzq) zzhoeVar.zzc(zze2.zzb().zzb()));
            zzb2.zzb(new BigInteger(1, zze2.zzd().zzA()));
            zzb2.zza(bitLength);
            zzb2.zzf(zze2.zzb().zzc());
            zzb2.zzc(zzi(zzhgxVar.zze()));
            zzhzs zzg2 = zzb2.zzg();
            zzhzv zzc2 = zzhzw.zzc();
            zzc2.zza(zzg2);
            zzc2.zzb(bigInteger);
            zzc2.zzc(zzhgxVar.zzf());
            return zzc2.zzd();
        } catch (zzihu | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing RsaSsaPssPublicKey failed");
        }
    }

    public static zzhzu zzf(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePrivateKey: ".concat(String.valueOf(zzhgxVar.zzb())));
        }
        try {
            zzhws zzj = zzhws.zzj(zzhgxVar.zzc(), zzigm.zzb());
            if (zzj.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhwu zzb2 = zzj.zzb();
            if (zzb2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigInteger = new BigInteger(1, zzb2.zzc().zzA());
            int bitLength = bigInteger.bitLength();
            BigInteger bigInteger2 = new BigInteger(1, zzb2.zzd().zzA());
            zzhzp zzb3 = zzhzs.zzb();
            zzhoe zzhoeVar = zzh;
            zzb3.zzd((zzhzq) zzhoeVar.zzc(zzb2.zzb().zza()));
            zzb3.zze((zzhzq) zzhoeVar.zzc(zzb2.zzb().zzb()));
            zzb3.zzb(bigInteger2);
            zzb3.zza(bitLength);
            zzb3.zzf(zzb2.zzb().zzc());
            zzb3.zzc(zzi(zzhgxVar.zze()));
            zzhzs zzg2 = zzb3.zzg();
            zzhzv zzc2 = zzhzw.zzc();
            zzc2.zza(zzg2);
            zzc2.zzb(bigInteger);
            zzc2.zzc(zzhgxVar.zzf());
            zzhzw zzd2 = zzc2.zzd();
            zzhzt zzc3 = zzhzu.zzc();
            zzc3.zza(zzd2);
            zzc3.zzb(zzl(zzj.zzd(), zzhhgVar), zzl(zzj.zze(), zzhhgVar));
            zzc3.zzc(zzl(zzj.zzc(), zzhhgVar));
            zzc3.zzd(zzl(zzj.zzg(), zzhhgVar), zzl(zzj.zzh(), zzhhgVar));
            zzc3.zze(zzl(zzj.zzi(), zzhhgVar));
            return zzc3.zzf();
        } catch (zzihu | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing RsaSsaPssPrivateKey failed");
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

    private static zzhgw zzh(zzhzr zzhzrVar) throws GeneralSecurityException {
        if (zzhzrVar.equals(zzhzr.zzd)) {
            return zzhgw.zzd;
        }
        if (zzhzrVar.equals(zzhzr.zza)) {
            return zzhgw.zzb;
        }
        if (zzhzrVar.equals(zzhzr.zzb)) {
            return zzhgw.zze;
        }
        if (zzhzrVar.equals(zzhzr.zzc)) {
            return zzhgw.zzc;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhzrVar)));
    }

    private static zzhzr zzi(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzd) {
            return zzhzr.zzd;
        }
        if (zzhgwVar == zzhgw.zzb) {
            return zzhzr.zza;
        }
        if (zzhgwVar == zzhgw.zze) {
            return zzhzr.zzb;
        }
        if (zzhgwVar == zzhgw.zzc) {
            return zzhzr.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhwq zzj(zzhzs zzhzsVar) throws GeneralSecurityException {
        zzhwp zzd2 = zzhwq.zzd();
        zzhoe zzhoeVar = zzh;
        zzd2.zza((zzhuy) zzhoeVar.zzb(zzhzsVar.zzf()));
        zzd2.zzb((zzhuy) zzhoeVar.zzb(zzhzsVar.zzg()));
        zzd2.zzc(zzhzsVar.zzh());
        return (zzhwq) zzd2.zzbu();
    }

    private static zzhwu zzk(zzhzw zzhzwVar) throws GeneralSecurityException {
        zzhwt zzg2 = zzhwu.zzg();
        zzg2.zzb(zzj(zzhzwVar.zzf()));
        byte[] zza2 = zzhnq.zza(zzhzwVar.zzd());
        zzifx zzifxVar = zzifx.zza;
        zzg2.zzc(zzifx.zzt(zza2, 0, zza2.length));
        byte[] zza3 = zzhnq.zza(zzhzwVar.zzf().zzd());
        zzg2.zzd(zzifx.zzt(zza3, 0, zza3.length));
        zzg2.zza(0);
        return (zzhwu) zzg2.zzbu();
    }

    private static zzidy zzl(zzifx zzifxVar, zzhhg zzhhgVar) {
        return zzidy.zza(new BigInteger(1, zzifxVar.zzA()), zzhhgVar);
    }
}
