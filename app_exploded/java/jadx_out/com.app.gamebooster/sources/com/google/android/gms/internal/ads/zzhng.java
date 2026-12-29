package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhng {
    private static final zzhpu zza = zzhpu.zzc(zzhnf.zza, zzhle.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhnc.zza, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
    private static final zzhoq zzc = zzhoq.zzc(zzhnd.zza, zzhky.class);
    private static final zzhon zzd = zzhon.zzc(zzhne.zza, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");

    public static zzhgz zza(zzhle zzhleVar) throws GeneralSecurityException {
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", zzf(zzhleVar.zzc()), zzhxe.zzc().zzaM());
    }

    public static zzhgx zzb(zzhky zzhkyVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhxb zzd2 = zzhxc.zzd();
        byte[] zzc2 = zzhkyVar.zze().zzc(zzhhgVar);
        zzd2.zza(zzifx.zzt(zzc2, 0, zzc2.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((zzhxc) zzd2.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhkyVar.zzf().zzc()), zzhkyVar.zzb());
    }

    public static zzhle zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            if (zzhxe.zzb(zzhgzVar.zzd(), zzigm.zzb()).zza() == 0) {
                return zzhle.zzb(zzg(zzhgzVar.zzb()));
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e);
        }
    }

    public static zzhky zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
        }
        try {
            zzhxc zzc2 = zzhxc.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzc2.zza() == 0) {
                return zzhky.zzd(zzg(zzhgxVar.zze()), zzidz.zza(zzc2.zzb().zzA(), zzhhgVar), zzhgxVar.zzf());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (zzihu unused) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhld zzhldVar) throws GeneralSecurityException {
        if (zzhldVar.equals(zzhld.zza)) {
            return zzhgw.zzb;
        }
        if (zzhldVar.equals(zzhld.zzb)) {
            return zzhgw.zze;
        }
        if (zzhldVar.equals(zzhld.zzc)) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzhldVar.toString()));
    }

    private static zzhld zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhld.zza;
        }
        if (zzhgwVar == zzhgw.zze || zzhgwVar == zzhgw.zzc) {
            return zzhld.zzb;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhld.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
