package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhxf {
    private zzhxi zza = null;
    private zzhxg zzb = null;
    private zzhxh zzc = null;
    private zzhxj zzd = zzhxj.zzd;

    private zzhxf() {
    }

    public final zzhxf zza(zzhxi zzhxiVar) {
        this.zza = zzhxiVar;
        return this;
    }

    public final zzhxf zzb(zzhxg zzhxgVar) {
        this.zzb = zzhxgVar;
        return this;
    }

    public final zzhxf zzc(zzhxh zzhxhVar) {
        this.zzc = zzhxhVar;
        return this;
    }

    public final zzhxf zzd(zzhxj zzhxjVar) {
        this.zzd = zzhxjVar;
        return this;
    }

    public final zzhxk zze() throws GeneralSecurityException {
        zzhxi zzhxiVar = this.zza;
        if (zzhxiVar == null) {
            throw new GeneralSecurityException("signature encoding is not set");
        }
        zzhxg zzhxgVar = this.zzb;
        if (zzhxgVar == null) {
            throw new GeneralSecurityException("EC curve type is not set");
        }
        zzhxh zzhxhVar = this.zzc;
        if (zzhxhVar == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        zzhxj zzhxjVar = this.zzd;
        if (zzhxjVar == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        if (zzhxgVar == zzhxg.zza && zzhxhVar != zzhxh.zza) {
            throw new GeneralSecurityException("NIST_P256 requires SHA256");
        }
        if (zzhxgVar == zzhxg.zzb && zzhxhVar != zzhxh.zzb && zzhxhVar != zzhxh.zzc) {
            throw new GeneralSecurityException("NIST_P384 requires SHA384 or SHA512");
        }
        if (zzhxgVar != zzhxg.zzc || zzhxhVar == zzhxh.zzc) {
            return new zzhxk(zzhxiVar, zzhxgVar, zzhxhVar, zzhxjVar, null);
        }
        throw new GeneralSecurityException("NIST_P521 requires SHA512");
    }

    public /* synthetic */ zzhxf(byte[] bArr) {
    }
}
