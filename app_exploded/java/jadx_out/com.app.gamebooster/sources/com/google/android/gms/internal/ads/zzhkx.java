package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Objects;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhkx extends zzhhq {
    private final zzhkw zza;
    private final int zzb;

    private zzhkx(zzhkw zzhkwVar, int i) {
        this.zza = zzhkwVar;
        this.zzb = i;
    }

    public static zzhkx zzb(zzhkw zzhkwVar, int i) throws GeneralSecurityException {
        if (i < 8 || i > 12) {
            throw new GeneralSecurityException("Salt size must be between 8 and 12 bytes");
        }
        return new zzhkx(zzhkwVar, i);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhkx)) {
            return false;
        }
        zzhkx zzhkxVar = (zzhkx) obj;
        return zzhkxVar.zza == this.zza && zzhkxVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(zzhkx.class, this.zza, Integer.valueOf(this.zzb));
    }

    public final String toString() {
        String zzhkwVar = this.zza.toString();
        int length = zzhkwVar.length();
        int i = this.zzb;
        StringBuilder sb = new StringBuilder(length + 48 + String.valueOf(i).length() + 1);
        AbstractC8432xM.m35733s(i, "X-AES-GCM Parameters (variant: ", zzhkwVar, "salt_size_bytes: ", sb);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zza != zzhkw.zzb;
    }

    public final zzhkw zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zzb;
    }
}
