package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import io.sentry.C6832M1;
import io.sentry.EnumC7236l3;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7419x0;
import io.sentry.android.core.internal.gestures.C6967h;
import io.sentry.android.core.internal.gestures.GestureDetectorOnGestureListenerC6966g;
import io.sentry.android.core.internal.gestures.WindowCallbackC6961b;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7392h;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p000.FN0;
import p000.XN0;
import p000.ZN0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class UserInteractionIntegration implements InterfaceC7419x0, Closeable, Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final Application f47830a;

    /* renamed from: b */
    public C6832M1 f47831b;

    /* renamed from: e */
    public final WeakHashMap f47834e = new WeakHashMap();

    /* renamed from: f */
    public final Object f47835f = new Object();

    /* renamed from: c */
    public SentryAndroidOptions f47832c;

    /* renamed from: d */
    public final boolean f47833d = C7392h.m31293a(this.f47832c, "androidx.lifecycle.Lifecycle");

    public UserInteractionIntegration(Application application) {
        this.f47830a = application;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        this.f47832c = sentryAndroidOptions;
        this.f47831b = C6832M1.f47488a;
        boolean z = sentryAndroidOptions.isEnableUserInteractionBreadcrumbs() || this.f47832c.isEnableUserInteractionTracing();
        ILogger logger = this.f47832c.getLogger();
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        logger.mo30505i(enumC7361t2, "UserInteractionIntegration enabled: %s", Boolean.valueOf(z));
        if (z) {
            this.f47830a.registerActivityLifecycleCallbacks(this);
            this.f47832c.getLogger().mo30505i(enumC7361t2, "UserInteractionIntegration installed.", new Object[0]);
            AbstractC7386b.m31260a("UserInteraction");
            if (this.f47833d) {
                Activity m30777a = C6926T.f47825b.m30777a();
                if ((m30777a instanceof XN0) && ((ZN0) ((XN0) m30777a).getLifecycle()).f19234d == FN0.f4192e) {
                    m30780c(m30777a);
                }
            }
        }
    }

    /* renamed from: c */
    public final void m30780c(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            SentryAndroidOptions sentryAndroidOptions = this.f47832c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Window was null in startTracking", new Object[0]);
                return;
            }
            return;
        }
        if (this.f47831b == null || this.f47832c == null) {
            return;
        }
        synchronized (this.f47835f) {
            try {
                WeakReference weakReference = (WeakReference) this.f47834e.get(window);
                if (weakReference == null || weakReference.get() == null) {
                    Window.Callback callback = window.getCallback();
                    if (callback == null) {
                        callback = new WindowCallbackC6961b();
                    }
                    C6967h c6967h = new C6967h(callback, activity, new GestureDetectorOnGestureListenerC6966g(activity, this.f47831b, this.f47832c), this.f47832c);
                    window.setCallback(c6967h);
                    synchronized (this.f47835f) {
                        this.f47834e.put(window, new WeakReference(c6967h));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList;
        this.f47830a.unregisterActivityLifecycleCallbacks(this);
        synchronized (this.f47835f) {
            arrayList = new ArrayList(this.f47834e.keySet());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Window window = (Window) it.next();
            if (window != null) {
                m30781e(window);
            }
        }
        synchronized (this.f47835f) {
            this.f47834e.clear();
        }
        SentryAndroidOptions sentryAndroidOptions = this.f47832c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "UserInteractionIntegration removed.", new Object[0]);
        }
    }

    /* renamed from: e */
    public final void m30781e(Window window) {
        C6967h c6967h;
        Window.Callback callback = window.getCallback();
        if (callback instanceof C6967h) {
            C6967h c6967h2 = (C6967h) callback;
            c6967h2.f48007g = true;
            c6967h2.f48003c.m30818d(EnumC7236l3.CANCELLED);
            c6967h2.f48004d.m30814a();
            Window.Callback callback2 = c6967h2.f48002b;
            if (callback2 instanceof WindowCallbackC6961b) {
                window.setCallback(null);
            } else {
                window.setCallback(callback2);
            }
            synchronized (this.f47835f) {
                this.f47834e.remove(window);
            }
            return;
        }
        synchronized (this.f47835f) {
            try {
                WeakReference weakReference = (WeakReference) this.f47834e.remove(window);
                c6967h = weakReference != null ? (C6967h) weakReference.get() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c6967h != null) {
            c6967h.f48007g = true;
            c6967h.f48003c.m30818d(EnumC7236l3.CANCELLED);
            c6967h.f48004d.m30814a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            m30781e(window);
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = this.f47832c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Window was null in stopTracking", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m30780c(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
