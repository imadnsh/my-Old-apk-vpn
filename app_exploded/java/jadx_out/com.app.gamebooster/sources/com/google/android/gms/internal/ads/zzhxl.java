package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhxl {
    private zzhxo zza = null;
    private zzidy zzb = null;

    private zzhxl() {
    }

    public final zzhxl zza(zzhxo zzhxoVar) {
        this.zza = zzhxoVar;
        return this;
    }

    public final zzhxl zzb(zzidy zzidyVar) {
        this.zzb = zzidyVar;
        return this;
    }

    public final zzhxm zzc() throws GeneralSecurityException {
        zzhxo zzhxoVar = this.zza;
        if (zzhxoVar == null) {
            throw new GeneralSecurityException("Cannot build without a ecdsa public key");
        }
        zzidy zzidyVar = this.zzb;
        if (zzidyVar == null) {
            throw new GeneralSecurityException("Cannot build without a private value");
        }
        BigInteger zzb = zzidyVar.zzb(zzhga.zza());
        ECPoint zzd = zzhxoVar.zzd();
        zzhxg zzd2 = zzhxoVar.zzf().zzd();
        BigInteger order = zzd2.zza().getOrder();
        if (zzb.signum() <= 0 || zzb.compareTo(order) >= 0) {
            throw new GeneralSecurityException("Invalid private value");
        }
        if (zzhoc.zzd(zzb, zzd2.zza()).equals(zzd)) {
            return new zzhxm(this.zza, this.zzb, null);
        }
        throw new GeneralSecurityException("Invalid private value");
    }

    public /* synthetic */ zzhxl(byte[] bArr) {
    }
}
