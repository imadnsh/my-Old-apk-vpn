package com.google.android.gms.internal.ads;

import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC13186t92;
import p000.AbstractC9327Mm1;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzey {
    public static final /* synthetic */ int zza = 0;
    private static final char[] zzb = {'\r', '\n'};
    private static final char[] zzc = {'\n'};
    private static final zzgzl zzd = zzgzl.zzm(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);
    private static final AtomicReference zze = new AtomicReference();
    private byte[] zzf;
    private int zzg;
    private int zzh;

    public zzey(byte[] bArr, int i) {
        this.zzf = bArr;
        this.zzh = i;
    }

    private final char zzS(ByteOrder byteOrder, int i) {
        byte b;
        byte b2;
        zzW(2, zzeu.zza);
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.zzf;
            int i2 = this.zzg + i;
            b = bArr[i2];
            b2 = bArr[i2 + 1];
        } else {
            byte[] bArr2 = this.zzf;
            int i3 = this.zzg + i;
            b = bArr2[i3 + 1];
            b2 = bArr2[i3];
        }
        return (char) ((b2 & 255) | (b << 8));
    }

    private final char zzT(Charset charset, char[] cArr) {
        int zzU;
        if (zzd() >= zzV(charset) && (zzU = zzU(charset)) != 0) {
            if (!Character.isSupplementaryCodePoint(r0)) {
                long j = r0;
                char c = (char) j;
                zzgvz.zze(((long) c) == j, "Out of range: %s", j);
                for (char c2 : cArr) {
                    if (c2 == c) {
                        this.zzg = zzhcr.zza(zzU & 255) + this.zzg;
                        return c;
                    }
                }
            }
        }
        return (char) 0;
    }

    private final int zzU(Charset charset) {
        int i;
        int i2;
        int unsignedInt;
        zzgvz.zzf(zzd.contains(charset), "Unsupported charset: %s", charset);
        if (zzd() < zzV(charset)) {
            int i3 = this.zzg;
            int i4 = this.zzh;
            throw new IndexOutOfBoundsException(AbstractC9327Mm1.m4804k(i3, i4, "position=", ", limit=", new StringBuilder(String.valueOf(i3).length() + 17 + String.valueOf(i4).length())));
        }
        int i5 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b = this.zzf[this.zzg];
            if ((b & 128) == 0) {
                i = Byte.toUnsignedInt(b);
                return (i << 8) | i5;
            }
            return 0;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            byte b2 = this.zzf[this.zzg];
            if ((b2 & 128) == 0) {
                i2 = 1;
            } else if ((b2 & 224) == 192 && zzd() >= 2 && zzX(this.zzf[this.zzg + 1])) {
                i2 = 2;
            } else {
                if ((this.zzf[this.zzg] & 240) == 224 && zzd() >= 3) {
                    byte[] bArr = this.zzf;
                    int i6 = this.zzg;
                    if (zzX(bArr[i6 + 1]) && zzX(bArr[i6 + 2])) {
                        i2 = 3;
                    }
                }
                if ((this.zzf[this.zzg] & 248) == 240 && zzd() >= 4) {
                    byte[] bArr2 = this.zzf;
                    int i7 = this.zzg;
                    if (zzX(bArr2[i7 + 1]) && zzX(bArr2[i7 + 2]) && zzX(bArr2[i7 + 3])) {
                        i2 = 4;
                    }
                }
                i2 = 0;
            }
            if (i2 == 1) {
                unsignedInt = Byte.toUnsignedInt(this.zzf[this.zzg]);
            } else if (i2 == 2) {
                byte[] bArr3 = this.zzf;
                int i8 = this.zzg;
                unsignedInt = zzY(0, 0, bArr3[i8], bArr3[i8 + 1]);
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        byte[] bArr4 = this.zzf;
                        int i9 = this.zzg;
                        unsignedInt = zzY(bArr4[i9], bArr4[i9 + 1], bArr4[i9 + 2], bArr4[i9 + 3]);
                    }
                    return 0;
                }
                byte[] bArr5 = this.zzf;
                int i10 = this.zzg;
                unsignedInt = zzY(0, bArr5[i10] & 15, bArr5[i10 + 1], bArr5[i10 + 2]);
            }
            i5 = i2;
            i = unsignedInt;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char zzS = zzS(byteOrder, 0);
            if (!Character.isHighSurrogate(zzS) || zzd() < 4) {
                i = zzS;
                i5 = 2;
            } else {
                i = Character.toCodePoint(zzS, zzS(byteOrder, 2));
                i5 = 4;
            }
        }
        return (i << 8) | i5;
    }

    private static int zzV(Charset charset) {
        zzgvz.zzf(zzd.contains(charset), "Unsupported charset: %s", charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    private final void zzW(int i, zzgvq zzgvqVar) {
        Boolean bool = (Boolean) zze.get();
        if (!(bool != null ? bool.booleanValue() : zzev.zza) || zzd() >= i) {
            return;
        }
        int zzd2 = zzd();
        throw ((RuntimeException) zzgvqVar.apply(AbstractC9327Mm1.m4804k(i, zzd2, "bytesNeeded= ", ", bytesLeft=", new StringBuilder(String.valueOf(i).length() + 25 + String.valueOf(zzd2).length()))));
    }

    private static boolean zzX(byte b) {
        return (b & 192) == 128;
    }

    private static int zzY(int i, int i2, int i3, int i4) {
        return ((zzhcv.zza(((i & 7) << 2) | ((i2 & 48) >> 4)) & 255) << 16) | ((zzhcv.zza(((i2 & 15) << 4) | ((i3 & 60) >> 2)) & 255) << 8) | (zzhcv.zza(((i3 & 3) << 6) | (i4 & 63)) & 255);
    }

    public final long zzA() {
        zzW(4, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        int i2 = i + 1;
        this.zzg = i2;
        long j = bArr[i];
        int i3 = i + 2;
        this.zzg = i3;
        long j2 = bArr[i2];
        this.zzg = i + 3;
        long j3 = bArr[i3];
        this.zzg = i + 4;
        return ((bArr[r3] & 255) << 24) | (255 & j) | ((j2 & 255) << 8) | ((j3 & 255) << 16);
    }

    public final int zzB() {
        zzW(4, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        int i2 = i + 1;
        this.zzg = i2;
        int i3 = bArr[i] & 255;
        int i4 = i + 2;
        this.zzg = i4;
        int i5 = bArr[i2] & 255;
        int i6 = i + 3;
        this.zzg = i6;
        int i7 = bArr[i4] & 255;
        this.zzg = i + 4;
        return (bArr[i6] & 255) | (i3 << 24) | (i5 << 16) | (i7 << 8);
    }

    public final int zzC() {
        zzW(4, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        int i2 = i + 1;
        this.zzg = i2;
        int i3 = bArr[i] & 255;
        int i4 = i + 2;
        this.zzg = i4;
        int i5 = bArr[i2] & 255;
        int i6 = i + 3;
        this.zzg = i6;
        int i7 = bArr[i4] & 255;
        this.zzg = i + 4;
        return ((bArr[i6] & 255) << 24) | (i5 << 8) | i3 | (i7 << 16);
    }

    public final long zzD() {
        zzW(8, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        int i2 = i + 1;
        this.zzg = i2;
        long j = bArr[i];
        int i3 = i + 2;
        this.zzg = i3;
        long j2 = bArr[i2];
        int i4 = i + 3;
        this.zzg = i4;
        long j3 = bArr[i3];
        int i5 = i + 4;
        this.zzg = i5;
        long j4 = bArr[i4];
        int i6 = i + 5;
        this.zzg = i6;
        long j5 = bArr[i5];
        int i7 = i + 6;
        this.zzg = i7;
        long j6 = bArr[i6];
        int i8 = i + 7;
        this.zzg = i8;
        long j7 = bArr[i7];
        this.zzg = i + 8;
        return ((j7 & 255) << 8) | ((j & 255) << 56) | ((j2 & 255) << 48) | ((j3 & 255) << 40) | ((j4 & 255) << 32) | ((j5 & 255) << 24) | ((j6 & 255) << 16) | (bArr[i8] & 255);
    }

    public final long zzE() {
        zzW(8, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        int i2 = i + 1;
        this.zzg = i2;
        long j = bArr[i];
        int i3 = i + 2;
        this.zzg = i3;
        long j2 = bArr[i2];
        int i4 = i + 3;
        this.zzg = i4;
        long j3 = bArr[i3];
        int i5 = i + 4;
        this.zzg = i5;
        long j4 = bArr[i4];
        int i6 = i + 5;
        this.zzg = i6;
        long j5 = bArr[i5];
        int i7 = i + 6;
        this.zzg = i7;
        long j6 = bArr[i6];
        int i8 = i + 7;
        this.zzg = i8;
        long j7 = bArr[i7];
        this.zzg = i + 8;
        return ((j7 & 255) << 48) | (j & 255) | ((j2 & 255) << 8) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((j6 & 255) << 40) | ((bArr[i8] & 255) << 56);
    }

    public final int zzF() {
        zzW(4, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        int i2 = i + 1;
        this.zzg = i2;
        int i3 = bArr[i] & 255;
        this.zzg = i + 2;
        int i4 = bArr[i2] & 255;
        this.zzg = i + 4;
        return i4 | (i3 << 8);
    }

    public final int zzG() {
        return (zzs() << 21) | (zzs() << 14) | (zzs() << 7) | zzs();
    }

    public final int zzH() {
        int zzB = zzB();
        if (zzB >= 0) {
            return zzB;
        }
        throw new IllegalStateException(AbstractC13186t92.m34591i(zzB, "Top bit not zero: ", new StringBuilder(String.valueOf(zzB).length() + 18)));
    }

    public final int zzI() {
        int zzC = zzC();
        if (zzC >= 0) {
            return zzC;
        }
        throw new IllegalStateException(AbstractC13186t92.m34591i(zzC, "Top bit not zero: ", new StringBuilder(String.valueOf(zzC).length() + 18)));
    }

    public final long zzJ() {
        long zzD = zzD();
        if (zzD >= 0) {
            return zzD;
        }
        throw new IllegalStateException(MA2.m4661j(zzD, "Top bit not zero: ", new StringBuilder(String.valueOf(zzD).length() + 18)));
    }

    public final String zzK(int i, Charset charset) {
        zzW(i, zzex.zza);
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        String str = new String(bArr, i2, i, charset);
        this.zzg = i2 + i;
        return str;
    }

    public final String zzL(int i) {
        zzW(i, zzew.zza);
        if (i == 0) {
            return "";
        }
        int i2 = this.zzg;
        int i3 = (i2 + i) - 1;
        String zzk = zzfq.zzk(this.zzf, i2, (i3 >= this.zzh || this.zzf[i3] != 0) ? i : i - 1);
        this.zzg += i;
        return zzk;
    }

    public final String zzM(char c) {
        if (zzd() == 0) {
            return null;
        }
        int i = this.zzg;
        while (i < this.zzh && this.zzf[i] != 0) {
            i++;
        }
        byte[] bArr = this.zzf;
        int i2 = this.zzg;
        String zzk = zzfq.zzk(bArr, i2, i - i2);
        this.zzg = i;
        if (i < this.zzh) {
            this.zzg = i + 1;
        }
        return zzk;
    }

    public final String zzN(Charset charset) {
        zzgvz.zzf(zzd.contains(charset), "Unsupported charset: %s", charset);
        if (zzd() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            zzR();
        }
        int i = 1;
        if (!charset.equals(StandardCharsets.UTF_8) && !charset.equals(charset2)) {
            i = 2;
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: ".concat(String.valueOf(charset)));
            }
        }
        int i2 = this.zzg;
        while (true) {
            int i3 = this.zzh;
            if (i2 >= i3 - (i - 1)) {
                i2 = i3;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && zzfq.zzl(this.zzf[i2])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr = this.zzf;
                if (bArr[i2] == 0 && zzfq.zzl(bArr[i2 + 1])) {
                    break;
                }
            }
            if (charset.equals(StandardCharsets.UTF_16LE)) {
                byte[] bArr2 = this.zzf;
                if (bArr2[i2 + 1] == 0 && zzfq.zzl(bArr2[i2])) {
                    break;
                }
            }
            i2 += i;
        }
        String zzK = zzK(i2 - this.zzg, charset);
        if (this.zzg != this.zzh && zzT(charset, zzb) == '\r') {
            zzT(charset, zzc);
        }
        return zzK;
    }

    public final long zzO() {
        int i;
        zzeu zzeuVar = zzeu.zza;
        zzW(1, zzeuVar);
        long j = this.zzf[this.zzg];
        int i2 = 7;
        while (true) {
            i = 0;
            if (i2 < 0) {
                break;
            }
            if (((1 << i2) & j) != 0) {
                i2--;
            } else if (i2 < 6) {
                j &= r8 - 1;
                i = 7 - i2;
            } else if (i2 == 7) {
                i = 1;
            }
        }
        if (i == 0) {
            throw new NumberFormatException(MA2.m4661j(j, "Invalid UTF-8 sequence first byte: ", new StringBuilder(String.valueOf(j).length() + 35)));
        }
        zzW(i, zzeuVar);
        for (int i3 = 1; i3 < i; i3++) {
            if ((this.zzf[this.zzg + i3] & 192) != 128) {
                throw new NumberFormatException(MA2.m4661j(j, "Invalid UTF-8 sequence continuation byte: ", new StringBuilder(String.valueOf(j).length() + 42)));
            }
            j = (j << 6) | (r0 & 63);
        }
        this.zzg += i;
        return j;
    }

    public final long zzP() {
        long j = 0;
        for (int i = 0; i < 9; i++) {
            if (this.zzg == this.zzh) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long zzs = zzs();
            j |= (127 & zzs) << (i * 7);
            if ((zzs & 128) == 0) {
                return j;
            }
        }
        return j;
    }

    public final void zzQ() {
        while ((zzs() & 128) != 0) {
        }
    }

    public final Charset zzR() {
        if (zzd() >= 3) {
            byte[] bArr = this.zzf;
            int i = this.zzg;
            if (bArr[i] == -17 && bArr[i + 1] == -69 && bArr[i + 2] == -65) {
                this.zzg = i + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (zzd() < 2) {
            return null;
        }
        byte[] bArr2 = this.zzf;
        int i2 = this.zzg;
        byte b = bArr2[i2];
        if (b == -2) {
            if (bArr2[i2 + 1] != -1) {
                return null;
            }
            this.zzg = i2 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b != -1 || bArr2[i2 + 1] != -2) {
            return null;
        }
        this.zzg = i2 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public final void zza(int i) {
        byte[] bArr = this.zzf;
        if (bArr.length < i) {
            bArr = new byte[i];
        }
        zzb(bArr, i);
    }

    public final void zzb(byte[] bArr, int i) {
        this.zzf = bArr;
        this.zzh = i;
        this.zzg = 0;
    }

    public final void zzc(int i) {
        byte[] bArr = this.zzf;
        if (i > bArr.length) {
            this.zzf = Arrays.copyOf(bArr, i);
        }
    }

    public final int zzd() {
        return Math.max(this.zzh - this.zzg, 0);
    }

    public final int zze() {
        return this.zzh;
    }

    public final void zzf(int i) {
        boolean z = false;
        if (i >= 0 && i <= this.zzf.length) {
            z = true;
        }
        zzgvz.zza(z);
        this.zzh = i;
    }

    public final int zzg() {
        return this.zzg;
    }

    public final void zzh(int i) {
        boolean z = false;
        if (i >= 0 && i <= this.zzh) {
            z = true;
        }
        zzgvz.zza(z);
        this.zzg = i;
    }

    public final byte[] zzi() {
        return this.zzf;
    }

    public final int zzj() {
        return this.zzf.length;
    }

    public final void zzk(int i) {
        zzh(this.zzg + i);
    }

    public final void zzl(zzet zzetVar, int i) {
        zzm(zzetVar.zza, 0, i);
        zzetVar.zzf(0);
    }

    public final void zzm(byte[] bArr, int i, int i2) {
        zzW(i2, zzeu.zza);
        System.arraycopy(this.zzf, this.zzg, bArr, i, i2);
        this.zzg += i2;
    }

    public final int zzn() {
        zzW(1, zzeu.zza);
        return this.zzf[this.zzg] & 255;
    }

    public final char zzo() {
        return zzS(ByteOrder.BIG_ENDIAN, 0);
    }

    public final int zzp(Charset charset) {
        if (zzU(charset) != 0) {
            return zzhcr.zza(r3 >>> 8);
        }
        return 1114112;
    }

    public final int zzq() {
        if (zzd() >= 3) {
            this.zzg -= 3;
            return zzx();
        }
        int i = this.zzg;
        int i2 = this.zzh;
        throw new IndexOutOfBoundsException(AbstractC9327Mm1.m4804k(i, i2, "position=", ", limit=", new StringBuilder(String.valueOf(i).length() + 17 + String.valueOf(i2).length())));
    }

    public final int zzr() {
        if (zzd() >= 4) {
            this.zzg -= 4;
            return zzB();
        }
        int i = this.zzg;
        int i2 = this.zzh;
        throw new IndexOutOfBoundsException(AbstractC9327Mm1.m4804k(i, i2, "position=", ", limit=", new StringBuilder(String.valueOf(i).length() + 17 + String.valueOf(i2).length())));
    }

    public final int zzs() {
        zzW(1, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        this.zzg = i + 1;
        return bArr[i] & 255;
    }

    public final int zzt() {
        zzW(2, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        int i2 = i + 1;
        this.zzg = i2;
        int i3 = bArr[i] & 255;
        this.zzg = i + 2;
        return (bArr[i2] & 255) | (i3 << 8);
    }

    public final int zzu() {
        zzW(2, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        int i2 = i + 1;
        this.zzg = i2;
        int i3 = bArr[i] & 255;
        this.zzg = i + 2;
        return ((bArr[i2] & 255) << 8) | i3;
    }

    public final short zzv() {
        zzW(2, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        int i2 = i + 1;
        this.zzg = i2;
        int i3 = bArr[i] & 255;
        this.zzg = i + 2;
        return (short) ((bArr[i2] & 255) | (i3 << 8));
    }

    public final short zzw() {
        zzW(2, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        int i2 = i + 1;
        this.zzg = i2;
        int i3 = bArr[i] & 255;
        this.zzg = i + 2;
        return (short) (((bArr[i2] & 255) << 8) | i3);
    }

    public final int zzx() {
        zzW(3, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        int i2 = i + 1;
        this.zzg = i2;
        int i3 = bArr[i] & 255;
        int i4 = i + 2;
        this.zzg = i4;
        int i5 = bArr[i2] & 255;
        this.zzg = i + 3;
        return (bArr[i4] & 255) | (i3 << 16) | (i5 << 8);
    }

    public final int zzy() {
        zzW(3, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        int i2 = i + 1;
        this.zzg = i2;
        int i3 = bArr[i] & 255;
        int i4 = i + 2;
        this.zzg = i4;
        int i5 = bArr[i2] & 255;
        this.zzg = i + 3;
        return (bArr[i4] & 255) | ((i3 << 24) >> 8) | (i5 << 8);
    }

    public final long zzz() {
        zzW(4, zzeu.zza);
        byte[] bArr = this.zzf;
        int i = this.zzg;
        int i2 = i + 1;
        this.zzg = i2;
        long j = bArr[i];
        int i3 = i + 2;
        this.zzg = i3;
        long j2 = bArr[i2];
        this.zzg = i + 3;
        long j3 = bArr[i3];
        this.zzg = i + 4;
        return (bArr[r3] & 255) | ((j & 255) << 24) | ((j2 & 255) << 16) | ((j3 & 255) << 8);
    }

    public zzey() {
        this.zzf = zzfq.zzb;
    }

    public zzey(int i) {
        this.zzf = new byte[i];
        this.zzh = i;
    }

    public zzey(byte[] bArr) {
        this.zzf = bArr;
        this.zzh = bArr.length;
    }
}
