package com.iab.omid.library.vungle.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* renamed from: com.iab.omid.library.vungle.internal.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3243d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private boolean f27831a;

    /* renamed from: b */
    public boolean f27832b;

    /* renamed from: c */
    private a f27833c;

    /* renamed from: com.iab.omid.library.vungle.internal.d$a */
    public interface a {
        /* renamed from: a */
        void mo17227a(boolean z);
    }

    /* renamed from: a */
    public void m17242a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* renamed from: b */
    public ActivityManager.RunningAppProcessInfo m17244b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    /* renamed from: c */
    public boolean m17245c() {
        return this.f27832b;
    }

    /* renamed from: d */
    public boolean mo17232d() {
        return false;
    }

    /* renamed from: e */
    public void m17246e() {
        m17240a(m17241a());
    }

    /* renamed from: f */
    public void m17247f() {
        this.f27831a = true;
        boolean m17241a = m17241a();
        this.f27832b = m17241a;
        mo17231b(m17241a);
    }

    /* renamed from: g */
    public void m17248g() {
        this.f27831a = false;
        this.f27833c = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        m17240a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m17240a(m17241a());
    }

    /* renamed from: a */
    public void m17243a(a aVar) {
        this.f27833c = aVar;
    }

    /* renamed from: b */
    public void mo17231b(boolean z) {
    }

    /* renamed from: a */
    private void m17240a(boolean z) {
        if (this.f27832b != z) {
            this.f27832b = z;
            if (this.f27831a) {
                mo17231b(z);
                a aVar = this.f27833c;
                if (aVar != null) {
                    aVar.mo17227a(z);
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m17241a() {
        return m17244b().importance == 100 || mo17232d();
    }
}
