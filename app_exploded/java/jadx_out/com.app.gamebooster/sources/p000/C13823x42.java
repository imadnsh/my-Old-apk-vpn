package p000;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* renamed from: x42, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13823x42 implements JX0 {

    /* renamed from: a */
    public final MediaCodec f60124a;

    /* renamed from: b */
    public ByteBuffer[] f60125b;

    /* renamed from: c */
    public ByteBuffer[] f60126c;

    public C13823x42(MediaCodec mediaCodec) {
        this.f60124a = mediaCodec;
        if (Util.SDK_INT < 21) {
            this.f60125b = mediaCodec.getInputBuffers();
            this.f60126c = mediaCodec.getOutputBuffers();
        }
    }

    @Override // p000.JX0
    /* renamed from: a */
    public final void mo3805a(int i, C0611JH c0611jh, long j, int i2) {
        this.f60124a.queueSecureInputBuffer(i, 0, c0611jh.f7007i, j, i2);
    }

    @Override // p000.JX0
    /* renamed from: b */
    public final void mo3806b(Bundle bundle) {
        this.f60124a.setParameters(bundle);
    }

    @Override // p000.JX0
    /* renamed from: c */
    public final void mo3807c(int i, int i2, int i3, long j) {
        this.f60124a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // p000.JX0
    /* renamed from: e */
    public final MediaFormat mo3809e() {
        return this.f60124a.getOutputFormat();
    }

    @Override // p000.JX0
    /* renamed from: f */
    public final void mo3810f(C10627dY0 c10627dY0, Handler handler) {
        this.f60124a.setOnFrameRenderedListener(new C0981Oi(this, c10627dY0, 1), handler);
    }

    @Override // p000.JX0
    public final void flush() {
        this.f60124a.flush();
    }

    @Override // p000.JX0
    /* renamed from: g */
    public final ByteBuffer mo3811g(int i) {
        return Util.SDK_INT >= 21 ? this.f60124a.getInputBuffer(i) : ((ByteBuffer[]) Util.castNonNull(this.f60125b))[i];
    }

    @Override // p000.JX0
    /* renamed from: h */
    public final void mo3812h(Surface surface) {
        this.f60124a.setOutputSurface(surface);
    }

    @Override // p000.JX0
    /* renamed from: i */
    public final void mo3813i(int i, long j) {
        this.f60124a.releaseOutputBuffer(i, j);
    }

    @Override // p000.JX0
    /* renamed from: j */
    public final int mo3814j() {
        return this.f60124a.dequeueInputBuffer(0L);
    }

    @Override // p000.JX0
    /* renamed from: k */
    public final int mo3815k(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            MediaCodec mediaCodec = this.f60124a;
            dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer == -3 && Util.SDK_INT < 21) {
                this.f60126c = mediaCodec.getOutputBuffers();
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // p000.JX0
    /* renamed from: l */
    public final void mo3816l(int i, boolean z) {
        this.f60124a.releaseOutputBuffer(i, z);
    }

    @Override // p000.JX0
    /* renamed from: m */
    public final ByteBuffer mo3817m(int i) {
        return Util.SDK_INT >= 21 ? this.f60124a.getOutputBuffer(i) : ((ByteBuffer[]) Util.castNonNull(this.f60126c))[i];
    }

    @Override // p000.JX0
    public final void release() {
        MediaCodec mediaCodec = this.f60124a;
        this.f60125b = null;
        this.f60126c = null;
        try {
            int i = Util.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
        } finally {
            mediaCodec.release();
        }
    }

    @Override // p000.JX0
    public final void setVideoScalingMode(int i) {
        this.f60124a.setVideoScalingMode(i);
    }
}
