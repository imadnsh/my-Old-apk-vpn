package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhmi {
    private static final zzhpu zza = zzhpu.zzc(zzhmh.zza, zzhji.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhme.zza, "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
    private static final zzhoq zzc = zzhoq.zzc(zzhmf.zza, zzhjd.class);
    private static final zzhon zzd = zzhon.zzc(zzhmg.zza, "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");

    public static zzhgz zza(zzhji zzhjiVar) throws GeneralSecurityException {
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", zzf(zzhjiVar.zzc()), zzhuj.zzb().zzaM());
    }

    public static zzhgx zzb(zzhjd zzhjdVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhug zzd2 = zzhuh.zzd();
        byte[] zzc2 = zzhjdVar.zze().zzc(zzhhgVar);
        zzd2.zza(zzifx.zzt(zzc2, 0, zzc2.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((zzhuh) zzd2.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhjdVar.zzf().zzc()), zzhjdVar.zzb());
    }

    public static zzhji zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            zzhuj.zza(zzhgzVar.zzd(), zzigm.zzb());
            return zzhji.zzb(zzg(zzhgzVar.zzb()));
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e);
        }
    }

    public static zzhjd zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
        }
        try {
            zzhuh zzc2 = zzhuh.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzc2.zza() == 0) {
                return zzhjd.zzd(zzg(zzhgxVar.zze()), zzidz.zza(zzc2.zzb().zzA(), zzhhgVar), zzhgxVar.zzf());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (zzihu unused) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhjh zzhjhVar) throws GeneralSecurityException {
        if (zzhjhVar.equals(zzhjh.zza)) {
            return zzhgw.zzb;
        }
        if (zzhjhVar.equals(zzhjh.zzb)) {
            return zzhgw.zze;
        }
        if (zzhjhVar.equals(zzhjh.zzc)) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzhjhVar.toString()));
    }

    private static zzhjh zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhjh.zza;
        }
        if (zzhgwVar == zzhgw.zze || zzhgwVar == zzhgw.zzc) {
            return zzhjh.zzb;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhjh.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
