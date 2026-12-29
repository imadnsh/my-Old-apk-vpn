package p000;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Util;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Si */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1246Si implements MX0 {

    /* renamed from: g */
    public static final ArrayDeque f14073g = new ArrayDeque();

    /* renamed from: h */
    public static final Object f14074h = new Object();

    /* renamed from: a */
    public final MediaCodec f14075a;

    /* renamed from: b */
    public final HandlerThread f14076b;

    /* renamed from: c */
    public HandlerC0745L6 f14077c;

    /* renamed from: d */
    public final AtomicReference f14078d;

    /* renamed from: e */
    public final ConditionVariable f14079e;

    /* renamed from: f */
    public boolean f14080f;

    public C1246Si(MediaCodec mediaCodec, HandlerThread handlerThread) {
        ConditionVariable conditionVariable = new ConditionVariable();
        this.f14075a = mediaCodec;
        this.f14076b = handlerThread;
        this.f14079e = conditionVariable;
        this.f14078d = new AtomicReference();
    }

    /* renamed from: d */
    public static C1182Ri m6772d() {
        ArrayDeque arrayDeque = f14073g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new C1182Ri();
                }
                return (C1182Ri) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.MX0
    /* renamed from: a */
    public final void mo1235a(int i, C0611JH c0611jh, long j, int i2) {
        mo1242f();
        C1182Ri m6772d = m6772d();
        m6772d.f13293a = i;
        m6772d.f13294b = 0;
        m6772d.f13296d = j;
        m6772d.f13297e = i2;
        MediaCodec.CryptoInfo cryptoInfo = m6772d.f13295c;
        cryptoInfo.numSubSamples = c0611jh.f7004f;
        int[] iArr = c0611jh.f7002d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 == null || iArr2.length < iArr.length) {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = c0611jh.f7003e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 == null || iArr4.length < iArr3.length) {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            } else {
                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = c0611jh.f7000b;
        byte[] bArr2 = cryptoInfo.key;
        if (bArr != null) {
            if (bArr2 == null || bArr2.length < bArr.length) {
                bArr2 = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            }
        }
        cryptoInfo.key = (byte[]) Assertions.checkNotNull(bArr2);
        byte[] bArr3 = c0611jh.f6999a;
        byte[] bArr4 = cryptoInfo.iv;
        if (bArr3 != null) {
            if (bArr4 == null || bArr4.length < bArr3.length) {
                bArr4 = Arrays.copyOf(bArr3, bArr3.length);
            } else {
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            }
        }
        cryptoInfo.iv = (byte[]) Assertions.checkNotNull(bArr4);
        cryptoInfo.mode = c0611jh.f7001c;
        if (Util.SDK_INT >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(c0611jh.f7005g, c0611jh.f7006h));
        }
        ((Handler) Util.castNonNull(this.f14077c)).obtainMessage(2, m6772d).sendToTarget();
    }

    @Override // p000.MX0
    /* renamed from: b */
    public final void mo1238b(Bundle bundle) {
        mo1242f();
        ((Handler) Util.castNonNull(this.f14077c)).obtainMessage(4, bundle).sendToTarget();
    }

    @Override // p000.MX0
    /* renamed from: c */
    public final void mo1239c(int i, int i2, int i3, long j) {
        mo1242f();
        C1182Ri m6772d = m6772d();
        m6772d.f13293a = i;
        m6772d.f13294b = i2;
        m6772d.f13296d = j;
        m6772d.f13297e = i3;
        ((Handler) Util.castNonNull(this.f14077c)).obtainMessage(1, m6772d).sendToTarget();
    }

    @Override // p000.MX0
    /* renamed from: f */
    public final void mo1242f() {
        RuntimeException runtimeException = (RuntimeException) this.f14078d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // p000.MX0
    public final void flush() {
        if (this.f14080f) {
            try {
                ((Handler) Assertions.checkNotNull(this.f14077c)).removeCallbacksAndMessages(null);
                ConditionVariable conditionVariable = this.f14079e;
                conditionVariable.close();
                ((Handler) Assertions.checkNotNull(this.f14077c)).obtainMessage(3).sendToTarget();
                conditionVariable.block();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // p000.MX0
    public final void shutdown() {
        if (this.f14080f) {
            flush();
            this.f14076b.quit();
        }
        this.f14080f = false;
    }

    @Override // p000.MX0
    public final void start() {
        if (this.f14080f) {
            return;
        }
        HandlerThread handlerThread = this.f14076b;
        handlerThread.start();
        this.f14077c = new HandlerC0745L6(this, handlerThread.getLooper(), 1);
        this.f14080f = true;
    }
}
