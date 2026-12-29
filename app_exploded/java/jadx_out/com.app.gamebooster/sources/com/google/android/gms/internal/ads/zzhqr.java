package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhqr {
    private zzhqz zza = null;
    private zzidz zzb = null;
    private Integer zzc = null;

    private zzhqr() {
    }

    public final zzhqr zza(zzhqz zzhqzVar) {
        this.zza = zzhqzVar;
        return this;
    }

    public final zzhqr zzb(zzidz zzidzVar) throws GeneralSecurityException {
        this.zzb = zzidzVar;
        return this;
    }

    public final zzhqr zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhqs zzd() throws GeneralSecurityException {
        zzidz zzidzVar;
        zzidx zza;
        zzhqz zzhqzVar = this.zza;
        if (zzhqzVar == null || (zzidzVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzhqzVar.zzc() != zzidzVar.zzd()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzhqzVar.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzf() == zzhqy.zzd) {
            zza = zzhpo.zza;
        } else if (this.zza.zzf() == zzhqy.zzc || this.zza.zzf() == zzhqy.zzb) {
            zza = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzf() != zzhqy.zza) {
                throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(this.zza.zzf())));
            }
            zza = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhqs(this.zza, this.zzb, zza, this.zzc, null);
    }

    public /* synthetic */ zzhqr(byte[] bArr) {
    }
}
