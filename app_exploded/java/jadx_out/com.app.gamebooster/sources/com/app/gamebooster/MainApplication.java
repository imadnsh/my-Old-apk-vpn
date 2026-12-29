package com.app.gamebooster;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import com.app.gamebooster.features.overlay.OverlayService;
import com.facebook.react.defaults.DefaultComponentsRegistry;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.performance.C7013g;
import io.sentry.android.core.performance.C7014h;
import io.sentry.react.expo.C7326a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import org.koin.core.error.KoinApplicationAlreadyStartedException;
import p000.AbstractC10216az0;
import p000.AbstractC10379bz0;
import p000.AbstractC12586pY0;
import p000.AbstractC12597pc1;
import p000.AbstractC6692hP;
import p000.AbstractC8539yz;
import p000.C10268bI0;
import p000.C11599jV0;
import p000.C11762kV0;
import p000.C13433uj1;
import p000.C13497v42;
import p000.C14081yi1;
import p000.C8364wN;
import p000.D40;
import p000.EnumC13203tG1;
import p000.G40;
import p000.H40;
import p000.InterfaceC11270hT1;
import p000.InterfaceC13254te0;
import p000.InterfaceC9675Sy1;
import p000.InterfaceC9699Tj1;
import p000.QQ0;
import p000.U51;
import p000.VA1;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/app/gamebooster/MainApplication;", "Landroid/app/Application;", "LSy1;", "LhT1;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", "uj1", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class MainApplication extends Application implements InterfaceC9675Sy1, InterfaceC11270hT1, Application.ActivityLifecycleCallbacks {

    /* renamed from: e */
    public static volatile boolean f26602e;

    /* renamed from: f */
    public static final CopyOnWriteArraySet f26603f = new CopyOnWriteArraySet();

    /* renamed from: a */
    public int f26604a;

    /* renamed from: b */
    public boolean f26605b;

    /* renamed from: c */
    public boolean f26606c;

    /* renamed from: d */
    public final VA1 f26607d = new VA1(this, new C11762kV0(this));

    public static void safedk_MainApplication_onCreate_4a85c2972568624f9c21b362fbd30385(MainApplication p0) {
        C7013g c7013g = C7013g.f48169z;
        long uptimeMillis = SystemClock.uptimeMillis();
        C7013g m30851c = C7013g.m30851c();
        C7014h c7014h = m30851c.f48175f;
        if (c7014h.f48196c == 0) {
            c7014h.m30865f(uptimeMillis);
            m30851c.m30858h(p0);
        }
        super.onCreate();
        C8364wN c8364wN = C8364wN.f59683f;
        if (C8364wN.f59684g == null) {
            C11599jV0 c11599jV0 = new C11599jV0(p0, 0);
            synchronized (c8364wN) {
                C10268bI0 c10268bI0 = new C10268bI0();
                if (C8364wN.f59684g != null) {
                    throw new KoinApplicationAlreadyStartedException("A Koin Application has already been started");
                }
                C8364wN.f59684g = c10268bI0.f21736a;
                c11599jV0.invoke(c10268bI0);
                c10268bI0.f21736a.m31526h();
            }
        }
        p0.registerActivityLifecycleCallbacks(p0);
        ArrayList arrayList = AbstractC10216az0.f21599f;
        if (arrayList == null) {
            C13497v42 c13497v42 = D40.f2413b;
            List m33290r = AbstractC12586pY0.m33290r();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = m33290r.iterator();
            while (it.hasNext()) {
                List mo7086d = ((InterfaceC9699Tj1) it.next()).mo7086d();
                AbstractC10379bz0.m10864p(mo7086d, "createApplicationLifecycleListeners(...)");
                AbstractC8539yz.m36252x0(mo7086d, arrayList2);
            }
            AbstractC10216az0.f21599f = arrayList2;
            arrayList = arrayList2;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((QQ0) it2.next()).getClass();
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        C7014h c7014h2 = C7013g.m30851c().f48175f;
        if (c7014h2.m30862c()) {
            c7014h2.f48194a = MainApplication.class.getName().concat(".onCreate");
            c7014h2.f48197d = uptimeMillis2;
        }
    }

    /* renamed from: a */
    public final ReactHostImpl m16020a() {
        Context applicationContext = getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
        m16021b(applicationContext);
        int i = VA1.f16110f;
        Context applicationContext2 = getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext2, "getApplicationContext(...)");
        VA1 va1 = this.f26607d;
        AbstractC10379bz0.m10865q(va1, "reactNativeHost");
        if (U51.f15188j == null) {
            ArrayList arrayList = va1.f16112d;
            boolean mo7290d = va1.mo7290d();
            G40 g40 = new G40(new WeakReference(applicationContext2), va1);
            ComponentFactory componentFactory = new ComponentFactory();
            DefaultComponentsRegistry.register(componentFactory);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C7326a) it.next()).getClass();
            }
            ReactHostImpl reactHostImpl = new ReactHostImpl(applicationContext2, g40, componentFactory, mo7290d);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((C7326a) it2.next()).getClass();
            }
            reactHostImpl.f26823u.add(new H40(va1, mo7290d, 0));
            U51.f15188j = reactHostImpl;
        }
        ReactHostImpl reactHostImpl2 = U51.f15188j;
        AbstractC10379bz0.m10863o(reactHostImpl2, "null cannot be cast to non-null type com.facebook.react.ReactHost");
        return reactHostImpl2;
    }

    /* renamed from: b */
    public final synchronized void m16021b(Context context) {
        EnumC13203tG1 enumC13203tG1;
        if (this.f26606c) {
            return;
        }
        EnumC13203tG1 enumC13203tG12 = AbstractC6692hP.f46255a;
        try {
            String upperCase = BuildConfig.REACT_NATIVE_RELEASE_LEVEL.toUpperCase(Locale.ROOT);
            AbstractC10379bz0.m10864p(upperCase, "toUpperCase(...)");
            enumC13203tG1 = EnumC13203tG1.valueOf(upperCase);
        } catch (IllegalArgumentException unused) {
            enumC13203tG1 = EnumC13203tG1.f57635a;
        }
        AbstractC10379bz0.m10865q(enumC13203tG1, "<set-?>");
        AbstractC6692hP.f46255a = enumC13203tG1;
        U51.m7264w(context);
        this.f26606c = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AbstractC10379bz0.m10865q(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        int i = this.f26604a + 1;
        this.f26604a = i;
        if (i != 1 || this.f26605b) {
            return;
        }
        f26602e = true;
        Iterator it = f26603f.iterator();
        while (it.hasNext()) {
            OverlayService overlayService = ((C13433uj1) it.next()).f58625a;
            int i2 = OverlayService.f26618t;
            overlayService.m16031f();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        boolean isChangingConfigurations = activity.isChangingConfigurations();
        this.f26605b = isChangingConfigurations;
        int i = this.f26604a - 1;
        this.f26604a = i;
        if (i != 0 || isChangingConfigurations) {
            return;
        }
        f26602e = false;
        Iterator it = f26603f.iterator();
        while (it.hasNext()) {
            OverlayService overlayService = ((C13433uj1) it.next()).f58625a;
            overlayService.f26630m.m29964m(C14081yi1.f61344a);
            overlayService.m16039n();
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC10379bz0.m10865q(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        ArrayList arrayList = AbstractC10216az0.f21599f;
        if (arrayList == null) {
            C13497v42 c13497v42 = D40.f2413b;
            List m33290r = AbstractC12586pY0.m33290r();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = m33290r.iterator();
            while (it.hasNext()) {
                List mo7086d = ((InterfaceC9699Tj1) it.next()).mo7086d();
                AbstractC10379bz0.m10864p(mo7086d, "createApplicationLifecycleListeners(...)");
                AbstractC8539yz.m36252x0(mo7086d, arrayList2);
            }
            AbstractC10216az0.f21599f = arrayList2;
            arrayList = arrayList2;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((QQ0) it2.next()).getClass();
            Iterator it3 = AbstractC12597pc1.f54937a.iterator();
            while (it3.hasNext()) {
                ((InterfaceC13254te0) it3.next()).invoke();
            }
        }
    }

    @Override // android.app.Application
    public final void onCreate() {
        Logger.m26786d("SafeDK|SafeDK: App> Lcom/app/gamebooster/MainApplication;->onCreate()V");
        DexBridge.appClassOnCreateBefore(this);
        safedk_MainApplication_onCreate_4a85c2972568624f9c21b362fbd30385(this);
    }
}
