package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhkv {
    private static final zzhoj zza = zzhku.zza;
    private static final zzhqb zzb = zzhqb.zzd(zzhkt.zza, zzhks.class, zzhfw.class);

    public static void zza(boolean z) throws GeneralSecurityException {
        zzhna.zze(zzhpn.zza());
        zzhpi zza2 = zzhpi.zza();
        HashMap hashMap = new HashMap();
        hashMap.put("XAES_256_GCM_192_BIT_NONCE", zzhkr.zzg);
        hashMap.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", zzhkr.zzh);
        hashMap.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", zzhkr.zzi);
        hashMap.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", zzhkr.zzj);
        zza2.zzd(Collections.unmodifiableMap(hashMap));
        zzhpj.zza().zzb(zzb);
        zzhpd.zza().zzb(zza, zzhkx.class);
    }
}
