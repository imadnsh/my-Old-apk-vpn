package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhmv implements zzhfw {
    private final byte[] zza;
    private final int zzb;
    private final zzhsw zzc;

    private zzhmv(byte[] bArr, zzidx zzidxVar, int i) throws GeneralSecurityException {
        this.zzc = zzidk.zzb(zzhsu.zzc(zzhsv.zzb(bArr.length), zzidz.zza(bArr, zzhga.zza())));
        this.zza = zzidxVar.zzc();
        this.zzb = i;
    }

    public static zzhfw zzb(zzhks zzhksVar) throws GeneralSecurityException {
        zzhksVar.zzf();
        zzhksVar.zzf();
        return new zzhmv(zzhksVar.zze().zzc(zzhga.zza()), zzhksVar.zzc(), zzhksVar.zzf().zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzhfw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        byte[] bArr3 = this.zza;
        int i = this.zzb;
        int length = bArr.length;
        int length2 = bArr3.length;
        int i2 = i + length2;
        if (length < i2 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!zzhqq.zzc(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, length2, i2);
        byte[] bArr4 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr5 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int length3 = copyOfRange.length;
        if (length3 > 12 || length3 < 8) {
            throw new GeneralSecurityException("invalid salt size");
        }
        System.arraycopy(copyOfRange, 0, bArr4, 4, length3);
        System.arraycopy(copyOfRange, 0, bArr5, 4, length3);
        zzhsw zzhswVar = this.zzc;
        byte[] bArr6 = new byte[32];
        System.arraycopy(zzhswVar.zza(bArr4, 16), 0, bArr6, 0, 16);
        System.arraycopy(zzhswVar.zza(bArr5, 16), 0, bArr6, 16, 16);
        if (!zzhnn.zza(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        SecretKey zzb = zzhlq.zzb(bArr6);
        int i3 = i2 + 12;
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr, i2, i3);
        if (copyOfRange2.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        if (length < i2 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec zzc = zzhlq.zzc(copyOfRange2, 0, 12);
        Cipher zza = zzhlq.zza();
        zza.init(2, zzb, zzc);
        if (bArr2 != null && bArr2.length != 0) {
            zza.updateAAD(bArr2);
        }
        return zza.doFinal(bArr, i3, length - i3);
    }
}
