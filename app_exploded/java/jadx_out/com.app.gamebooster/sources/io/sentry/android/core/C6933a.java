package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Handler;
import android.os.SystemClock;
import io.sentry.AbstractC6855S1;
import io.sentry.C6787B0;
import io.sentry.C7230k2;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.exception.ExceptionMechanismException;
import io.sentry.protocol.C7296o;
import io.sentry.util.AbstractC7386b;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC8323vk;
import p000.GD0;
import p000.Zn2;

/* renamed from: io.sentry.android.core.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6933a extends Thread {

    /* renamed from: a */
    public final boolean f47855a;

    /* renamed from: b */
    public final C6954g f47856b;

    /* renamed from: c */
    public final C6926T f47857c;

    /* renamed from: d */
    public final C6787B0 f47858d;

    /* renamed from: e */
    public final long f47859e;

    /* renamed from: f */
    public final long f47860f;

    /* renamed from: g */
    public final ILogger f47861g;

    /* renamed from: h */
    public volatile long f47862h;

    /* renamed from: i */
    public final AtomicBoolean f47863i;

    /* renamed from: j */
    public final Context f47864j;

    /* renamed from: k */
    public final Zn2 f47865k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6933a(long j, boolean z, C6954g c6954g, ILogger iLogger, Context context) {
        super("|ANR-WatchDog|");
        C6787B0 c6787b0 = new C6787B0(5);
        C6926T c6926t = new C6926T(3);
        this.f47862h = 0L;
        this.f47863i = new AtomicBoolean(false);
        this.f47858d = c6787b0;
        this.f47860f = j;
        this.f47859e = 500L;
        this.f47855a = z;
        this.f47856b = c6954g;
        this.f47861g = iLogger;
        this.f47857c = c6926t;
        this.f47864j = context;
        this.f47865k = new Zn2(this, c6787b0);
        if (j < 1000) {
            throw new IllegalArgumentException(String.format("ANRWatchDog: timeoutIntervalMillis has to be at least %d ms", 1000L));
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        List<ActivityManager.ProcessErrorStateInfo> list;
        this.f47865k.run();
        while (!isInterrupted()) {
            ((Handler) this.f47857c.f47826a).post(this.f47865k);
            try {
                Thread.sleep(this.f47859e);
                this.f47858d.getClass();
                if (SystemClock.uptimeMillis() - this.f47862h > this.f47860f) {
                    if (this.f47855a || !(Debug.isDebuggerConnected() || Debug.waitingForDebugger())) {
                        ActivityManager activityManager = (ActivityManager) this.f47864j.getSystemService("activity");
                        if (activityManager != null) {
                            try {
                                list = activityManager.getProcessesInErrorState();
                            } catch (Throwable th) {
                                this.f47861g.mo30504f(EnumC7361t2.ERROR, "Error getting ActivityManager#getProcessesInErrorState.", th);
                                list = null;
                            }
                            if (list != null) {
                                Iterator<ActivityManager.ProcessErrorStateInfo> it = list.iterator();
                                while (it.hasNext()) {
                                    if (it.next().condition == 2) {
                                    }
                                }
                            }
                        }
                        if (this.f47863i.compareAndSet(false, true)) {
                            ApplicationNotResponding applicationNotResponding = new ApplicationNotResponding(GD0.m2527i(this.f47860f, " ms.", new StringBuilder("Application Not Responding for at least ")), ((Handler) this.f47857c.f47826a).getLooper().getThread());
                            C6954g c6954g = this.f47856b;
                            Object obj = c6954g.f47940b;
                            SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) c6954g.f47941c;
                            C6933a c6933a = AnrIntegration.f47662e;
                            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "ANR triggered with message: %s", applicationNotResponding.getMessage());
                            boolean equals = Boolean.TRUE.equals(C6906I.f47714e.f47718d);
                            String str = "ANR for at least " + sentryAndroidOptions.getAnrTimeoutIntervalMillis() + " ms.";
                            if (equals) {
                                str = AbstractC8323vk.m35202m("Background ", str);
                            }
                            Thread thread = applicationNotResponding.f47679a;
                            ApplicationNotResponding applicationNotResponding2 = thread == null ? new ApplicationNotResponding(str) : new ApplicationNotResponding(str, thread);
                            C7296o c7296o = new C7296o();
                            c7296o.f49090a = "ANR";
                            C7230k2 c7230k2 = new C7230k2(new ExceptionMechanismException(c7296o, applicationNotResponding2, thread, true));
                            c7230k2.f48849u = EnumC7361t2.ERROR;
                            AbstractC6855S1.m30601d().mo30572w(c7230k2, AbstractC7386b.m31265f(new C6892B(equals)));
                        }
                    } else {
                        this.f47861g.mo30505i(EnumC7361t2.DEBUG, "An ANR was detected but ignored because the debugger is connected.", new Object[0]);
                        this.f47863i.set(true);
                    }
                }
            } catch (InterruptedException e) {
                try {
                    Thread.currentThread().interrupt();
                    this.f47861g.mo30505i(EnumC7361t2.WARNING, "Interrupted: %s", e.getMessage());
                    return;
                } catch (SecurityException unused) {
                    this.f47861g.mo30505i(EnumC7361t2.WARNING, "Failed to interrupt due to SecurityException: %s", e.getMessage());
                    return;
                }
            }
        }
    }
}
