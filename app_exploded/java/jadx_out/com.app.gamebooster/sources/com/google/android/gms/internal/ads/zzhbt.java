package com.google.android.gms.internal.ads;

import java.io.IOException;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhbt extends zzhbv {
    private zzhbt(zzhbr zzhbrVar, Character ch) {
        super(zzhbrVar, ch);
        zzgvz.zza(zzhbrVar.zzf().length == 64);
    }

    @Override // com.google.android.gms.internal.ads.zzhbv, com.google.android.gms.internal.ads.zzhbw
    public final void zza(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        zzgvz.zzn(0, i2, bArr.length);
        for (int i4 = i2; i4 >= 3; i4 -= 3) {
            int i5 = bArr[i3] & 255;
            int i6 = bArr[i3 + 1] & 255;
            int i7 = bArr[i3 + 2] & 255;
            zzhbr zzhbrVar = this.zzb;
            int i8 = (i6 << 8) | (i5 << 16) | i7;
            appendable.append(zzhbrVar.zza(i8 >>> 18));
            appendable.append(zzhbrVar.zza((i8 >>> 12) & 63));
            appendable.append(zzhbrVar.zza((i8 >>> 6) & 63));
            appendable.append(zzhbrVar.zza(i8 & 63));
            i3 += 3;
        }
        if (i3 < i2) {
            zze(appendable, bArr, i3, i2 - i3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbv, com.google.android.gms.internal.ads.zzhbw
    public final int zzb(byte[] bArr, CharSequence charSequence) throws zzhbu {
        CharSequence zzg = zzg(charSequence);
        int length = zzg.length();
        zzhbr zzhbrVar = this.zzb;
        if (!zzhbrVar.zzb(length)) {
            int length2 = zzg.length();
            throw new zzhbu(AbstractC13186t92.m34591i(length2, "Invalid input length ", new StringBuilder(String.valueOf(length2).length() + 21)));
        }
        int i = 0;
        int i2 = 0;
        while (i < zzg.length()) {
            int i3 = i2 + 1;
            int zzc = (zzhbrVar.zzc(zzg.charAt(i + 1)) << 12) | (zzhbrVar.zzc(zzg.charAt(i)) << 18);
            bArr[i2] = (byte) (zzc >>> 16);
            int i4 = i + 2;
            if (i4 < zzg.length()) {
                int i5 = i + 3;
                int zzc2 = zzc | (zzhbrVar.zzc(zzg.charAt(i4)) << 6);
                int i6 = i2 + 2;
                bArr[i3] = (byte) ((zzc2 >>> 8) & 255);
                if (i5 < zzg.length()) {
                    i += 4;
                    i2 += 3;
                    bArr[i6] = (byte) ((zzc2 | zzhbrVar.zzc(zzg.charAt(i5))) & 255);
                } else {
                    i2 = i6;
                    i = i5;
                }
            } else {
                i = i4;
                i2 = i3;
            }
        }
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzhbv
    public final zzhbw zzc(zzhbr zzhbrVar, Character ch) {
        return new zzhbt(zzhbrVar, ch);
    }

    public zzhbt(String str, String str2, Character ch) {
        this(new zzhbr(str, str2.toCharArray()), ch);
    }
}
