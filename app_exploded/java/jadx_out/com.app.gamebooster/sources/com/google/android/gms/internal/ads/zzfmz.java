package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfmz {
    public zzfmz() {
        try {
            zzhhl.zza();
        } catch (GeneralSecurityException e) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed to Configure Aead. ".concat(e.toString()));
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "CryptoUtils.registerAead");
        }
    }

    public static final String zza() {
        byte[] bArr;
        try {
            bArr = zzhhi.zzb(zzhgn.zzh(zzhgf.zza(zzhpi.zza().zzc("AES128_GCM"))), zzhga.zza(), zzhhf.zza());
        } catch (GeneralSecurityException e) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed to generate key".concat(e.toString()));
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "CryptoUtils.generateKey");
            bArr = new byte[0];
        }
        return Base64.encodeToString(bArr, 11);
    }

    public static final String zzb(byte[] bArr, byte[] bArr2, String str, zzear zzearVar) {
        zzhgn zzc;
        if (str != null && (zzc = zzc(str)) != null) {
            try {
                byte[] zza = ((zzhfw) zzc.zzi(zzhnp.zza(), zzhfw.class)).zza(bArr, bArr2);
                zzearVar.zzc().put("ds", "1");
                return new String(zza, StandardCharsets.UTF_8);
            } catch (UnsupportedOperationException | GeneralSecurityException e) {
                com.google.android.gms.ads.internal.util.zze.zza("Failed to decrypt ".concat(e.toString()));
                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "CryptoUtils.decrypt");
                zzearVar.zzc().put("dsf", e.toString());
            }
        }
        return null;
    }

    private static final zzhgn zzc(String str) {
        try {
            return zzhhi.zza(Base64.decode(str, 11), zzhga.zza(), zzhhf.zza());
        } catch (GeneralSecurityException e) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed to get keysethandle".concat(e.toString()));
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "CryptoUtils.getHandle");
            return null;
        }
    }
}
