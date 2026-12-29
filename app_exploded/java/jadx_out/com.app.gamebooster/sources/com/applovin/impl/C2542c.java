package com.applovin.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.applovin.impl.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2542c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private final List f23368a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b */
    private WeakReference f23369b;

    /* renamed from: c */
    private WeakReference f23370c;

    public C2542c(Context context) {
        this.f23369b = new WeakReference(null);
        this.f23370c = new WeakReference(null);
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            this.f23369b = new WeakReference(activity);
            if (activity.hasWindowFocus()) {
                this.f23370c = this.f23369b;
            }
        }
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this);
    }

    /* renamed from: a */
    public Activity m11862a() {
        return (Activity) this.f23370c.get();
    }

    /* renamed from: b */
    public Activity m11864b() {
        return (Activity) this.f23369b.get();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Iterator it = new ArrayList(this.f23368a).iterator();
        while (it.hasNext()) {
            ((AbstractC2532b) it.next()).onActivityCreated(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Iterator it = new ArrayList(this.f23368a).iterator();
        while (it.hasNext()) {
            ((AbstractC2532b) it.next()).onActivityDestroyed(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f23370c = new WeakReference(null);
        Iterator it = new ArrayList(this.f23368a).iterator();
        while (it.hasNext()) {
            ((AbstractC2532b) it.next()).onActivityPaused(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        WeakReference weakReference = new WeakReference(activity);
        this.f23369b = weakReference;
        this.f23370c = weakReference;
        Iterator it = new ArrayList(this.f23368a).iterator();
        while (it.hasNext()) {
            ((AbstractC2532b) it.next()).onActivityResumed(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Iterator it = new ArrayList(this.f23368a).iterator();
        while (it.hasNext()) {
            ((AbstractC2532b) it.next()).onActivitySaveInstanceState(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Iterator it = new ArrayList(this.f23368a).iterator();
        while (it.hasNext()) {
            ((AbstractC2532b) it.next()).onActivityStarted(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Iterator it = new ArrayList(this.f23368a).iterator();
        while (it.hasNext()) {
            ((AbstractC2532b) it.next()).onActivityStopped(activity);
        }
    }

    /* renamed from: a */
    public void m11863a(AbstractC2532b abstractC2532b) {
        this.f23368a.add(abstractC2532b);
    }

    /* renamed from: b */
    public void m11865b(AbstractC2532b abstractC2532b) {
        this.f23368a.remove(abstractC2532b);
    }
}
