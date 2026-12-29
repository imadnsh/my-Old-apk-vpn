package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhiq {
    public static final /* synthetic */ int zza = 0;
    private static final zzhqb zzb = zzhqb.zzd(zzhin.zza, zzhim.class, zzhfw.class);
    private static final zzhgd zzc;
    private static final zzhpe zzd;
    private static final zzhoj zze;
    private static final int zzf;

    static {
        int i = zzhtz.zza;
        zzc = zzhos.zzf("type.googleapis.com/google.crypto.tink.AesGcmKey", zzhfw.class, 3, zzihc.zzbt(zzhtz.class));
        zzd = zzhip.zza;
        zze = zzhio.zza;
        zzf = 2;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        int i = zzf;
        if (!zzhnn.zza(i)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        zzhlv.zze(zzhpn.zza());
        zzhpj.zza().zzb(zzb);
        zzhpi zza2 = zzhpi.zza();
        HashMap hashMap = new HashMap();
        hashMap.put("AES128_GCM", zzhkr.zza);
        zzhir zzhirVar = new zzhir(null);
        zzhirVar.zzb(12);
        zzhirVar.zza(16);
        zzhirVar.zzc(16);
        zzhis zzhisVar = zzhis.zzc;
        zzhirVar.zzd(zzhisVar);
        hashMap.put("AES128_GCM_RAW", zzhirVar.zze());
        hashMap.put("AES256_GCM", zzhkr.zzb);
        zzhir zzhirVar2 = new zzhir(null);
        zzhirVar2.zzb(12);
        zzhirVar2.zza(32);
        zzhirVar2.zzc(16);
        zzhirVar2.zzd(zzhisVar);
        hashMap.put("AES256_GCM_RAW", zzhirVar2.zze());
        zza2.zzd(Collections.unmodifiableMap(hashMap));
        zzhpf.zza().zzb(zzd, zzhit.class);
        zzhpd.zza().zzb(zze, zzhit.class);
        zzhok.zza().zzf(zzc, i, true);
    }
}
