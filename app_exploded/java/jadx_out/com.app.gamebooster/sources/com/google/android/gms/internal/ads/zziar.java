package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPublicKeySpec;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zziar implements zzhhb {
    static final zzhoe zza;
    static final zzhoe zzb;
    static final zzhoe zzc;
    public static final /* synthetic */ int zzd = 0;
    private static final byte[] zze = new byte[0];
    private static final byte[] zzf = {0};
    private final ECPublicKey zzg;
    private final String zzh;
    private final zzicq zzi;
    private final byte[] zzj;
    private final byte[] zzk;
    private final Provider zzl;

    static {
        zzhod zza2 = zzhoe.zza();
        zza2.zza(zzidg.SHA256, zzhxh.zza);
        zza2.zza(zzidg.SHA384, zzhxh.zzb);
        zza2.zza(zzidg.SHA512, zzhxh.zzc);
        zza = zza2.zzb();
        zzhod zza3 = zzhoe.zza();
        zza3.zza(zzicq.IEEE_P1363, zzhxi.zza);
        zza3.zza(zzicq.DER, zzhxi.zzb);
        zzb = zza3.zzb();
        zzhod zza4 = zzhoe.zza();
        zza4.zza(zzicp.NIST_P256, zzhxg.zza);
        zza4.zza(zzicp.NIST_P384, zzhxg.zzb);
        zza4.zza(zzicp.NIST_P521, zzhxg.zzc);
        zzc = zza4.zzb();
    }

    private zziar(ECPublicKey eCPublicKey, zzidg zzidgVar, zzicq zzicqVar, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzhnn.zza(2)) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        }
        this.zzh = zzidu.zza(zzidgVar);
        this.zzg = eCPublicKey;
        this.zzi = zzicqVar;
        this.zzj = bArr;
        this.zzk = bArr2;
        this.zzl = provider;
    }

    public static zzhhb zzb(zzhxo zzhxoVar, Provider provider) throws GeneralSecurityException {
        return new zziar((ECPublicKey) (provider != null ? KeyFactory.getInstance("EC", provider) : (KeyFactory) zzicx.zzf.zzb("EC")).generatePublic(new ECPublicKeySpec(zzhxoVar.zzd(), zzicr.zzb((zzicp) zzc.zzb(zzhxoVar.zzf().zzd())))), (zzidg) zza.zzb(zzhxoVar.zzf().zze()), (zzicq) zzb.zzb(zzhxoVar.zzf().zzc()), zzhxoVar.zze().zzc(), zzhxoVar.zzf().zzf().equals(zzhxj.zzc) ? zzf : zze, provider);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzc(byte[] r12, byte[] r13) throws java.security.GeneralSecurityException {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zziar.zzc(byte[], byte[]):void");
    }

    @Override // com.google.android.gms.internal.ads.zzhhb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzj;
        int length = bArr3.length;
        if (length == 0) {
            zzc(bArr, bArr2);
        } else {
            if (!zzhqq.zzc(bArr3, bArr)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            zzc(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
    }
}
