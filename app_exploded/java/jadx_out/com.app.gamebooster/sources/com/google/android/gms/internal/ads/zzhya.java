package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhya {
    private static final zzhqb zza = zzhqb.zzd(zzhxy.zza, zzhxv.class, zzhha.class);
    private static final zzhqb zzb = zzhqb.zzd(zzhxz.zza, zzhyb.class, zzhhb.class);
    private static final zzhgu zzc;
    private static final zzhgd zzd;
    private static final zzhpe zze;
    private static final zzhoj zzf;

    static {
        int i = zzhuv.zza;
        zzc = zzhos.zze("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", zzhha.class, zzihc.zzbt(zzhuv.class));
        int i2 = zzhux.zza;
        zzd = zzhos.zzf("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", zzhhb.class, 5, zzihc.zzbt(zzhux.class));
        zze = zzhxx.zza;
        zzf = zzhxw.zza;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
        }
        zziay.zza(zzhpn.zza());
        zzhpi zza2 = zzhpi.zza();
        HashMap hashMap = new HashMap();
        hashMap.put("ED25519", zzhxu.zzb(zzhxt.zza));
        zzhxt zzhxtVar = zzhxt.zzd;
        hashMap.put("ED25519_RAW", zzhxu.zzb(zzhxtVar));
        hashMap.put("ED25519WithRawOutput", zzhxu.zzb(zzhxtVar));
        zza2.zzd(Collections.unmodifiableMap(hashMap));
        zzhpd.zza().zzb(zzf, zzhxu.class);
        zzhpf.zza().zzb(zze, zzhxu.class);
        zzhpj.zza().zzb(zza);
        zzhpj.zza().zzb(zzb);
        zzhok.zza().zzb(zzc, true);
        zzhok.zza().zzb(zzd, false);
    }
}
