package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import com.applovin.impl.AbstractC2532b;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.C2548c5;
import com.ironsource.C5126m4;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class SessionTracker {
    public static final String ACTION_APPLICATION_PAUSED = "com.applovin.application_paused";
    public static final String ACTION_APPLICATION_RESUMED = "com.applovin.application_resumed";

    /* renamed from: a */
    final C2782l f25549a;

    /* renamed from: b */
    private final String f25550b = UUID.randomUUID().toString();

    /* renamed from: c */
    private final AtomicBoolean f25551c = new AtomicBoolean();

    /* renamed from: d */
    private final AtomicBoolean f25552d = new AtomicBoolean();

    /* renamed from: e */
    private final AtomicInteger f25553e = new AtomicInteger();

    /* renamed from: f */
    private final AtomicLong f25554f = new AtomicLong();

    /* renamed from: g */
    private final AtomicLong f25555g = new AtomicLong();

    /* renamed from: h */
    private final AtomicLong f25556h = new AtomicLong();

    /* renamed from: i */
    private Date f25557i;

    /* renamed from: j */
    private Date f25558j;

    /* renamed from: com.applovin.impl.sdk.SessionTracker$a */
    public class C2763a extends AbstractC2532b {
        public C2763a() {
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            SessionTracker.this.m14218b();
        }
    }

    /* renamed from: com.applovin.impl.sdk.SessionTracker$b */
    public class ComponentCallbacks2C2764b implements ComponentCallbacks2 {
        public ComponentCallbacks2C2764b() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i) {
            SessionTracker.this.f25553e.set(i);
            if (i == 20) {
                SessionTracker.this.m14215a();
            }
        }
    }

    /* renamed from: com.applovin.impl.sdk.SessionTracker$c */
    public class C2765c extends BroadcastReceiver {
        public C2765c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.USER_PRESENT".equals(action)) {
                if (AbstractC2817t7.m15232h()) {
                    SessionTracker.this.m14218b();
                }
            } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                SessionTracker.this.m14215a();
            }
        }
    }

    /* renamed from: com.applovin.impl.sdk.SessionTracker$d */
    public static /* synthetic */ class C2766d {

        /* renamed from: a */
        static final /* synthetic */ int[] f25562a;

        static {
            int[] iArr = new int[EnumC2767e.values().length];
            f25562a = iArr;
            try {
                iArr[EnumC2767e.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25562a[EnumC2767e.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25562a[EnumC2767e.RESUMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.applovin.impl.sdk.SessionTracker$e */
    public enum EnumC2767e {
        STARTED(C5126m4.i.f35966g0),
        PAUSED("paused"),
        RESUMED("resumed");


        /* renamed from: a */
        private final String f25567a;

        EnumC2767e(String str) {
            this.f25567a = str;
        }

        /* renamed from: b */
        public String m14223b() {
            return this.f25567a;
        }
    }

    public SessionTracker(C2782l c2782l) {
        this.f25549a = c2782l;
        Application application = (Application) C2782l.m14609p();
        application.registerActivityLifecycleCallbacks(new C2763a());
        application.registerComponentCallbacks(new ComponentCallbacks2C2764b());
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        application.registerReceiver(new C2765c(), intentFilter);
    }

    /* renamed from: d */
    private void m14221d() {
        this.f25549a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25549a.m14635Q().m15050a("SessionTracker", "Application Resumed");
        }
        this.f25555g.set(System.currentTimeMillis());
        this.f25556h.addAndGet(this.f25555g.get() - this.f25554f.get());
        boolean booleanValue = ((Boolean) this.f25549a.m14652a(C2548c5.f23442C3)).booleanValue();
        long longValue = ((Long) this.f25549a.m14652a(C2548c5.f23450D3)).longValue();
        AppLovinBroadcastManager.sendBroadcastSync(new Intent(ACTION_APPLICATION_RESUMED), null);
        if (this.f25551c.getAndSet(false)) {
            return;
        }
        long millis = TimeUnit.MINUTES.toMillis(longValue);
        if (this.f25558j == null || System.currentTimeMillis() - this.f25558j.getTime() >= millis) {
            this.f25549a.m14621G().trackEvent("resumed");
            if (booleanValue) {
                this.f25558j = new Date();
            }
        }
        if (booleanValue) {
            return;
        }
        this.f25558j = new Date();
    }

    public long getAppEnteredBackgroundTimeMillis() {
        return this.f25554f.get();
    }

    public long getAppEnteredForegroundTimeMillis() {
        return this.f25555g.get();
    }

    public EnumC2767e getCurrentApplicationState() {
        return this.f25552d.get() ? EnumC2767e.PAUSED : this.f25554f.get() != 0 ? EnumC2767e.RESUMED : EnumC2767e.STARTED;
    }

    public long getCurrentApplicationStateDurationMillis() {
        long m14608o;
        long currentTimeMillis = System.currentTimeMillis();
        int i = C2766d.f25562a[getCurrentApplicationState().ordinal()];
        if (i == 1) {
            m14608o = C2782l.m14608o();
        } else if (i == 2) {
            m14608o = this.f25554f.get();
        } else {
            if (i != 3) {
                return -1L;
            }
            m14608o = this.f25555g.get();
        }
        return currentTimeMillis - m14608o;
    }

    public int getLastTrimMemoryLevel() {
        return this.f25553e.get();
    }

    public String getSessionId() {
        return this.f25550b;
    }

    public long getTotalBackgroundDurationMillis() {
        if (getCurrentApplicationState() != EnumC2767e.PAUSED) {
            return this.f25556h.get();
        }
        return getCurrentApplicationStateDurationMillis() + this.f25556h.get();
    }

    public boolean isApplicationPaused() {
        return this.f25552d.get();
    }

    public void pauseForClick() {
        this.f25551c.set(true);
    }

    public void resumeForClick() {
        this.f25551c.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14215a() {
        if (this.f25552d.compareAndSet(false, true)) {
            m14219c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m14218b() {
        if (this.f25552d.compareAndSet(true, false)) {
            m14221d();
        }
    }

    /* renamed from: c */
    private void m14219c() {
        this.f25549a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25549a.m14635Q().m15050a("SessionTracker", "Application Paused");
        }
        this.f25554f.set(System.currentTimeMillis());
        AppLovinBroadcastManager.sendBroadcastSync(new Intent(ACTION_APPLICATION_PAUSED), null);
        if (this.f25551c.get()) {
            return;
        }
        boolean booleanValue = ((Boolean) this.f25549a.m14652a(C2548c5.f23442C3)).booleanValue();
        long millis = TimeUnit.MINUTES.toMillis(((Long) this.f25549a.m14652a(C2548c5.f23458E3)).longValue());
        if (this.f25557i == null || System.currentTimeMillis() - this.f25557i.getTime() >= millis) {
            this.f25549a.m14621G().trackEvent("paused");
            if (booleanValue) {
                this.f25557i = new Date();
            }
        }
        if (booleanValue) {
            return;
        }
        this.f25557i = new Date();
    }
}
