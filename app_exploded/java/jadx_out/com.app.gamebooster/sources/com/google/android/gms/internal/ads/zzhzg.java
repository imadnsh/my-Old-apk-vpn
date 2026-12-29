package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.util.Objects;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzhzg extends zziac {
    public static final BigInteger zza = BigInteger.valueOf(65537);
    private final int zzb;
    private final BigInteger zzc;
    private final zzhzf zzd;
    private final zzhze zze;

    public /* synthetic */ zzhzg(int i, BigInteger bigInteger, zzhzf zzhzfVar, zzhze zzhzeVar, byte[] bArr) {
        this.zzb = i;
        this.zzc = bigInteger;
        this.zzd = zzhzfVar;
        this.zze = zzhzeVar;
    }

    public static zzhzd zzb() {
        return new zzhzd(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhzg)) {
            return false;
        }
        zzhzg zzhzgVar = (zzhzg) obj;
        return zzhzgVar.zzb == this.zzb && Objects.equals(zzhzgVar.zzc, this.zzc) && zzhzgVar.zzd == this.zzd && zzhzgVar.zze == this.zze;
    }

    public final int hashCode() {
        return Objects.hash(zzhzg.class, Integer.valueOf(this.zzb), this.zzc, this.zzd, this.zze);
    }

    public final String toString() {
        BigInteger bigInteger = this.zzc;
        zzhze zzhzeVar = this.zze;
        String valueOf = String.valueOf(this.zzd);
        String valueOf2 = String.valueOf(zzhzeVar);
        String valueOf3 = String.valueOf(bigInteger);
        int length = valueOf.length();
        int length2 = valueOf2.length();
        int length3 = valueOf3.length();
        int i = this.zzb;
        StringBuilder sb = new StringBuilder(length + 47 + length2 + 18 + length3 + 6 + String.valueOf(i).length() + 13);
        AbstractC8323vk.m35210u(sb, "RSA SSA PKCS1 Parameters (variant: ", valueOf, ", hashType: ", valueOf2);
        AbstractC8432xM.m35733s(i, ", publicExponent: ", valueOf3, ", and ", sb);
        sb.append("-bit modulus)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzd != zzhzf.zzd;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final BigInteger zzd() {
        return this.zzc;
    }

    public final zzhzf zze() {
        return this.zzd;
    }

    public final zzhze zzf() {
        return this.zze;
    }
}
