package com.safedk.android.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: com.safedk.android.internal.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5649b implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private static final String f40874a = "LifecycleManager";

    /* renamed from: b */
    private static C5649b f40875b = null;

    /* renamed from: c */
    private static final Object f40876c = new Object();

    /* renamed from: h */
    private static boolean f40877h;

    /* renamed from: d */
    private final LinkedHashSet<WeakReference<Activity>> f40878d = new LinkedHashSet<>();

    /* renamed from: e */
    private final ArrayList<WeakReference<Activity>> f40879e = new ArrayList<>();

    /* renamed from: f */
    private int f40880f = 0;

    /* renamed from: g */
    private boolean f40881g = true;

    /* renamed from: i */
    private Set<InterfaceC5648a> f40882i = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: j */
    private final ScheduledExecutorService f40883j = Executors.newScheduledThreadPool(1);

    private C5649b() {
    }

    public ArrayList<WeakReference<Activity>> getAppActivities() {
        return this.f40879e;
    }

    public static synchronized C5649b getInstance() {
        C5649b c5649b;
        synchronized (C5649b.class) {
            if (f40875b == null) {
                f40875b = new C5649b();
                Logger.m26788d(f40874a, "LifecycleManager created");
            }
            c5649b = f40875b;
        }
        return c5649b;
    }

    public void AddActivity(Activity activity) {
        this.f40878d.add(new WeakReference<>(activity));
        if (!BrandSafetyUtils.m25415d(activity.getClass())) {
            this.f40879e.add(new WeakReference<>(activity));
        }
    }

    public Activity getForegroundActivity() {
        Activity activity;
        Activity activity2 = null;
        try {
            if (this.f40878d.size() > 0) {
                synchronized (this.f40878d) {
                    try {
                        activity = (Activity) ((WeakReference) this.f40878d.toArray()[this.f40878d.size() - 1]).get();
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        if (activity != null) {
                            try {
                                Logger.m26788d(f40874a, "getForegroundActivity Foreground activity is ", activity);
                            } catch (Throwable th2) {
                                th = th2;
                                activity2 = activity;
                                Logger.m26790e(f40874a, "Exception in getForegroundActivity : ", th.getMessage(), th);
                                new CrashReporter().caughtException(th);
                                return activity2;
                            }
                        }
                        return activity;
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                }
            }
            Logger.m26788d(f40874a, "No foreground activity found");
            return null;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public boolean isInBackground() {
        return this.f40881g;
    }

    public synchronized boolean isInterstitialActivity(Context activity) {
        if (this.f40880f == 0) {
            return false;
        }
        return this.f40880f == System.identityHashCode(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (f40877h) {
            Logger.m26788d(f40874a, "onActivityCreated ", activity.toString());
            if (!BrandSafetyUtils.m25415d(activity.getClass())) {
                this.f40879e.add(new WeakReference<>(activity));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        try {
        } catch (Throwable th) {
            Logger.m26790e(f40874a, "onActivityStarted failed", th);
            new CrashReporter().caughtException(th);
        }
        if (f40877h) {
            Logger.m26788d(f40874a, "onActivityStarted ", activity.toString());
            synchronized (this.f40878d) {
                this.f40878d.add(new WeakReference<>(activity));
            }
            if (this.f40878d.size() == 1) {
                m26678d();
            }
        }
    }

    /* renamed from: a */
    private String m26673a() {
        StringBuilder sb = new StringBuilder("{ ");
        synchronized (this.f40878d) {
            Iterator<WeakReference<Activity>> it = this.f40878d.iterator();
            while (it.hasNext()) {
                sb.append(it.next().get());
                sb.append(" ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: b */
    private boolean m26676b() {
        Iterator<WeakReference<Activity>> it = this.f40878d.iterator();
        while (it.hasNext()) {
            WeakReference<Activity> next = it.next();
            if (next != null && next.get() != null && BrandSafetyUtils.m25415d(next.get().getClass())) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(final Activity activity) {
        boolean z;
        try {
            if (f40877h) {
                Logger.m26788d(f40874a, "onActivityResumed ", activity.toString(), ", isActive=", Boolean.valueOf(f40877h), ", foregroundActivities=", m26673a());
                if (BrandSafetyUtils.m25415d(activity.getClass())) {
                    this.f40880f = System.identityHashCode(activity);
                    SafeDK.getInstance().m25116a(activity);
                    z = true;
                } else {
                    SafeDK.getInstance().m25130d(activity);
                    z = false;
                }
                if (m26676b()) {
                    Logger.m26788d(f40874a, "onActivityResumed - interstitial activity found in foreground, don't start banner redirect monitoring");
                } else {
                    if (z && !BrandSafetyUtils.m25411c(activity.getClass())) {
                        if (SafeDK.getInstance().m25152z() != null && SafeDK.getInstance().m25152z().m25597d(activity) == null) {
                            this.f40883j.schedule(new Runnable() { // from class: com.safedk.android.internal.b.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (SafeDK.getInstance().m25152z() != null && SafeDK.getInstance().m25152z().m25597d(activity) == null) {
                                        SafeDK.getInstance().m25128c(activity);
                                    }
                                }
                            }, 3L, TimeUnit.SECONDS);
                        }
                    }
                    SafeDK.getInstance().m25128c(activity);
                }
                if (BrandSafetyUtils.m25411c(activity.getClass())) {
                    BrandSafetyUtils.m25399b(activity);
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f40874a, "onActivityResumed failed", th);
            new CrashReporter().caughtException(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        try {
            if (f40877h) {
                Logger.m26788d(f40874a, "onActivityPaused ", activity.toString());
                this.f40883j.execute(new Runnable() { // from class: com.safedk.android.internal.b.2
                    @Override // java.lang.Runnable
                    public void run() {
                        PersistentConcurrentHashMap.m26799a();
                    }
                });
                if (BrandSafetyUtils.m25415d(activity.getClass())) {
                    SafeDK.getInstance().m25127b(activity);
                } else {
                    SafeDK.getInstance().m25132e(activity);
                }
                if (BrandSafetyUtils.m25411c(activity.getClass())) {
                    BrandSafetyUtils.m25408c(activity);
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f40874a, "onActivityPaused failed", th);
            new CrashReporter().caughtException(th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
    
        r5.remove(r1);
        r1.clear();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void removeActivity(android.app.Activity r4, java.util.Collection<java.lang.ref.WeakReference<android.app.Activity>> r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.Iterator r0 = r5.iterator()     // Catch: java.lang.Throwable -> L21
        L5:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L21
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1     // Catch: java.lang.Throwable -> L21
            java.lang.Object r2 = r1.get()     // Catch: java.lang.Throwable -> L21
            if (r2 != r4) goto L1e
            r5.remove(r1)     // Catch: java.lang.Throwable -> L21
            r1.clear()     // Catch: java.lang.Throwable -> L21
            goto L1f
        L1e:
            goto L5
        L1f:
            monitor-exit(r3)
            return
        L21:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.internal.C5649b.removeActivity(android.app.Activity, java.util.Collection):void");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        try {
            if (f40877h) {
                Logger.m26788d(f40874a, "onActivityStopped ", activity.toString());
                synchronized (this.f40878d) {
                    removeActivity(activity, this.f40878d);
                }
                Logger.m26788d(f40874a, "onActivityStopped foregroundActivities=", m26673a());
                if (this.f40878d.isEmpty()) {
                    m26677c();
                    Logger.m26788d(f40874a, "onActivityStopped, checking for redirect");
                    BrandSafetyUtils.m25422g();
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f40874a, "onActivityStopped failed", th);
            new CrashReporter().caughtException(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        if (f40877h) {
            Logger.m26788d(f40874a, "onActivitySaveInstanceState ", activity.toString());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (f40877h) {
            Logger.m26788d(f40874a, "onActivityDestroyed ", activity.toString());
            if (BrandSafetyUtils.m25415d(activity.getClass())) {
                SafeDK.getInstance().m25118a(activity.toString());
            } else {
                removeActivity(activity, this.f40879e);
            }
        }
    }

    /* renamed from: a */
    private void m26674a(boolean z) {
        this.f40881g = z;
    }

    /* renamed from: c */
    private void m26677c() {
        Logger.m26788d(f40874a, "Identified background");
        m26674a(true);
        for (InterfaceC5648a interfaceC5648a : this.f40882i) {
            Logger.m26788d(f40874a, "notifyBackground to ", interfaceC5648a.getClass().getCanonicalName());
            interfaceC5648a.mo25222g();
        }
    }

    /* renamed from: d */
    private void m26678d() {
        Logger.m26788d(f40874a, "Identified foreground");
        m26674a(false);
        Iterator<InterfaceC5648a> it = this.f40882i.iterator();
        while (it.hasNext()) {
            it.next().mo25223h();
        }
    }

    public synchronized void registerBackgroundForegroundListener(InterfaceC5648a listener) {
        try {
        } catch (Throwable th) {
            Logger.m26790e(f40874a, "Failed to add listener to BG/FG events", th);
            new CrashReporter().caughtException(th);
        }
        if (f40877h) {
            if (!this.f40882i.contains(listener) && !m26675a(listener)) {
                Logger.m26788d(f40874a, "Adding ", listener.getClass(), " to listen to BG FG events");
                this.f40882i.add(listener);
                if (isInBackground()) {
                    listener.mo25222g();
                } else {
                    listener.mo25223h();
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m26675a(InterfaceC5648a interfaceC5648a) {
        Logger.m26788d(f40874a, "listenersContainsType started, listener is ", interfaceC5648a.getClass());
        ArrayList arrayList = new ArrayList();
        if (this.f40882i != null) {
            Logger.m26788d(f40874a, "listenersContainsType iteration listener is ", interfaceC5648a.getClass());
            Iterator<InterfaceC5648a> it = this.f40882i.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getClass().getCanonicalName());
            }
        }
        return arrayList.contains(interfaceC5648a.getClass().getCanonicalName());
    }

    public synchronized void clearBackgroundForegroundListeners() {
        Logger.m26788d(f40874a, "Clearing Background Foreground listeners collection");
        this.f40882i = Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static void setActiveMode(boolean enable) {
        f40877h = enable;
        Logger.m26788d(f40874a, "setting active mode to ", Boolean.valueOf(enable));
    }
}
