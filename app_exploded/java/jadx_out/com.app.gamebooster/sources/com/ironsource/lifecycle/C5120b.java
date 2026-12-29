package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.ironsource.EnumC3351Da;
import com.ironsource.InterfaceC3333Ca;
import com.ironsource.InterfaceC3697Wf;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.lifecycle.FragmentC5119a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p000.Yw2;

/* renamed from: com.ironsource.lifecycle.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C5120b implements Application.ActivityLifecycleCallbacks {

    /* renamed from: m */
    private static final C5120b f35703m = new C5120b();

    /* renamed from: n */
    private static AtomicBoolean f35704n = new AtomicBoolean(false);

    /* renamed from: o */
    static final long f35705o = 700;

    /* renamed from: a */
    private int f35706a = 0;

    /* renamed from: b */
    private int f35707b = 0;

    /* renamed from: c */
    private boolean f35708c = true;

    /* renamed from: d */
    private boolean f35709d = true;

    /* renamed from: e */
    private EnumC3351Da f35710e = EnumC3351Da.NONE;

    /* renamed from: f */
    private final List<InterfaceC3333Ca> f35711f = new CopyOnWriteArrayList();

    /* renamed from: g */
    private final AtomicReference<InterfaceC3697Wf.a> f35712g = new AtomicReference<>();

    /* renamed from: h */
    private final Runnable f35713h = new Yw2(this, 1);

    /* renamed from: i */
    private final Runnable f35714i = new Yw2(this, 2);

    /* renamed from: j */
    private final Runnable f35715j = new Yw2(this, 3);

    /* renamed from: k */
    private final Runnable f35716k = new Yw2(this, 4);

    /* renamed from: l */
    private final FragmentC5119a.a f35717l = new a();

    /* renamed from: com.ironsource.lifecycle.b$a */
    public class a implements FragmentC5119a.a {
        public a() {
        }

        @Override // com.ironsource.lifecycle.FragmentC5119a.a
        /* renamed from: a */
        public void mo22358a(Activity activity) {
            C5120b.this.m22377b(activity);
        }

        @Override // com.ironsource.lifecycle.FragmentC5119a.a
        /* renamed from: b */
        public void mo22359b(Activity activity) {
            C5120b.this.m22380c(activity);
        }

        @Override // com.ironsource.lifecycle.FragmentC5119a.a
        /* renamed from: c */
        public void mo22360c(Activity activity) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m22369g() {
        m22361a();
        m22363b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public /* synthetic */ void m22370h() {
        Iterator<InterfaceC3333Ca> it = this.f35711f.iterator();
        while (it.hasNext()) {
            it.next().mo17920d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public /* synthetic */ void m22371i() {
        Iterator<InterfaceC3333Ca> it = this.f35711f.iterator();
        while (it.hasNext()) {
            it.next().mo17917a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public /* synthetic */ void m22372j() {
        Iterator<InterfaceC3333Ca> it = this.f35711f.iterator();
        while (it.hasNext()) {
            it.next().mo17919c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public /* synthetic */ void m22373k() {
        Iterator<InterfaceC3333Ca> it = this.f35711f.iterator();
        while (it.hasNext()) {
            it.next().mo17918b();
        }
    }

    /* renamed from: f */
    public boolean m22383f() {
        EnumC3351Da enumC3351Da = this.f35710e;
        return enumC3351Da == EnumC3351Da.STARTED || enumC3351Da == EnumC3351Da.RESUMED || enumC3351Da == EnumC3351Da.PAUSED;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        FragmentC5119a.m22354b(activity);
        FragmentC5119a m22352a = FragmentC5119a.m22352a(activity);
        if (m22352a != null) {
            m22352a.m22357d(this.f35717l);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        m22374a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m22381d(activity);
    }

    /* renamed from: d */
    public static C5120b m22366d() {
        return f35703m;
    }

    /* renamed from: a */
    public void m22376a(InterfaceC3333Ca interfaceC3333Ca) {
        if (!IronsourceLifecycleProvider.m22350a() || interfaceC3333Ca == null || this.f35711f.contains(interfaceC3333Ca)) {
            return;
        }
        this.f35711f.add(interfaceC3333Ca);
    }

    /* renamed from: b */
    public void m22378b(InterfaceC3333Ca interfaceC3333Ca) {
        if (this.f35711f.contains(interfaceC3333Ca)) {
            this.f35711f.remove(interfaceC3333Ca);
        }
    }

    /* renamed from: c */
    public EnumC3351Da m22379c() {
        return this.f35710e;
    }

    /* renamed from: e */
    public boolean m22382e() {
        return this.f35710e == EnumC3351Da.STOPPED;
    }

    /* renamed from: c */
    public void m22380c(Activity activity) {
        int i = this.f35706a + 1;
        this.f35706a = i;
        if (i == 1 && this.f35709d) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f35716k);
            this.f35709d = false;
            this.f35710e = EnumC3351Da.STARTED;
        }
    }

    /* renamed from: d */
    public void m22381d(Activity activity) {
        this.f35706a--;
        m22363b();
    }

    /* renamed from: b */
    public void m22377b(Activity activity) {
        int i = this.f35707b + 1;
        this.f35707b = i;
        if (i == 1) {
            if (this.f35708c) {
                IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f35715j);
                this.f35708c = false;
                this.f35710e = EnumC3351Da.RESUMED;
            } else {
                InterfaceC3697Wf.a aVar = this.f35712g.get();
                if (aVar != null) {
                    aVar.m20147a();
                }
            }
        }
    }

    /* renamed from: a */
    public void m22375a(Context context) {
        Application application;
        if (!f35704n.compareAndSet(false, true) || (application = (Application) context.getApplicationContext()) == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
    }

    /* renamed from: a */
    public void m22374a(Activity activity) {
        int i = this.f35707b - 1;
        this.f35707b = i;
        if (i == 0) {
            this.f35712g.set(IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new Yw2(this, 0), f35705o));
        }
    }

    /* renamed from: b */
    private void m22363b() {
        if (this.f35706a == 0 && this.f35708c) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f35714i);
            this.f35709d = true;
            this.f35710e = EnumC3351Da.STOPPED;
        }
    }

    /* renamed from: a */
    private void m22361a() {
        if (this.f35707b == 0) {
            this.f35708c = true;
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f35713h);
            this.f35710e = EnumC3351Da.PAUSED;
        }
    }
}
