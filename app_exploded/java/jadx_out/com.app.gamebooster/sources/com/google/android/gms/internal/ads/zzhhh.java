package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzhhh {
    public static zzhgn zza(String str, zzhfz zzhfzVar) throws GeneralSecurityException {
        try {
            try {
                zzhvp zzd = zzhvp.zzd(zzhgb.zza(str).zzb().zzaN(), zzigm.zzb());
                for (zzhvo zzhvoVar : zzd.zzb()) {
                    if (zzhvoVar.zza().zzi() == 2 || zzhvoVar.zza().zzi() == 3 || zzhvoVar.zza().zzi() == 4) {
                        int zzi = zzhvoVar.zza().zzi();
                        throw new GeneralSecurityException("keyset contains key material of type " + (zzi != 2 ? zzi != 3 ? zzi != 4 ? zzi != 5 ? zzi != 6 ? "UNRECOGNIZED" : "REMOTE" : "ASYMMETRIC_PUBLIC" : "ASYMMETRIC_PRIVATE" : "SYMMETRIC" : "UNKNOWN_KEYMATERIAL") + " for type url " + zzhvoVar.zza().zza());
                    }
                }
                return zzhgn.zza(zzd, zzhfzVar);
            } catch (zzihu unused) {
                throw new GeneralSecurityException("invalid keyset");
            }
        } catch (IOException unused2) {
            throw new GeneralSecurityException("Parse keyset failed");
        }
    }
}
