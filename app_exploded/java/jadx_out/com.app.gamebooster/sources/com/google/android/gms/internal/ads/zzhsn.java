package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhsn {
    public static final /* synthetic */ int zza = 0;
    private static final zzhoe zzb;
    private static final zzhpu zzc;
    private static final zzhpr zzd;
    private static final zzhoq zze;
    private static final zzhon zzf;

    static {
        zzhod zza2 = zzhoe.zza();
        zza2.zza(zzhuy.SHA1, zzhrk.zza);
        zza2.zza(zzhuy.SHA224, zzhrk.zzb);
        zza2.zza(zzhuy.SHA256, zzhrk.zzc);
        zza2.zza(zzhuy.SHA384, zzhrk.zzd);
        zza2.zza(zzhuy.SHA512, zzhrk.zze);
        zzb = zza2.zzb();
        zzc = zzhpu.zzc(zzhsm.zza, zzhrm.class);
        zzd = zzhpr.zzc(zzhsj.zza, "type.googleapis.com/google.crypto.tink.HmacKey");
        zze = zzhoq.zzc(zzhsk.zza, zzhrd.class);
        zzf = zzhon.zzc(zzhsl.zza, "type.googleapis.com/google.crypto.tink.HmacKey");
    }

    public static zzhgz zza(zzhrm zzhrmVar) throws GeneralSecurityException {
        zzhgw zzf2 = zzf(zzhrmVar.zzf());
        zzhvb zze2 = zzhvc.zze();
        zze2.zza(zzh(zzhrmVar));
        zze2.zzb(zzhrmVar.zzc());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.HmacKey", zzf2, ((zzhvc) zze2.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhrd zzhrdVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhuz zze2 = zzhva.zze();
        zze2.zza(zzh(zzhrdVar.zzf()));
        byte[] zzc2 = zzhrdVar.zzd().zzc(zzhhgVar);
        zze2.zzb(zzifx.zzt(zzc2, 0, zzc2.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.HmacKey", ((zzhva) zze2.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhrdVar.zzf().zzf()), zzhrdVar.zzb());
    }

    public static zzhrm zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            zzhvc zzd2 = zzhvc.zzd(zzhgzVar.zzd(), zzigm.zzb());
            if (zzd2.zzc() != 0) {
                int zzc2 = zzd2.zzc();
                throw new GeneralSecurityException(AbstractC13186t92.m34591i(zzc2, "Parsing HmacParameters failed: unknown Version ", new StringBuilder(String.valueOf(zzc2).length() + 47)));
            }
            zzhrj zzb2 = zzhrm.zzb();
            zzb2.zza(zzd2.zzb());
            zzb2.zzb(zzd2.zza().zzb());
            zzb2.zzd((zzhrk) zzb.zzc(zzd2.zza().zza()));
            zzb2.zzc(zzg(zzhgzVar.zzb()));
            return zzb2.zze();
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing HmacParameters failed: ", e);
        }
    }

    public static zzhrd zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
        }
        try {
            zzhva zzd2 = zzhva.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzd2.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhrj zzb2 = zzhrm.zzb();
            zzb2.zza(zzd2.zzc().zzb());
            zzb2.zzb(zzd2.zzb().zzb());
            zzb2.zzd((zzhrk) zzb.zzc(zzd2.zzb().zza()));
            zzb2.zzc(zzg(zzhgxVar.zze()));
            zzhrm zze2 = zzb2.zze();
            zzhrc zzc2 = zzhrd.zzc();
            zzc2.zza(zze2);
            zzc2.zzb(zzidz.zza(zzd2.zzc().zzA(), zzhhgVar));
            zzc2.zzc(zzhgxVar.zzf());
            return zzc2.zzd();
        } catch (zzihu | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing HmacKey failed");
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zzc);
        zzhpnVar.zze(zzd);
        zzhpnVar.zzb(zze);
        zzhpnVar.zzc(zzf);
    }

    private static zzhgw zzf(zzhrl zzhrlVar) throws GeneralSecurityException {
        if (zzhrlVar == zzhrl.zzd) {
            return zzhgw.zzd;
        }
        if (zzhrlVar == zzhrl.zza) {
            return zzhgw.zzb;
        }
        if (zzhrlVar == zzhrl.zzc) {
            return zzhgw.zzc;
        }
        if (zzhrlVar == zzhrl.zzb) {
            return zzhgw.zze;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(zzhrlVar)));
    }

    private static zzhrl zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzd) {
            return zzhrl.zzd;
        }
        if (zzhgwVar == zzhgw.zzb) {
            return zzhrl.zza;
        }
        if (zzhgwVar == zzhgw.zzc) {
            return zzhrl.zzc;
        }
        if (zzhgwVar == zzhgw.zze) {
            return zzhrl.zzb;
        }
        throw new GeneralSecurityException("unknown OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhve zzh(zzhrm zzhrmVar) throws GeneralSecurityException {
        zzhvd zzc2 = zzhve.zzc();
        zzc2.zzb(zzhrmVar.zzd());
        zzc2.zza((zzhuy) zzb.zzb(zzhrmVar.zzg()));
        return (zzhve) zzc2.zzbu();
    }
}
