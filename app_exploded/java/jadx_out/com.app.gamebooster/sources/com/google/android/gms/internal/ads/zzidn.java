package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzidn implements zzhgs {
    private static final byte[] zza = {0};
    private final zzhsw zzb;
    private final int zzc;
    private final byte[] zzd;
    private final byte[] zze;

    private zzidn(zzhqs zzhqsVar) throws GeneralSecurityException {
        this.zzb = zzidk.zzb(zzhsu.zzc(zzhsv.zzb(zzhqsVar.zzf().zzc()), zzhqsVar.zzd()));
        this.zzc = zzhqsVar.zzf().zzd();
        this.zzd = zzhqsVar.zze().zzc();
        if (zzhqsVar.zzf().zzf().equals(zzhqy.zzc)) {
            this.zze = Arrays.copyOf(zza, 1);
        } else {
            this.zze = new byte[0];
        }
    }

    public static zzhgs zza(zzhqs zzhqsVar) throws GeneralSecurityException {
        return new zzidn(zzhqsVar);
    }

    public static zzhgs zzb(zzhrd zzhrdVar) throws GeneralSecurityException {
        return new zzidn(zzhrdVar);
    }

    public final byte[] zzc(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = this.zze;
        return bArr2.length > 0 ? zzicj.zza(this.zzd, this.zzb.zza(zzicj.zza(bArr, bArr2), this.zzc)) : zzicj.zza(this.zzd, this.zzb.zza(bArr, this.zzc));
    }

    private zzidn(zzhrd zzhrdVar) throws GeneralSecurityException {
        String valueOf = String.valueOf(zzhrdVar.zzf().zzg());
        this.zzb = new zzidm("HMAC".concat(valueOf), new SecretKeySpec(zzhrdVar.zzd().zzc(zzhga.zza()), "HMAC"));
        this.zzc = zzhrdVar.zzf().zzd();
        this.zzd = zzhrdVar.zze().zzc();
        if (zzhrdVar.zzf().zzf().equals(zzhrl.zzc)) {
            this.zze = Arrays.copyOf(zza, 1);
        } else {
            this.zze = new byte[0];
        }
    }

    public zzidn(zzhsw zzhswVar, int i) throws GeneralSecurityException {
        this.zzb = zzhswVar;
        this.zzc = i;
        this.zzd = new byte[0];
        this.zze = new byte[0];
        zzhswVar.zza(new byte[0], i);
    }
}
