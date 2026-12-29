package p000;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import com.unity3d.coherence.C5803f;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* renamed from: ro1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ComponentCallbacks2C12959ro1 implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: a */
    public final C5803f f56472a;

    /* renamed from: b */
    public final Set f56473b = Collections.newSetFromMap(new IdentityHashMap());

    /* renamed from: c */
    public boolean f56474c;

    public ComponentCallbacks2C12959ro1(C5803f c5803f) {
        this.f56472a = c5803f;
    }

    /* renamed from: a */
    public final void m33966a(Activity activity, int i) {
        this.f56472a.m27285a(i, (activity.isChangingConfigurations() ? 8 : 0) | (activity.isFinishing() ? 16 : 0), activity.getClass().getName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m33966a(activity, 16);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        m33966a(activity, 21);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m33966a(activity, 19);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m33966a(activity, 18);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m33966a(activity, 17);
        this.f56473b.add(activity);
        if (this.f56474c) {
            return;
        }
        this.f56474c = true;
        this.f56472a.m27285a(2, 0, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m33966a(activity, 20);
        Set set = this.f56473b;
        set.remove(activity);
        if (set.isEmpty() && !activity.isChangingConfigurations() && this.f56474c) {
            this.f56474c = false;
            this.f56472a.m27285a(3, 0, null);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f56472a.m27285a(7, 0, null);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if ((i < 15 || i >= 20) && i < 80) {
            return;
        }
        this.f56472a.m27285a(7, 0, null);
    }
}
