package io.sentry.android.core.anr;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import io.sentry.C6878Y0;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7419x0;
import io.sentry.android.core.C6906I;
import io.sentry.android.core.InterfaceC6900F;
import io.sentry.android.core.RunnableC6909J0;
import io.sentry.android.core.RunnableC7022t;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.AbstractC7399o;
import io.sentry.util.C7385a;
import java.io.Closeable;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AnrProfilingIntegration implements InterfaceC7419x0, Closeable, InterfaceC6900F, Runnable {

    /* renamed from: h */
    public volatile C6939d f47878h;

    /* renamed from: j */
    public volatile SentryAndroidOptions f47880j;

    /* renamed from: n */
    public volatile Handler f47884n;

    /* renamed from: o */
    public volatile Thread f47885o;

    /* renamed from: a */
    public final AtomicBoolean f47871a = new AtomicBoolean(true);

    /* renamed from: b */
    public final RunnableC7022t f47872b = new RunnableC7022t(this, 8);

    /* renamed from: c */
    public final C7385a f47873c = new C7385a();

    /* renamed from: d */
    public final C7385a f47874d = new C7385a();

    /* renamed from: e */
    public volatile long f47875e = SystemClock.uptimeMillis();

    /* renamed from: f */
    public final AtomicInteger f47876f = new AtomicInteger();

    /* renamed from: g */
    public volatile EnumC6935a f47877g = EnumC6935a.IDLE;

    /* renamed from: i */
    public volatile ILogger f47879i = C6878Y0.f47582a;

    /* renamed from: k */
    public volatile Thread f47881k = null;

    /* renamed from: l */
    public volatile boolean f47882l = false;

    /* renamed from: m */
    public volatile boolean f47883m = false;

    /* renamed from: io.sentry.android.core.anr.AnrProfilingIntegration$a */
    public enum EnumC6935a {
        IDLE,
        SUSPICIOUS,
        ANR_DETECTED
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        this.f47880j = sentryAndroidOptions;
        this.f47879i = sentryAndroidOptions.getLogger();
        if (this.f47880j.isAnrProfilingEnabled()) {
            if (this.f47880j.getCacheDirPath() == null) {
                this.f47879i.mo30505i(EnumC7361t2.WARNING, "ANR Profiling is enabled but cacheDirPath is not set", new Object[0]);
                return;
            }
            Looper mainLooper = Looper.getMainLooper();
            this.f47885o = mainLooper.getThread();
            this.f47884n = new Handler(mainLooper);
            AbstractC7386b.m31260a("AnrProfiling");
            C6906I.f47714e.m30716c(this);
        }
    }

    /* renamed from: c */
    public final void m30799c(Thread thread) {
        long uptimeMillis = SystemClock.uptimeMillis() - this.f47875e;
        if (uptimeMillis < 1000) {
            this.f47877g = EnumC6935a.IDLE;
            this.f47882l = false;
        }
        if (this.f47877g == EnumC6935a.IDLE && uptimeMillis > 1000) {
            ILogger iLogger = this.f47879i;
            EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
            if (iLogger.mo30506k(enumC7361t2)) {
                this.f47879i.mo30505i(enumC7361t2, "ANR: main thread is suspicious", new Object[0]);
            }
            this.f47877g = EnumC6935a.SUSPICIOUS;
            SentryAndroidOptions sentryAndroidOptions = this.f47880j;
            Double anrProfilingSampleRate = sentryAndroidOptions != null ? sentryAndroidOptions.getAnrProfilingSampleRate() : null;
            if (anrProfilingSampleRate != null && AbstractC7399o.m31303a().m31300c() < anrProfilingSampleRate.doubleValue()) {
                this.f47882l = true;
            }
            if (this.f47882l) {
                this.f47876f.set(0);
                m30800h().f47899a.clear();
            }
        }
        if (this.f47882l && (this.f47877g == EnumC6935a.SUSPICIOUS || this.f47877g == EnumC6935a.ANR_DETECTED)) {
            if (this.f47876f.get() < 151) {
                long uptimeMillis2 = SystemClock.uptimeMillis();
                C6941f c6941f = new C6941f(System.currentTimeMillis(), thread.getStackTrace());
                long uptimeMillis3 = SystemClock.uptimeMillis() - uptimeMillis2;
                ILogger iLogger2 = this.f47879i;
                EnumC7361t2 enumC7361t22 = EnumC7361t2.DEBUG;
                if (iLogger2.mo30506k(enumC7361t22)) {
                    this.f47879i.mo30505i(enumC7361t22, AbstractC9327Mm1.m4806m(uptimeMillis3, "AnrWatchdog: capturing main thread stacktrace took ", "ms"), new Object[0]);
                }
                if (this.f47871a.get()) {
                    this.f47876f.incrementAndGet();
                    m30800h().f47899a.mo30983h0(c6941f);
                }
            } else {
                ILogger iLogger3 = this.f47879i;
                EnumC7361t2 enumC7361t23 = EnumC7361t2.DEBUG;
                if (iLogger3.mo30506k(enumC7361t23)) {
                    this.f47879i.mo30505i(enumC7361t23, "ANR: reached maximum number of collected stack traces, skipping further collection", new Object[0]);
                }
            }
        }
        if (this.f47877g != EnumC6935a.SUSPICIOUS || uptimeMillis <= 4000) {
            return;
        }
        ILogger iLogger4 = this.f47879i;
        EnumC7361t2 enumC7361t24 = EnumC7361t2.DEBUG;
        if (iLogger4.mo30506k(enumC7361t24)) {
            this.f47879i.mo30505i(enumC7361t24, "ANR: main thread ANR threshold reached", new Object[0]);
        }
        this.f47877g = EnumC6935a.ANR_DETECTED;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f47871a.set(false);
        C6906I.f47714e.m30719h(this);
        Handler handler = this.f47884n;
        if (handler != null) {
            handler.removeCallbacks(this.f47872b);
        }
        Thread thread = this.f47881k;
        if (thread != null) {
            synchronized (this) {
                notifyAll();
            }
            thread.interrupt();
        }
        SentryAndroidOptions sentryAndroidOptions = this.f47880j;
        C7385a c7385a = this.f47874d;
        c7385a.m31259c();
        try {
            C6939d c6939d = this.f47878h;
            this.f47878h = null;
            c7385a.close();
            if (sentryAndroidOptions != null) {
                try {
                    sentryAndroidOptions.getExecutorService().submit(new RunnableC6909J0(1, this, c6939d));
                } catch (Throwable unused) {
                    this.f47879i.mo30505i(EnumC7361t2.WARNING, "Failed to submit AnrProfileManager close", new Object[0]);
                }
            }
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.android.core.InterfaceC6900F
    /* renamed from: e */
    public final void mo30707e() {
        if (this.f47871a.get()) {
            C7385a c7385a = this.f47873c;
            c7385a.m31259c();
            try {
                if (this.f47883m) {
                    c7385a.close();
                    return;
                }
                this.f47883m = true;
                this.f47872b.run();
                Thread thread = this.f47881k;
                if (thread != null && thread.isAlive()) {
                    synchronized (this) {
                        notifyAll();
                    }
                }
                if (thread == null || !thread.isAlive()) {
                    Thread thread2 = new Thread(this, "AnrProfilingIntegration");
                    thread2.setDaemon(true);
                    thread2.start();
                    this.f47881k = thread2;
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
    }

    @Override // io.sentry.android.core.InterfaceC6900F
    /* renamed from: g */
    public final void mo30708g() {
        if (this.f47871a.get()) {
            C7385a c7385a = this.f47873c;
            c7385a.m31259c();
            try {
                this.f47883m = false;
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
    }

    /* renamed from: h */
    public final C6939d m30800h() {
        C7385a c7385a = this.f47874d;
        c7385a.m31259c();
        try {
            if (this.f47878h == null) {
                SentryAndroidOptions sentryAndroidOptions = this.f47880j;
                AbstractC7386b.m31279t(sentryAndroidOptions, "Options can't be null");
                String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
                if (cacheDirPath == null) {
                    throw new IllegalStateException("cacheDirPath is required for ANR profiling");
                }
                File file = new File(cacheDirPath);
                AbstractC6940e.m30802b(file);
                this.f47878h = new C6939d(sentryAndroidOptions, new File(file, "anr_profile"));
            }
            C6939d c6939d = this.f47878h;
            c7385a.close();
            return c6939d;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = this.f47884n;
        Thread thread = this.f47885o;
        if (handler == null || thread == null) {
            return;
        }
        while (this.f47871a.get() && !Thread.currentThread().isInterrupted()) {
            try {
                try {
                    if (this.f47883m) {
                        m30799c(thread);
                        handler.removeCallbacks(this.f47872b);
                        handler.post(this.f47872b);
                        Thread.sleep(66L);
                    } else {
                        synchronized (this) {
                            while (!this.f47883m && this.f47871a.get()) {
                                try {
                                    wait();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        this.f47872b.run();
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            } catch (Throwable th2) {
                this.f47879i.mo30504f(EnumC7361t2.WARNING, "Failed to execute AnrStacktraceIntegration", th2);
                return;
            }
        }
    }
}
