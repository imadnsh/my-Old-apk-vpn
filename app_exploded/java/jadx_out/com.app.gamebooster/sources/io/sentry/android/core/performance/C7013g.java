package io.sentry.android.core.performance;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationStartInfo;
import android.content.ContentProvider;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.ironsource.C5266r2;
import io.sentry.AbstractC7120b2;
import io.sentry.C6878Y0;
import io.sentry.ILogger;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.android.core.C6926T;
import io.sentry.android.core.C6958i;
import io.sentry.android.core.C7032y;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.ViewTreeObserverOnDrawListenerC6984h;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.protocol.C7307w;
import io.sentry.util.C7385a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p000.AbstractC13097sg0;
import p000.C10502cl2;
import p000.O02;

/* renamed from: io.sentry.android.core.performance.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7013g extends AbstractC7007a {

    /* renamed from: z */
    public static volatile C7013g f48169z;

    /* renamed from: b */
    public volatile Boolean f48171b;

    /* renamed from: r */
    public volatile C10502cl2 f48187r;

    /* renamed from: s */
    public C7307w f48188s;

    /* renamed from: t */
    public String f48189t;

    /* renamed from: u */
    public String f48190u;

    /* renamed from: v */
    public AbstractC7120b2 f48191v;

    /* renamed from: w */
    public ApplicationStartInfo f48192w;

    /* renamed from: y */
    public static long f48168y = SystemClock.uptimeMillis();

    /* renamed from: A */
    public static final C7385a f48167A = new C7385a();

    /* renamed from: a */
    public EnumC7012f f48170a = EnumC7012f.UNKNOWN;

    /* renamed from: c */
    public volatile long f48172c = -1;

    /* renamed from: i */
    public C7032y f48178i = null;

    /* renamed from: j */
    public C6958i f48179j = null;

    /* renamed from: k */
    public O02 f48180k = null;

    /* renamed from: l */
    public boolean f48181l = false;

    /* renamed from: m */
    public volatile boolean f48182m = true;

    /* renamed from: n */
    public final AtomicInteger f48183n = new AtomicInteger();

    /* renamed from: o */
    public final AtomicBoolean f48184o = new AtomicBoolean(false);

    /* renamed from: p */
    public final AtomicBoolean f48185p = new AtomicBoolean(false);

    /* renamed from: q */
    public final AtomicBoolean f48186q = new AtomicBoolean(false);

    /* renamed from: x */
    public final C7213c f48193x = new C7213c(8);

    /* renamed from: d */
    public final C7014h f48173d = new C7014h();

    /* renamed from: e */
    public final C7014h f48174e = new C7014h();

    /* renamed from: f */
    public final C7014h f48175f = new C7014h();

    /* renamed from: g */
    public final HashMap f48176g = new HashMap();

    /* renamed from: h */
    public final ArrayList f48177h = new ArrayList();

    /* renamed from: c */
    public static C7013g m30851c() {
        if (f48169z == null) {
            C7385a c7385a = f48167A;
            c7385a.m31259c();
            try {
                if (f48169z == null) {
                    f48169z = new C7013g();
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
        return f48169z;
    }

    /* renamed from: e */
    public static void m30852e(ContentProvider contentProvider) {
        long uptimeMillis = SystemClock.uptimeMillis();
        C7014h c7014h = new C7014h();
        c7014h.m30865f(uptimeMillis);
        m30851c().f48176g.put(contentProvider, c7014h);
    }

    /* renamed from: f */
    public static void m30853f(ContentProvider contentProvider) {
        long uptimeMillis = SystemClock.uptimeMillis();
        C7014h c7014h = (C7014h) m30851c().f48176g.get(contentProvider);
        if (c7014h == null || !c7014h.m30862c()) {
            return;
        }
        c7014h.f48194a = contentProvider.getClass().getName().concat(".onCreate");
        c7014h.f48197d = uptimeMillis;
    }

    /* renamed from: a */
    public final String m30854a() {
        int reason;
        ApplicationStartInfo applicationStartInfo = this.f48192w;
        if (applicationStartInfo == null || Build.VERSION.SDK_INT < 35) {
            return null;
        }
        reason = applicationStartInfo.getReason();
        switch (reason) {
            case 0:
                return "alarm";
            case 1:
                return "backup";
            case 2:
                return "boot_complete";
            case 3:
                return "broadcast";
            case 4:
                return Constants.CONTENT_PROVIDER;
            case 5:
                return "job";
            case 6:
                return "launcher";
            case 7:
                return "launcher_recents";
            case 8:
                return C5266r2.f37146d;
            case 9:
                return Constants.PUSH;
            case 10:
                return "service";
            case 11:
                return "start_activity";
            default:
                return null;
        }
    }

    /* renamed from: b */
    public final C7014h m30855b(SentryAndroidOptions sentryAndroidOptions) {
        if (this.f48170a != EnumC7012f.UNKNOWN && Boolean.TRUE.equals(this.f48171b)) {
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                C7014h c7014h = this.f48173d;
                if (c7014h.m30863d() && c7014h.m30860a() <= TimeUnit.MINUTES.toMillis(1L)) {
                    return c7014h;
                }
            }
            C7014h c7014h2 = this.f48174e;
            if (c7014h2.m30863d() && c7014h2.m30860a() <= TimeUnit.MINUTES.toMillis(1L)) {
                return c7014h2;
            }
        }
        return new C7014h();
    }

    /* renamed from: d */
    public final void m30856d() {
        this.f48182m = false;
        this.f48176g.clear();
        this.f48177h.clear();
        C7385a c7385a = (C7385a) this.f48193x.f48805b;
        c7385a.m31259c();
        c7385a.close();
    }

    /* renamed from: g */
    public final synchronized void m30857g() {
        if (!this.f48184o.getAndSet(true)) {
            C7013g m30851c = m30851c();
            C7014h c7014h = m30851c.f48174e;
            c7014h.getClass();
            c7014h.f48197d = SystemClock.uptimeMillis();
            C7014h c7014h2 = m30851c.f48173d;
            c7014h2.getClass();
            c7014h2.f48197d = SystemClock.uptimeMillis();
        }
    }

    /* renamed from: h */
    public final void m30858h(Application application) {
        ActivityManager activityManager;
        List historicalProcessStartReasons;
        int startupState;
        int startType;
        int reason;
        if (this.f48181l) {
            return;
        }
        this.f48181l = true;
        Boolean bool = null;
        this.f48171b = null;
        application.registerActivityLifecycleCallbacks(f48169z);
        if (Build.VERSION.SDK_INT >= 35 && (activityManager = (ActivityManager) application.getSystemService("activity")) != null) {
            try {
                historicalProcessStartReasons = activityManager.getHistoricalProcessStartReasons(1);
                if (!historicalProcessStartReasons.isEmpty()) {
                    ApplicationStartInfo m34289c = AbstractC13097sg0.m34289c(historicalProcessStartReasons.get(0));
                    this.f48192w = m34289c;
                    startupState = m34289c.getStartupState();
                    if (startupState == 0) {
                        startType = m34289c.getStartType();
                        if (startType == 1) {
                            this.f48170a = EnumC7012f.COLD;
                        } else {
                            this.f48170a = EnumC7012f.WARM;
                        }
                        reason = m34289c.getReason();
                        switch (reason) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 9:
                            case 10:
                                bool = Boolean.FALSE;
                                break;
                            case 6:
                            case 7:
                            case 11:
                                bool = Boolean.TRUE;
                                break;
                        }
                        this.f48171b = bool;
                    }
                }
            } catch (RuntimeException e) {
                Log.w("AppStartMetrics", e);
            }
        }
        if (this.f48171b == null) {
            this.f48171b = Boolean.valueOf(AbstractC6925S.m30760q());
        }
        if ((this.f48170a == EnumC7012f.UNKNOWN || this.f48187r != null) && this.f48185p.compareAndSet(false, true)) {
            Looper.getMainLooper().getQueue().addIdleHandler(new C7011e(this));
        }
    }

    /* renamed from: i */
    public final void m30859i(long j) {
        C7014h c7014h = this.f48173d;
        if (c7014h.m30863d()) {
            if (c7014h.m30862c()) {
                c7014h.f48197d = j;
            }
        } else {
            C7014h c7014h2 = this.f48174e;
            if (c7014h2.m30863d() && c7014h2.m30862c()) {
                c7014h2.f48197d = j;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        long uptimeMillis = SystemClock.uptimeMillis();
        C6926T.f47825b.m30779e(activity);
        if (this.f48183n.incrementAndGet() == 1 && !this.f48184o.get()) {
            long uptimeMillis2 = SystemClock.uptimeMillis() - this.f48173d.f48196c;
            if (!Boolean.TRUE.equals(this.f48171b) || uptimeMillis2 > TimeUnit.MINUTES.toMillis(1L)) {
                C7385a c7385a = (C7385a) this.f48193x.f48805b;
                c7385a.m31259c();
                c7385a.close();
                this.f48170a = EnumC7012f.WARM;
                this.f48182m = true;
                C7014h c7014h = this.f48173d;
                c7014h.f48194a = null;
                c7014h.f48196c = 0L;
                c7014h.f48197d = 0L;
                c7014h.f48195b = 0L;
                c7014h.m30865f(uptimeMillis);
                f48168y = uptimeMillis;
                this.f48176g.clear();
                C7014h c7014h2 = this.f48175f;
                c7014h2.f48194a = null;
                c7014h2.f48196c = 0L;
                c7014h2.f48197d = 0L;
                c7014h2.f48195b = 0L;
            } else if (this.f48170a == EnumC7012f.UNKNOWN) {
                if (bundle != null) {
                    this.f48170a = EnumC7012f.WARM;
                } else if (this.f48172c == -1 || uptimeMillis <= this.f48172c) {
                    this.f48170a = EnumC7012f.COLD;
                } else {
                    this.f48170a = EnumC7012f.WARM;
                }
            }
        }
        this.f48171b = Boolean.TRUE;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C6926T c6926t = C6926T.f47825b;
        WeakReference weakReference = (WeakReference) c6926t.f47826a;
        if (weakReference == null || weakReference.get() == activity) {
            c6926t.f47826a = null;
        }
        int decrementAndGet = this.f48183n.decrementAndGet();
        if (decrementAndGet < 0) {
            this.f48183n.set(0);
            decrementAndGet = 0;
        }
        if (decrementAndGet != 0 || activity.isChangingConfigurations()) {
            return;
        }
        this.f48170a = EnumC7012f.WARM;
        this.f48171b = Boolean.TRUE;
        this.f48182m = true;
        this.f48184o.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C6926T c6926t = C6926T.f47825b;
        WeakReference weakReference = (WeakReference) c6926t.f47826a;
        if (weakReference == null || weakReference.get() == activity) {
            c6926t.f47826a = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C6926T.f47825b.m30779e(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        C6926T.f47825b.m30779e(activity);
        if (this.f48184o.get()) {
            return;
        }
        if (activity.getWindow() != null) {
            final int i = 0;
            ViewTreeObserverOnDrawListenerC6984h.m30841a(activity, new Runnable(this) { // from class: io.sentry.android.core.performance.d

                /* renamed from: b */
                public final /* synthetic */ C7013g f48165b;

                {
                    this.f48165b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            this.f48165b.m30857g();
                            break;
                        default:
                            this.f48165b.m30857g();
                            break;
                    }
                }
            }, new C6926T((ILogger) C6878Y0.f47582a));
        } else {
            final int i2 = 1;
            new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: io.sentry.android.core.performance.d

                /* renamed from: b */
                public final /* synthetic */ C7013g f48165b;

                {
                    this.f48165b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i2) {
                        case 0:
                            this.f48165b.m30857g();
                            break;
                        default:
                            this.f48165b.m30857g();
                            break;
                    }
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        C6926T c6926t = C6926T.f47825b;
        WeakReference weakReference = (WeakReference) c6926t.f47826a;
        if (weakReference == null || weakReference.get() == activity) {
            c6926t.f47826a = null;
        }
    }
}
