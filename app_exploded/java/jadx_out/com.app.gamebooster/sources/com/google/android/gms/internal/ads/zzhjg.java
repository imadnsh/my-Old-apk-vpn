package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhjg {
    public static final /* synthetic */ int zza = 0;
    private static final zzhqb zzb = zzhqb.zzd(zzhjf.zza, zzhjd.class, zzhfw.class);
    private static final zzhoj zzc = zzhje.zza;
    private static final zzhgd zzd;

    static {
        int i = zzhuh.zza;
        zzd = zzhos.zzf("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", zzhfw.class, 3, zzihc.zzbt(zzhuh.class));
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
        }
        zzhmi.zze(zzhpn.zza());
        zzhpj.zza().zzb(zzb);
        zzhpd.zza().zzb(zzc, zzhji.class);
        zzhpi zza2 = zzhpi.zza();
        HashMap hashMap = new HashMap();
        hashMap.put("CHACHA20_POLY1305", zzhji.zzb(zzhjh.zza));
        hashMap.put("CHACHA20_POLY1305_RAW", zzhji.zzb(zzhjh.zzc));
        zza2.zzd(Collections.unmodifiableMap(hashMap));
        zzhok.zza().zzb(zzd, true);
    }
}
