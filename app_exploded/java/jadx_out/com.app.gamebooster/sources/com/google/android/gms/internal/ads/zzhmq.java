package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhmq implements zzhfw {
    private final zzhfw zza;
    private final byte[] zzb;

    private zzhmq(zzhfw zzhfwVar, byte[] bArr) {
        this.zza = zzhfwVar;
        int length = bArr.length;
        if (length != 0 && length != 5) {
            throw new IllegalArgumentException("identifier has an invalid length");
        }
        this.zzb = bArr;
    }

    public static zzhfw zzb(zzhou zzhouVar) throws GeneralSecurityException {
        zzhgx zzc = zzhouVar.zzc(zzhga.zza());
        return new zzhmq((zzhfw) zzhok.zza().zzc(zzc.zzb(), zzhfw.class).zza(zzc.zzc()), zzhqi.zza(zzc.zze(), zzhouVar.zzb()).zzc());
    }

    public static zzhfw zzc(zzhfw zzhfwVar, zzidx zzidxVar) {
        return new zzhmq(zzhfwVar, zzidxVar.zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzhfw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        if (bArr3.length == 0) {
            return this.zza.zza(bArr, bArr2);
        }
        if (zzhqq.zzc(bArr3, bArr)) {
            return this.zza.zza(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("wrong prefix");
    }
}
