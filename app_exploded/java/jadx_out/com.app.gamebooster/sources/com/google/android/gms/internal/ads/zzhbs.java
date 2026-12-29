package com.google.android.gms.internal.ads;

import java.io.IOException;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhbs extends zzhbv {
    final char[] zza;

    private zzhbs(zzhbr zzhbrVar) {
        super(zzhbrVar, null);
        this.zza = new char[512];
        zzgvz.zza(zzhbrVar.zzf().length == 16);
        for (int i = 0; i < 256; i++) {
            this.zza[i] = zzhbrVar.zza(i >>> 4);
            this.zza[i | 256] = zzhbrVar.zza(i & 15);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbv, com.google.android.gms.internal.ads.zzhbw
    public final void zza(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        zzgvz.zzn(0, i2, bArr.length);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = bArr[i3] & 255;
            char[] cArr = this.zza;
            appendable.append(cArr[i4]);
            appendable.append(cArr[i4 | 256]);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbv, com.google.android.gms.internal.ads.zzhbw
    public final int zzb(byte[] bArr, CharSequence charSequence) throws zzhbu {
        if (charSequence.length() % 2 == 1) {
            int length = charSequence.length();
            throw new zzhbu(AbstractC13186t92.m34591i(length, "Invalid input length ", new StringBuilder(String.valueOf(length).length() + 21)));
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            zzhbr zzhbrVar = this.zzb;
            bArr[i2] = (byte) (zzhbrVar.zzc(charSequence.charAt(i + 1)) | (zzhbrVar.zzc(charSequence.charAt(i)) << 4));
            i += 2;
            i2++;
        }
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzhbv
    public final zzhbw zzc(zzhbr zzhbrVar, Character ch) {
        return new zzhbs(zzhbrVar);
    }

    public zzhbs(String str, String str2) {
        this(new zzhbr("base16()", "0123456789ABCDEF".toCharArray()));
    }
}
