package p000;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.BaseAudioProcessor;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Te2 extends BaseAudioProcessor {

    /* renamed from: a */
    public int f14882a;

    /* renamed from: b */
    public int f14883b;

    /* renamed from: c */
    public boolean f14884c;

    /* renamed from: d */
    public int f14885d;

    /* renamed from: e */
    public byte[] f14886e;

    /* renamed from: f */
    public int f14887f;

    /* renamed from: g */
    public long f14888g;

    @Override // androidx.media3.common.audio.AudioProcessor
    public final long getDurationAfterProcessorApplied(long j) {
        return j - Util.sampleCountToDurationUs(this.f14883b + this.f14882a, this.inputAudioFormat.sampleRate);
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer getOutput() {
        int i;
        if (super.isEnded() && (i = this.f14887f) > 0) {
            replaceOutputBuffer(i).put(this.f14886e, 0, this.f14887f).flip();
            this.f14887f = 0;
        }
        return super.getOutput();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public final boolean isEnded() {
        return super.isEnded() && this.f14887f == 0;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat audioFormat) {
        if (audioFormat.encoding != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        this.f14884c = true;
        return (this.f14882a == 0 && this.f14883b == 0) ? AudioProcessor.AudioFormat.NOT_SET : audioFormat;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void onFlush() {
        if (this.f14884c) {
            this.f14884c = false;
            int i = this.f14883b;
            int i2 = this.inputAudioFormat.bytesPerFrame;
            this.f14886e = new byte[i * i2];
            this.f14885d = this.f14882a * i2;
        }
        this.f14887f = 0;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void onQueueEndOfStream() {
        if (this.f14884c) {
            if (this.f14887f > 0) {
                this.f14888g += r0 / this.inputAudioFormat.bytesPerFrame;
            }
            this.f14887f = 0;
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public final void onReset() {
        this.f14886e = Util.EMPTY_BYTE_ARRAY;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void queueInput(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i == 0) {
            return;
        }
        int min = Math.min(i, this.f14885d);
        this.f14888g += min / this.inputAudioFormat.bytesPerFrame;
        this.f14885d -= min;
        byteBuffer.position(position + min);
        if (this.f14885d > 0) {
            return;
        }
        int i2 = i - min;
        int length = (this.f14887f + i2) - this.f14886e.length;
        ByteBuffer replaceOutputBuffer = replaceOutputBuffer(length);
        int constrainValue = Util.constrainValue(length, 0, this.f14887f);
        replaceOutputBuffer.put(this.f14886e, 0, constrainValue);
        int constrainValue2 = Util.constrainValue(length - constrainValue, 0, i2);
        byteBuffer.limit(byteBuffer.position() + constrainValue2);
        replaceOutputBuffer.put(byteBuffer);
        byteBuffer.limit(limit);
        int i3 = i2 - constrainValue2;
        int i4 = this.f14887f - constrainValue;
        this.f14887f = i4;
        byte[] bArr = this.f14886e;
        System.arraycopy(bArr, constrainValue, bArr, 0, i4);
        byteBuffer.get(this.f14886e, this.f14887f, i3);
        this.f14887f += i3;
        replaceOutputBuffer.flip();
    }
}
