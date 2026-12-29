package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.AbstractC8432xM;
import p000.AbstractC9327Mm1;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhqz extends zzhrp {
    private final int zza;
    private final int zzb;
    private final zzhqy zzc;

    public /* synthetic */ zzhqz(int i, int i2, zzhqy zzhqyVar, byte[] bArr) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = zzhqyVar;
    }

    public static zzhqx zzb() {
        return new zzhqx(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhqz)) {
            return false;
        }
        zzhqz zzhqzVar = (zzhqz) obj;
        return zzhqzVar.zza == this.zza && zzhqzVar.zze() == zze() && zzhqzVar.zzc == this.zzc;
    }

    public final int hashCode() {
        return Objects.hash(zzhqz.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzc);
        int length = valueOf.length();
        int i = this.zzb;
        int length2 = String.valueOf(i).length();
        int i2 = this.zza;
        StringBuilder sb = new StringBuilder(MA2.m4672u(length, 32, length2, 16, String.valueOf(i2).length()) + 10);
        AbstractC8432xM.m35733s(i, "AES-CMAC Parameters (variant: ", valueOf, ", ", sb);
        return AbstractC9327Mm1.m4813t(sb, "-byte tags, and ", i2, "-byte key)");
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzc != zzhqy.zzd;
    }

    public final int zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zzb;
    }

    public final int zze() {
        zzhqy zzhqyVar = this.zzc;
        if (zzhqyVar == zzhqy.zzd) {
            return this.zzb;
        }
        if (zzhqyVar == zzhqy.zza || zzhqyVar == zzhqy.zzb || zzhqyVar == zzhqy.zzc) {
            return this.zzb + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final zzhqy zzf() {
        return this.zzc;
    }
}
