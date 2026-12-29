package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.util.Objects;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzhzs extends zziac {
    public static final BigInteger zza = BigInteger.valueOf(65537);
    private final int zzb;
    private final BigInteger zzc;
    private final zzhzr zzd;
    private final zzhzq zze;
    private final zzhzq zzf;
    private final int zzg;

    public /* synthetic */ zzhzs(int i, BigInteger bigInteger, zzhzr zzhzrVar, zzhzq zzhzqVar, zzhzq zzhzqVar2, int i2, byte[] bArr) {
        this.zzb = i;
        this.zzc = bigInteger;
        this.zzd = zzhzrVar;
        this.zze = zzhzqVar;
        this.zzf = zzhzqVar2;
        this.zzg = i2;
    }

    public static zzhzp zzb() {
        return new zzhzp(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhzs)) {
            return false;
        }
        zzhzs zzhzsVar = (zzhzs) obj;
        return zzhzsVar.zzb == this.zzb && Objects.equals(zzhzsVar.zzc, this.zzc) && Objects.equals(zzhzsVar.zzd, this.zzd) && Objects.equals(zzhzsVar.zze, this.zze) && Objects.equals(zzhzsVar.zzf, this.zzf) && zzhzsVar.zzg == this.zzg;
    }

    public final int hashCode() {
        return Objects.hash(zzhzs.class, Integer.valueOf(this.zzb), this.zzc, this.zzd, this.zze, this.zzf, Integer.valueOf(this.zzg));
    }

    public final String toString() {
        BigInteger bigInteger = this.zzc;
        zzhzq zzhzqVar = this.zzf;
        zzhzq zzhzqVar2 = this.zze;
        String valueOf = String.valueOf(this.zzd);
        String valueOf2 = String.valueOf(zzhzqVar2);
        String valueOf3 = String.valueOf(zzhzqVar);
        String valueOf4 = String.valueOf(bigInteger);
        int length = valueOf.length();
        int length2 = valueOf2.length();
        int length3 = valueOf3.length();
        int i = this.zzg;
        int length4 = String.valueOf(i).length();
        int length5 = valueOf4.length();
        int i2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 55 + length2 + 17 + length3 + 19 + length4 + 18 + length5 + 6 + String.valueOf(i2).length() + 13);
        AbstractC8323vk.m35210u(sb, "RSA SSA PSS Parameters (variant: ", valueOf, ", signature hashType: ", valueOf2);
        AbstractC8432xM.m35733s(i, ", mgf1 hashType: ", valueOf3, ", saltLengthBytes: ", sb);
        AbstractC8432xM.m35733s(i2, ", publicExponent: ", valueOf4, ", and ", sb);
        sb.append("-bit modulus)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzd != zzhzr.zzd;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final BigInteger zzd() {
        return this.zzc;
    }

    public final zzhzr zze() {
        return this.zzd;
    }

    public final zzhzq zzf() {
        return this.zze;
    }

    public final zzhzq zzg() {
        return this.zzf;
    }

    public final int zzh() {
        return this.zzg;
    }
}
