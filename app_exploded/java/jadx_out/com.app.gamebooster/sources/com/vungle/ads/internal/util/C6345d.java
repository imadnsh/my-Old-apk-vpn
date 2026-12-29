package com.vungle.ads.internal.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.vungle.ads.internal.p022ui.InterfaceC6311m;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.util.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6345d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: f */
    public static final C6345d f42751f = new C6345d();

    /* renamed from: b */
    public volatile int f42753b;

    /* renamed from: c */
    public volatile boolean f42754c;

    /* renamed from: d */
    public volatile C6343c f42755d;

    /* renamed from: a */
    public final AtomicBoolean f42752a = new AtomicBoolean(false);

    /* renamed from: e */
    public final CopyOnWriteArraySet f42756e = new CopyOnWriteArraySet();

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41165d);
        p0.startActivity(p1);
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
        Iterator it = this.f42756e.iterator();
        while (it.hasNext()) {
            ((AbstractC6341b) it.next()).mo28458a(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        Iterator it = this.f42756e.iterator();
        while (it.hasNext()) {
            ((AbstractC6341b) it.next()).mo28459b(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f42753b++;
        if (this.f42754c || this.f42753b != 1) {
            return;
        }
        this.f42754c = true;
        C6343c c6343c = this.f42755d;
        if (c6343c != null) {
            Context context = (Context) c6343c.m28507b().get();
            if (context != null) {
                AbstractC6339a.m28498a(context, c6343c.m28508c(), c6343c.m28509d(), c6343c.m28506a());
            }
            this.f42755d = null;
        }
        Iterator it = this.f42756e.iterator();
        while (it.hasNext()) {
            ((AbstractC6341b) it.next()).mo27630b();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        this.f42753b--;
        if (this.f42754c && this.f42753b == 0) {
            this.f42754c = false;
            Iterator it = this.f42756e.iterator();
            while (it.hasNext()) {
                ((AbstractC6341b) it.next()).mo27629a();
            }
        }
    }

    /* renamed from: a */
    public static final boolean m28517a(C6345d c6345d, Context context, Intent intent, Intent intent2, InterfaceC6311m interfaceC6311m) {
        c6345d.getClass();
        try {
            if (intent != null) {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                if (interfaceC6311m != null) {
                    interfaceC6311m.mo28246a(true);
                }
            } else {
                if (intent2 == null) {
                    return false;
                }
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent2);
            }
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Failed to start activity: ");
            m17298a.append(e.getClass().getSimpleName());
            AbstractC6363v.m28588b("ActivityManager", m17298a.toString());
            if (intent != null && interfaceC6311m != null) {
                try {
                    interfaceC6311m.mo28246a(false);
                } catch (Exception unused) {
                    return false;
                }
            }
            if (intent != null && intent2 != null) {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent2);
            }
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public static final void m28513a(C6345d c6345d, Context context) {
        Object m34972o;
        if (c6345d.f42752a.getAndSet(true)) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            AbstractC10379bz0.m10863o(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(c6345d);
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("ActivityManager", "Error initializing ActivityManager", m31478a);
            c6345d.f42752a.set(false);
        }
    }

    /* renamed from: a */
    public static final boolean m28516a(C6345d c6345d) {
        return !c6345d.f42752a.get() || c6345d.f42754c;
    }

    /* renamed from: a */
    public static final void m28514a(C6345d c6345d, AbstractC6341b abstractC6341b) {
        c6345d.f42756e.add(abstractC6341b);
    }

    /* renamed from: a */
    public final void m28518a(AbstractC6341b abstractC6341b) {
        AbstractC10379bz0.m10865q(abstractC6341b, "callback");
        this.f42756e.remove(abstractC6341b);
    }
}
