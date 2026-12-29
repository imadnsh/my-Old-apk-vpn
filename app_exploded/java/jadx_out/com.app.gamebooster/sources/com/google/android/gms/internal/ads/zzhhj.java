package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzhhj {
    public static byte[] zza(zzhgt zzhgtVar, zzhfz zzhfzVar) throws GeneralSecurityException {
        zzhgy zzhgyVar = (zzhgy) zzhfzVar.zzb(zzhgy.class);
        if (zzhgyVar == null) {
            throw new GeneralSecurityException("Provided configuration cannot be used to serialize in ProtoParametersFormat.");
        }
        zzhgz zzc = zzhgyVar.zzc(zzhgtVar);
        zzhvi zzd = zzhvj.zzd();
        zzd.zza(zzc.zzc());
        zzd.zzb(zzc.zzd());
        zzd.zzc(zzhqi.zze(zzc.zzb()));
        return ((zzhvj) zzd.zzbu()).zzaN();
    }

    public static zzhgt zzb(byte[] bArr, zzhfz zzhfzVar) throws GeneralSecurityException {
        zzhgy zzhgyVar = (zzhgy) zzhfzVar.zzb(zzhgy.class);
        if (zzhgyVar == null) {
            throw new GeneralSecurityException("Provided configuration cannot be used to parse ProtoParametersFormat.");
        }
        try {
            zzhvj zzc = zzhvj.zzc(bArr, zzigm.zzb());
            return zzhgyVar.zzd(zzhgz.zza(zzc.zza(), zzhqi.zzd(zzc.zzk()), zzc.zzb()));
        } catch (IOException e) {
            throw new GeneralSecurityException("Failed to parse proto", e);
        }
    }
}
