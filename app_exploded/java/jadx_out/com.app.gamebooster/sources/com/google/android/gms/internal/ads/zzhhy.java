package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhhy {
    public static final /* synthetic */ int zza = 0;
    private static final zzhqb zzb = zzhqb.zzd(zzhhx.zza, zzhhu.class, zzhfw.class);
    private static final zzhgd zzc;
    private static final zzhpe zzd;
    private static final zzhoj zze;
    private static final int zzf;

    static {
        int i = zzhtj.zza;
        zzc = zzhos.zzf("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", zzhfw.class, 3, zzihc.zzbt(zzhtj.class));
        zzd = zzhhw.zza;
        zze = zzhhv.zza;
        zzf = 2;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        int i = zzf;
        if (!zzhnn.zza(i)) {
            throw new GeneralSecurityException("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        zzhlj.zze(zzhpn.zza());
        zzhpj.zza().zzb(zzb);
        zzhpi zza2 = zzhpi.zza();
        HashMap hashMap = new HashMap();
        hashMap.put("AES128_CTR_HMAC_SHA256", zzhkr.zze);
        zzhhz zzhhzVar = new zzhhz(null);
        zzhhzVar.zza(16);
        zzhhzVar.zzb(32);
        zzhhzVar.zzd(16);
        zzhhzVar.zzc(16);
        zzhia zzhiaVar = zzhia.zzc;
        zzhhzVar.zzf(zzhiaVar);
        zzhib zzhibVar = zzhib.zzc;
        zzhhzVar.zze(zzhibVar);
        hashMap.put("AES128_CTR_HMAC_SHA256_RAW", zzhhzVar.zzg());
        hashMap.put("AES256_CTR_HMAC_SHA256", zzhkr.zzf);
        zzhhz zzhhzVar2 = new zzhhz(null);
        zzhhzVar2.zza(32);
        zzhhzVar2.zzb(32);
        zzhhzVar2.zzd(32);
        zzhhzVar2.zzc(16);
        zzhhzVar2.zzf(zzhiaVar);
        zzhhzVar2.zze(zzhibVar);
        hashMap.put("AES256_CTR_HMAC_SHA256_RAW", zzhhzVar2.zzg());
        zza2.zzd(Collections.unmodifiableMap(hashMap));
        zzhpf.zza().zzb(zzd, zzhic.class);
        zzhpd.zza().zzb(zze, zzhic.class);
        zzhok.zza().zzf(zzc, i, true);
    }
}
