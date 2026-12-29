package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzicm implements zzhha {
    private final byte[] zza;

    private zzicm(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
        }
        if (bArr.length != 32) {
            throw new IllegalArgumentException("Given private key's length is not 32");
        }
        byte[] zzb = zzhny.zzb(bArr);
        this.zza = zzb;
        zzhny.zza(zzb);
    }

    public static zzhha zzb(zzhxv zzhxvVar) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
        }
        try {
            return zziaz.zzb(zzhxvVar);
        } catch (GeneralSecurityException unused) {
            return new zzicm(zzhxvVar.zzf().zzc(zzhga.zza()), zzhxvVar.zze().zze().zzc(), zzhxvVar.zzd().zzc().equals(zzhxt.zzc) ? new byte[]{0} : new byte[0]);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhha
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
