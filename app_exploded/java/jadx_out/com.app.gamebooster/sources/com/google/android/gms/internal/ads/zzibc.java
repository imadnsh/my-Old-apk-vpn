package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzibc implements zzhhb {
    private final zzhhb zza;
    private final byte[] zzb;
    private final byte[] zzc;

    private zzibc(zzhhb zzhhbVar, byte[] bArr, byte[] bArr2) {
        this.zza = zzhhbVar;
        this.zzb = bArr;
        this.zzc = bArr2;
    }

    public static zzhhb zzb(zzhou zzhouVar) throws GeneralSecurityException {
        zzhgx zzc = zzhouVar.zzc(zzhga.zza());
        return new zzibc((zzhhb) zzhok.zza().zzc(zzc.zzb(), zzhhb.class).zza(zzc.zzc()), zzc(zzc), zzd(zzc));
    }

    public static byte[] zzc(zzhgx zzhgxVar) throws GeneralSecurityException {
        return zzhqi.zza(zzhgxVar.zze(), zzhgxVar.zzf()).zzc();
    }

    public static byte[] zzd(zzhgx zzhgxVar) {
        return zzhgxVar.zze().equals(zzhgw.zzc) ? new byte[]{0} : new byte[0];
    }

    @Override // com.google.android.gms.internal.ads.zzhhb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        int length = bArr3.length;
        if (length == 0 && this.zzc.length == 0) {
            this.zza.zza(bArr, bArr2);
            return;
        }
        if (!zzhqq.zzc(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        byte[] bArr4 = this.zzc;
        if (bArr4.length != 0) {
            bArr2 = zzicj.zza(bArr2, bArr4);
        }
        this.zza.zza(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
    }
}
