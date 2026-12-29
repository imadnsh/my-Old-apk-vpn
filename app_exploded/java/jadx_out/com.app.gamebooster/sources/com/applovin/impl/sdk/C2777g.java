package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.AbstractC2833v3;
import com.applovin.impl.C2650m7;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.Zn2;

/* renamed from: com.applovin.impl.sdk.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2777g implements AppLovinBroadcastManager.Receiver {

    /* renamed from: a */
    private C2650m7 f25643a;

    /* renamed from: b */
    private final Object f25644b = new Object();

    /* renamed from: c */
    private final AtomicBoolean f25645c = new AtomicBoolean();

    /* renamed from: d */
    private boolean f25646d;

    /* renamed from: e */
    private final C2782l f25647e;

    /* renamed from: f */
    private final WeakReference f25648f;

    /* renamed from: g */
    private long f25649g;

    /* renamed from: com.applovin.impl.sdk.g$a */
    public interface a {
        void onAdRefresh();
    }

    public C2777g(C2782l c2782l, a aVar) {
        this.f25648f = new WeakReference(aVar);
        this.f25647e = c2782l;
    }

    /* renamed from: e */
    private void m14490e() {
        if (((Boolean) this.f25647e.m14652a(AbstractC2833v3.f26175P7)).booleanValue()) {
            m14493k();
        }
    }

    /* renamed from: f */
    private void m14491f() {
        if (((Boolean) this.f25647e.m14652a(AbstractC2833v3.f26175P7)).booleanValue()) {
            synchronized (this.f25644b) {
                try {
                    if (this.f25646d) {
                        this.f25647e.m14635Q();
                        if (C2803p.m15039a()) {
                            this.f25647e.m14635Q().m15050a("AdRefreshManager", "Fullscreen ad dismissed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
                        }
                    } else if (this.f25647e.m14699o0().isApplicationPaused()) {
                        this.f25647e.m14635Q();
                        if (C2803p.m15039a()) {
                            this.f25647e.m14635Q().m15050a("AdRefreshManager", "Waiting for the application to enter foreground to resume the timer.");
                        }
                    } else {
                        C2650m7 c2650m7 = this.f25643a;
                        if (c2650m7 != null) {
                            c2650m7.m13049e();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public /* synthetic */ void m14492i() {
        m14494l();
        a aVar = (a) this.f25648f.get();
        if (aVar != null) {
            aVar.onAdRefresh();
        }
    }

    /* renamed from: k */
    private void m14493k() {
        synchronized (this.f25644b) {
            try {
                C2650m7 c2650m7 = this.f25643a;
                if (c2650m7 != null) {
                    c2650m7.m13048d();
                } else {
                    this.f25647e.m14635Q();
                    if (C2803p.m15039a()) {
                        this.f25647e.m14635Q().m15050a("AdRefreshManager", "An ad load is in progress. Will pause refresh once the ad finishes loading.");
                    }
                    this.f25645c.set(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: l */
    private void m14494l() {
        synchronized (this.f25644b) {
            try {
                this.f25643a = null;
                if (!((Boolean) this.f25647e.m14652a(AbstractC2833v3.f26177Q7)).booleanValue()) {
                    AppLovinBroadcastManager.unregisterReceiver(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: n */
    private void m14495n() {
        synchronized (this.f25644b) {
            try {
                C2650m7 c2650m7 = this.f25643a;
                if (c2650m7 != null) {
                    c2650m7.m13049e();
                } else {
                    this.f25645c.set(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public long m14498b() {
        long m13047c;
        synchronized (this.f25644b) {
            try {
                C2650m7 c2650m7 = this.f25643a;
                m13047c = c2650m7 != null ? c2650m7.m13047c() : -1L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return m13047c;
    }

    /* renamed from: c */
    public void m14499c() {
        if (((Boolean) this.f25647e.m14652a(AbstractC2833v3.f26173O7)).booleanValue()) {
            m14493k();
        }
    }

    /* renamed from: d */
    public void m14500d() {
        boolean z;
        a aVar;
        if (((Boolean) this.f25647e.m14652a(AbstractC2833v3.f26173O7)).booleanValue()) {
            synchronized (this.f25644b) {
                try {
                    if (this.f25646d) {
                        this.f25647e.m14635Q();
                        if (C2803p.m15039a()) {
                            this.f25647e.m14635Q().m15050a("AdRefreshManager", "Application resumed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
                        }
                        return;
                    }
                    if (this.f25647e.m14626J().m15030d()) {
                        this.f25647e.m14635Q();
                        if (C2803p.m15039a()) {
                            this.f25647e.m14635Q().m15050a("AdRefreshManager", "Waiting for the full screen ad to be dismissed to resume the timer.");
                        }
                        return;
                    }
                    if (this.f25643a != null) {
                        long m14498b = this.f25649g - m14498b();
                        long longValue = ((Long) this.f25647e.m14652a(AbstractC2833v3.f26171N7)).longValue();
                        if (longValue >= 0 && m14498b > longValue) {
                            m14496a();
                            z = true;
                            if (z || (aVar = (a) this.f25648f.get()) == null) {
                            }
                            aVar.onAdRefresh();
                            return;
                        }
                        this.f25643a.m13049e();
                    }
                    z = false;
                    if (z) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: g */
    public boolean m14501g() {
        return this.f25646d;
    }

    /* renamed from: h */
    public boolean m14502h() {
        boolean z;
        synchronized (this.f25644b) {
            z = this.f25643a != null;
        }
        return z;
    }

    /* renamed from: j */
    public void m14503j() {
        synchronized (this.f25644b) {
            m14493k();
            this.f25646d = true;
        }
    }

    /* renamed from: m */
    public void m14504m() {
        synchronized (this.f25644b) {
            m14495n();
            this.f25646d = false;
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            m14499c();
            return;
        }
        if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            m14500d();
        } else if ("com.applovin.fullscreen_ad_displayed".equals(action)) {
            m14490e();
        } else if ("com.applovin.fullscreen_ad_hidden".equals(action)) {
            m14491f();
        }
    }

    /* renamed from: a */
    public void m14497a(long j) {
        synchronized (this.f25644b) {
            try {
                m14496a();
                this.f25649g = j;
                this.f25643a = C2650m7.m13035a(j, this.f25647e, new Zn2(this, 20));
                if (!((Boolean) this.f25647e.m14652a(AbstractC2833v3.f26177Q7)).booleanValue()) {
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_displayed"));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_hidden"));
                }
                if (((Boolean) this.f25647e.m14652a(AbstractC2833v3.f26175P7)).booleanValue() && (this.f25647e.m14626J().m15030d() || this.f25647e.m14699o0().isApplicationPaused())) {
                    this.f25643a.m13048d();
                }
                if (this.f25645c.compareAndSet(true, false) && ((Boolean) this.f25647e.m14652a(AbstractC2833v3.f26179R7)).booleanValue()) {
                    this.f25647e.m14635Q();
                    if (C2803p.m15039a()) {
                        this.f25647e.m14635Q().m15050a("AdRefreshManager", "Pausing refresh for a previous request.");
                    }
                    this.f25643a.m13048d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m14496a() {
        synchronized (this.f25644b) {
            try {
                C2650m7 c2650m7 = this.f25643a;
                if (c2650m7 != null) {
                    c2650m7.m13046a();
                    m14494l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
