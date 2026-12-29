package com.onesignal.core.internal.application.impl;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import com.onesignal.common.AndroidUtils;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C7551kh;
import p000.C7691mh;
import p000.C7754nh;
import p000.C7825oh;
import p000.C7906ph;
import p000.C7974qh;
import p000.C8054rh;
import p000.EnumC7690mg;
import p000.F20;
import p000.InterfaceC9702Tl0;
import p000.InterfaceC9810Vl0;
import p000.InterfaceC9851We1;
import p000.InterfaceC9864Wl0;
import p000.PS0;

/* renamed from: com.onesignal.core.internal.application.impl.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC5477a implements InterfaceC9864Wl0, Application.ActivityLifecycleCallbacks, ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: m */
    public static final a f38462m = new a(null);

    /* renamed from: n */
    public static volatile ViewTreeObserverOnGlobalLayoutListenerC5477a f38463n;

    /* renamed from: a */
    public final F20 f38464a = new F20();

    /* renamed from: b */
    public final F20 f38465b = new F20();

    /* renamed from: c */
    public final F20 f38466c = new F20();

    /* renamed from: d */
    public EnumC7690mg f38467d = EnumC7690mg.APP_CLOSE;

    /* renamed from: e */
    public Context f38468e;

    /* renamed from: f */
    public Activity f38469f;

    /* renamed from: g */
    public boolean f38470g;

    /* renamed from: h */
    public int f38471h;

    /* renamed from: i */
    public boolean f38472i;

    /* renamed from: j */
    public final Set f38473j;

    /* renamed from: k */
    public boolean f38474k;

    /* renamed from: l */
    public final b f38475l;

    /* renamed from: com.onesignal.core.internal.application.impl.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: com.onesignal.core.internal.application.impl.a$b */
    public static final class b implements ComponentCallbacks {
        public b() {
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
            AbstractC10379bz0.m10865q(configuration, "newConfig");
            ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a = ViewTreeObserverOnGlobalLayoutListenerC5477a.this;
            Activity activity = viewTreeObserverOnGlobalLayoutListenerC5477a.f38469f;
            if (activity != null) {
                AndroidUtils.f38450a.getClass();
                try {
                    if ((activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).configChanges & 128) != 0) {
                        int i = configuration.orientation;
                        Activity activity2 = viewTreeObserverOnGlobalLayoutListenerC5477a.f38469f;
                        AbstractC10379bz0.m10862n(activity2);
                        F20 f20 = viewTreeObserverOnGlobalLayoutListenerC5477a.f38464a;
                        if (i == 1) {
                            PS0.m5634a("ApplicationService.onOrientationChanged: Configuration Orientation Change: PORTRAIT (" + i + ") on activity: " + activity2, null);
                        } else if (i == 2) {
                            PS0.m5634a("ApplicationService.onOrientationChanged: Configuration Orientation Change: LANDSCAPE (" + i + ") on activity: " + activity2, null);
                        }
                        viewTreeObserverOnGlobalLayoutListenerC5477a.m24994d();
                        f20.m2065a(new C7974qh(activity2));
                        f20.m2065a(new C8054rh(activity2));
                        activity2.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC5477a);
                        viewTreeObserverOnGlobalLayoutListenerC5477a.m24993c();
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }
    }

    public ViewTreeObserverOnGlobalLayoutListenerC5477a() {
        Set synchronizedSet = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        AbstractC10379bz0.m10864p(synchronizedSet, "synchronizedSet(...)");
        this.f38473j = synchronizedSet;
        this.f38475l = new b();
    }

    /* renamed from: a */
    public final void m24991a(InterfaceC9702Tl0 interfaceC9702Tl0) {
        AbstractC10379bz0.m10865q(interfaceC9702Tl0, "handler");
        this.f38464a.mo2069i(interfaceC9702Tl0);
        Activity activity = this.f38469f;
        if (activity != null) {
            interfaceC9702Tl0.mo77a(activity);
        }
    }

    /* renamed from: b */
    public final void m24992b(InterfaceC9810Vl0 interfaceC9810Vl0) {
        this.f38465b.mo2069i(interfaceC9810Vl0);
        if (this.f38469f != null) {
            interfaceC9810Vl0.mo3150p(true);
        }
    }

    /* renamed from: c */
    public final void m24993c() {
        if (m24995e() && !this.f38470g) {
            PS0.m5634a("ApplicationService.handleFocus: application never lost focus", null);
            return;
        }
        PS0.m5634a("ApplicationService.handleFocus: application is now in focus, nextResumeIsFirstActivity=" + this.f38470g, null);
        this.f38470g = false;
        if (this.f38467d != EnumC7690mg.NOTIFICATION_CLICK) {
            m24998h(EnumC7690mg.APP_OPEN);
        }
        this.f38465b.m2065a(C7691mh.f52623i);
    }

    /* renamed from: d */
    public final void m24994d() {
        if (!m24995e()) {
            PS0.m5634a("ApplicationService.handleLostFocus: application already out of focus", null);
            return;
        }
        PS0.m5634a("ApplicationService.handleLostFocus: application is now out of focus", null);
        m24998h(EnumC7690mg.APP_CLOSE);
        this.f38465b.m2065a(C7754nh.f53381i);
    }

    /* renamed from: e */
    public final boolean m24995e() {
        EnumC7690mg enumC7690mg = this.f38467d;
        enumC7690mg.getClass();
        if (enumC7690mg == EnumC7690mg.APP_OPEN) {
            return true;
        }
        EnumC7690mg enumC7690mg2 = this.f38467d;
        enumC7690mg2.getClass();
        return enumC7690mg2 == EnumC7690mg.NOTIFICATION_CLICK;
    }

    /* renamed from: f */
    public final void m24996f(InterfaceC9702Tl0 interfaceC9702Tl0) {
        AbstractC10379bz0.m10865q(interfaceC9702Tl0, "handler");
        this.f38464a.m2068e(interfaceC9702Tl0);
    }

    /* renamed from: g */
    public final void m24997g(Activity activity) {
        this.f38469f = activity;
        PS0.m5634a("ApplicationService: current activity=" + this.f38469f, null);
        if (activity != null) {
            this.f38464a.m2065a(new C7551kh(activity));
            try {
                activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(this);
            } catch (RuntimeException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: h */
    public final void m24998h(EnumC7690mg enumC7690mg) {
        AbstractC10379bz0.m10865q(enumC7690mg, "<set-?>");
        this.f38467d = enumC7690mg;
    }

    /* renamed from: i */
    public final void m24999i(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        boolean z = this.f38474k;
        this.f38468e = context;
        Context applicationContext = context.getApplicationContext();
        AbstractC10379bz0.m10863o(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) applicationContext;
        if (!this.f38474k) {
            this.f38474k = true;
            if (this.f38468e == null) {
                this.f38468e = application;
            }
            application.registerActivityLifecycleCallbacks(this);
            application.registerComponentCallbacks(this.f38475l);
        }
        if (!z) {
            boolean z2 = context instanceof Activity;
            boolean z3 = this.f38469f == null;
            if (!z3 || z2) {
                m24998h(EnumC7690mg.APP_OPEN);
                if (z3 && z2) {
                    Activity activity = (Activity) context;
                    m24997g(activity);
                    this.f38473j.add(activity);
                    this.f38471h = 1;
                    this.f38470g = false;
                }
            } else {
                this.f38470g = true;
                m24998h(EnumC7690mg.APP_CLOSE);
            }
        }
        PS0.m5634a("ApplicationService.init: entryState=" + this.f38467d, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m25000j(p000.AbstractC0017AF r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p000.C8117sh
            if (r0 == 0) goto L13
            r0 = r8
            sh r0 = (p000.C8117sh) r0
            int r1 = r0.f57137h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57137h = r1
            goto L18
        L13:
            sh r0 = new sh
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f57135f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f57137h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r8)
            goto L61
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L2f:
            p000.AbstractC13426uh0.m34954S(r8)
            android.app.Activity r8 = r7.f38469f
            if (r8 != 0) goto L39
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        L39:
            Sq2 r2 = new Sq2
            r2.<init>()
            k5 r4 = new k5
            r5 = 10
            r4.<init>(r2, r5)
            android.view.Window r8 = r8.getWindow()
            android.view.View r8 = r8.getDecorView()
            G7 r5 = new G7
            r6 = 5
            r5.<init>(r7, r4, r7, r6)
            r8.post(r5)
            r0.f57137h = r3
            jr r8 = r2.f14158a
            java.lang.Object r8 = r8.mo129d(r0)
            if (r8 != r1) goto L61
            return r1
        L61:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a.m25000j(AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0093, code lost:
    
        if (p000.FB1.m2152Y(100, r0) == r1) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0093 -> B:32:0x0054). Please report as a decompilation issue!!! */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m25001k(p000.AbstractC0017AF r12) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a.m25001k(AF):java.lang.Object");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AbstractC10379bz0.m10865q(activity, "activity");
        PS0.m5634a("ApplicationService.onActivityCreated(" + this.f38471h + ',' + this.f38467d + "): " + activity, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        PS0.m5634a("ApplicationService.onActivityDestroyed(" + this.f38471h + ',' + this.f38467d + "): " + activity, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        PS0.m5634a("ApplicationService.onActivityPaused(" + this.f38471h + ',' + this.f38467d + "): " + activity, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        PS0.m5634a("ApplicationService.onActivityResumed(" + this.f38471h + ',' + this.f38467d + "): " + activity, null);
        if (activity instanceof InterfaceC9851We1) {
            return;
        }
        if (!AbstractC10379bz0.m10859k(this.f38469f, activity)) {
            m24997g(activity);
        }
        if ((!m24995e() || this.f38470g) && !this.f38472i) {
            Set set = this.f38473j;
            set.clear();
            set.add(activity);
            this.f38471h = 1;
            m24993c();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        AbstractC10379bz0.m10865q(activity, "p0");
        AbstractC10379bz0.m10865q(bundle, "p1");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        PS0.m5634a("ApplicationService.onActivityStarted(" + this.f38471h + ',' + this.f38467d + "): " + activity, null);
        boolean m10859k = AbstractC10379bz0.m10859k(this.f38469f, activity);
        Set set = this.f38473j;
        if (m10859k && set.contains(activity)) {
            return;
        }
        boolean z = activity instanceof InterfaceC9851We1;
        boolean z2 = this.f38472i;
        if (!z && this.f38469f == null && !z2) {
            this.f38470g = true;
        }
        if (!z && !AbstractC10379bz0.m10859k(this.f38469f, activity)) {
            m24997g(activity);
        }
        boolean add = set.add(activity);
        if (!z && ((!m24995e() || this.f38470g) && !this.f38472i)) {
            set.clear();
            set.add(activity);
            this.f38471h = 1;
            m24993c();
            return;
        }
        if (!z && z2) {
            this.f38472i = false;
        } else if (add) {
            this.f38471h++;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Activity activity2;
        AbstractC10379bz0.m10865q(activity, "activity");
        PS0.m5634a("ApplicationService.onActivityStopped(" + this.f38471h + ',' + this.f38467d + "): " + activity, null);
        boolean z = activity instanceof InterfaceC9851We1;
        if (!z) {
            this.f38472i = activity.isChangingConfigurations();
        }
        if (z || !this.f38472i) {
            if (this.f38473j.remove(activity)) {
                int i = this.f38471h - 1;
                this.f38471h = i;
                if (i <= 0) {
                    this.f38471h = 0;
                    if (!z || (activity2 = this.f38469f) != null) {
                        m24997g(null);
                        m24994d();
                    } else if (z && activity2 == null && this.f38467d == EnumC7690mg.NOTIFICATION_CLICK) {
                        m24998h(EnumC7690mg.APP_CLOSE);
                    }
                }
            }
            if (z && this.f38469f == null && this.f38467d == EnumC7690mg.NOTIFICATION_CLICK) {
                m24998h(EnumC7690mg.APP_CLOSE);
            }
        }
        this.f38464a.m2065a(new C7825oh(activity));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f38466c.m2065a(C7906ph.f54977i);
    }
}
