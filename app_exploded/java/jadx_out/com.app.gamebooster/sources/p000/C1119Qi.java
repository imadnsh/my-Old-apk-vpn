package p000;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* renamed from: Qi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1119Qi implements JX0 {

    /* renamed from: a */
    public final MediaCodec f12621a;

    /* renamed from: b */
    public final C1310Ti f12622b;

    /* renamed from: c */
    public final MX0 f12623c;

    /* renamed from: d */
    public boolean f12624d;

    /* renamed from: e */
    public int f12625e = 0;

    public C1119Qi(MediaCodec mediaCodec, HandlerThread handlerThread, MX0 mx0) {
        this.f12621a = mediaCodec;
        this.f12622b = new C1310Ti(handlerThread);
        this.f12623c = mx0;
    }

    /* renamed from: n */
    public static void m6090n(C1119Qi c1119Qi, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        C1310Ti c1310Ti = c1119Qi.f12622b;
        MediaCodec mediaCodec = c1119Qi.f12621a;
        HandlerThread handlerThread = c1310Ti.f14926b;
        Assertions.checkState(c1310Ti.f14927c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(c1310Ti, handler);
        c1310Ti.f14927c = handler;
        TraceUtil.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        TraceUtil.endSection();
        c1119Qi.f12623c.start();
        TraceUtil.beginSection("startCodec");
        mediaCodec.start();
        TraceUtil.endSection();
        c1119Qi.f12625e = 1;
    }

    /* renamed from: o */
    public static String m6091o(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // p000.JX0
    /* renamed from: a */
    public final void mo3805a(int i, C0611JH c0611jh, long j, int i2) {
        this.f12623c.mo1235a(i, c0611jh, j, i2);
    }

    @Override // p000.JX0
    /* renamed from: b */
    public final void mo3806b(Bundle bundle) {
        this.f12623c.mo1238b(bundle);
    }

    @Override // p000.JX0
    /* renamed from: c */
    public final void mo3807c(int i, int i2, int i3, long j) {
        this.f12623c.mo1239c(i, i2, i3, j);
    }

    @Override // p000.JX0
    /* renamed from: d */
    public final boolean mo3808d(SX0 sx0) {
        C1310Ti c1310Ti = this.f12622b;
        synchronized (c1310Ti.f14925a) {
            c1310Ti.f14939o = sx0;
        }
        return true;
    }

    @Override // p000.JX0
    /* renamed from: e */
    public final MediaFormat mo3809e() {
        MediaFormat mediaFormat;
        C1310Ti c1310Ti = this.f12622b;
        synchronized (c1310Ti.f14925a) {
            try {
                mediaFormat = c1310Ti.f14932h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // p000.JX0
    /* renamed from: f */
    public final void mo3810f(C10627dY0 c10627dY0, Handler handler) {
        this.f12621a.setOnFrameRenderedListener(new C0981Oi(this, c10627dY0, 0), handler);
    }

    @Override // p000.JX0
    public final void flush() {
        this.f12623c.flush();
        this.f12621a.flush();
        C1310Ti c1310Ti = this.f12622b;
        synchronized (c1310Ti.f14925a) {
            c1310Ti.f14936l++;
            ((Handler) Util.castNonNull(c1310Ti.f14927c)).post(new RunnableC7512k5(c1310Ti, 11));
        }
        this.f12621a.start();
    }

    @Override // p000.JX0
    /* renamed from: g */
    public final ByteBuffer mo3811g(int i) {
        return this.f12621a.getInputBuffer(i);
    }

    @Override // p000.JX0
    /* renamed from: h */
    public final void mo3812h(Surface surface) {
        this.f12621a.setOutputSurface(surface);
    }

    @Override // p000.JX0
    /* renamed from: i */
    public final void mo3813i(int i, long j) {
        this.f12621a.releaseOutputBuffer(i, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002c A[Catch: all -> 0x002e, DONT_GENERATE, TryCatch #0 {all -> 0x002e, blocks: (B:4:0x000a, B:6:0x000f, B:8:0x0013, B:10:0x0017, B:12:0x0021, B:18:0x002c, B:21:0x0030, B:26:0x004a, B:29:0x003e, B:30:0x004c, B:31:0x0051, B:33:0x0052, B:34:0x0054, B:35:0x0055, B:36:0x0057, B:37:0x0058, B:38:0x005a), top: B:3:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0030 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:4:0x000a, B:6:0x000f, B:8:0x0013, B:10:0x0017, B:12:0x0021, B:18:0x002c, B:21:0x0030, B:26:0x004a, B:29:0x003e, B:30:0x004c, B:31:0x0051, B:33:0x0052, B:34:0x0054, B:35:0x0055, B:36:0x0057, B:37:0x0058, B:38:0x005a), top: B:3:0x000a }] */
    @Override // p000.JX0
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo3814j() {
        /*
            r7 = this;
            MX0 r0 = r7.f12623c
            r0.mo1242f()
            Ti r0 = r7.f12622b
            java.lang.Object r1 = r0.f14925a
            monitor-enter(r1)
            java.lang.IllegalStateException r2 = r0.f14938n     // Catch: java.lang.Throwable -> L2e
            r3 = 0
            if (r2 != 0) goto L58
            android.media.MediaCodec$CodecException r2 = r0.f14934j     // Catch: java.lang.Throwable -> L2e
            if (r2 != 0) goto L55
            android.media.MediaCodec$CryptoException r2 = r0.f14935k     // Catch: java.lang.Throwable -> L2e
            if (r2 != 0) goto L52
            long r2 = r0.f14936l     // Catch: java.lang.Throwable -> L2e
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 > 0) goto L28
            boolean r2 = r0.f14937m     // Catch: java.lang.Throwable -> L2e
            if (r2 == 0) goto L26
            goto L28
        L26:
            r2 = r3
            goto L29
        L28:
            r2 = r4
        L29:
            r5 = -1
            if (r2 == 0) goto L30
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2e
            return r5
        L2e:
            r0 = move-exception
            goto L5b
        L30:
            Ow r0 = r0.f14928d     // Catch: java.lang.Throwable -> L2e
            int r2 = r0.f11260b     // Catch: java.lang.Throwable -> L2e
            int r6 = r0.f11261c     // Catch: java.lang.Throwable -> L2e
            if (r2 != r6) goto L39
            r3 = r4
        L39:
            if (r3 == 0) goto L3c
            goto L4a
        L3c:
            if (r2 == r6) goto L4c
            java.lang.Object r3 = r0.f11263e     // Catch: java.lang.Throwable -> L2e
            int[] r3 = (int[]) r3     // Catch: java.lang.Throwable -> L2e
            r5 = r3[r2]     // Catch: java.lang.Throwable -> L2e
            int r2 = r2 + r4
            int r3 = r0.f11262d     // Catch: java.lang.Throwable -> L2e
            r2 = r2 & r3
            r0.f11260b = r2     // Catch: java.lang.Throwable -> L2e
        L4a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2e
            return r5
        L4c:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException     // Catch: java.lang.Throwable -> L2e
            r0.<init>()     // Catch: java.lang.Throwable -> L2e
            throw r0     // Catch: java.lang.Throwable -> L2e
        L52:
            r0.f14935k = r3     // Catch: java.lang.Throwable -> L2e
            throw r2     // Catch: java.lang.Throwable -> L2e
        L55:
            r0.f14934j = r3     // Catch: java.lang.Throwable -> L2e
            throw r2     // Catch: java.lang.Throwable -> L2e
        L58:
            r0.f14938n = r3     // Catch: java.lang.Throwable -> L2e
            throw r2     // Catch: java.lang.Throwable -> L2e
        L5b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1119Qi.mo3814j():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002c A[Catch: all -> 0x002e, DONT_GENERATE, TryCatch #0 {all -> 0x002e, blocks: (B:4:0x000a, B:6:0x000f, B:8:0x0013, B:10:0x0017, B:12:0x0021, B:18:0x002c, B:21:0x0031, B:25:0x003c, B:28:0x0040, B:30:0x004e, B:31:0x0075, B:35:0x006b, B:36:0x0077, B:37:0x007c, B:39:0x007d, B:40:0x007f, B:41:0x0080, B:42:0x0082, B:43:0x0083, B:44:0x0085), top: B:3:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0031 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:4:0x000a, B:6:0x000f, B:8:0x0013, B:10:0x0017, B:12:0x0021, B:18:0x002c, B:21:0x0031, B:25:0x003c, B:28:0x0040, B:30:0x004e, B:31:0x0075, B:35:0x006b, B:36:0x0077, B:37:0x007c, B:39:0x007d, B:40:0x007f, B:41:0x0080, B:42:0x0082, B:43:0x0083, B:44:0x0085), top: B:3:0x000a }] */
    @Override // p000.JX0
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo3815k(android.media.MediaCodec.BufferInfo r11) {
        /*
            r10 = this;
            MX0 r0 = r10.f12623c
            r0.mo1242f()
            Ti r0 = r10.f12622b
            java.lang.Object r1 = r0.f14925a
            monitor-enter(r1)
            java.lang.IllegalStateException r2 = r0.f14938n     // Catch: java.lang.Throwable -> L2e
            r3 = 0
            if (r2 != 0) goto L83
            android.media.MediaCodec$CodecException r2 = r0.f14934j     // Catch: java.lang.Throwable -> L2e
            if (r2 != 0) goto L80
            android.media.MediaCodec$CryptoException r2 = r0.f14935k     // Catch: java.lang.Throwable -> L2e
            if (r2 != 0) goto L7d
            long r2 = r0.f14936l     // Catch: java.lang.Throwable -> L2e
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 > 0) goto L28
            boolean r2 = r0.f14937m     // Catch: java.lang.Throwable -> L2e
            if (r2 == 0) goto L26
            goto L28
        L26:
            r2 = r3
            goto L29
        L28:
            r2 = r4
        L29:
            r5 = -1
            if (r2 == 0) goto L31
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2e
            return r5
        L2e:
            r0 = move-exception
            r11 = r0
            goto L86
        L31:
            Ow r2 = r0.f14929e     // Catch: java.lang.Throwable -> L2e
            int r6 = r2.f11260b     // Catch: java.lang.Throwable -> L2e
            int r7 = r2.f11261c     // Catch: java.lang.Throwable -> L2e
            if (r6 != r7) goto L3a
            r3 = r4
        L3a:
            if (r3 == 0) goto L3e
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2e
            return r5
        L3e:
            if (r6 == r7) goto L77
            java.lang.Object r3 = r2.f11263e     // Catch: java.lang.Throwable -> L2e
            int[] r3 = (int[]) r3     // Catch: java.lang.Throwable -> L2e
            r3 = r3[r6]     // Catch: java.lang.Throwable -> L2e
            int r6 = r6 + r4
            int r4 = r2.f11262d     // Catch: java.lang.Throwable -> L2e
            r4 = r4 & r6
            r2.f11260b = r4     // Catch: java.lang.Throwable -> L2e
            if (r3 < 0) goto L68
            android.media.MediaFormat r2 = r0.f14932h     // Catch: java.lang.Throwable -> L2e
            androidx.media3.common.util.Assertions.checkStateNotNull(r2)     // Catch: java.lang.Throwable -> L2e
            java.util.ArrayDeque r0 = r0.f14930f     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r0 = r0.remove()     // Catch: java.lang.Throwable -> L2e
            android.media.MediaCodec$BufferInfo r0 = (android.media.MediaCodec.BufferInfo) r0     // Catch: java.lang.Throwable -> L2e
            int r5 = r0.offset     // Catch: java.lang.Throwable -> L2e
            int r6 = r0.size     // Catch: java.lang.Throwable -> L2e
            long r7 = r0.presentationTimeUs     // Catch: java.lang.Throwable -> L2e
            int r9 = r0.flags     // Catch: java.lang.Throwable -> L2e
            r4 = r11
            r4.set(r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L2e
            goto L75
        L68:
            r11 = -2
            if (r3 != r11) goto L75
            java.util.ArrayDeque r11 = r0.f14931g     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r11 = r11.remove()     // Catch: java.lang.Throwable -> L2e
            android.media.MediaFormat r11 = (android.media.MediaFormat) r11     // Catch: java.lang.Throwable -> L2e
            r0.f14932h = r11     // Catch: java.lang.Throwable -> L2e
        L75:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2e
            return r3
        L77:
            java.lang.ArrayIndexOutOfBoundsException r11 = new java.lang.ArrayIndexOutOfBoundsException     // Catch: java.lang.Throwable -> L2e
            r11.<init>()     // Catch: java.lang.Throwable -> L2e
            throw r11     // Catch: java.lang.Throwable -> L2e
        L7d:
            r0.f14935k = r3     // Catch: java.lang.Throwable -> L2e
            throw r2     // Catch: java.lang.Throwable -> L2e
        L80:
            r0.f14934j = r3     // Catch: java.lang.Throwable -> L2e
            throw r2     // Catch: java.lang.Throwable -> L2e
        L83:
            r0.f14938n = r3     // Catch: java.lang.Throwable -> L2e
            throw r2     // Catch: java.lang.Throwable -> L2e
        L86:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2e
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1119Qi.mo3815k(android.media.MediaCodec$BufferInfo):int");
    }

    @Override // p000.JX0
    /* renamed from: l */
    public final void mo3816l(int i, boolean z) {
        this.f12621a.releaseOutputBuffer(i, z);
    }

    @Override // p000.JX0
    /* renamed from: m */
    public final ByteBuffer mo3817m(int i) {
        return this.f12621a.getOutputBuffer(i);
    }

    @Override // p000.JX0
    public final void release() {
        try {
            if (this.f12625e == 1) {
                this.f12623c.shutdown();
                C1310Ti c1310Ti = this.f12622b;
                synchronized (c1310Ti.f14925a) {
                    c1310Ti.f14937m = true;
                    c1310Ti.f14926b.quit();
                    c1310Ti.m7070a();
                }
            }
            this.f12625e = 2;
            if (this.f12624d) {
                return;
            }
            try {
                int i = Util.SDK_INT;
                if (i >= 30 && i < 33) {
                    this.f12621a.stop();
                }
            } finally {
            }
        } catch (Throwable th) {
            if (!this.f12624d) {
                try {
                    int i2 = Util.SDK_INT;
                    if (i2 >= 30 && i2 < 33) {
                        this.f12621a.stop();
                    }
                } finally {
                }
            }
            throw th;
        }
    }

    @Override // p000.JX0
    public final void setVideoScalingMode(int i) {
        this.f12621a.setVideoScalingMode(i);
    }
}
