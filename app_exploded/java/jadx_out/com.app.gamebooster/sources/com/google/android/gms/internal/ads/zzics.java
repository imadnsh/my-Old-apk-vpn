package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzics implements zzhfw {
    private final zzidi zza;
    private final zzhgs zzb;
    private final int zzc;
    private final byte[] zzd;

    private zzics(zzidi zzidiVar, zzhgs zzhgsVar, int i, byte[] bArr) {
        this.zza = zzidiVar;
        this.zzb = zzhgsVar;
        this.zzc = i;
        this.zzd = bArr;
    }

    public static zzhfw zzb(zzhhu zzhhuVar) throws GeneralSecurityException {
        zzicc zziccVar = new zzicc(zzhhuVar.zze().zzc(zzhga.zza()), zzhhuVar.zzg().zzf());
        String valueOf = String.valueOf(zzhhuVar.zzg().zzh());
        return new zzics(zziccVar, new zzidn(new zzidm("HMAC".concat(valueOf), new SecretKeySpec(zzhhuVar.zzf().zzc(zzhga.zza()), "HMAC")), zzhhuVar.zzg().zze()), zzhhuVar.zzg().zze(), zzhhuVar.zzc().zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzhfw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzd;
        int length = bArr.length;
        int i = this.zzc;
        int length2 = bArr3.length;
        if (length < i + length2) {
            throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
        }
        if (!zzhqq.zzc(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        int i2 = length - i;
        byte[] copyOfRange = Arrays.copyOfRange(bArr, length2, i2);
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr, i2, length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        if (MessageDigest.isEqual(((zzidn) this.zzb).zzc(zzicj.zza(bArr2, copyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8))), copyOfRange2)) {
            return this.zza.zza(copyOfRange);
        }
        throw new GeneralSecurityException("invalid MAC");
    }
}
