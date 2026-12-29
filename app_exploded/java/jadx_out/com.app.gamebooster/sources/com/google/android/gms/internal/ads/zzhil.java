package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhil {
    private zzhit zza = null;
    private zzidz zzb = null;
    private Integer zzc = null;

    private zzhil() {
    }

    public final zzhil zza(zzhit zzhitVar) {
        this.zza = zzhitVar;
        return this;
    }

    public final zzhil zzb(zzidz zzidzVar) {
        this.zzb = zzidzVar;
        return this;
    }

    public final zzhil zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhim zzd() throws GeneralSecurityException {
        zzidz zzidzVar;
        zzidx zzb;
        zzhit zzhitVar = this.zza;
        if (zzhitVar == null || (zzidzVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzhitVar.zzc() != zzidzVar.zzd()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzhitVar.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzd() == zzhis.zzc) {
            zzb = zzhpo.zza;
        } else if (this.zza.zzd() == zzhis.zzb) {
            zzb = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzd() != zzhis.zza) {
                throw new IllegalStateException("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(this.zza.zzd())));
            }
            zzb = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhim(this.zza, this.zzb, zzb, this.zzc, null);
    }

    public /* synthetic */ zzhil(byte[] bArr) {
    }
}
