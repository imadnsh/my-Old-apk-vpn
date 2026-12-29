package com.google.android.gms.internal.ads;

import com.ironsource.C3597R5;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class zzhbw {
    private static final zzhbw zza;
    private static final zzhbw zzb;
    private static final zzhbw zzc;

    static {
        Character valueOf = Character.valueOf(C3597R5.f29677U);
        zza = new zzhbt("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", valueOf);
        zzb = new zzhbt("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", valueOf);
        new zzhbv("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", valueOf);
        new zzhbv("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", valueOf);
        zzc = new zzhbs("base16()", "0123456789ABCDEF");
    }

    public static zzhbw zzl() {
        return zza;
    }

    public static zzhbw zzm() {
        return zzb;
    }

    public static zzhbw zzn() {
        return zzc;
    }

    public abstract void zza(Appendable appendable, byte[] bArr, int i, int i2) throws IOException;

    public abstract int zzb(byte[] bArr, CharSequence charSequence) throws zzhbu;

    public abstract int zzd(int i);

    public abstract int zzf(int i);

    public CharSequence zzg(CharSequence charSequence) {
        throw null;
    }

    public abstract zzhbw zzh();

    public abstract zzhbw zzi();

    public final String zzj(byte[] bArr, int i, int i2) {
        zzgvz.zzn(0, i2, bArr.length);
        StringBuilder sb = new StringBuilder(zzd(i2));
        try {
            zza(sb, bArr, 0, i2);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final byte[] zzk(CharSequence charSequence) {
        try {
            CharSequence zzg = zzg(charSequence);
            int zzf = zzf(zzg.length());
            byte[] bArr = new byte[zzf];
            int zzb2 = zzb(bArr, zzg);
            if (zzb2 == zzf) {
                return bArr;
            }
            byte[] bArr2 = new byte[zzb2];
            System.arraycopy(bArr, 0, bArr2, 0, zzb2);
            return bArr2;
        } catch (zzhbu e) {
            throw new IllegalArgumentException(e);
        }
    }
}
