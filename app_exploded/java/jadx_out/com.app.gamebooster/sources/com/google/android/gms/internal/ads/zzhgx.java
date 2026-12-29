package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzhgx {
    private final String zza;
    private final zzifx zzb;
    private final zzhgv zzc;
    private final zzhgw zzd;
    private final Integer zze;

    private zzhgx(String str, zzifx zzifxVar, zzhgv zzhgvVar, zzhgw zzhgwVar, Integer num) {
        this.zza = str;
        this.zzb = zzifxVar;
        this.zzc = zzhgvVar;
        this.zzd = zzhgwVar;
        this.zze = num;
    }

    public static zzhgx zza(String str, zzifx zzifxVar, zzhgv zzhgvVar, zzhgw zzhgwVar, Integer num) throws GeneralSecurityException {
        if (num != null && zzhgwVar.equals(zzhgw.zzd)) {
            throw new GeneralSecurityException("Cannot set idRequirement for OutputPrefixType RAW");
        }
        if (num == null && !zzhgwVar.equals(zzhgw.zzd)) {
            throw new GeneralSecurityException("Cannot have null idRequirement unless OutputPrefixType is RAW");
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt < '!' || charAt > '~') {
                StringBuilder sb = new StringBuilder(str.length() + 50 + String.valueOf(i).length());
                sb.append("typeURL ");
                sb.append(str);
                sb.append(" contains non-ascii character at position ");
                sb.append(i);
                throw new GeneralSecurityException(sb.toString());
            }
        }
        return new zzhgx(str, zzifxVar, zzhgvVar, zzhgwVar, num);
    }

    public final String zzb() {
        return this.zza;
    }

    public final zzifx zzc() {
        return this.zzb;
    }

    public final zzhgv zzd() {
        return this.zzc;
    }

    public final zzhgw zze() {
        return this.zzd;
    }

    public final Integer zzf() {
        return this.zze;
    }
}
