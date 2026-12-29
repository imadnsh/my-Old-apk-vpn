package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzibx {
    public static zzhha zza(zzhgo zzhgoVar, zzhqg zzhqgVar) throws GeneralSecurityException {
        if (!zzhqq.zzd(zzhgoVar)) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        zzhox zzhoxVar = (zzhox) zzhgoVar.zzf(zzhox.class);
        zzhoy zza = (zzhoxVar == null || zzhoxVar.zza()) ? zzhpb.zza : zzhph.zza().zzb().zza(zzhgoVar, zzhoxVar, "public_key_sign", "sign");
        zzhgn zzhgnVar = (zzhgn) zzhgoVar;
        return new zzibv(new zzibw((zzhha) zzhqgVar.zza(zzhgnVar.zzc()), zzhgnVar.zzc().zzc()), zza);
    }
}
