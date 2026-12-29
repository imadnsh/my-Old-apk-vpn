package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhjp {
    public static final /* synthetic */ int zza = 0;
    private static final zzhgd zzb;
    private static final zzhoj zzc;
    private static final zzhqb zzd;

    static {
        int i = zzhvz.zza;
        zzb = zzhos.zzf("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", zzhfw.class, 3, zzihc.zzbt(zzhvz.class));
        zzc = zzhjo.zza;
        zzd = zzhqb.zzd(zzhjn.zza, zzhjy.class, zzhfw.class);
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
        }
        zzhkh.zza(zzhpn.zza());
        zzhpd.zza().zzb(zzc, zzhkc.class);
        zzhpj.zza().zzb(zzd);
        zzhok.zza().zzb(zzb, true);
    }
}
