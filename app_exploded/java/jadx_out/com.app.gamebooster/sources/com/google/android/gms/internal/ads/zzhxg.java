package com.google.android.gms.internal.ads;

import java.security.spec.ECParameterSpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhxg {
    public static final zzhxg zza = new zzhxg("NIST_P256", zzhoc.zza);
    public static final zzhxg zzb = new zzhxg("NIST_P384", zzhoc.zzb);
    public static final zzhxg zzc = new zzhxg("NIST_P521", zzhoc.zzc);
    private final String zzd;
    private final ECParameterSpec zze;

    private zzhxg(String str, ECParameterSpec eCParameterSpec) {
        this.zzd = str;
        this.zze = eCParameterSpec;
    }

    public final String toString() {
        return this.zzd;
    }

    public final ECParameterSpec zza() {
        return this.zze;
    }
}
