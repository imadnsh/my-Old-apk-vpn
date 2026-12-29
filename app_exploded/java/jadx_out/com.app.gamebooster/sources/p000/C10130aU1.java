package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.BaseAudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* renamed from: aU1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10130aU1 extends BaseAudioProcessor {

    /* renamed from: a */
    public final float f20075a;

    /* renamed from: b */
    public final short f20076b;

    /* renamed from: c */
    public final int f20077c;

    /* renamed from: d */
    public final long f20078d;

    /* renamed from: e */
    public final long f20079e;

    /* renamed from: f */
    public int f20080f;

    /* renamed from: g */
    public boolean f20081g;

    /* renamed from: h */
    public int f20082h;

    /* renamed from: i */
    public long f20083i;

    /* renamed from: k */
    public byte[] f20085k;

    /* renamed from: n */
    public byte[] f20088n;

    /* renamed from: j */
    public int f20084j = 0;

    /* renamed from: l */
    public int f20086l = 0;

    /* renamed from: m */
    public int f20087m = 0;

    public C10130aU1() {
        Assertions.checkArgument(true);
        this.f20078d = 100000L;
        this.f20075a = 0.2f;
        this.f20079e = 2000000L;
        this.f20077c = 10;
        this.f20076b = (short) 1024;
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        this.f20085k = bArr;
        this.f20088n = bArr;
    }

    /* renamed from: a */
    public final int m9272a(int i) {
        int length = ((((int) ((this.f20079e * this.inputAudioFormat.sampleRate) / C1848C.MICROS_PER_SECOND)) - this.f20084j) * this.f20080f) - (this.f20085k.length / 2);
        Assertions.checkState(length >= 0);
        int min = (int) Math.min((i * this.f20075a) + 0.5f, length);
        int i2 = this.f20080f;
        return (min / i2) * i2;
    }

    /* renamed from: b */
    public final void m9273b(boolean z) {
        int length;
        int m9272a;
        int i = this.f20087m;
        byte[] bArr = this.f20085k;
        if (i == bArr.length || z) {
            if (this.f20084j == 0) {
                if (z) {
                    m9274c(i, 3);
                    length = i;
                } else {
                    Assertions.checkState(i >= bArr.length / 2);
                    length = this.f20085k.length / 2;
                    m9274c(length, 0);
                }
                m9272a = length;
            } else if (z) {
                int length2 = i - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int m9272a2 = m9272a(length2) + (this.f20085k.length / 2);
                m9274c(m9272a2, 2);
                m9272a = m9272a2;
                length = length3;
            } else {
                length = i - (bArr.length / 2);
                m9272a = m9272a(length);
                m9274c(m9272a, 1);
            }
            Assertions.checkState(length % this.f20080f == 0, "bytesConsumed is not aligned to frame size: %s" + length);
            Assertions.checkState(i >= m9272a);
            this.f20087m -= length;
            int i2 = this.f20086l + length;
            this.f20086l = i2;
            this.f20086l = i2 % this.f20085k.length;
            this.f20084j = (m9272a / this.f20080f) + this.f20084j;
            this.f20083i += (length - m9272a) / r2;
        }
    }

    /* renamed from: c */
    public final void m9274c(int i, int i2) {
        if (i == 0) {
            return;
        }
        Assertions.checkArgument(this.f20087m >= i);
        if (i2 == 2) {
            int i3 = this.f20086l;
            int i4 = this.f20087m;
            int i5 = i3 + i4;
            byte[] bArr = this.f20085k;
            if (i5 <= bArr.length) {
                System.arraycopy(bArr, i5 - i, this.f20088n, 0, i);
            } else {
                int length = i4 - (bArr.length - i3);
                if (length >= i) {
                    System.arraycopy(bArr, length - i, this.f20088n, 0, i);
                } else {
                    int i6 = i - length;
                    System.arraycopy(bArr, bArr.length - i6, this.f20088n, 0, i6);
                    System.arraycopy(this.f20085k, 0, this.f20088n, i6, length);
                }
            }
        } else {
            int i7 = this.f20086l;
            int i8 = i7 + i;
            byte[] bArr2 = this.f20085k;
            if (i8 <= bArr2.length) {
                System.arraycopy(bArr2, i7, this.f20088n, 0, i);
            } else {
                int length2 = bArr2.length - i7;
                System.arraycopy(bArr2, i7, this.f20088n, 0, length2);
                System.arraycopy(this.f20085k, 0, this.f20088n, length2, i - length2);
            }
        }
        Assertions.checkArgument(i % this.f20080f == 0, "sizeToOutput is not aligned to frame size: " + i);
        Assertions.checkState(this.f20086l < this.f20085k.length);
        byte[] bArr3 = this.f20088n;
        Assertions.checkArgument(i % this.f20080f == 0, "byteOutput size is not aligned to frame size " + i);
        if (i2 != 3) {
            for (int i9 = 0; i9 < i; i9 += 2) {
                int i10 = i9 + 1;
                int i11 = (bArr3[i10] << 8) | (bArr3[i9] & 255);
                int i12 = this.f20077c;
                if (i2 == 0) {
                    i12 = ((((i9 * 1000) / (i - 1)) * (i12 - 100)) / 1000) + 100;
                } else if (i2 == 2) {
                    i12 += (((i9 * 1000) * (100 - i12)) / (i - 1)) / 1000;
                }
                int i13 = (i11 * i12) / 100;
                if (i13 >= 32767) {
                    bArr3[i9] = -1;
                    bArr3[i10] = Byte.MAX_VALUE;
                } else if (i13 <= -32768) {
                    bArr3[i9] = 0;
                    bArr3[i10] = Byte.MIN_VALUE;
                } else {
                    bArr3[i9] = (byte) (i13 & 255);
                    bArr3[i10] = (byte) (i13 >> 8);
                }
            }
        }
        replaceOutputBuffer(i).put(bArr3, 0, i).flip();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public final boolean isActive() {
        return super.isActive() && this.f20081g;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat audioFormat) {
        if (audioFormat.encoding == 2) {
            return audioFormat.sampleRate == -1 ? AudioProcessor.AudioFormat.NOT_SET : audioFormat;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void onFlush() {
        if (isActive()) {
            int i = this.inputAudioFormat.channelCount * 2;
            this.f20080f = i;
            int i2 = ((((int) ((this.f20078d * r0.sampleRate) / C1848C.MICROS_PER_SECOND)) / 2) / i) * i * 2;
            if (this.f20085k.length != i2) {
                this.f20085k = new byte[i2];
                this.f20088n = new byte[i2];
            }
        }
        this.f20082h = 0;
        this.f20083i = 0L;
        this.f20084j = 0;
        this.f20086l = 0;
        this.f20087m = 0;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void onQueueEndOfStream() {
        if (this.f20087m > 0) {
            m9273b(true);
            this.f20084j = 0;
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void onReset() {
        this.f20081g = false;
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        this.f20085k = bArr;
        this.f20088n = bArr;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void queueInput(ByteBuffer byteBuffer) {
        int limit;
        int position;
        while (byteBuffer.hasRemaining() && !hasPendingOutput()) {
            int i = this.f20082h;
            short s = this.f20076b;
            if (i == 0) {
                int limit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit2, byteBuffer.position() + this.f20085k.length));
                int limit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (limit3 < byteBuffer.position()) {
                        position = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(limit3) << 8) | (byteBuffer.get(limit3 - 1) & 255)) > s) {
                        int i2 = this.f20080f;
                        position = GD0.m2520b(limit3, i2, i2, i2);
                        break;
                    }
                    limit3 -= 2;
                }
                if (position == byteBuffer.position()) {
                    this.f20082h = 1;
                } else {
                    byteBuffer.limit(Math.min(position, byteBuffer.capacity()));
                    replaceOutputBuffer(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(limit2);
            } else {
                if (i != 1) {
                    throw new IllegalStateException();
                }
                Assertions.checkState(this.f20086l < this.f20085k.length);
                int limit4 = byteBuffer.limit();
                int position2 = byteBuffer.position() + 1;
                while (true) {
                    if (position2 >= byteBuffer.limit()) {
                        limit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(position2) << 8) | (byteBuffer.get(position2 - 1) & 255)) > s) {
                        int i3 = this.f20080f;
                        limit = (position2 / i3) * i3;
                        break;
                    }
                    position2 += 2;
                }
                int position3 = limit - byteBuffer.position();
                int i4 = this.f20086l;
                int i5 = this.f20087m;
                int i6 = i4 + i5;
                byte[] bArr = this.f20085k;
                if (i6 < bArr.length) {
                    i4 = bArr.length;
                } else {
                    i6 = i5 - (bArr.length - i4);
                }
                int i7 = i4 - i6;
                boolean z = limit < limit4;
                int min = Math.min(position3, i7);
                byteBuffer.limit(byteBuffer.position() + min);
                byteBuffer.get(this.f20085k, i6, min);
                int i8 = this.f20087m + min;
                this.f20087m = i8;
                Assertions.checkState(i8 <= this.f20085k.length);
                boolean z2 = z && position3 < i7;
                m9273b(z2);
                if (z2) {
                    this.f20082h = 0;
                    this.f20084j = 0;
                }
                byteBuffer.limit(limit4);
            }
        }
    }
}
