package com.applovin.communicator;

import android.content.Context;
import com.applovin.impl.C2628k5;
import com.applovin.impl.communicator.MessagingServiceImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AppLovinCommunicator {

    /* renamed from: e */
    private static AppLovinCommunicator f23102e;

    /* renamed from: f */
    private static final Object f23103f = new Object();

    /* renamed from: a */
    private C2782l f23104a;

    /* renamed from: b */
    private C2803p f23105b;

    /* renamed from: c */
    private final C2628k5 f23106c = new C2628k5();

    /* renamed from: d */
    private final MessagingServiceImpl f23107d = new MessagingServiceImpl();

    public static AppLovinCommunicator getInstance() {
        return getInstance(C2782l.m14609p());
    }

    /* renamed from: a */
    public void m11461a(C2782l c2782l) {
        this.f23104a = c2782l;
        this.f23105b = c2782l.m14635Q();
        m11460a("Attached SDK instance: " + c2782l + "...");
    }

    public AppLovinCommunicatorMessagingService getMessagingService() {
        return this.f23107d;
    }

    public boolean hasSubscriber(String str) {
        return this.f23106c.m12825a(str);
    }

    public boolean respondsToTopic(String str) {
        return this.f23104a.m14709u().m14555a(str);
    }

    public void subscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        subscribe(appLovinCommunicatorSubscriber, Collections.singletonList(str));
    }

    public String toString() {
        return "AppLovinCommunicator{sdk=" + this.f23104a + '}';
    }

    public void unsubscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        unsubscribe(appLovinCommunicatorSubscriber, Collections.singletonList(str));
    }

    @Deprecated
    public static AppLovinCommunicator getInstance(Context context) {
        synchronized (f23103f) {
            try {
                if (f23102e == null) {
                    f23102e = new AppLovinCommunicator();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f23102e;
    }

    public void subscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, List<String> list) {
        for (String str : list) {
            if (this.f23106c.m12824a(appLovinCommunicatorSubscriber, str)) {
                this.f23107d.maybeSendStickyMessages(str);
            } else {
                m11460a("Unable to subscribe " + appLovinCommunicatorSubscriber + " to topic: " + str);
            }
        }
    }

    public void unsubscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, List<String> list) {
        for (String str : list) {
            m11460a("Unsubscribing " + appLovinCommunicatorSubscriber + " from topic: " + str);
            this.f23106c.m12826b(appLovinCommunicatorSubscriber, str);
        }
    }

    /* renamed from: a */
    private void m11460a(String str) {
        if (this.f23105b == null || !C2803p.m15039a()) {
            return;
        }
        this.f23105b.m15050a("AppLovinCommunicator", str);
    }
}
