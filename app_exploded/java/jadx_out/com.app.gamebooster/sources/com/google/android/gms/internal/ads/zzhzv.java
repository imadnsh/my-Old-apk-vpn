package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzhzv {
    private zzhzs zza = null;
    private BigInteger zzb = null;
    private Integer zzc = null;

    private zzhzv() {
    }

    public final zzhzv zza(zzhzs zzhzsVar) {
        this.zza = zzhzsVar;
        return this;
    }

    public final zzhzv zzb(BigInteger bigInteger) {
        this.zzb = bigInteger;
        return this;
    }

    public final zzhzv zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhzw zzd() throws GeneralSecurityException {
        zzidx zza;
        if (this.zza == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        BigInteger bigInteger = this.zzb;
        if (bigInteger == null) {
            throw new GeneralSecurityException("Cannot build without modulus");
        }
        int bitLength = bigInteger.bitLength();
        int zzc = this.zza.zzc();
        if (bitLength != zzc) {
            throw new GeneralSecurityException(AbstractC9327Mm1.m4804k(bitLength, zzc, "Got modulus size ", ", but parameters requires modulus size ", new StringBuilder(String.valueOf(bitLength).length() + 56 + String.valueOf(zzc).length())));
        }
        if (this.zza.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zze() == zzhzr.zzd) {
            zza = zzhpo.zza;
        } else if (this.zza.zze() == zzhzr.zzc || this.zza.zze() == zzhzr.zzb) {
            zza = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zze() != zzhzr.zza) {
                throw new IllegalStateException("Unknown RsaSsaPssParameters.Variant: ".concat(String.valueOf(this.zza.zze())));
            }
            zza = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhzw(this.zza, this.zzb, zza, this.zzc, null);
    }

    public /* synthetic */ zzhzv(byte[] bArr) {
    }
}
