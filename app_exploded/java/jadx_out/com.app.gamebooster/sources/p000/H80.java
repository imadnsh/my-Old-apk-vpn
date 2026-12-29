package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.Util;
import java.util.Collections;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class H80 {

    /* renamed from: a */
    public final int f5487a;

    /* renamed from: b */
    public final int f5488b;

    /* renamed from: c */
    public final int f5489c;

    /* renamed from: d */
    public final int f5490d;

    /* renamed from: e */
    public final int f5491e;

    /* renamed from: f */
    public final int f5492f;

    /* renamed from: g */
    public final int f5493g;

    /* renamed from: h */
    public final int f5494h;

    /* renamed from: i */
    public final int f5495i;

    /* renamed from: j */
    public final long f5496j;

    /* renamed from: k */
    public final C9568Qz0 f5497k;

    /* renamed from: l */
    public final Metadata f5498l;

    public H80(byte[] bArr, int i) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        parsableBitArray.setPosition(i * 8);
        this.f5487a = parsableBitArray.readBits(16);
        this.f5488b = parsableBitArray.readBits(16);
        this.f5489c = parsableBitArray.readBits(24);
        this.f5490d = parsableBitArray.readBits(24);
        int readBits = parsableBitArray.readBits(20);
        this.f5491e = readBits;
        this.f5492f = m2980d(readBits);
        this.f5493g = parsableBitArray.readBits(3) + 1;
        int readBits2 = parsableBitArray.readBits(5) + 1;
        this.f5494h = readBits2;
        this.f5495i = m2979a(readBits2);
        this.f5496j = parsableBitArray.readBitsToLong(36);
        this.f5497k = null;
        this.f5498l = null;
    }

    /* renamed from: a */
    public static int m2979a(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i != 20) {
            return i != 24 ? -1 : 6;
        }
        return 5;
    }

    /* renamed from: d */
    public static int m2980d(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    /* renamed from: b */
    public final long m2981b() {
        long j = this.f5496j;
        return j == 0 ? C1848C.TIME_UNSET : (j * C1848C.MICROS_PER_SECOND) / this.f5491e;
    }

    /* renamed from: c */
    public final Format m2982c(byte[] bArr, Metadata metadata) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.f5490d;
        if (i <= 0) {
            i = -1;
        }
        Metadata metadata2 = this.f5498l;
        if (metadata2 != null) {
            metadata = metadata2.copyWithAppendedEntriesFrom(metadata);
        }
        return new Format.Builder().setSampleMimeType(MimeTypes.AUDIO_FLAC).setMaxInputSize(i).setChannelCount(this.f5493g).setSampleRate(this.f5491e).setPcmEncoding(Util.getPcmEncoding(this.f5494h)).setInitializationData(Collections.singletonList(bArr)).setMetadata(metadata).build();
    }

    public H80(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, C9568Qz0 c9568Qz0, Metadata metadata) {
        this.f5487a = i;
        this.f5488b = i2;
        this.f5489c = i3;
        this.f5490d = i4;
        this.f5491e = i5;
        this.f5492f = m2980d(i5);
        this.f5493g = i6;
        this.f5494h = i7;
        this.f5495i = m2979a(i7);
        this.f5496j = j;
        this.f5497k = c9568Qz0;
        this.f5498l = metadata;
    }
}
