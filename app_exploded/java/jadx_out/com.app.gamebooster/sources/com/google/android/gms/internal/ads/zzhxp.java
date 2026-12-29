package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final /* synthetic */ class zzhxp implements zzhoj {
    static final /* synthetic */ zzhxp zza = new zzhxp();

    private /* synthetic */ zzhxp() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) {
        zzhxk zzhxkVar = (zzhxk) zzhgtVar;
        if (zzhno.zza() && !zzhno.zzb()) {
            throw new GeneralSecurityException("Cannot create EcdsaPrivateKey in FIPS mode without FIPS module");
        }
        ECParameterSpec zza2 = zzhxkVar.zzd().zza();
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) zzicx.zze.zzb("EC");
        keyPairGenerator.initialize(zza2);
        KeyPair generateKeyPair = keyPairGenerator.generateKeyPair();
        ECPublicKey eCPublicKey = (ECPublicKey) generateKeyPair.getPublic();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) generateKeyPair.getPrivate();
        zzhxn zzhxnVar = new zzhxn(null);
        zzhxnVar.zza(zzhxkVar);
        zzhxnVar.zzc(num);
        zzhxnVar.zzb(eCPublicKey.getW());
        zzhxo zzd = zzhxnVar.zzd();
        zzhxl zzhxlVar = new zzhxl(null);
        zzhxlVar.zza(zzd);
        zzhxlVar.zzb(zzidy.zza(eCPrivateKey.getS(), zzhga.zza()));
        return zzhxlVar.zzc();
    }
}
