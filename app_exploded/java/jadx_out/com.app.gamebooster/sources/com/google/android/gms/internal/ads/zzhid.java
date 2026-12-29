package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhid {
    private zzhik zza = null;
    private zzidz zzb = null;
    private Integer zzc = null;

    private zzhid() {
    }

    public final zzhid zza(zzhik zzhikVar) {
        this.zza = zzhikVar;
        return this;
    }

    public final zzhid zzb(zzidz zzidzVar) {
        this.zzb = zzidzVar;
        return this;
    }

    public final zzhid zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhie zzd() throws GeneralSecurityException {
        zzidz zzidzVar;
        zzidx zzb;
        zzhik zzhikVar = this.zza;
        if (zzhikVar == null || (zzidzVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzhikVar.zzc() != zzidzVar.zzd()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzhikVar.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zze() == zzhij.zzc) {
            zzb = zzhpo.zza;
        } else if (this.zza.zze() == zzhij.zzb) {
            zzb = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zze() != zzhij.zza) {
                throw new IllegalStateException("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(this.zza.zze())));
            }
            zzb = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhie(this.zza, this.zzb, zzb, this.zzc, null);
    }

    public /* synthetic */ zzhid(byte[] bArr) {
    }
}
