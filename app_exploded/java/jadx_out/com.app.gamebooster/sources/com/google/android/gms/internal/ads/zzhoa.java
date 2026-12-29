package com.google.android.gms.internal.ads;

import java.lang.reflect.Array;
import java.math.BigInteger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzhoa {
    static final long[] zza;
    static final long[] zzb;
    static final long[] zzc;
    static final zzhnt[][] zzd;
    static final zzhnt[] zze;
    private static final BigInteger zzf;
    private static final BigInteger zzg;
    private static final BigInteger zzh;
    private static final BigInteger zzi;

    static {
        BigInteger subtract = BigInteger.valueOf(2L).pow(255).subtract(BigInteger.valueOf(19L));
        zzf = subtract;
        BigInteger mod = BigInteger.valueOf(-121665L).multiply(BigInteger.valueOf(121666L).modInverse(subtract)).mod(subtract);
        zzg = mod;
        BigInteger mod2 = BigInteger.valueOf(2L).multiply(mod).mod(subtract);
        zzh = mod2;
        BigInteger valueOf = BigInteger.valueOf(2L);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger modPow = valueOf.modPow(subtract.subtract(bigInteger).divide(BigInteger.valueOf(4L)), subtract);
        zzi = modPow;
        zzhnz zzhnzVar = new zzhnz(null);
        zzhnzVar.zzd(BigInteger.valueOf(4L).multiply(BigInteger.valueOf(5L).modInverse(subtract)).mod(subtract));
        BigInteger zzc2 = zzhnzVar.zzc();
        BigInteger multiply = zzc2.pow(2).subtract(bigInteger).multiply(mod.multiply(zzc2.pow(2)).add(bigInteger).modInverse(subtract));
        BigInteger modPow2 = multiply.modPow(subtract.add(BigInteger.valueOf(3L)).divide(BigInteger.valueOf(8L)), subtract);
        if (!modPow2.pow(2).subtract(multiply).mod(subtract).equals(BigInteger.ZERO)) {
            modPow2 = modPow2.multiply(modPow).mod(subtract);
        }
        if (modPow2.testBit(0)) {
            modPow2 = subtract.subtract(modPow2);
        }
        zzhnzVar.zzb(modPow2);
        zza = zzhof.zzg(zzb(mod));
        zzb = zzhof.zzg(zzb(mod2));
        zzc = zzhof.zzg(zzb(modPow));
        zzd = (zzhnt[][]) Array.newInstance((Class<?>) zzhnt.class, 32, 8);
        zzhnz zzhnzVar2 = zzhnzVar;
        for (int i = 0; i < 32; i++) {
            zzhnz zzhnzVar3 = zzhnzVar2;
            for (int i2 = 0; i2 < 8; i2++) {
                zzd[i][i2] = zzc(zzhnzVar3);
                zzhnzVar3 = zza(zzhnzVar3, zzhnzVar2);
            }
            for (int i3 = 0; i3 < 8; i3++) {
                zzhnzVar2 = zza(zzhnzVar2, zzhnzVar2);
            }
        }
        zzhnz zza2 = zza(zzhnzVar, zzhnzVar);
        zze = new zzhnt[8];
        for (int i4 = 0; i4 < 8; i4++) {
            zze[i4] = zzc(zzhnzVar);
            zzhnzVar = zza(zzhnzVar, zza2);
        }
    }

    private static zzhnz zza(zzhnz zzhnzVar, zzhnz zzhnzVar2) {
        zzhnz zzhnzVar3 = new zzhnz(null);
        BigInteger multiply = zzg.multiply(zzhnzVar.zza().multiply(zzhnzVar2.zza()).multiply(zzhnzVar.zzc()).multiply(zzhnzVar2.zzc()));
        BigInteger bigInteger = zzf;
        BigInteger mod = multiply.mod(bigInteger);
        BigInteger add = zzhnzVar.zza().multiply(zzhnzVar2.zzc()).add(zzhnzVar2.zza().multiply(zzhnzVar.zzc()));
        BigInteger bigInteger2 = BigInteger.ONE;
        zzhnzVar3.zzb(add.multiply(bigInteger2.add(mod).modInverse(bigInteger)).mod(bigInteger));
        zzhnzVar3.zzd(zzhnzVar.zzc().multiply(zzhnzVar2.zzc()).add(zzhnzVar.zza().multiply(zzhnzVar2.zza())).multiply(bigInteger2.subtract(mod).modInverse(bigInteger)).mod(bigInteger));
        return zzhnzVar3;
    }

    private static byte[] zzb(BigInteger bigInteger) {
        byte[] bArr = new byte[32];
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        System.arraycopy(byteArray, 0, bArr, 32 - length, length);
        for (int i = 0; i < 16; i++) {
            byte b = bArr[i];
            int i2 = 31 - i;
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }
        return bArr;
    }

    private static zzhnt zzc(zzhnz zzhnzVar) {
        BigInteger add = zzhnzVar.zzc().add(zzhnzVar.zza());
        BigInteger bigInteger = zzf;
        return new zzhnt(zzhof.zzg(zzb(add.mod(bigInteger))), zzhof.zzg(zzb(zzhnzVar.zzc().subtract(zzhnzVar.zza()).mod(bigInteger))), zzhof.zzg(zzb(zzh.multiply(zzhnzVar.zza()).multiply(zzhnzVar.zzc()).mod(bigInteger))));
    }
}
