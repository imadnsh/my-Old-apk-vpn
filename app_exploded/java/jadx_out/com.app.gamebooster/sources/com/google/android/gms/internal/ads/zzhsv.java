package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhsv extends zzhsy {
    private final int zza;

    private zzhsv(int i) {
        this.zza = i;
    }

    public static zzhsv zzb(int i) throws GeneralSecurityException {
        if (i == 16 || i == 32) {
            return new zzhsv(i);
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", Integer.valueOf(i * 8)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzhsv) && ((zzhsv) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzhsv.class, Integer.valueOf(this.zza));
    }

    public final String toString() {
        int i = this.zza;
        return AbstractC9327Mm1.m4813t(new StringBuilder(String.valueOf(i).length() + 34), "AesCmac PRF Parameters (", i, "-byte key)");
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return false;
    }

    public final int zzc() {
        return this.zza;
    }
}
