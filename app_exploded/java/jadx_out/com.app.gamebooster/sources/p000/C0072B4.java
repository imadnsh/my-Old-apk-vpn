package p000;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: B4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0072B4 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public Object f797a;

    /* renamed from: b */
    public Activity f798b;

    /* renamed from: c */
    public final int f799c;

    /* renamed from: d */
    public boolean f800d = false;

    /* renamed from: e */
    public boolean f801e = false;

    /* renamed from: f */
    public boolean f802f = false;

    public C0072B4(Activity activity) {
        this.f798b = activity;
        this.f799c = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f798b == activity) {
            this.f798b = null;
            this.f801e = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f801e || this.f802f || this.f800d) {
            return;
        }
        Object obj = this.f797a;
        try {
            Object obj2 = AbstractC0137C4.f1574c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f799c) {
                AbstractC0137C4.f1578g.postAtFrontOfQueue(new RunnableC12605pf0(17, AbstractC0137C4.f1573b.get(activity), obj2));
                this.f802f = true;
                this.f797a = null;
            }
        } catch (Throwable th) {
            AbstractC6925S.m30752i("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f798b == activity) {
            this.f800d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
