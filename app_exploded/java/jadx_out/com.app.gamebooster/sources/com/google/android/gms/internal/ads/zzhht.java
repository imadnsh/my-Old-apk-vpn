package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhht {
    private zzhic zza = null;
    private zzidz zzb = null;
    private zzidz zzc = null;
    private Integer zzd = null;

    private zzhht() {
    }

    public final zzhht zza(zzhic zzhicVar) {
        this.zza = zzhicVar;
        return this;
    }

    public final zzhht zzb(zzidz zzidzVar) {
        this.zzb = zzidzVar;
        return this;
    }

    public final zzhht zzc(zzidz zzidzVar) {
        this.zzc = zzidzVar;
        return this;
    }

    public final zzhht zzd(Integer num) {
        this.zzd = num;
        return this;
    }

    public final zzhhu zze() throws GeneralSecurityException {
        zzidx zzb;
        zzhic zzhicVar = this.zza;
        if (zzhicVar == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        zzidz zzidzVar = this.zzb;
        if (zzidzVar == null || this.zzc == null) {
            throw new GeneralSecurityException("Cannot build without key material");
        }
        if (zzhicVar.zzc() != zzidzVar.zzd()) {
            throw new GeneralSecurityException("AES key size mismatch");
        }
        if (zzhicVar.zzd() != this.zzc.zzd()) {
            throw new GeneralSecurityException("HMAC key size mismatch");
        }
        if (this.zza.zza() && this.zzd == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzd != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzg() == zzhib.zzc) {
            zzb = zzhpo.zza;
        } else if (this.zza.zzg() == zzhib.zzb) {
            zzb = zzhpo.zza(this.zzd.intValue());
        } else {
            if (this.zza.zzg() != zzhib.zza) {
                throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(this.zza.zzg())));
            }
            zzb = zzhpo.zzb(this.zzd.intValue());
        }
        return new zzhhu(this.zza, this.zzb, this.zzc, zzb, this.zzd, null);
    }

    public /* synthetic */ zzhht(byte[] bArr) {
    }
}
