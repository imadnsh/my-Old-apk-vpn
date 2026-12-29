package com.applovin.impl;

import android.content.Intent;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2803p;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.applovin.impl.l5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2638l5 implements AppLovinBroadcastManager.Receiver {

    /* renamed from: b */
    private final String f24689b;

    /* renamed from: c */
    private final WeakReference f24690c;

    /* renamed from: a */
    private boolean f24688a = true;

    /* renamed from: d */
    private final Set f24691d = new LinkedHashSet();

    /* renamed from: e */
    private final Object f24692e = new Object();

    public C2638l5(String str, AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber) {
        this.f24689b = str;
        this.f24690c = new WeakReference(appLovinCommunicatorSubscriber);
    }

    /* renamed from: a */
    public AppLovinCommunicatorSubscriber m12889a() {
        return (AppLovinCommunicatorSubscriber) this.f24690c.get();
    }

    /* renamed from: b */
    public String m12891b() {
        return this.f24689b;
    }

    /* renamed from: c */
    public boolean m12892c() {
        return this.f24688a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2638l5)) {
            return false;
        }
        AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber = (AppLovinCommunicatorSubscriber) this.f24690c.get();
        C2638l5 c2638l5 = (C2638l5) obj;
        AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber2 = (AppLovinCommunicatorSubscriber) c2638l5.f24690c.get();
        return m12891b().equals(c2638l5.m12891b()) && (appLovinCommunicatorSubscriber == null ? appLovinCommunicatorSubscriber == appLovinCommunicatorSubscriber2 : appLovinCommunicatorSubscriber.equals(appLovinCommunicatorSubscriber2));
    }

    public int hashCode() {
        int hashCode = this.f24689b.hashCode();
        AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber = (AppLovinCommunicatorSubscriber) this.f24690c.get();
        return (hashCode * 31) + (appLovinCommunicatorSubscriber != null ? appLovinCommunicatorSubscriber.hashCode() : 0);
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        boolean z;
        if (m12889a() == null) {
            C2803p.m15046h("AppLovinCommunicator", "Message received for GC'd subscriber");
            return;
        }
        CommunicatorMessageImpl communicatorMessageImpl = (CommunicatorMessageImpl) intent;
        synchronized (this.f24692e) {
            try {
                if (this.f24691d.contains(communicatorMessageImpl.getUniqueId())) {
                    z = false;
                } else {
                    this.f24691d.add(communicatorMessageImpl.getUniqueId());
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            m12889a().onMessageReceived((AppLovinCommunicatorMessage) communicatorMessageImpl);
        }
    }

    /* renamed from: a */
    public void m12890a(boolean z) {
        this.f24688a = z;
    }
}
