package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhkh {
    private static final zzhpu zza = zzhpu.zzc(zzhkg.zza, zzhkc.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhkd.zza, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhke.zza, zzhjy.class);
    private static final zzhon zzd = zzhon.zzc(zzhkf.zza, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");

    public static void zza(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    public static /* synthetic */ zzhkc zzc(zzhgz zzhgzVar) {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
        }
        try {
            return zzh(zzhwb.zzc(zzhgzVar.zzd(), zzigm.zzb()), zzhgzVar.zzb());
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
        }
    }

    public static /* synthetic */ zzhgx zzd(zzhjy zzhjyVar, zzhhg zzhhgVar) {
        zzhvy zzd2 = zzhvz.zzd();
        zzd2.zza(zzg(zzhjyVar.zze()));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ((zzhvz) zzd2.zzbu()).zzaM(), zzhgv.zze, zzf(zzhjyVar.zze().zzc()), zzhjyVar.zzb());
    }

    public static /* synthetic */ zzhjy zze(zzhgx zzhgxVar, zzhhg zzhhgVar) {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
        }
        try {
            zzhvz zzc2 = zzhvz.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzc2.zza() != 0) {
                String valueOf = String.valueOf(zzc2);
                StringBuilder sb = new StringBuilder(valueOf.length() + 58);
                sb.append("KmsEnvelopeAeadKeys are only accepted with version 0, got ");
                sb.append(valueOf);
                throw new GeneralSecurityException(sb.toString());
            }
            zzhwb zzb2 = zzc2.zzb();
            zzhgw zze = zzhgxVar.zze();
            zzhgw zzhgwVar = zzhgw.zzb;
            if (zze != zzhgwVar && zze != (zzhgwVar = zzhgw.zzd)) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zze.toString()));
            }
            return zzhjy.zzd(zzh(zzb2, zzhgwVar), zzhgxVar.zzf());
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e);
        }
    }

    private static zzhgw zzf(zzhkb zzhkbVar) throws GeneralSecurityException {
        if (zzhkb.zza.equals(zzhkbVar)) {
            return zzhgw.zzb;
        }
        if (zzhkb.zzb.equals(zzhkbVar)) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhkbVar)));
    }

    private static zzhwb zzg(zzhkc zzhkcVar) throws GeneralSecurityException {
        try {
            zzhvj zzc2 = zzhvj.zzc(zzhhj.zza(zzhkcVar.zzd(), zzhhf.zza()), zzigm.zzb());
            zzhwa zzd2 = zzhwb.zzd();
            zzd2.zza(zzhkcVar.zzb());
            zzd2.zzb(zzc2);
            return (zzhwb) zzd2.zzbu();
        } catch (zzihu e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
        }
    }

    private static zzhkc zzh(zzhwb zzhwbVar, zzhgw zzhgwVar) throws GeneralSecurityException {
        zzhka zzhkaVar;
        zzhkb zzhkbVar;
        zzhvi zzd2 = zzhvj.zzd();
        zzd2.zza(zzhwbVar.zzb().zza());
        zzd2.zzb(zzhwbVar.zzb().zzb());
        zzd2.zzc(5);
        zzhgt zzb2 = zzhhj.zzb(((zzhvj) zzd2.zzbu()).zzaN(), zzhhf.zza());
        if (zzb2 instanceof zzhit) {
            zzhkaVar = zzhka.zza;
        } else if (zzb2 instanceof zzhji) {
            zzhkaVar = zzhka.zzc;
        } else if (zzb2 instanceof zzhle) {
            zzhkaVar = zzhka.zzb;
        } else if (zzb2 instanceof zzhic) {
            zzhkaVar = zzhka.zzd;
        } else if (zzb2 instanceof zzhik) {
            zzhkaVar = zzhka.zze;
        } else {
            if (!(zzb2 instanceof zzhjc)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(zzb2.toString()));
            }
            zzhkaVar = zzhka.zzf;
        }
        zzhjz zzhjzVar = new zzhjz(null);
        if (zzhgwVar.equals(zzhgw.zzb)) {
            zzhkbVar = zzhkb.zza;
        } else {
            if (!zzhgwVar.equals(zzhgw.zzd)) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
            }
            zzhkbVar = zzhkb.zzb;
        }
        zzhjzVar.zza(zzhkbVar);
        zzhjzVar.zzb(zzhwbVar.zza());
        zzhjzVar.zzd((zzhhq) zzb2);
        zzhjzVar.zzc(zzhkaVar);
        return zzhjzVar.zze();
    }
}
