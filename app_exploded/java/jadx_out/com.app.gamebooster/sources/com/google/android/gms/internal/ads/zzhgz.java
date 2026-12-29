package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzhgz {
    private final zzifx zza;
    private final String zzb;
    private final zzhgw zzc;

    private zzhgz(zzifx zzifxVar, String str, zzhgw zzhgwVar) {
        this.zza = zzifxVar;
        this.zzb = str;
        this.zzc = zzhgwVar;
    }

    public static zzhgz zza(String str, zzhgw zzhgwVar, zzifx zzifxVar) throws GeneralSecurityException {
        int i = zzhqq.zza;
        byte[] bArr = new byte[str.length()];
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt < '!' || charAt > '~') {
                StringBuilder sb = new StringBuilder(String.valueOf(charAt).length() + 33);
                sb.append("Not a printable ASCII character: ");
                sb.append(charAt);
                throw new GeneralSecurityException(sb.toString());
            }
            bArr[i2] = (byte) charAt;
        }
        zzidx.zza(bArr);
        return new zzhgz(zzifxVar, str, zzhgwVar);
    }

    public final zzhgw zzb() {
        return this.zzc;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final zzifx zzd() {
        return this.zza;
    }
}
