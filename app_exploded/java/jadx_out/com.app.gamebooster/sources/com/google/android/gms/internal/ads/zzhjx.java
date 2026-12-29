package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzhjx {
    private static final zzhpu zza = zzhpu.zzc(zzhjw.zza, zzhjs.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhjt.zza, "type.googleapis.com/google.crypto.tink.KmsAeadKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhju.zza, zzhjq.class);
    private static final zzhon zzd = zzhon.zzc(zzhjv.zza, "type.googleapis.com/google.crypto.tink.KmsAeadKey");

    public static void zza(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    public static /* synthetic */ zzhgz zzb(zzhjs zzhjsVar) {
        zzhgw zzf = zzf(zzhjsVar.zzd());
        zzhvw zzc2 = zzhvx.zzc();
        zzc2.zza(zzhjsVar.zzc());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.KmsAeadKey", zzf, ((zzhvx) zzc2.zzbu()).zzaM());
    }

    public static /* synthetic */ zzhjs zzc(zzhgz zzhgzVar) {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            return zzhjs.zzb(zzhvx.zzb(zzhgzVar.zzd(), zzigm.zzb()).zza(), zzg(zzhgzVar.zzb()));
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e);
        }
    }

    public static /* synthetic */ zzhgx zzd(zzhjq zzhjqVar, zzhhg zzhhgVar) {
        zzhvu zzd2 = zzhvv.zzd();
        zzhvw zzc2 = zzhvx.zzc();
        zzc2.zza(zzhjqVar.zze().zzc());
        zzd2.zza((zzhvx) zzc2.zzbu());
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((zzhvv) zzd2.zzbu()).zzaM(), zzhgv.zze, zzf(zzhjqVar.zze().zzd()), zzhjqVar.zzb());
    }

    public static /* synthetic */ zzhjq zze(zzhgx zzhgxVar, zzhhg zzhhgVar) {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
        }
        try {
            zzhvv zzc2 = zzhvv.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzc2.zza() == 0) {
                return zzhjq.zzd(zzhjs.zzb(zzc2.zzb().zza(), zzg(zzhgxVar.zze())), zzhgxVar.zzf());
            }
            String valueOf = String.valueOf(zzc2);
            StringBuilder sb = new StringBuilder(valueOf.length() + 49);
            sb.append("KmsAeadKey are only accepted with version 0, got ");
            sb.append(valueOf);
            throw new GeneralSecurityException(sb.toString());
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e);
        }
    }

    private static zzhgw zzf(zzhjr zzhjrVar) throws GeneralSecurityException {
        if (zzhjrVar.equals(zzhjr.zza)) {
            return zzhgw.zzb;
        }
        if (zzhjrVar.equals(zzhjr.zzb)) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzhjrVar.toString()));
    }

    private static zzhjr zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhjr.zza;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhjr.zzb;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
