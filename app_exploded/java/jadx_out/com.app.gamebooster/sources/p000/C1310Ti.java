package p000;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* renamed from: Ti */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1310Ti extends MediaCodec.Callback {

    /* renamed from: b */
    public final HandlerThread f14926b;

    /* renamed from: c */
    public Handler f14927c;

    /* renamed from: h */
    public MediaFormat f14932h;

    /* renamed from: i */
    public MediaFormat f14933i;

    /* renamed from: j */
    public MediaCodec.CodecException f14934j;

    /* renamed from: k */
    public MediaCodec.CryptoException f14935k;

    /* renamed from: l */
    public long f14936l;

    /* renamed from: m */
    public boolean f14937m;

    /* renamed from: n */
    public IllegalStateException f14938n;

    /* renamed from: o */
    public SX0 f14939o;

    /* renamed from: a */
    public final Object f14925a = new Object();

    /* renamed from: d */
    public final C0997Ow f14928d = new C0997Ow(0);

    /* renamed from: e */
    public final C0997Ow f14929e = new C0997Ow(0);

    /* renamed from: f */
    public final ArrayDeque f14930f = new ArrayDeque();

    /* renamed from: g */
    public final ArrayDeque f14931g = new ArrayDeque();

    public C1310Ti(HandlerThread handlerThread) {
        this.f14926b = handlerThread;
    }

    /* renamed from: a */
    public final void m7070a() {
        ArrayDeque arrayDeque = this.f14931g;
        if (!arrayDeque.isEmpty()) {
            this.f14933i = (MediaFormat) arrayDeque.getLast();
        }
        C0997Ow c0997Ow = this.f14928d;
        c0997Ow.f11261c = c0997Ow.f11260b;
        C0997Ow c0997Ow2 = this.f14929e;
        c0997Ow2.f11261c = c0997Ow2.f11260b;
        this.f14930f.clear();
        arrayDeque.clear();
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f14925a) {
            this.f14935k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f14925a) {
            this.f14934j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        SG1 sg1;
        synchronized (this.f14925a) {
            this.f14928d.m5444a(i);
            SX0 sx0 = this.f14939o;
            if (sx0 != null && (sg1 = sx0.f13959a.f15492F) != null) {
                sg1.onWakeup();
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        SG1 sg1;
        synchronized (this.f14925a) {
            try {
                MediaFormat mediaFormat = this.f14933i;
                if (mediaFormat != null) {
                    this.f14929e.m5444a(-2);
                    this.f14931g.add(mediaFormat);
                    this.f14933i = null;
                }
                this.f14929e.m5444a(i);
                this.f14930f.add(bufferInfo);
                SX0 sx0 = this.f14939o;
                if (sx0 != null && (sg1 = sx0.f13959a.f15492F) != null) {
                    sg1.onWakeup();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f14925a) {
            this.f14929e.m5444a(-2);
            this.f14931g.add(mediaFormat);
            this.f14933i = null;
        }
    }
}
