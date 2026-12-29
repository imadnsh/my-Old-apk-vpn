package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhjl {
    public static final /* synthetic */ int zza = 0;
    private static final zzhqb zzb = zzhqb.zzd(zzhjk.zza, zzhjq.class, zzhfw.class);
    private static final zzhgd zzc;
    private static final zzhoj zzd;

    static {
        int i = zzhvv.zza;
        zzc = zzhos.zzf("type.googleapis.com/google.crypto.tink.KmsAeadKey", zzhfw.class, 6, zzihc.zzbt(zzhvv.class));
        zzd = zzhjj.zza;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
        }
        zzhjx.zza(zzhpn.zza());
        zzhpj.zza().zzb(zzb);
        zzhpd.zza().zzb(zzd, zzhjs.class);
        zzhok.zza().zzb(zzc, true);
    }
}
