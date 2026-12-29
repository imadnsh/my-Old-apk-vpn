package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzhzj {
    private zzhzg zza = null;
    private BigInteger zzb = null;
    private Integer zzc = null;

    private zzhzj() {
    }

    public final zzhzj zza(zzhzg zzhzgVar) {
        this.zza = zzhzgVar;
        return this;
    }

    public final zzhzj zzb(BigInteger bigInteger) {
        this.zzb = bigInteger;
        return this;
    }

    public final zzhzj zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhzk zzd() throws GeneralSecurityException {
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
        if (this.zza.zze() == zzhzf.zzd) {
            zza = zzhpo.zza;
        } else if (this.zza.zze() == zzhzf.zzc || this.zza.zze() == zzhzf.zzb) {
            zza = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zze() != zzhzf.zza) {
                throw new IllegalStateException("Unknown RsaSsaPkcs1Parameters.Variant: ".concat(String.valueOf(this.zza.zze())));
            }
            zza = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhzk(this.zza, this.zzb, zza, this.zzc, null);
    }

    public /* synthetic */ zzhzj(byte[] bArr) {
    }
}
