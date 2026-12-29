package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.os.Bundle;
import io.sentry.C6787B0;
import io.sentry.C6878Y0;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC7253n2;
import io.sentry.InterfaceC7419x0;
import io.sentry.util.AbstractC7386b;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p000.C10502cl2;
import p000.RunnableC11336hr2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FeedbackShakeIntegration implements InterfaceC7419x0, Closeable, Application.ActivityLifecycleCallbacks, InterfaceC7253n2 {

    /* renamed from: a */
    public final Application f47692a;

    /* renamed from: c */
    public SentryAndroidOptions f47694c;

    /* renamed from: e */
    public volatile WeakReference f47696e;

    /* renamed from: d */
    public volatile boolean f47695d = false;

    /* renamed from: f */
    public final CopyOnWriteArrayList f47697f = new CopyOnWriteArrayList();

    /* renamed from: g */
    public final C6787B0 f47698g = new C6787B0(14);

    /* renamed from: b */
    public final C6903G0 f47693b = new C6903G0(C6878Y0.f47582a);

    public FeedbackShakeIntegration(Application application) {
        this.f47692a = application;
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        this.f47694c = sentryAndroidOptions;
        sentryAndroidOptions.getFeedbackOptions().f48905i = this;
        if (sentryAndroidOptions.getFeedbackOptions().f48903g) {
            synchronized (this) {
                SentryAndroidOptions sentryAndroidOptions2 = this.f47694c;
                if (!this.f47695d && sentryAndroidOptions2 != null) {
                    this.f47695d = true;
                    C6903G0 c6903g0 = this.f47693b;
                    synchronized (c6903g0) {
                        c6903g0.f47707g = false;
                    }
                    try {
                        sentryAndroidOptions2.getExecutorService().submit(new RunnableC11336hr2(28, this, sentryAndroidOptions2));
                    } catch (Throwable th) {
                        sentryAndroidOptions2.getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to submit shake detector initialization.", th);
                    }
                    AbstractC7386b.m31260a("FeedbackShake");
                    this.f47692a.registerActivityLifecycleCallbacks(this);
                    sentryAndroidOptions2.getLogger().mo30505i(EnumC7361t2.DEBUG, "FeedbackShakeIntegration installed.", new Object[0]);
                    Activity m30777a = C6926T.f47825b.m30777a();
                    if (m30777a != null) {
                        this.f47696e = new WeakReference(m30777a);
                        m30711h(m30777a);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public final boolean m30709c(Activity activity) {
        Iterator it = this.f47697f.iterator();
        while (it.hasNext()) {
            C6945c0 c6945c0 = (C6945c0) it.next();
            if (c6945c0.f47915b.get() != null && c6945c0.f47914a.get() == activity) {
                return true;
            }
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            if (this.f47695d) {
                this.f47695d = false;
                this.f47692a.unregisterActivityLifecycleCallbacks(this);
                this.f47693b.m30712a();
                this.f47696e = null;
            }
        }
        this.f47697f.clear();
    }

    @Override // io.sentry.InterfaceC7253n2
    /* renamed from: e */
    public final boolean mo30596e() {
        return this.f47695d;
    }

    /* renamed from: g */
    public final void m30710g(AlertDialogC6913L0 alertDialogC6913L0) {
        boolean z;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f47697f;
        Iterator it = copyOnWriteArrayList.iterator();
        loop0: while (true) {
            z = false;
            while (it.hasNext()) {
                C6945c0 c6945c0 = (C6945c0) it.next();
                Dialog dialog = (Dialog) c6945c0.f47915b.get();
                if (dialog == alertDialogC6913L0) {
                    if (copyOnWriteArrayList.remove(c6945c0) || z) {
                        z = true;
                    }
                } else if (dialog == null) {
                    copyOnWriteArrayList.remove(c6945c0);
                }
            }
        }
        if (z) {
            WeakReference weakReference = this.f47696e;
            Activity activity = weakReference == null ? null : (Activity) weakReference.get();
            if (!this.f47695d || activity == null) {
                return;
            }
            m30711h(activity);
        }
    }

    /* renamed from: h */
    public final void m30711h(Activity activity) {
        if (this.f47694c == null) {
            return;
        }
        C6903G0 c6903g0 = this.f47693b;
        c6903g0.m30715d();
        if (m30709c(activity)) {
            return;
        }
        c6903g0.m30714c(activity, new C10502cl2(this, 16));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        WeakReference weakReference = this.f47696e;
        if (activity == (weakReference != null ? (Activity) weakReference.get() : null)) {
            this.f47693b.m30715d();
            this.f47696e = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f47696e = new WeakReference(activity);
        m30711h(activity);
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
