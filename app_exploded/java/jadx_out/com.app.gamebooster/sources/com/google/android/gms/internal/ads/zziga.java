package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zziga extends zzigb {
    private final InputStream zzf;
    private final byte[] zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    public /* synthetic */ zziga(InputStream inputStream, int i, byte[] bArr) {
        super(null);
        this.zzm = Integer.MAX_VALUE;
        this.zzf = inputStream;
        this.zzg = new byte[4096];
        this.zzh = 0;
        this.zzj = 0;
        this.zzl = 0;
    }

    private final void zzG() {
        int i = this.zzh + this.zzi;
        this.zzh = i;
        int i2 = this.zzl + i;
        int i3 = this.zzm;
        if (i2 <= i3) {
            this.zzi = 0;
            return;
        }
        int i4 = i2 - i3;
        this.zzi = i4;
        this.zzh = i - i4;
    }

    private final void zzH(int i) throws IOException {
        if (zzO(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.zzl) - this.zzj) {
            throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zzihu("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    private final boolean zzO(int i) throws IOException {
        int i2 = this.zzj;
        int i3 = i2 + i;
        int i4 = this.zzh;
        if (i3 <= i4) {
            throw new IllegalStateException(AbstractC9327Mm1.m4813t(new StringBuilder(String.valueOf(i).length() + 66), "refillBuffer() called when ", i, " bytes were already available in buffer"));
        }
        int i5 = this.zzl;
        int i6 = i5 + i2;
        if (zzS(i6, i, Integer.MAX_VALUE) || zzS(i6, i, this.zzm)) {
            return false;
        }
        if (i2 > 0) {
            if (i4 > i2) {
                byte[] bArr = this.zzg;
                System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
            }
            i5 = this.zzl + i2;
            this.zzl = i5;
            i4 = this.zzh - i2;
            this.zzh = i4;
            this.zzj = 0;
        }
        try {
            int read = this.zzf.read(this.zzg, i4, Math.min(4096 - i4, (Integer.MAX_VALUE - i5) - i4));
            if (read != 0 && read >= -1 && read <= 4096) {
                if (read <= 0) {
                    return false;
                }
                this.zzh += read;
                zzG();
                return this.zzh >= i || zzO(i);
            }
            String valueOf = String.valueOf(this.zzf.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(read).length() + valueOf.length() + 39 + 41);
            sb.append(valueOf);
            sb.append("#read(byte[]) returned invalid result: ");
            sb.append(read);
            sb.append("\nThe InputStream implementation is buggy.");
            throw new IllegalStateException(sb.toString());
        } catch (zzihu e) {
            e.zza();
            throw e;
        }
    }

    private final byte[] zzP(int i, boolean z) throws IOException {
        byte[] zzQ = zzQ(i);
        if (zzQ != null) {
            return zzQ;
        }
        int i2 = this.zzj;
        int i3 = this.zzh;
        int i4 = i3 - i2;
        this.zzl += i3;
        this.zzj = 0;
        this.zzh = 0;
        List<byte[]> zzR = zzR(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.zzg, i2, bArr, 0, i4);
        for (byte[] bArr2 : zzR) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        return bArr;
    }

    private final byte[] zzQ(int i) throws IOException {
        if (i == 0) {
            return zzihp.zza;
        }
        int i2 = this.zzl;
        int i3 = this.zzj;
        int i4 = i2 + i3;
        if (zzS(i4, i, Integer.MAX_VALUE)) {
            throw new zzihu("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i5 = this.zzm;
        if (zzS(i4, i, i5)) {
            if (i5 >= i4) {
                zzA(i5 - i4);
            }
            throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i6 = this.zzh - i3;
        int i7 = i - i6;
        if (i7 >= 4096) {
            try {
                if (i7 > this.zzf.available()) {
                    return null;
                }
            } catch (zzihu e) {
                e.zza();
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.zzg, this.zzj, bArr, 0, i6);
        this.zzl += this.zzh;
        this.zzj = 0;
        this.zzh = 0;
        while (i6 < i) {
            try {
                int read = this.zzf.read(bArr, i6, i - i6);
                if (read == -1) {
                    throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.zzl += read;
                i6 += read;
            } catch (zzihu e2) {
                e2.zza();
                throw e2;
            }
        }
        return bArr;
    }

    private final List zzR(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                try {
                    int read = this.zzf.read(bArr, i2, min - i2);
                    if (read == -1) {
                        throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    this.zzl += read;
                    i2 += read;
                } catch (zzihu e) {
                    e.zza();
                    throw e;
                }
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private static boolean zzS(int i, int i2, int i3) {
        return i3 < i || i2 > i3 - i;
    }

    public final void zzA(int i) throws IOException {
        int i2 = this.zzh;
        int i3 = this.zzj;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.zzj = i3 + i;
            return;
        }
        if (i < 0) {
            throw new zzihu("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i5 = this.zzl + i3;
        if (zzS(i5, i, Integer.MAX_VALUE)) {
            throw new zzihu("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i6 = this.zzm;
        if (zzS(i5, i, i6)) {
            if (i6 >= i5) {
                zzA(i6 - i5);
            }
            throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzl = i5;
        this.zzh = 0;
        this.zzj = 0;
        while (i4 < i) {
            try {
                long j = i - i4;
                try {
                    long skip = this.zzf.skip(j);
                    if (skip < 0 || skip > j) {
                        String valueOf = String.valueOf(this.zzf.getClass());
                        StringBuilder sb = new StringBuilder(valueOf.length() + 31 + String.valueOf(skip).length() + 41);
                        sb.append(valueOf);
                        sb.append("#skip returned invalid result: ");
                        sb.append(skip);
                        sb.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb.toString());
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i4 += (int) skip;
                    }
                } catch (zzihu e) {
                    e.zza();
                    throw e;
                }
            } catch (Throwable th) {
                this.zzl += i4;
                zzG();
                throw th;
            }
        }
        this.zzl += i4;
        zzG();
        if (i4 >= i) {
            return;
        }
        int i7 = this.zzh;
        int i8 = i7 - this.zzj;
        this.zzj = i7;
        zzH(1);
        while (true) {
            int i9 = i - i8;
            int i10 = this.zzh;
            if (i9 <= i10) {
                this.zzj = i9;
                return;
            } else {
                i8 += i10;
                this.zzj = i10;
                zzH(1);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzB(int i) throws zzihu {
        if (i < 0) {
            throw new zzihu("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = this.zzl + this.zzj;
        if (i > Integer.MAX_VALUE - i2) {
            throw new zzihu("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i3 = this.zzm;
        if (zzS(i2, i, i3)) {
            throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzm = i2 + i;
        zzG();
        return i3;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final void zzC(int i) {
        this.zzm = i;
        zzG();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzD() {
        int i = this.zzm;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - (this.zzl + this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final boolean zzE() throws IOException {
        return this.zzj == this.zzh && !zzO(1);
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzF() {
        return this.zzl + this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zza() throws IOException {
        if (zzE()) {
            this.zzk = 0;
            return 0;
        }
        int zzw = zzw();
        this.zzk = zzw;
        if ((zzw >>> 3) != 0) {
            return zzw;
        }
        throw new zzihu("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final void zzb(int i) throws zzihu {
        if (this.zzk != i) {
            throw new zzihu("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final boolean zzc(int i) throws IOException {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.zzh - this.zzj < 10) {
                while (i3 < 10) {
                    if (zzz() < 0) {
                        i3++;
                    }
                }
                throw new zzihu("CodedInputStream encountered a malformed varint.");
            }
            while (i3 < 10) {
                byte[] bArr = this.zzg;
                int i4 = this.zzj;
                this.zzj = i4 + 1;
                if (bArr[i4] < 0) {
                    i3++;
                }
            }
            throw new zzihu("CodedInputStream encountered a malformed varint.");
            return true;
        }
        if (i2 == 1) {
            zzA(8);
            return true;
        }
        if (i2 == 2) {
            zzA(zzw());
            return true;
        }
        if (i2 == 3) {
            zzM();
            zzb(((i >>> 3) << 3) | 4);
            return true;
        }
        if (i2 == 4) {
            zzL();
            return false;
        }
        if (i2 != 5) {
            throw new zziht("Protocol message tag had invalid wire type.");
        }
        zzA(4);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final double zzd() throws IOException {
        return Double.longBitsToDouble(zzy());
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final float zze() throws IOException {
        return Float.intBitsToFloat(zzx());
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzf() throws IOException {
        return zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzg() throws IOException {
        return zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzh() throws IOException {
        return zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzi() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzj() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final boolean zzk() throws IOException {
        return zzu() != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final String zzl() throws IOException {
        int zzw = zzw();
        if (zzw > 0) {
            int i = this.zzh;
            int i2 = this.zzj;
            if (zzw <= i - i2) {
                String str = new String(this.zzg, i2, zzw, StandardCharsets.UTF_8);
                this.zzj += zzw;
                return str;
            }
        }
        if (zzw == 0) {
            return "";
        }
        if (zzw < 0) {
            throw new zzihu("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (zzw > this.zzh) {
            return new String(zzP(zzw, false), StandardCharsets.UTF_8);
        }
        zzH(zzw);
        String str2 = new String(this.zzg, this.zzj, zzw, StandardCharsets.UTF_8);
        this.zzj += zzw;
        return str2;
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final String zzm() throws IOException {
        byte[] zzP;
        int zzw = zzw();
        int i = this.zzj;
        int i2 = this.zzh;
        if (zzw <= i2 - i && zzw > 0) {
            zzP = this.zzg;
            this.zzj = i + zzw;
        } else {
            if (zzw == 0) {
                return "";
            }
            if (zzw < 0) {
                throw new zzihu("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i = 0;
            if (zzw <= i2) {
                zzH(zzw);
                zzP = this.zzg;
                this.zzj = zzw;
            } else {
                zzP = zzP(zzw, false);
            }
        }
        return zzijw.zze(zzP, i, zzw);
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final zzifx zzn() throws IOException {
        int zzw = zzw();
        int i = this.zzh;
        int i2 = this.zzj;
        if (zzw <= i - i2 && zzw > 0) {
            zzifx zzu = zzifx.zzu(this.zzg, i2, zzw, false);
            this.zzj += zzw;
            return zzu;
        }
        if (zzw == 0) {
            return zzifx.zza;
        }
        if (zzw < 0) {
            throw new zzihu("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] zzQ = zzQ(zzw);
        if (zzQ != null) {
            return zzifx.zzu(zzQ, 0, zzQ.length, false);
        }
        int i3 = this.zzj;
        int i4 = this.zzh;
        int i5 = i4 - i3;
        this.zzl += i4;
        this.zzj = 0;
        this.zzh = 0;
        List<byte[]> zzR = zzR(zzw - i5);
        byte[] bArr = new byte[zzw];
        System.arraycopy(this.zzg, i3, bArr, 0, i5);
        for (byte[] bArr2 : zzR) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i5, length);
            i5 += length;
        }
        return zzifx.zzv(bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzo() throws IOException {
        return zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzp() throws IOException {
        return zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzq() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzr() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzs() throws IOException {
        int zzw = zzw();
        return (-(zzw & 1)) ^ (zzw >>> 1);
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final long zzt() throws IOException {
        long zzu = zzu();
        return (-(zzu & 1)) ^ (zzu >>> 1);
    }

    public final long zzu() throws IOException {
        long j;
        long j2;
        long j3;
        int i = this.zzj;
        int i2 = this.zzh;
        if (i2 != i) {
            byte[] bArr = this.zzg;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.zzj = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            long j4 = (-2080896) ^ i9;
                            i4 = i8;
                            j = j4;
                        } else {
                            i6 = i + 5;
                            long j5 = (bArr[i8] << 28) ^ i9;
                            if (j5 >= 0) {
                                j = j5 ^ 266354560;
                            } else {
                                i4 = i + 6;
                                long j6 = (bArr[i6] << 35) ^ j5;
                                if (j6 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    int i10 = i + 7;
                                    long j7 = j6 ^ (bArr[i4] << 42);
                                    if (j7 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i4 = i + 8;
                                        j6 = j7 ^ (bArr[i10] << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i10 = i + 9;
                                            j7 = j6 ^ (bArr[i4] << 56);
                                            if (j7 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                i4 = i + 10;
                                                long j8 = j7 ^ (bArr[i10] << 63);
                                                if (j8 >= 0) {
                                                    j = j8 ^ (-9151873028817141888L);
                                                }
                                            }
                                        }
                                    }
                                    j = j7 ^ j2;
                                    i4 = i10;
                                }
                                j = j6 ^ j3;
                            }
                        }
                    }
                    i4 = i6;
                }
                this.zzj = i4;
                return j;
            }
        }
        return zzv();
    }

    public final long zzv() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((zzz() & 128) == 0) {
                return j;
            }
        }
        throw new zzihu("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.ads.zzigb
    public final int zzw() throws IOException {
        int i;
        int i2 = this.zzj;
        int i3 = this.zzh;
        if (i3 != i2) {
            byte[] bArr = this.zzg;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.zzj = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.zzj = i5;
                return i;
            }
        }
        return (int) zzv();
    }

    public final int zzx() throws IOException {
        int i = this.zzj;
        if (this.zzh - i < 4) {
            zzH(4);
            i = this.zzj;
        }
        byte[] bArr = this.zzg;
        this.zzj = i + 4;
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public final long zzy() throws IOException {
        int i = this.zzj;
        if (this.zzh - i < 8) {
            zzH(8);
            i = this.zzj;
        }
        byte[] bArr = this.zzg;
        this.zzj = i + 8;
        long j = bArr[i];
        long j2 = bArr[i + 2];
        long j3 = bArr[i + 3];
        return ((bArr[i + 6] & 255) << 48) | (j & 255) | ((bArr[i + 1] & 255) << 8) | ((j2 & 255) << 16) | ((j3 & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 7] & 255) << 56);
    }

    public final byte zzz() throws IOException {
        if (this.zzj == this.zzh) {
            zzH(1);
        }
        byte[] bArr = this.zzg;
        int i = this.zzj;
        this.zzj = i + 1;
        return bArr[i];
    }
}
