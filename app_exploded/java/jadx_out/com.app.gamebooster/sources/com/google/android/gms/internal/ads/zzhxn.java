package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhxn {
    private zzhxk zza = null;
    private ECPoint zzb = null;
    private Integer zzc = null;

    private zzhxn() {
    }

    public final zzhxn zza(zzhxk zzhxkVar) {
        this.zza = zzhxkVar;
        return this;
    }

    public final zzhxn zzb(ECPoint eCPoint) {
        this.zzb = eCPoint;
        return this;
    }

    public final zzhxn zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhxo zzd() throws GeneralSecurityException {
        zzidx zza;
        zzhxk zzhxkVar = this.zza;
        if (zzhxkVar == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        ECPoint eCPoint = this.zzb;
        if (eCPoint == null) {
            throw new GeneralSecurityException("Cannot build without public point");
        }
        zzhoc.zza(eCPoint, zzhxkVar.zzd().zza().getCurve());
        if (this.zza.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzf() == zzhxj.zzd) {
            zza = zzhpo.zza;
        } else if (this.zza.zzf() == zzhxj.zzc || this.zza.zzf() == zzhxj.zzb) {
            zza = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzf() != zzhxj.zza) {
                throw new IllegalStateException("Unknown EcdsaParameters.Variant: ".concat(this.zza.zzf().toString()));
            }
            zza = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhxo(this.zza, this.zzb, zza, this.zzc, null);
    }

    public /* synthetic */ zzhxn(byte[] bArr) {
    }
}
