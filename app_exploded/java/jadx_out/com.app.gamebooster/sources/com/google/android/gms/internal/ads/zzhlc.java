package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhlc {
    public static final /* synthetic */ int zza = 0;
    private static final zzhqb zzb = zzhqb.zzd(zzhlb.zza, zzhky.class, zzhfw.class);
    private static final zzhgd zzc;
    private static final zzhpe zzd;
    private static final zzhoj zze;

    static {
        int i = zzhxc.zza;
        zzc = zzhos.zzf("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", zzhfw.class, 3, zzihc.zzbt(zzhxc.class));
        zzd = zzhkz.zza;
        zze = zzhla.zza;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
        }
        zzhng.zze(zzhpn.zza());
        zzhpj.zza().zzb(zzb);
        zzhpi zza2 = zzhpi.zza();
        HashMap hashMap = new HashMap();
        hashMap.put("XCHACHA20_POLY1305", zzhle.zzb(zzhld.zza));
        hashMap.put("XCHACHA20_POLY1305_RAW", zzhle.zzb(zzhld.zzc));
        zza2.zzd(Collections.unmodifiableMap(hashMap));
        zzhpd.zza().zzb(zze, zzhle.class);
        zzhpf.zza().zzb(zzd, zzhle.class);
        zzhok.zza().zzb(zzc, true);
    }
}
