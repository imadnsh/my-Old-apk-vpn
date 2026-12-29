package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.InterfaceC2821u1;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.sdk.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2768a implements AppLovinBroadcastManager.Receiver {

    /* renamed from: e */
    private static final long f25568e = TimeUnit.SECONDS.toMillis(2);

    /* renamed from: a */
    private final C2782l f25569a;

    /* renamed from: b */
    private final C2803p f25570b;

    /* renamed from: c */
    private final HashSet f25571c = new HashSet();

    /* renamed from: d */
    private final Object f25572d = new Object();

    /* renamed from: com.applovin.impl.sdk.a$a */
    public interface a {
        void onAdExpired(InterfaceC2821u1 interfaceC2821u1);
    }

    public C2768a(C2782l c2782l) {
        this.f25569a = c2782l;
        this.f25570b = c2782l.m14635Q();
    }

    /* renamed from: b */
    private C2772b m14225b(InterfaceC2821u1 interfaceC2821u1) {
        synchronized (this.f25572d) {
            try {
                if (interfaceC2821u1 == null) {
                    return null;
                }
                Iterator it = this.f25571c.iterator();
                while (it.hasNext()) {
                    C2772b c2772b = (C2772b) it.next();
                    if (interfaceC2821u1 == c2772b.m14422b()) {
                        return c2772b;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public boolean m14229a(InterfaceC2821u1 interfaceC2821u1, a aVar) {
        synchronized (this.f25572d) {
            try {
                if (m14225b(interfaceC2821u1) != null) {
                    if (C2803p.m15039a()) {
                        this.f25570b.m15050a("AdExpirationManager", "Ad expiration already scheduled for ad: " + interfaceC2821u1);
                    }
                    return true;
                }
                if (interfaceC2821u1.getTimeToLiveMillis() <= f25568e) {
                    if (C2803p.m15039a()) {
                        this.f25570b.m15050a("AdExpirationManager", "Ad has already expired: " + interfaceC2821u1);
                    }
                    interfaceC2821u1.setExpired();
                    return false;
                }
                if (C2803p.m15039a()) {
                    this.f25570b.m15050a("AdExpirationManager", "Scheduling ad expiration " + TimeUnit.MILLISECONDS.toSeconds(interfaceC2821u1.getTimeToLiveMillis()) + " seconds from now for " + interfaceC2821u1 + "...");
                }
                if (this.f25571c.isEmpty()) {
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
                }
                this.f25571c.add(C2772b.m14417a(interfaceC2821u1, aVar, this.f25569a));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            m14224a();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            m14226b();
        }
    }

    /* renamed from: b */
    private void m14226b() {
        HashSet hashSet = new HashSet();
        synchronized (this.f25572d) {
            try {
                Iterator it = this.f25571c.iterator();
                while (it.hasNext()) {
                    C2772b c2772b = (C2772b) it.next();
                    InterfaceC2821u1 m14422b = c2772b.m14422b();
                    if (m14422b == null) {
                        hashSet.add(c2772b);
                    } else {
                        long timeToLiveMillis = m14422b.getTimeToLiveMillis();
                        if (timeToLiveMillis <= 0) {
                            if (C2803p.m15039a()) {
                                this.f25570b.m15050a("AdExpirationManager", "Ad expired while app was paused. Preparing to notify listener for ad: " + m14422b);
                            }
                            hashSet.add(c2772b);
                        } else {
                            if (C2803p.m15039a()) {
                                this.f25570b.m15050a("AdExpirationManager", "Rescheduling expiration with remaining " + TimeUnit.MILLISECONDS.toSeconds(timeToLiveMillis) + " seconds for ad: " + m14422b);
                            }
                            c2772b.m14421a(timeToLiveMillis);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            C2772b c2772b2 = (C2772b) it2.next();
            m14227a(c2772b2);
            c2772b2.m14423d();
        }
    }

    /* renamed from: a */
    public void m14228a(InterfaceC2821u1 interfaceC2821u1) {
        synchronized (this.f25572d) {
            try {
                C2772b m14225b = m14225b(interfaceC2821u1);
                if (m14225b != null) {
                    if (C2803p.m15039a()) {
                        this.f25570b.m15050a("AdExpirationManager", "Cancelling expiration timer for ad: " + interfaceC2821u1);
                    }
                    m14225b.m14420a();
                    m14227a(m14225b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m14227a(C2772b c2772b) {
        synchronized (this.f25572d) {
            try {
                this.f25571c.remove(c2772b);
                if (this.f25571c.isEmpty()) {
                    AppLovinBroadcastManager.unregisterReceiver(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private void m14224a() {
        synchronized (this.f25572d) {
            try {
                Iterator it = this.f25571c.iterator();
                while (it.hasNext()) {
                    ((C2772b) it.next()).m14420a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
