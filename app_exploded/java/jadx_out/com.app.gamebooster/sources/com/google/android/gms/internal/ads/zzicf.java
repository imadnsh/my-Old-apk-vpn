package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzicf implements zzhfw {
    private final SecretKey zza;
    private final byte[] zzb;

    private zzicf(byte[] bArr, zzidx zzidxVar) throws GeneralSecurityException {
        if (!zzhnn.zza(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.zza = zzhlq.zzb(bArr);
        this.zzb = zzidxVar.zzc();
    }

    public static zzhfw zzb(zzhim zzhimVar) throws GeneralSecurityException {
        zzhimVar.zzf();
        zzhimVar.zzf();
        return new zzicf(zzhimVar.zze().zzc(zzhga.zza()), zzhimVar.zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzhfw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        byte[] bArr3 = this.zzb;
        int length = bArr.length;
        int length2 = bArr3.length;
        if (length < length2 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!zzhqq.zzc(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        AlgorithmParameterSpec zzc = zzhlq.zzc(bArr, length2, 12);
        SecretKey secretKey = this.zza;
        Cipher zza = zzhlq.zza();
        zza.init(2, secretKey, zzc);
        if (bArr2 != null && bArr2.length != 0) {
            zza.updateAAD(bArr2);
        }
        return zza.doFinal(bArr, length2 + 12, (length - length2) - 12);
    }
}
