package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzidt implements zzhhb {
    static final zzhoe zza;
    private static final byte[] zzb;
    private static final byte[] zzc;

    static {
        zzhod zza2 = zzhoe.zza();
        zza2.zza(zzidg.SHA256, zzhzq.zza);
        zza2.zza(zzidg.SHA384, zzhzq.zzb);
        zza2.zza(zzidg.SHA512, zzhzq.zzc);
        zza = zza2.zzb();
        zzb = new byte[0];
        zzc = new byte[]{0};
    }

    public static zzhhb zzb(zzhzw zzhzwVar) throws GeneralSecurityException {
        try {
            return zzibu.zze(zzhzwVar);
        } catch (NoSuchProviderException unused) {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) ((KeyFactory) zzicx.zzf.zzb("RSA")).generatePublic(new RSAPublicKeySpec(zzhzwVar.zzd(), zzhzwVar.zzf().zzd()));
            zzhzs zzf = zzhzwVar.zzf();
            zzhoe zzhoeVar = zza;
            return new zzids(rSAPublicKey, (zzidg) zzhoeVar.zzb(zzf.zzf()), (zzidg) zzhoeVar.zzb(zzf.zzg()), zzf.zzh(), zzhzwVar.zze().zzc(), zzhzwVar.zzf().zze().equals(zzhzr.zzc) ? zzc : zzb, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhhb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }
}
