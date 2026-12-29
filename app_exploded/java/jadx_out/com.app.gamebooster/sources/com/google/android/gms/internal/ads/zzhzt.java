package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzhzt {
    private zzhzw zza = null;
    private zzidy zzb = null;
    private zzidy zzc = null;
    private zzidy zzd = null;
    private zzidy zze = null;
    private zzidy zzf = null;
    private zzidy zzg = null;

    private zzhzt() {
    }

    public final zzhzt zza(zzhzw zzhzwVar) {
        this.zza = zzhzwVar;
        return this;
    }

    public final zzhzt zzb(zzidy zzidyVar, zzidy zzidyVar2) {
        this.zzc = zzidyVar;
        this.zzd = zzidyVar2;
        return this;
    }

    public final zzhzt zzc(zzidy zzidyVar) {
        this.zzb = zzidyVar;
        return this;
    }

    public final zzhzt zzd(zzidy zzidyVar, zzidy zzidyVar2) {
        this.zze = zzidyVar;
        this.zzf = zzidyVar2;
        return this;
    }

    public final zzhzt zze(zzidy zzidyVar) {
        this.zzg = zzidyVar;
        return this;
    }

    public final zzhzu zzf() throws GeneralSecurityException {
        zzhzw zzhzwVar = this.zza;
        if (zzhzwVar == null) {
            throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
        }
        if (this.zzc == null || this.zzd == null) {
            throw new GeneralSecurityException("Cannot build without prime factors");
        }
        if (this.zzb == null) {
            throw new GeneralSecurityException("Cannot build without private exponent");
        }
        if (this.zze == null || this.zzf == null) {
            throw new GeneralSecurityException("Cannot build without prime exponents");
        }
        if (this.zzg == null) {
            throw new GeneralSecurityException("Cannot build without CRT coefficient");
        }
        BigInteger zzd = zzhzwVar.zzf().zzd();
        BigInteger zzd2 = this.zza.zzd();
        BigInteger zzb = this.zzc.zzb(zzhga.zza());
        BigInteger zzb2 = this.zzd.zzb(zzhga.zza());
        BigInteger zzb3 = this.zzb.zzb(zzhga.zza());
        BigInteger zzb4 = this.zze.zzb(zzhga.zza());
        BigInteger zzb5 = this.zzf.zzb(zzhga.zza());
        BigInteger zzb6 = this.zzg.zzb(zzhga.zza());
        if (!zzb.isProbablePrime(10)) {
            throw new GeneralSecurityException("p is not a prime");
        }
        if (!zzb2.isProbablePrime(10)) {
            throw new GeneralSecurityException("q is not a prime");
        }
        if (!zzb.multiply(zzb2).equals(zzd2)) {
            throw new GeneralSecurityException("Prime p times prime q is not equal to the public key's modulus");
        }
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger subtract = zzb.subtract(bigInteger);
        BigInteger subtract2 = zzb2.subtract(bigInteger);
        if (!zzd.multiply(zzb3).mod(subtract.divide(subtract.gcd(subtract2)).multiply(subtract2)).equals(bigInteger)) {
            throw new GeneralSecurityException("D is invalid.");
        }
        if (!zzd.multiply(zzb4).mod(subtract).equals(bigInteger)) {
            throw new GeneralSecurityException("dP is invalid.");
        }
        if (!zzd.multiply(zzb5).mod(subtract2).equals(bigInteger)) {
            throw new GeneralSecurityException("dQ is invalid.");
        }
        if (zzb2.multiply(zzb6).mod(zzb).equals(bigInteger)) {
            return new zzhzu(this.zza, this.zzc, this.zzd, this.zzb, this.zze, this.zzf, this.zzg, null);
        }
        throw new GeneralSecurityException("qInv is invalid.");
    }

    public /* synthetic */ zzhzt(byte[] bArr) {
    }
}
