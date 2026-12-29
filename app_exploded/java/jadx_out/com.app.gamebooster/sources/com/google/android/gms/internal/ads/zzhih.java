package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhih {
    public static final /* synthetic */ int zza = 0;
    private static final zzhqb zzb = zzhqb.zzd(zzhif.zza, zzhie.class, zzhfw.class);
    private static final zzhgd zzc;
    private static final zzhoj zzd;

    static {
        int i = zzhtt.zza;
        zzc = zzhos.zzf("type.googleapis.com/google.crypto.tink.AesEaxKey", zzhfw.class, 3, zzihc.zzbt(zzhtt.class));
        zzd = zzhig.zza;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
        }
        zzhlo.zze(zzhpn.zza());
        zzhpj.zza().zzb(zzb);
        zzhpi zza2 = zzhpi.zza();
        HashMap hashMap = new HashMap();
        hashMap.put("AES128_EAX", zzhkr.zzc);
        zzhii zzhiiVar = new zzhii(null);
        zzhiiVar.zzb(16);
        zzhiiVar.zza(16);
        zzhiiVar.zzc(16);
        zzhij zzhijVar = zzhij.zzc;
        zzhiiVar.zzd(zzhijVar);
        hashMap.put("AES128_EAX_RAW", zzhiiVar.zze());
        hashMap.put("AES256_EAX", zzhkr.zzd);
        zzhii zzhiiVar2 = new zzhii(null);
        zzhiiVar2.zzb(16);
        zzhiiVar2.zza(32);
        zzhiiVar2.zzc(16);
        zzhiiVar2.zzd(zzhijVar);
        hashMap.put("AES256_EAX_RAW", zzhiiVar2.zze());
        zza2.zzd(Collections.unmodifiableMap(hashMap));
        zzhpd.zza().zzb(zzd, zzhik.class);
        zzhok.zza().zzb(zzc, true);
    }
}
