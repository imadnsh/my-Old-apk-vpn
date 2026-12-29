package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzhhi {
    public static zzhgn zza(byte[] bArr, zzhhg zzhhgVar, zzhfz zzhfzVar) throws GeneralSecurityException {
        try {
            return zzhgn.zza(zzhfy.zza(bArr).zzb(), zzhfzVar);
        } catch (IOException unused) {
            throw new GeneralSecurityException("Parse keyset failed");
        }
    }

    public static byte[] zzb(zzhgn zzhgnVar, zzhhg zzhhgVar, zzhfz zzhfzVar) throws GeneralSecurityException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                zzhgnVar.zzb(zzhfzVar).zzaO(byteArrayOutputStream);
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                byteArrayOutputStream.close();
                throw th;
            }
        } catch (IOException | IllegalArgumentException e) {
            throw new GeneralSecurityException("Serialize keyset failed", e);
        }
    }
}
