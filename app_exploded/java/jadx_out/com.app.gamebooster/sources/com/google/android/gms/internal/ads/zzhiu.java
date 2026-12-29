package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhiu {
    private zzhjc zza = null;
    private zzidz zzb = null;
    private Integer zzc = null;

    private zzhiu() {
    }

    public final zzhiu zza(zzhjc zzhjcVar) {
        this.zza = zzhjcVar;
        return this;
    }

    public final zzhiu zzb(zzidz zzidzVar) {
        this.zzb = zzidzVar;
        return this;
    }

    public final zzhiu zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhiv zzd() throws GeneralSecurityException {
        zzidz zzidzVar;
        zzidx zzb;
        zzhjc zzhjcVar = this.zza;
        if (zzhjcVar == null || (zzidzVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzhjcVar.zzc() != zzidzVar.zzd()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzhjcVar.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzd() == zzhjb.zzc) {
            zzb = zzhpo.zza;
        } else if (this.zza.zzd() == zzhjb.zzb) {
            zzb = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzd() != zzhjb.zza) {
                throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(this.zza.zzd())));
            }
            zzb = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhiv(this.zza, this.zzb, zzb, this.zzc, null);
    }

    public /* synthetic */ zzhiu(byte[] bArr) {
    }
}
