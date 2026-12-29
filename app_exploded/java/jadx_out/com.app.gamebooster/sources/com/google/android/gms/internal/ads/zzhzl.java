package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final /* synthetic */ class zzhzl implements zzhoj {
    static final /* synthetic */ zzhzl zza = new zzhzl();

    private /* synthetic */ zzhzl() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) {
        zzhzg zzhzgVar = (zzhzg) zzhgtVar;
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) zzicx.zze.zzb("RSA");
        keyPairGenerator.initialize(new RSAKeyGenParameterSpec(zzhzgVar.zzc(), new BigInteger(1, zzhzgVar.zzd().toByteArray())));
        KeyPair generateKeyPair = keyPairGenerator.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) generateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) generateKeyPair.getPrivate();
        zzhzj zzhzjVar = new zzhzj(null);
        zzhzjVar.zza(zzhzgVar);
        zzhzjVar.zzb(rSAPublicKey.getModulus());
        zzhzjVar.zzc(num);
        zzhzk zzd = zzhzjVar.zzd();
        zzhzh zzhzhVar = new zzhzh(null);
        zzhzhVar.zza(zzd);
        zzhzhVar.zzb(zzidy.zza(rSAPrivateCrtKey.getPrimeP(), zzhga.zza()), zzidy.zza(rSAPrivateCrtKey.getPrimeQ(), zzhga.zza()));
        zzhzhVar.zzc(zzidy.zza(rSAPrivateCrtKey.getPrivateExponent(), zzhga.zza()));
        zzhzhVar.zzd(zzidy.zza(rSAPrivateCrtKey.getPrimeExponentP(), zzhga.zza()), zzidy.zza(rSAPrivateCrtKey.getPrimeExponentQ(), zzhga.zza()));
        zzhzhVar.zze(zzidy.zza(rSAPrivateCrtKey.getCrtCoefficient(), zzhga.zza()));
        return zzhzhVar.zzf();
    }
}
