package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.ironsource.C5126m4;
import io.sentry.C6826L;
import io.sentry.C6832M1;
import io.sentry.C7176g;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7419x0;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.io.Closeable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ActivityBreadcrumbsIntegration implements InterfaceC7419x0, Closeable, Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final Application f47636a;

    /* renamed from: b */
    public C6832M1 f47637b;

    /* renamed from: c */
    public boolean f47638c;

    /* renamed from: d */
    public final C7385a f47639d = new C7385a();

    public ActivityBreadcrumbsIntegration(Application application) {
        this.f47636a = application;
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        this.f47637b = C6832M1.f47488a;
        this.f47638c = sentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs();
        ILogger logger = sentryAndroidOptions.getLogger();
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        logger.mo30505i(enumC7361t2, "ActivityBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f47638c));
        if (this.f47638c) {
            this.f47636a.registerActivityLifecycleCallbacks(this);
            sentryAndroidOptions.getLogger().mo30505i(enumC7361t2, "ActivityBreadcrumbIntegration installed.", new Object[0]);
            AbstractC7386b.m31260a("ActivityBreadcrumbs");
        }
    }

    /* renamed from: c */
    public final void m30689c(Activity activity, String str) {
        if (this.f47637b == null) {
            return;
        }
        C7176g c7176g = new C7176g();
        c7176g.f48728e = "navigation";
        c7176g.m31122d(str, "state");
        c7176g.m31122d(activity.getClass().getSimpleName(), "screen");
        c7176g.f48730g = "ui.lifecycle";
        c7176g.f48732i = EnumC7361t2.INFO;
        C6826L c6826l = new C6826L();
        c6826l.m30526d(activity, "android:activity");
        this.f47637b.mo30558h(c7176g, c6826l);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f47638c) {
            this.f47636a.unregisterActivityLifecycleCallbacks(this);
            C6832M1 c6832m1 = this.f47637b;
            if (c6832m1 != null) {
                c6832m1.mo30560j().getLogger().mo30505i(EnumC7361t2.DEBUG, "ActivityBreadcrumbsIntegration removed.", new Object[0]);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C7385a c7385a = this.f47639d;
        c7385a.m31259c();
        try {
            m30689c(activity, "created");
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C7385a c7385a = this.f47639d;
        c7385a.m31259c();
        try {
            m30689c(activity, "destroyed");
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C7385a c7385a = this.f47639d;
        c7385a.m31259c();
        try {
            m30689c(activity, "paused");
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C7385a c7385a = this.f47639d;
        c7385a.m31259c();
        try {
            m30689c(activity, "resumed");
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C7385a c7385a = this.f47639d;
        c7385a.m31259c();
        try {
            m30689c(activity, "saveInstanceState");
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        C7385a c7385a = this.f47639d;
        c7385a.m31259c();
        try {
            m30689c(activity, C5126m4.i.f35966g0);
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        C7385a c7385a = this.f47639d;
        c7385a.m31259c();
        try {
            m30689c(activity, C5126m4.i.f35974k0);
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
