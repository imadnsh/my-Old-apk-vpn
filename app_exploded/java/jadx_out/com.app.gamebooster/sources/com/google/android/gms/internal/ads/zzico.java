package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzico implements zzhhb {
    public static zzhhb zzb(zzhyb zzhybVar) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
        }
        try {
            return zziba.zzb(zzhybVar);
        } catch (GeneralSecurityException unused) {
            return new zzicn(zzhybVar.zzd().zzc(), zzhybVar.zze().zzc(), zzhybVar.zzf().zzc().equals(zzhxt.zzc) ? new byte[]{0} : new byte[0], null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhhb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }
}
