package com.applovin.impl.sdk;

import com.applovin.impl.C2819u;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2771c;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.sdk.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2776f {

    /* renamed from: a */
    private final C2782l f25638a;

    /* renamed from: b */
    private final C2803p f25639b;

    /* renamed from: d */
    private final Map f25641d = new HashMap();

    /* renamed from: e */
    private final Map f25642e = new HashMap();

    /* renamed from: c */
    private final Object f25640c = new Object();

    public C2776f(C2782l c2782l) {
        this.f25638a = c2782l;
        this.f25639b = c2782l.m14635Q();
        for (C2819u c2819u : C2819u.m15255a()) {
            this.f25641d.put(c2819u, new C2805r());
            this.f25642e.put(c2819u, new C2805r());
        }
    }

    /* renamed from: c */
    private C2805r m14482c(C2819u c2819u) {
        synchronized (this.f25640c) {
            try {
                C2805r m14481b = m14481b(c2819u);
                if (m14481b.m15070b() > 0) {
                    return m14481b;
                }
                return m14483d(c2819u);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    private C2805r m14483d(C2819u c2819u) {
        C2805r c2805r;
        synchronized (this.f25640c) {
            try {
                c2805r = (C2805r) this.f25641d.get(c2819u);
                if (c2805r == null) {
                    c2805r = new C2805r();
                    this.f25641d.put(c2819u, c2805r);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2805r;
    }

    /* renamed from: a */
    public void m14485a(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f25640c) {
            try {
                m14483d(appLovinAdImpl.getAdZone()).m15069a(appLovinAdImpl);
                if (C2803p.m15039a()) {
                    this.f25639b.m15050a("AdPreloadManager", "Ad enqueued: " + appLovinAdImpl);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public void m14486b(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f25640c) {
            m14482c(appLovinAdImpl.getAdZone()).m15071b(appLovinAdImpl);
        }
    }

    /* renamed from: e */
    public AppLovinAdImpl m14487e(C2819u c2819u) {
        C2771c c2771c;
        synchronized (this.f25640c) {
            try {
                C2805r m14483d = m14483d(c2819u);
                if (m14483d.m15070b() > 0) {
                    m14481b(c2819u).m15069a(m14483d.m15068a());
                    c2771c = new C2771c(c2819u, this.f25638a);
                } else {
                    c2771c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c2771c != null) {
            if (C2803p.m15039a()) {
                this.f25639b.m15050a("AdPreloadManager", "Retrieved ad of zone " + c2819u + "...");
                return c2771c;
            }
        } else if (C2803p.m15039a()) {
            this.f25639b.m15050a("AdPreloadManager", "Unable to retrieve ad of zone " + c2819u + "...");
        }
        return c2771c;
    }

    /* renamed from: f */
    public AppLovinAdBase m14488f(C2819u c2819u) {
        AppLovinAdImpl m15073d;
        synchronized (this.f25640c) {
            m15073d = m14482c(c2819u).m15073d();
        }
        return m15073d;
    }

    /* renamed from: b */
    private C2805r m14481b(C2819u c2819u) {
        C2805r c2805r;
        synchronized (this.f25640c) {
            try {
                c2805r = (C2805r) this.f25642e.get(c2819u);
                if (c2805r == null) {
                    c2805r = new C2805r();
                    this.f25642e.put(c2819u, c2805r);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2805r;
    }

    /* renamed from: a */
    public AppLovinAdImpl m14484a(C2819u c2819u) {
        AppLovinAdImpl m15068a;
        synchronized (this.f25640c) {
            m15068a = m14482c(c2819u).m15068a();
        }
        return m15068a;
    }
}
