package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import androidx.media3.common.C1848C;
import io.sentry.AbstractC6855S1;
import io.sentry.AbstractC7120b2;
import io.sentry.C6787B0;
import io.sentry.C6793C2;
import io.sentry.C6822K;
import io.sentry.C6832M1;
import io.sentry.C7425y2;
import io.sentry.EnumC6843P0;
import io.sentry.EnumC7236l3;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC7262p0;
import io.sentry.InterfaceC7317r0;
import io.sentry.InterfaceC7419x0;
import io.sentry.android.core.internal.util.ViewTreeObserverOnDrawListenerC6984h;
import io.sentry.android.core.performance.C7008b;
import io.sentry.android.core.performance.C7009c;
import io.sentry.android.core.performance.C7011e;
import io.sentry.android.core.performance.C7013g;
import io.sentry.android.core.performance.C7014h;
import io.sentry.config.AbstractC7152a;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import io.sentry.util.C7390f;
import java.io.Closeable;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p000.C0983Ok;
import p000.C10502cl2;
import p000.C1760aa;
import p000.Zn2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ActivityLifecycleIntegration implements InterfaceC7419x0, Closeable, Application.ActivityLifecycleCallbacks {

    /* renamed from: u */
    public static final long f47640u = TimeUnit.MINUTES.toNanos(1);

    /* renamed from: v */
    public static final /* synthetic */ int f47641v = 0;

    /* renamed from: a */
    public final Application f47642a;

    /* renamed from: b */
    public final C6926T f47643b;

    /* renamed from: c */
    public C6832M1 f47644c;

    /* renamed from: d */
    public SentryAndroidOptions f47645d;

    /* renamed from: g */
    public final boolean f47648g;

    /* renamed from: j */
    public InterfaceC7262p0 f47651j;

    /* renamed from: k */
    public InterfaceC7317r0 f47652k;

    /* renamed from: r */
    public final C0983Ok f47659r;

    /* renamed from: e */
    public boolean f47646e = false;

    /* renamed from: f */
    public boolean f47647f = false;

    /* renamed from: h */
    public boolean f47649h = false;

    /* renamed from: i */
    public C6822K f47650i = null;

    /* renamed from: l */
    public final WeakHashMap f47653l = new WeakHashMap();

    /* renamed from: m */
    public final WeakHashMap f47654m = new WeakHashMap();

    /* renamed from: n */
    public final WeakHashMap f47655n = new WeakHashMap();

    /* renamed from: o */
    public AbstractC7120b2 f47656o = new C6793C2(0, 0);

    /* renamed from: p */
    public Future f47657p = null;

    /* renamed from: q */
    public final WeakHashMap f47658q = new WeakHashMap();

    /* renamed from: s */
    public final C7385a f47660s = new C7385a();

    /* renamed from: t */
    public final C7385a f47661t = new C7385a();

    public ActivityLifecycleIntegration(Application application, C6926T c6926t, C0983Ok c0983Ok) {
        this.f47642a = application;
        this.f47643b = c6926t;
        this.f47659r = c0983Ok;
        if (Build.VERSION.SDK_INT >= 29) {
            this.f47648g = true;
        }
    }

    /* renamed from: e */
    public static void m30690e(InterfaceC7262p0 interfaceC7262p0, InterfaceC7262p0 interfaceC7262p02) {
        if (interfaceC7262p0 == null || interfaceC7262p0.isFinished()) {
            return;
        }
        String description = interfaceC7262p0.getDescription();
        if (description == null || !description.endsWith(" - Deadline Exceeded")) {
            description = interfaceC7262p0.getDescription() + " - Deadline Exceeded";
        }
        interfaceC7262p0.mo31076f(description);
        AbstractC7120b2 mo31091u = interfaceC7262p02 != null ? interfaceC7262p02.mo31091u() : null;
        if (mo31091u == null) {
            mo31091u = interfaceC7262p0.mo31094x();
        }
        m30691g(interfaceC7262p0, mo31091u, EnumC7236l3.DEADLINE_EXCEEDED);
    }

    /* renamed from: g */
    public static void m30691g(InterfaceC7262p0 interfaceC7262p0, AbstractC7120b2 abstractC7120b2, EnumC7236l3 enumC7236l3) {
        if (interfaceC7262p0 == null || interfaceC7262p0.isFinished()) {
            return;
        }
        if (enumC7236l3 == null) {
            enumC7236l3 = interfaceC7262p0.getStatus() != null ? interfaceC7262p0.getStatus() : EnumC7236l3.OK;
        }
        interfaceC7262p0.mo31092v(enumC7236l3, abstractC7120b2);
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        C6832M1 c6832m1 = C6832M1.f47488a;
        this.f47645d = sentryAndroidOptions;
        this.f47644c = c6832m1;
        this.f47646e = sentryAndroidOptions.isTracingEnabled() && sentryAndroidOptions.isEnableAutoActivityLifecycleTracing();
        this.f47650i = this.f47645d.getFullyDisplayedReporter();
        this.f47647f = this.f47645d.isEnableTimeToFullDisplayTracing();
        this.f47642a.registerActivityLifecycleCallbacks(this);
        if (this.f47646e && this.f47645d.isEnableStandaloneAppStartTracing()) {
            C7013g m30851c = C7013g.m30851c();
            m30851c.f48187r = new C10502cl2(this, 14);
            if (m30851c.f48181l && m30851c.f48183n.get() == 0 && !m30851c.f48184o.get() && m30851c.f48185p.compareAndSet(false, true)) {
                Looper.getMainLooper().getQueue().addIdleHandler(new C7011e(m30851c));
            }
            C7385a c7385a = (C7385a) m30851c.f48193x.f48805b;
            c7385a.m31259c();
            c7385a.close();
            AbstractC7386b.m31260a("StandaloneAppStart");
        }
        this.f47645d.getLogger().mo30505i(EnumC7361t2.DEBUG, "ActivityLifecycleIntegration installed.", new Object[0]);
        AbstractC7386b.m31260a("ActivityLifecycle");
    }

    /* renamed from: c */
    public final void m30692c(AbstractC7120b2 abstractC7120b2) {
        long j;
        if (abstractC7120b2 == null) {
            C7014h m30855b = C7013g.m30851c().m30855b(this.f47645d);
            if (m30855b.m30864e()) {
                if (m30855b.m30863d()) {
                    j = m30855b.m30860a() + m30855b.f48195b;
                } else {
                    j = 0;
                }
                abstractC7120b2 = new C7425y2(j * C1848C.MICROS_PER_SECOND);
            } else {
                abstractC7120b2 = null;
            }
        }
        if (!this.f47646e || abstractC7120b2 == null) {
            return;
        }
        m30691g(this.f47651j, abstractC7120b2, null);
        InterfaceC7317r0 interfaceC7317r0 = this.f47652k;
        if (interfaceC7317r0 != null && !interfaceC7317r0.isFinished()) {
            this.f47652k.mo31092v(EnumC7236l3.OK, abstractC7120b2);
        }
        C7213c c7213c = C7013g.m30851c().f48193x;
        C7385a c7385a = (C7385a) c7213c.f48806c;
        c7385a.m31259c();
        try {
            C7385a c7385a2 = (C7385a) c7213c.f48805b;
            c7385a2.m31259c();
            c7385a2.close();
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

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f47642a.unregisterActivityLifecycleCallbacks(this);
        C7013g m30851c = C7013g.m30851c();
        m30851c.f48187r = null;
        C7385a c7385a = (C7385a) m30851c.f48193x.f48805b;
        c7385a.m31259c();
        c7385a.close();
        SentryAndroidOptions sentryAndroidOptions = this.f47645d;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "ActivityLifecycleIntegration removed.", new Object[0]);
        }
        C0983Ok c0983Ok = this.f47659r;
        C7385a c7385a2 = (C7385a) c0983Ok.f11085f;
        c7385a2.m31259c();
        try {
            if (c0983Ok.m5354e()) {
                c0983Ok.m5355f(new Zn2(c0983Ok, 28), "FrameMetricsAggregator.stop");
                C1760aa c1760aa = ((FrameMetricsAggregator) ((C7390f) c0983Ok.f11080a).m31291a()).f20823a;
                Object obj = c1760aa.f20129b;
                c1760aa.f20129b = new SparseIntArray[9];
            }
            ((ConcurrentHashMap) c0983Ok.f11082c).clear();
            c7385a2.close();
        } catch (Throwable th) {
            try {
                c7385a2.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: h */
    public final void m30693h(InterfaceC7317r0 interfaceC7317r0, InterfaceC7262p0 interfaceC7262p0, InterfaceC7262p0 interfaceC7262p02) {
        if (interfaceC7317r0 == null || interfaceC7317r0.isFinished()) {
            return;
        }
        EnumC7236l3 enumC7236l3 = EnumC7236l3.DEADLINE_EXCEEDED;
        if (interfaceC7262p0 != null && !interfaceC7262p0.isFinished()) {
            interfaceC7262p0.mo31082l(enumC7236l3);
        }
        m30690e(interfaceC7262p02, interfaceC7262p0);
        Future future = this.f47657p;
        if (future != null) {
            future.cancel(false);
            this.f47657p = null;
        }
        EnumC7236l3 status = interfaceC7317r0.getStatus();
        if (status == null) {
            status = EnumC7236l3.OK;
        }
        interfaceC7317r0.mo31082l(status);
        if (this.f47644c != null) {
            AbstractC6855S1.m30600c(null, new C10502cl2(this, interfaceC7317r0));
        }
    }

    /* renamed from: i */
    public final void m30694i(InterfaceC7262p0 interfaceC7262p0, InterfaceC7262p0 interfaceC7262p02) {
        C7013g m30851c = C7013g.m30851c();
        C7014h c7014h = m30851c.f48173d;
        C7014h c7014h2 = m30851c.f48174e;
        SentryAndroidOptions sentryAndroidOptions = this.f47645d;
        AbstractC7120b2 now = sentryAndroidOptions != null ? sentryAndroidOptions.getDateProvider().now() : null;
        if (c7014h.m30863d() && c7014h.m30862c()) {
            C7425y2 m30861b = c7014h.m30861b();
            if (now == null || m30861b == null) {
                c7014h.f48197d = SystemClock.uptimeMillis();
            } else {
                c7014h.f48197d = c7014h.f48196c + TimeUnit.NANOSECONDS.toMillis(now.mo30440b(m30861b));
            }
        }
        if (c7014h2.m30863d() && c7014h2.m30862c()) {
            C7425y2 m30861b2 = c7014h2.m30861b();
            if (now == null || m30861b2 == null) {
                c7014h2.f48197d = SystemClock.uptimeMillis();
            } else {
                c7014h2.f48197d = c7014h2.f48196c + TimeUnit.NANOSECONDS.toMillis(now.mo30440b(m30861b2));
            }
        }
        m30692c(now);
        C7385a c7385a = this.f47661t;
        c7385a.m31259c();
        try {
            if (this.f47645d != null && interfaceC7262p02 != null && now != null) {
                interfaceC7262p02.mo31089s("time_to_initial_display", Long.valueOf(TimeUnit.NANOSECONDS.toMillis(now.mo30440b(interfaceC7262p02.mo31094x()))), EnumC6843P0.MILLISECOND);
                m30691g(interfaceC7262p02, now, null);
            } else if (interfaceC7262p02 != null && !interfaceC7262p02.isFinished()) {
                interfaceC7262p02.mo31075e();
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C6822K c6822k;
        SentryAndroidOptions sentryAndroidOptions;
        if (!this.f47648g) {
            onActivityPreCreated(activity, bundle);
        }
        C7385a c7385a = this.f47660s;
        c7385a.m31259c();
        try {
            if (this.f47644c != null && (sentryAndroidOptions = this.f47645d) != null && sentryAndroidOptions.isEnableScreenTracking()) {
                String m31053w = AbstractC7152a.m31053w(activity);
                C6832M1 c6832m1 = this.f47644c;
                C6950e c6950e = new C6950e(m31053w, 0);
                c6832m1.getClass();
                AbstractC6855S1.m30600c(null, c6950e);
            }
            m30695p(activity);
            InterfaceC7262p0 interfaceC7262p0 = (InterfaceC7262p0) this.f47653l.get(activity);
            InterfaceC7262p0 interfaceC7262p02 = (InterfaceC7262p0) this.f47654m.get(activity);
            this.f47649h = true;
            if (this.f47646e && interfaceC7262p0 != null && interfaceC7262p02 != null && (c6822k = this.f47650i) != null) {
                c6822k.f47453a.add(new C6787B0(7));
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        WeakHashMap weakHashMap = this.f47654m;
        WeakHashMap weakHashMap2 = this.f47653l;
        WeakHashMap weakHashMap3 = this.f47655n;
        C7385a c7385a = this.f47660s;
        c7385a.m31259c();
        try {
            C7008b c7008b = (C7008b) weakHashMap3.remove(activity);
            if (c7008b != null) {
                InterfaceC7262p0 interfaceC7262p0 = c7008b.f48160d;
                if (interfaceC7262p0 != null && !interfaceC7262p0.isFinished()) {
                    c7008b.f48160d.mo31082l(EnumC7236l3.CANCELLED);
                }
                c7008b.f48160d = null;
                InterfaceC7262p0 interfaceC7262p02 = c7008b.f48161e;
                if (interfaceC7262p02 != null && !interfaceC7262p02.isFinished()) {
                    c7008b.f48161e.mo31082l(EnumC7236l3.CANCELLED);
                }
                c7008b.f48161e = null;
            }
            boolean z = this.f47646e;
            WeakHashMap weakHashMap4 = this.f47658q;
            if (z) {
                InterfaceC7262p0 interfaceC7262p03 = this.f47651j;
                EnumC7236l3 enumC7236l3 = EnumC7236l3.CANCELLED;
                if (interfaceC7262p03 != null && !interfaceC7262p03.isFinished()) {
                    interfaceC7262p03.mo31082l(enumC7236l3);
                }
                InterfaceC7317r0 interfaceC7317r0 = this.f47652k;
                if (interfaceC7317r0 != null && !interfaceC7317r0.isFinished()) {
                    this.f47652k.mo31082l(enumC7236l3);
                }
                InterfaceC7262p0 interfaceC7262p04 = (InterfaceC7262p0) weakHashMap2.get(activity);
                InterfaceC7262p0 interfaceC7262p05 = (InterfaceC7262p0) weakHashMap.get(activity);
                EnumC7236l3 enumC7236l32 = EnumC7236l3.DEADLINE_EXCEEDED;
                if (interfaceC7262p04 != null && !interfaceC7262p04.isFinished()) {
                    interfaceC7262p04.mo31082l(enumC7236l32);
                }
                m30690e(interfaceC7262p05, interfaceC7262p04);
                Future future = this.f47657p;
                if (future != null) {
                    future.cancel(false);
                    this.f47657p = null;
                }
                if (this.f47646e) {
                    m30693h((InterfaceC7317r0) weakHashMap4.get(activity), null, null);
                }
                this.f47651j = null;
                this.f47652k = null;
                weakHashMap2.remove(activity);
                weakHashMap.remove(activity);
            }
            weakHashMap4.remove(activity);
            if (weakHashMap4.isEmpty() && !activity.isChangingConfigurations()) {
                this.f47649h = false;
                this.f47656o = new C6793C2(0L, 0L);
                weakHashMap3.clear();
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C7385a c7385a = this.f47660s;
        c7385a.m31259c();
        try {
            if (!this.f47648g) {
                onActivityPrePaused(activity);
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostCreated(Activity activity, Bundle bundle) {
        C7008b c7008b = (C7008b) this.f47655n.get(activity);
        if (c7008b != null) {
            InterfaceC7262p0 interfaceC7262p0 = this.f47652k;
            if (interfaceC7262p0 == null && (interfaceC7262p0 = this.f47651j) == null) {
                interfaceC7262p0 = (InterfaceC7262p0) this.f47658q.get(activity);
            }
            if (c7008b.f48158b == null || interfaceC7262p0 == null) {
                return;
            }
            InterfaceC7262p0 m30850a = C7008b.m30850a(interfaceC7262p0, c7008b.f48157a.concat(".onCreate"), c7008b.f48158b);
            c7008b.f48160d = m30850a;
            m30850a.mo31075e();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostStarted(Activity activity) {
        C7008b c7008b = (C7008b) this.f47655n.get(activity);
        if (c7008b != null) {
            InterfaceC7262p0 interfaceC7262p0 = this.f47652k;
            if (interfaceC7262p0 == null && (interfaceC7262p0 = this.f47651j) == null) {
                interfaceC7262p0 = (InterfaceC7262p0) this.f47658q.get(activity);
            }
            if (c7008b.f48159c != null && interfaceC7262p0 != null) {
                InterfaceC7262p0 m30850a = C7008b.m30850a(interfaceC7262p0, c7008b.f48157a.concat(".onStart"), c7008b.f48159c);
                c7008b.f48161e = m30850a;
                m30850a.mo31075e();
            }
            InterfaceC7262p0 interfaceC7262p02 = c7008b.f48160d;
            if (interfaceC7262p02 != null && c7008b.f48161e != null) {
                AbstractC7120b2 mo31091u = interfaceC7262p02.mo31091u();
                AbstractC7120b2 mo31091u2 = c7008b.f48161e.mo31091u();
                if (mo31091u != null && mo31091u2 != null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    AbstractC6995k.f48127a.getClass();
                    C6793C2 c6793c2 = new C6793C2();
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    long millis = timeUnit.toMillis(c6793c2.mo30440b(c7008b.f48160d.mo31094x()));
                    long millis2 = timeUnit.toMillis(c6793c2.mo30440b(mo31091u));
                    long millis3 = timeUnit.toMillis(c6793c2.mo30440b(c7008b.f48161e.mo31094x()));
                    long millis4 = timeUnit.toMillis(c6793c2.mo30440b(mo31091u2));
                    C7009c c7009c = new C7009c();
                    String description = c7008b.f48160d.getDescription();
                    long millis5 = timeUnit.toMillis(c7008b.f48160d.mo31094x().mo30442d());
                    C7014h c7014h = c7009c.f48162a;
                    c7014h.f48194a = description;
                    c7014h.f48195b = millis5;
                    c7014h.f48196c = uptimeMillis - millis;
                    c7014h.f48197d = uptimeMillis - millis2;
                    String description2 = c7008b.f48161e.getDescription();
                    long millis6 = timeUnit.toMillis(c7008b.f48161e.mo31094x().mo30442d());
                    C7014h c7014h2 = c7009c.f48163b;
                    c7014h2.f48194a = description2;
                    c7014h2.f48195b = millis6;
                    c7014h2.f48196c = uptimeMillis - millis3;
                    c7014h2.f48197d = uptimeMillis - millis4;
                    C7013g.m30851c().f48177h.add(c7009c);
                }
            }
        }
        m30692c(null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        AbstractC7120b2 c6793c2;
        C7008b c7008b = new C7008b(activity.getClass().getName());
        this.f47655n.put(activity, c7008b);
        if (this.f47649h) {
            return;
        }
        C6832M1 c6832m1 = this.f47644c;
        if (c6832m1 != null) {
            c6793c2 = c6832m1.mo30560j().getDateProvider().now();
        } else {
            AbstractC6995k.f48127a.getClass();
            c6793c2 = new C6793C2();
        }
        this.f47656o = c6793c2;
        c7008b.f48158b = c6793c2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPrePaused(Activity activity) {
        AbstractC7120b2 c6793c2;
        this.f47649h = true;
        C6832M1 c6832m1 = this.f47644c;
        if (c6832m1 != null) {
            c6793c2 = c6832m1.mo30560j().getDateProvider().now();
        } else {
            AbstractC6995k.f48127a.getClass();
            c6793c2 = new C6793C2();
        }
        this.f47656o = c6793c2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreStarted(Activity activity) {
        AbstractC7120b2 c6793c2;
        C7008b c7008b = (C7008b) this.f47655n.get(activity);
        if (c7008b != null) {
            SentryAndroidOptions sentryAndroidOptions = this.f47645d;
            if (sentryAndroidOptions != null) {
                c6793c2 = sentryAndroidOptions.getDateProvider().now();
            } else {
                AbstractC6995k.f48127a.getClass();
                c6793c2 = new C6793C2();
            }
            c7008b.f48159c = c6793c2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C7385a c7385a = this.f47660s;
        c7385a.m31259c();
        try {
            if (!this.f47648g) {
                onActivityPostStarted(activity);
            }
            if (this.f47646e) {
                final InterfaceC7262p0 interfaceC7262p0 = (InterfaceC7262p0) this.f47653l.get(activity);
                final InterfaceC7262p0 interfaceC7262p02 = (InterfaceC7262p0) this.f47654m.get(activity);
                if (activity.getWindow() != null) {
                    final int i = 0;
                    ViewTreeObserverOnDrawListenerC6984h.m30841a(activity, new Runnable(this) { // from class: io.sentry.android.core.f

                        /* renamed from: b */
                        public final /* synthetic */ ActivityLifecycleIntegration f47931b;

                        {
                            this.f47931b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i2 = i;
                            InterfaceC7262p0 interfaceC7262p03 = interfaceC7262p0;
                            InterfaceC7262p0 interfaceC7262p04 = interfaceC7262p02;
                            ActivityLifecycleIntegration activityLifecycleIntegration = this.f47931b;
                            switch (i2) {
                                case 0:
                                    int i3 = ActivityLifecycleIntegration.f47641v;
                                    activityLifecycleIntegration.m30694i(interfaceC7262p04, interfaceC7262p03);
                                    break;
                                default:
                                    int i4 = ActivityLifecycleIntegration.f47641v;
                                    activityLifecycleIntegration.m30694i(interfaceC7262p04, interfaceC7262p03);
                                    break;
                            }
                        }
                    }, this.f47643b);
                } else {
                    final int i2 = 1;
                    new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: io.sentry.android.core.f

                        /* renamed from: b */
                        public final /* synthetic */ ActivityLifecycleIntegration f47931b;

                        {
                            this.f47931b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i22 = i2;
                            InterfaceC7262p0 interfaceC7262p03 = interfaceC7262p0;
                            InterfaceC7262p0 interfaceC7262p04 = interfaceC7262p02;
                            ActivityLifecycleIntegration activityLifecycleIntegration = this.f47931b;
                            switch (i22) {
                                case 0:
                                    int i3 = ActivityLifecycleIntegration.f47641v;
                                    activityLifecycleIntegration.m30694i(interfaceC7262p04, interfaceC7262p03);
                                    break;
                                default:
                                    int i4 = ActivityLifecycleIntegration.f47641v;
                                    activityLifecycleIntegration.m30694i(interfaceC7262p04, interfaceC7262p03);
                                    break;
                            }
                        }
                    });
                }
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        C7385a c7385a = this.f47660s;
        c7385a.m31259c();
        try {
            if (!this.f47648g) {
                onActivityPostCreated(activity, null);
                onActivityPreStarted(activity);
            }
            if (this.f47646e) {
                this.f47659r.m5351b(activity);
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x029f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02f5  */
    /* JADX WARN: Type inference failed for: r0v2, types: [io.sentry.b2] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m30695p(android.app.Activity r29) {
        /*
            Method dump skipped, instructions count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.ActivityLifecycleIntegration.m30695p(android.app.Activity):void");
    }
}
