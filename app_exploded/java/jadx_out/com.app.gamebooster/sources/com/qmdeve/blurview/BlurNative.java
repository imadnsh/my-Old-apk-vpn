package com.qmdeve.blurview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Process;
import android.os.Trace;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p000.AbstractC13263th0;
import p000.RunnableC6456dp;
import p000.RunnableC7512k5;
import p000.ThreadFactoryC2001cD;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class BlurNative implements Blur {
    private static final Paint COPY_SRC_PAINT;
    private static Boolean DEBUG = null;
    private static final ExecutorService EXECUTOR;
    private static final int MAX_RADIUS = 100;
    private static final int MIN_RADIUS = 2;
    private static final int THREAD_COUNT;
    private final AtomicBoolean isBlurring = new AtomicBoolean(false);
    private float radius = 100.0f;
    private int blurRounds = 2;

    static {
        int max = Math.max(2, Math.min(5, Runtime.getRuntime().availableProcessors()));
        THREAD_COUNT = max;
        EXECUTOR = Executors.newFixedThreadPool(max, new ThreadFactoryC2001cD(3, new AtomicInteger(0)));
        System.loadLibrary("QmBlur");
        Paint paint = new Paint();
        COPY_SRC_PAINT = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        DEBUG = null;
    }

    public static native void blur(Object obj, int i, int i2, int i3, int i4, int i5);

    private static float clamp(float f) {
        return Math.max(2.0f, Math.min(100.0f, f));
    }

    private void doBlurRound(Bitmap bitmap, int i, int i2) {
        int i3;
        AbstractC13263th0.m34717h(i == 1 ? "BlurNative.passH" : "BlurNative.passV");
        try {
            int i4 = (int) this.radius;
            int i5 = THREAD_COUNT;
            if (i5 == 1) {
                blur(bitmap, i4, 1, 0, i, i2);
                Trace.endSection();
                return;
            }
            Bitmap bitmap2 = bitmap;
            CountDownLatch countDownLatch = new CountDownLatch(i5 - 1);
            int i6 = 1;
            while (true) {
                i3 = THREAD_COUNT;
                if (i6 >= i3) {
                    break;
                }
                ExecutorService executorService = EXECUTOR;
                int i7 = i4;
                Bitmap bitmap3 = bitmap2;
                RunnableC6456dp runnableC6456dp = new RunnableC6456dp(bitmap3, i7, i6, i, i2, countDownLatch);
                bitmap2 = bitmap3;
                i4 = i7;
                executorService.execute(runnableC6456dp);
                i6++;
            }
            blur(bitmap2, i4, i3, 0, i, i2);
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public static boolean isDebug(Context context) {
        if (DEBUG == null && context != null) {
            DEBUG = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
        }
        return Boolean.TRUE.equals(DEBUG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$doBlurRound$2(Bitmap bitmap, int i, int i2, int i3, int i4, CountDownLatch countDownLatch) {
        try {
            try {
                blur(bitmap, i, THREAD_COUNT, i2, i3, i4);
                countDownLatch.countDown();
            } catch (Exception e) {
                if (Boolean.TRUE.equals(DEBUG)) {
                    e.printStackTrace();
                }
                countDownLatch.countDown();
            }
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(Runnable runnable) {
        Process.setThreadPriority(0);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$static$1(AtomicInteger atomicInteger, Runnable runnable) {
        Thread thread = new Thread(new RunnableC7512k5(runnable, 12), "NativeBlur-" + atomicInteger.getAndIncrement());
        thread.setDaemon(true);
        return thread;
    }

    @Override // com.qmdeve.blurview.Blur
    public void blur(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap2 == null || bitmap.isRecycled() || bitmap2.isRecycled() || !this.isBlurring.compareAndSet(false, true)) {
            return;
        }
        try {
            if (bitmap != bitmap2) {
                try {
                    AbstractC13263th0.m34717h("BlurNative.copyInput");
                    try {
                        new Canvas(bitmap2).drawBitmap(bitmap, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, COPY_SRC_PAINT);
                        Trace.endSection();
                    } finally {
                        Trace.endSection();
                    }
                } catch (Exception e) {
                    if (Boolean.TRUE.equals(DEBUG)) {
                        e.printStackTrace();
                    }
                }
            }
            AbstractC13263th0.m34717h("BlurNative.blurPass");
            doBlurRound(bitmap2, 1, this.blurRounds);
            doBlurRound(bitmap2, 2, this.blurRounds);
            this.isBlurring.set(false);
        } catch (Throwable th) {
            this.isBlurring.set(false);
            throw th;
        }
    }

    public int getBlurRounds() {
        return this.blurRounds;
    }

    @Override // com.qmdeve.blurview.Blur
    public boolean prepare(Bitmap bitmap, float f) {
        this.radius = clamp(f);
        return true;
    }

    @Override // com.qmdeve.blurview.Blur
    public void release() {
    }

    public void setBlurRounds(int i) {
        this.blurRounds = Math.max(1, Math.min(15, i));
    }
}
