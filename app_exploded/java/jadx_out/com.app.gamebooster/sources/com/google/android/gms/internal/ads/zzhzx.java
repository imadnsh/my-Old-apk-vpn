package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final /* synthetic */ class zzhzx implements zzhoj {
    static final /* synthetic */ zzhzx zza = new zzhzx();

    private /* synthetic */ zzhzx() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) {
        zzhzs zzhzsVar = (zzhzs) zzhgtVar;
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) zzicx.zze.zzb("RSA");
        keyPairGenerator.initialize(new RSAKeyGenParameterSpec(zzhzsVar.zzc(), new BigInteger(1, zzhzsVar.zzd().toByteArray())));
        KeyPair generateKeyPair = keyPairGenerator.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) generateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) generateKeyPair.getPrivate();
        zzhzv zzhzvVar = new zzhzv(null);
        zzhzvVar.zza(zzhzsVar);
        zzhzvVar.zzb(rSAPublicKey.getModulus());
        zzhzvVar.zzc(num);
        zzhzw zzd = zzhzvVar.zzd();
        zzhzt zzhztVar = new zzhzt(null);
        zzhztVar.zza(zzd);
        zzhztVar.zzb(zzidy.zza(rSAPrivateCrtKey.getPrimeP(), zzhga.zza()), zzidy.zza(rSAPrivateCrtKey.getPrimeQ(), zzhga.zza()));
        zzhztVar.zzc(zzidy.zza(rSAPrivateCrtKey.getPrivateExponent(), zzhga.zza()));
        zzhztVar.zzd(zzidy.zza(rSAPrivateCrtKey.getPrimeExponentP(), zzhga.zza()), zzidy.zza(rSAPrivateCrtKey.getPrimeExponentQ(), zzhga.zza()));
        zzhztVar.zze(zzidy.zza(rSAPrivateCrtKey.getCrtCoefficient(), zzhga.zza()));
        return zzhztVar.zzf();
    }
}
