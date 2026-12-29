package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhrc {
    private zzhrm zza = null;
    private zzidz zzb = null;
    private Integer zzc = null;

    private zzhrc() {
    }

    public final zzhrc zza(zzhrm zzhrmVar) {
        this.zza = zzhrmVar;
        return this;
    }

    public final zzhrc zzb(zzidz zzidzVar) {
        this.zzb = zzidzVar;
        return this;
    }

    public final zzhrc zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhrd zzd() throws GeneralSecurityException {
        zzidz zzidzVar;
        zzidx zza;
        zzhrm zzhrmVar = this.zza;
        if (zzhrmVar == null || (zzidzVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzhrmVar.zzc() != zzidzVar.zzd()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzhrmVar.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzf() == zzhrl.zzd) {
            zza = zzhpo.zza;
        } else if (this.zza.zzf() == zzhrl.zzc || this.zza.zzf() == zzhrl.zzb) {
            zza = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzf() != zzhrl.zza) {
                throw new IllegalStateException("Unknown HmacParameters.Variant: ".concat(String.valueOf(this.zza.zzf())));
            }
            zza = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhrd(this.zza, this.zzb, zza, this.zzc, null);
    }

    public /* synthetic */ zzhrc(byte[] bArr) {
    }
}
