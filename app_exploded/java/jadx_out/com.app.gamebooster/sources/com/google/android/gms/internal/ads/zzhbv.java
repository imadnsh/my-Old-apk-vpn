package com.google.android.gms.internal.ads;

import com.ironsource.C3597R5;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
class zzhbv extends zzhbw {
    private volatile zzhbw zza;
    final zzhbr zzb;
    final Character zzc;

    public zzhbv(zzhbr zzhbrVar, Character ch) {
        this.zzb = zzhbrVar;
        boolean z = true;
        if (ch != null && zzhbrVar.zze(C3597R5.f29677U)) {
            z = false;
        }
        zzgvz.zzf(z, "Padding character %s was already in alphabet", ch);
        this.zzc = ch;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzhbv) {
            zzhbv zzhbvVar = (zzhbv) obj;
            if (this.zzb.equals(zzhbvVar.zzb) && Objects.equals(this.zzc, zzhbvVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Character ch = this.zzc;
        return Objects.hashCode(ch) ^ this.zzb.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        zzhbr zzhbrVar = this.zzb;
        sb.append(zzhbrVar);
        if (8 % zzhbrVar.zzb != 0) {
            Character ch = this.zzc;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public void zza(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        zzgvz.zzn(0, i2, bArr.length);
        while (i3 < i2) {
            int i4 = this.zzb.zzd;
            zze(appendable, bArr, i3, Math.min(i4, i2 - i3));
            i3 += i4;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public int zzb(byte[] bArr, CharSequence charSequence) throws zzhbu {
        int i;
        CharSequence zzg = zzg(charSequence);
        int length = zzg.length();
        zzhbr zzhbrVar = this.zzb;
        if (!zzhbrVar.zzb(length)) {
            int length2 = zzg.length();
            throw new zzhbu(AbstractC13186t92.m34591i(length2, "Invalid input length ", new StringBuilder(String.valueOf(length2).length() + 21)));
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < zzg.length()) {
            long j = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = zzhbrVar.zzc;
                if (i4 >= i) {
                    break;
                }
                j <<= zzhbrVar.zzb;
                if (i2 + i4 < zzg.length()) {
                    j |= zzhbrVar.zzc(zzg.charAt(i5 + i2));
                    i5++;
                }
                i4++;
            }
            int i6 = zzhbrVar.zzd;
            int i7 = i5 * zzhbrVar.zzb;
            int i8 = (i6 - 1) * 8;
            while (i8 >= (i6 * 8) - i7) {
                bArr[i3] = (byte) ((j >>> i8) & 255);
                i8 -= 8;
                i3++;
            }
            i2 += i;
        }
        return i3;
    }

    public zzhbw zzc(zzhbr zzhbrVar, Character ch) {
        return new zzhbv(zzhbrVar, ch);
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public final int zzd(int i) {
        zzhbr zzhbrVar = this.zzb;
        return zzhbrVar.zzc * zzhcj.zzb(i, zzhbrVar.zzd, RoundingMode.CEILING);
    }

    public final void zze(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        zzgvz.zzn(i, i + i2, bArr.length);
        zzhbr zzhbrVar = this.zzb;
        int i3 = zzhbrVar.zzd;
        int i4 = 0;
        zzgvz.zza(i2 <= i3);
        long j = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            j = (j | (bArr[i + i5] & 255)) << 8;
        }
        int i6 = (i2 + 1) * 8;
        int i7 = zzhbrVar.zzb;
        while (i4 < i2 * 8) {
            appendable.append(zzhbrVar.zza(zzhbrVar.zza & ((int) (j >>> ((i6 - i7) - i4)))));
            i4 += i7;
        }
        if (this.zzc != null) {
            while (i4 < i3 * 8) {
                appendable.append(C3597R5.f29677U);
                i4 += i7;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public final int zzf(int i) {
        return (int) (((this.zzb.zzb * i) + 7) / 8);
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public final CharSequence zzg(CharSequence charSequence) {
        charSequence.getClass();
        if (this.zzc == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public final zzhbw zzh() {
        return this.zzc == null ? this : zzc(this.zzb, null);
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public final zzhbw zzi() {
        zzhbw zzhbwVar = this.zza;
        if (zzhbwVar == null) {
            zzhbr zzhbrVar = this.zzb;
            zzhbr zzd = zzhbrVar.zzd();
            zzhbwVar = zzd == zzhbrVar ? this : zzc(zzd, this.zzc);
            this.zza = zzhbwVar;
        }
        return zzhbwVar;
    }

    public zzhbv(String str, String str2, Character ch) {
        this(new zzhbr(str, str2.toCharArray()), ch);
    }
}
