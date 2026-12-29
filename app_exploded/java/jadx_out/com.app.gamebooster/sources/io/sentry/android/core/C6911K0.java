package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* renamed from: io.sentry.android.core.K0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6911K0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final WeakReference f47731a;

    /* renamed from: b */
    public final /* synthetic */ AlertDialogC6913L0 f47732b;

    public C6911K0(AlertDialogC6913L0 alertDialogC6913L0, WeakReference weakReference) {
        this.f47732b = alertDialogC6913L0;
        this.f47731a = weakReference;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (activity == this.f47731a.get()) {
            AlertDialogC6913L0 alertDialogC6913L0 = this.f47732b;
            C6903G0 c6903g0 = alertDialogC6913L0.f47743e;
            if (c6903g0 != null) {
                c6903g0.m30712a();
                alertDialogC6913L0.f47743e = null;
            }
            if (alertDialogC6913L0.f47744f != null) {
                Activity m30726a = AlertDialogC6913L0.m30726a(alertDialogC6913L0.getContext());
                if (m30726a != null) {
                    m30726a.getApplication().unregisterActivityLifecycleCallbacks(alertDialogC6913L0.f47744f);
                }
                alertDialogC6913L0.f47744f = null;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C6903G0 c6903g0;
        if (activity != this.f47731a.get() || (c6903g0 = this.f47732b.f47743e) == null) {
            return;
        }
        c6903g0.m30715d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AlertDialogC6913L0 alertDialogC6913L0;
        C6903G0 c6903g0;
        WeakReference weakReference = this.f47731a;
        if (activity != weakReference.get() || (c6903g0 = (alertDialogC6913L0 = this.f47732b).f47743e) == null) {
            return;
        }
        alertDialogC6913L0.getClass();
        c6903g0.m30714c(activity, new C6954g(2, alertDialogC6913L0, weakReference));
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
