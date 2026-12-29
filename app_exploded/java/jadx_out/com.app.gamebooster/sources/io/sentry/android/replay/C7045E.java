package io.sentry.android.replay;

import android.graphics.Point;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import io.sentry.C6871W1;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.util.ScheduledExecutorServiceC7097e;
import io.sentry.config.AbstractC7152a;
import io.sentry.util.C7385a;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8539yz;
import p000.IK1;
import p000.Ru2;
import p000.ViewOnLayoutChangeListenerC0586Iu;

/* renamed from: io.sentry.android.replay.E */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7045E implements Closeable, InterfaceC7065f {

    /* renamed from: a */
    public final SentryAndroidOptions f48310a;

    /* renamed from: b */
    public final ReplayIntegration f48311b;

    /* renamed from: c */
    public final ReplayIntegration f48312c;

    /* renamed from: d */
    public final C6871W1 f48313d;

    /* renamed from: e */
    public final ScheduledExecutorService f48314e;

    /* renamed from: f */
    public final AtomicBoolean f48315f;

    /* renamed from: g */
    public final ArrayList f48316g;

    /* renamed from: h */
    public final Point f48317h;

    /* renamed from: i */
    public final WeakHashMap f48318i;

    /* renamed from: j */
    public final C7385a f48319j;

    /* renamed from: k */
    public final C7385a f48320k;

    /* renamed from: l */
    public final C7385a f48321l;

    /* renamed from: m */
    public volatile Ru2 f48322m;

    /* renamed from: n */
    public volatile HandlerThread f48323n;

    /* renamed from: o */
    public volatile Handler f48324o;

    public C7045E(SentryAndroidOptions sentryAndroidOptions, ReplayIntegration replayIntegration, ReplayIntegration replayIntegration2, C6871W1 c6871w1, ScheduledExecutorServiceC7097e scheduledExecutorServiceC7097e) {
        AbstractC10379bz0.m10865q(c6871w1, "mainLooperHandler");
        AbstractC10379bz0.m10865q(scheduledExecutorServiceC7097e, "replayExecutor");
        this.f48310a = sentryAndroidOptions;
        this.f48311b = replayIntegration;
        this.f48312c = replayIntegration2;
        this.f48313d = c6871w1;
        this.f48314e = scheduledExecutorServiceC7097e;
        this.f48315f = new AtomicBoolean(false);
        this.f48316g = new ArrayList();
        this.f48317h = new Point();
        this.f48318i = new WeakHashMap();
        this.f48319j = new C7385a();
        this.f48320k = new C7385a();
        this.f48321l = new C7385a();
    }

    @Override // io.sentry.android.replay.InterfaceC7065f
    /* renamed from: c */
    public final void mo30899c(View view, boolean z) {
        ViewTreeObserverOnDrawListenerC7114x viewTreeObserverOnDrawListenerC7114x;
        ViewTreeObserverOnDrawListenerC7114x viewTreeObserverOnDrawListenerC7114x2;
        ViewTreeObserverOnDrawListenerC7114x viewTreeObserverOnDrawListenerC7114x3;
        AbstractC10379bz0.m10865q(view, "root");
        C7385a c7385a = this.f48319j;
        c7385a.m31259c();
        try {
            if (!z) {
                View.OnLayoutChangeListener onLayoutChangeListener = (View.OnLayoutChangeListener) this.f48318i.remove(view);
                if (onLayoutChangeListener != null) {
                    view.removeOnLayoutChangeListener(onLayoutChangeListener);
                }
                Ru2 ru2 = this.f48322m;
                if (ru2 != null && (viewTreeObserverOnDrawListenerC7114x2 = (ViewTreeObserverOnDrawListenerC7114x) ru2.f13459d) != null) {
                    viewTreeObserverOnDrawListenerC7114x2.m30955c(view);
                }
                AbstractC8539yz.m36248A0(this.f48316g, new C7044D(view, 0));
                WeakReference weakReference = (WeakReference) AbstractC8207tz.m34806b1(this.f48316g);
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && !view.equals(view2)) {
                    Ru2 ru22 = this.f48322m;
                    if (ru22 != null && (viewTreeObserverOnDrawListenerC7114x = (ViewTreeObserverOnDrawListenerC7114x) ru22.f13459d) != null) {
                        viewTreeObserverOnDrawListenerC7114x.m30953a(view2);
                    }
                    m30900e(view2);
                    WeakHashMap weakHashMap = this.f48318i;
                    if (!weakHashMap.containsKey(view2)) {
                        ViewOnLayoutChangeListenerC0586Iu viewOnLayoutChangeListenerC0586Iu = new ViewOnLayoutChangeListenerC0586Iu(this, 6);
                        weakHashMap.put(view2, viewOnLayoutChangeListenerC0586Iu);
                        view2.addOnLayoutChangeListener(viewOnLayoutChangeListenerC0586Iu);
                    }
                }
            } else {
                if (AbstractC7152a.m31015A(view) == null) {
                    this.f48310a.getLogger().mo30505i(EnumC7361t2.WARNING, "Root view does not have a phone window, skipping.", new Object[0]);
                    IK1.m3472U(c7385a, null);
                    return;
                }
                this.f48316g.add(new WeakReference(view));
                Ru2 ru23 = this.f48322m;
                if (ru23 != null && (viewTreeObserverOnDrawListenerC7114x3 = (ViewTreeObserverOnDrawListenerC7114x) ru23.f13459d) != null) {
                    viewTreeObserverOnDrawListenerC7114x3.m30953a(view);
                }
                m30900e(view);
                WeakHashMap weakHashMap2 = this.f48318i;
                if (!weakHashMap2.containsKey(view)) {
                    ViewOnLayoutChangeListenerC0586Iu viewOnLayoutChangeListenerC0586Iu2 = new ViewOnLayoutChangeListenerC0586Iu(this, 6);
                    weakHashMap2.put(view, viewOnLayoutChangeListenerC0586Iu2);
                    view.addOnLayoutChangeListener(viewOnLayoutChangeListenerC0586Iu2);
                }
            }
            IK1.m3472U(c7385a, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                IK1.m3472U(c7385a, th);
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m30903i();
        C6871W1 c6871w1 = this.f48313d;
        Ru2 ru2 = this.f48322m;
        Handler handler = (Handler) c6871w1.f47566b;
        if (ru2 != null) {
            handler.removeCallbacks(ru2);
        }
        C7385a c7385a = this.f48321l;
        c7385a.m31259c();
        try {
            Handler handler2 = this.f48324o;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
            }
            HandlerThread handlerThread = this.f48323n;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            IK1.m3472U(c7385a, null);
            m30904p();
        } finally {
        }
    }

    /* renamed from: e */
    public final void m30900e(View view) {
        AbstractC10379bz0.m10865q(view, "root");
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            ViewTreeObserverOnPreDrawListenerC7043C viewTreeObserverOnPreDrawListenerC7043C = new ViewTreeObserverOnPreDrawListenerC7043C(this, view);
            if (view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
                return;
            }
            try {
                view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC7043C);
                return;
            } catch (IllegalStateException unused) {
                return;
            }
        }
        int width = view.getWidth();
        Point point = this.f48317h;
        if (width == point.x && view.getHeight() == point.y) {
            return;
        }
        point.set(view.getWidth(), view.getHeight());
        this.f48312c.m30909i0(view.getWidth(), view.getHeight());
    }

    /* renamed from: g */
    public final Handler m30901g() {
        if (this.f48324o == null) {
            C7385a c7385a = this.f48321l;
            c7385a.m31259c();
            try {
                if (this.f48324o == null) {
                    this.f48323n = new HandlerThread("SentryReplayBackgroundProcessing");
                    HandlerThread handlerThread = this.f48323n;
                    if (handlerThread != null) {
                        handlerThread.start();
                    }
                    HandlerThread handlerThread2 = this.f48323n;
                    AbstractC10379bz0.m10862n(handlerThread2);
                    this.f48324o = new Handler(handlerThread2.getLooper());
                }
                IK1.m3472U(c7385a, null);
            } finally {
            }
        }
        Handler handler = this.f48324o;
        AbstractC10379bz0.m10862n(handler);
        return handler;
    }

    /* renamed from: h */
    public final void m30902h() {
        Ru2 ru2 = this.f48322m;
        if (ru2 != null) {
            ViewTreeObserverOnDrawListenerC7114x viewTreeObserverOnDrawListenerC7114x = (ViewTreeObserverOnDrawListenerC7114x) ru2.f13459d;
            if (viewTreeObserverOnDrawListenerC7114x != null) {
                viewTreeObserverOnDrawListenerC7114x.f48564c.set(false);
                WeakReference weakReference = viewTreeObserverOnDrawListenerC7114x.f48563b;
                viewTreeObserverOnDrawListenerC7114x.m30955c(weakReference != null ? (View) weakReference.get() : null);
            }
            ((AtomicBoolean) ru2.f13461f).getAndSet(false);
        }
    }

    /* renamed from: i */
    public final void m30903i() {
        ViewTreeObserverOnDrawListenerC7114x viewTreeObserverOnDrawListenerC7114x;
        this.f48317h.set(0, 0);
        C7385a c7385a = this.f48319j;
        c7385a.m31259c();
        try {
            Iterator it = this.f48316g.iterator();
            while (it.hasNext()) {
                View view = (View) ((WeakReference) it.next()).get();
                if (view != null) {
                    View.OnLayoutChangeListener onLayoutChangeListener = (View.OnLayoutChangeListener) this.f48318i.remove(view);
                    if (onLayoutChangeListener != null) {
                        view.removeOnLayoutChangeListener(onLayoutChangeListener);
                    }
                    Ru2 ru2 = this.f48322m;
                    if (ru2 != null && (viewTreeObserverOnDrawListenerC7114x = (ViewTreeObserverOnDrawListenerC7114x) ru2.f13459d) != null) {
                        viewTreeObserverOnDrawListenerC7114x.m30955c(view);
                    }
                }
            }
            this.f48316g.clear();
            IK1.m3472U(c7385a, null);
        } finally {
        }
    }

    /* renamed from: p */
    public final void m30904p() {
        Ru2 ru2 = this.f48322m;
        if (ru2 != null) {
            ViewTreeObserverOnDrawListenerC7114x viewTreeObserverOnDrawListenerC7114x = (ViewTreeObserverOnDrawListenerC7114x) ru2.f13459d;
            if (viewTreeObserverOnDrawListenerC7114x != null) {
                viewTreeObserverOnDrawListenerC7114x.f48564c.set(false);
                WeakReference weakReference = viewTreeObserverOnDrawListenerC7114x.f48563b;
                viewTreeObserverOnDrawListenerC7114x.m30955c(weakReference != null ? (View) weakReference.get() : null);
                WeakReference weakReference2 = viewTreeObserverOnDrawListenerC7114x.f48563b;
                if (weakReference2 != null) {
                    weakReference2.clear();
                }
                viewTreeObserverOnDrawListenerC7114x.f48566e.close();
            }
            ru2.f13459d = null;
            ((AtomicBoolean) ru2.f13461f).getAndSet(false);
        }
        C7385a c7385a = this.f48320k;
        c7385a.m31259c();
        try {
            this.f48322m = null;
            IK1.m3472U(c7385a, null);
            this.f48315f.set(false);
        } finally {
        }
    }
}
