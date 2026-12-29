package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzidr implements zzhha {
    private static final byte[] zza = new byte[0];
    private static final byte[] zzb = {0};

    public static zzhha zzb(zzhzu zzhzuVar) throws GeneralSecurityException {
        try {
            return zzibt.zzb(zzhzuVar);
        } catch (NoSuchProviderException unused) {
            RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) ((KeyFactory) zzicx.zzf.zzb("RSA")).generatePrivate(new RSAPrivateCrtKeySpec(zzhzuVar.zze().zzd(), zzhzuVar.zzd().zzd(), zzhzuVar.zzi().zzb(zzhga.zza()), zzhzuVar.zzf().zzb(zzhga.zza()), zzhzuVar.zzh().zzb(zzhga.zza()), zzhzuVar.zzj().zzb(zzhga.zza()), zzhzuVar.zzk().zzb(zzhga.zza()), zzhzuVar.zzl().zzb(zzhga.zza())));
            zzhzs zzd = zzhzuVar.zzd();
            zzhoe zzhoeVar = zzidt.zza;
            return new zzidq(rSAPrivateCrtKey, (zzidg) zzhoeVar.zzb(zzd.zzf()), (zzidg) zzhoeVar.zzb(zzd.zzg()), zzd.zzh(), zzhzuVar.zze().zze().zzc(), zzhzuVar.zzd().zze().equals(zzhzr.zzc) ? zzb : zza, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhha
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
