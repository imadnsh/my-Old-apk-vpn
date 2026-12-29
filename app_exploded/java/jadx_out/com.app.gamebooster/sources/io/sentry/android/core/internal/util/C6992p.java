package io.sentry.android.core.internal.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import android.view.Window;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.C6895C0;
import io.sentry.android.core.C6926T;
import io.sentry.android.core.RunnableC6909J0;
import io.sentry.config.AbstractC7152a;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.android.core.internal.util.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6992p implements Application.ActivityLifecycleCallbacks {

    /* renamed from: p */
    public static final long f48103p = TimeUnit.SECONDS.toNanos(1);

    /* renamed from: q */
    public static final long f48104q = TimeUnit.MILLISECONDS.toNanos(700);

    /* renamed from: r */
    public static final /* synthetic */ int f48105r = 0;

    /* renamed from: a */
    public final C6926T f48106a;

    /* renamed from: b */
    public final CopyOnWriteArraySet f48107b;

    /* renamed from: c */
    public final ILogger f48108c;

    /* renamed from: d */
    public volatile Handler f48109d;

    /* renamed from: e */
    public final C7385a f48110e;

    /* renamed from: f */
    public WeakReference f48111f;

    /* renamed from: g */
    public final ConcurrentHashMap f48112g;

    /* renamed from: h */
    public final boolean f48113h;

    /* renamed from: i */
    public final C6979c f48114i;

    /* renamed from: j */
    public final WindowOnFrameMetricsAvailableListenerC6988l f48115j;

    /* renamed from: k */
    public volatile Choreographer f48116k;

    /* renamed from: l */
    public volatile Field f48117l;

    /* renamed from: m */
    public long f48118m;

    /* renamed from: n */
    public long f48119n;

    /* renamed from: o */
    public final ConcurrentSkipListSet f48120o;

    /* JADX WARN: Type inference failed for: r4v4, types: [io.sentry.android.core.internal.util.l] */
    public C6992p(Context context, ILogger iLogger, final C6926T c6926t) {
        C6979c c6979c = new C6979c();
        this.f48107b = new CopyOnWriteArraySet();
        this.f48110e = new C7385a();
        this.f48112g = new ConcurrentHashMap();
        this.f48113h = false;
        this.f48118m = 0L;
        this.f48119n = 0L;
        this.f48120o = new ConcurrentSkipListSet();
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        AbstractC7386b.m31279t(iLogger, "Logger is required");
        this.f48108c = iLogger;
        AbstractC7386b.m31279t(c6926t, "BuildInfoProvider is required");
        this.f48106a = c6926t;
        this.f48114i = c6979c;
        if (context instanceof Application) {
            this.f48113h = true;
            ((Application) context).registerActivityLifecycleCallbacks(this);
            new Handler(Looper.getMainLooper()).post(new RunnableC6909J0(2, this, iLogger));
            this.f48115j = new Window.OnFrameMetricsAvailableListener() { // from class: io.sentry.android.core.internal.util.l
                /* JADX WARN: Removed duplicated region for block: B:25:0x00e8 A[LOOP:0: B:23:0x00e2->B:25:0x00e8, LOOP_END] */
                @Override // android.view.Window.OnFrameMetricsAvailableListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onFrameMetricsAvailable(android.view.Window r27, android.view.FrameMetrics r28, int r29) {
                    /*
                        Method dump skipped, instructions count: 252
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.internal.util.WindowOnFrameMetricsAvailableListenerC6988l.onFrameMetricsAvailable(android.view.Window, android.view.FrameMetrics, int):void");
                }
            };
        }
    }

    /* renamed from: a */
    public final C6895C0 m30842a(long j, long j2) {
        if (this.f48113h && j2 > j) {
            ConcurrentSkipListSet concurrentSkipListSet = this.f48120o;
            long j3 = 0;
            if (!concurrentSkipListSet.isEmpty()) {
                for (C6990n c6990n : concurrentSkipListSet.tailSet((ConcurrentSkipListSet) new C6990n(j))) {
                    if (c6990n.f48100a >= j2) {
                        break;
                    }
                    long j4 = c6990n.f48101b;
                    long max = Math.max(j4 - c6990n.f48102c, j);
                    long min = Math.min(j4, j2);
                    if (min > max) {
                        j3 = (min - max) + j3;
                    }
                }
            }
            return new C6895C0(j3 / 1.0E9d);
        }
        return new C6895C0(-1.0d);
    }

    /* renamed from: b */
    public final String m30843b(InterfaceC6991o interfaceC6991o) {
        if (!this.f48113h) {
            return null;
        }
        if (this.f48109d == null) {
            C7385a c7385a = this.f48110e;
            c7385a.m31259c();
            try {
                if (this.f48109d == null) {
                    HandlerThread handlerThread = new HandlerThread("io.sentry.android.core.internal.util.SentryFrameMetricsCollector");
                    handlerThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: io.sentry.android.core.internal.util.m
                        @Override // java.lang.Thread.UncaughtExceptionHandler
                        public final void uncaughtException(Thread thread, Throwable th) {
                            C6992p.this.f48108c.mo30504f(EnumC7361t2.ERROR, "Error during frames measurements.", th);
                        }
                    });
                    handlerThread.start();
                    this.f48109d = new Handler(handlerThread.getLooper());
                }
                c7385a.close();
            } catch (Throwable th) {
                try {
                    c7385a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        String m31052v = AbstractC7152a.m31052v();
        this.f48112g.put(m31052v, interfaceC6991o);
        m30845d();
        return m31052v;
    }

    /* renamed from: c */
    public final void m30844c(String str) {
        if (this.f48113h) {
            ConcurrentHashMap concurrentHashMap = this.f48112g;
            if (str != null) {
                concurrentHashMap.remove(str);
            }
            WeakReference weakReference = this.f48111f;
            Window window = weakReference != null ? (Window) weakReference.get() : null;
            if (window == null || !concurrentHashMap.isEmpty()) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new RunnableC6987k(this, window, 1));
        }
    }

    /* renamed from: d */
    public final void m30845d() {
        WeakReference weakReference = this.f48111f;
        Window window = weakReference != null ? (Window) weakReference.get() : null;
        if (window == null || !this.f48113h || this.f48112g.isEmpty() || this.f48109d == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new RunnableC6987k(this, window, 0));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Window window = activity.getWindow();
        WeakReference weakReference = this.f48111f;
        if (weakReference == null || weakReference.get() != window) {
            this.f48111f = new WeakReference(window);
            m30845d();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        new Handler(Looper.getMainLooper()).post(new RunnableC6987k(this, activity.getWindow(), 1));
        WeakReference weakReference = this.f48111f;
        if (weakReference == null || weakReference.get() != activity.getWindow()) {
            return;
        }
        this.f48111f = null;
    }
}
