package com.iab.omid.library.applovin.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* renamed from: com.iab.omid.library.applovin.internal.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3174d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private boolean f27663a;

    /* renamed from: b */
    protected boolean f27664b;

    /* renamed from: c */
    private a f27665c;

    /* renamed from: com.iab.omid.library.applovin.internal.d$a */
    public interface a {
        /* renamed from: a */
        void mo16914a(boolean z);
    }

    /* renamed from: a */
    public void m16929a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* renamed from: b */
    public ActivityManager.RunningAppProcessInfo m16931b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    /* renamed from: c */
    public boolean m16932c() {
        return this.f27664b;
    }

    /* renamed from: d */
    public boolean mo16919d() {
        return false;
    }

    /* renamed from: e */
    public void m16933e() {
        this.f27663a = true;
        boolean m16928a = m16928a();
        this.f27664b = m16928a;
        mo16918b(m16928a);
    }

    /* renamed from: f */
    public void m16934f() {
        this.f27663a = false;
        this.f27665c = null;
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
        m16927a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m16927a(m16928a());
    }

    /* renamed from: a */
    public void m16930a(a aVar) {
        this.f27665c = aVar;
    }

    /* renamed from: b */
    public void mo16918b(boolean z) {
    }

    /* renamed from: a */
    private void m16927a(boolean z) {
        if (this.f27664b != z) {
            this.f27664b = z;
            if (this.f27663a) {
                mo16918b(z);
                a aVar = this.f27665c;
                if (aVar != null) {
                    aVar.mo16914a(z);
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m16928a() {
        return m16931b().importance == 100 || mo16919d();
    }
}
