package com.applovin.impl;

import android.content.IntentFilter;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.applovin.impl.k5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2628k5 {

    /* renamed from: a */
    private final Set f24628a = new HashSet(32);

    /* renamed from: b */
    private final Object f24629b = new Object();

    /* renamed from: a */
    public boolean m12825a(String str) {
        synchronized (this.f24629b) {
            try {
                Iterator it = this.f24628a.iterator();
                while (it.hasNext()) {
                    if (str.equals(((C2638l5) it.next()).m12891b())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public void m12826b(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        C2638l5 m12823a;
        if (StringUtils.isValidString(str)) {
            synchronized (this.f24629b) {
                m12823a = m12823a(str, appLovinCommunicatorSubscriber);
            }
            if (m12823a != null) {
                m12823a.m12890a(false);
                AppLovinBroadcastManager.unregisterReceiver(m12823a);
            }
        }
    }

    /* renamed from: a */
    public boolean m12824a(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        if (appLovinCommunicatorSubscriber != null && StringUtils.isValidString(str)) {
            synchronized (this.f24629b) {
                try {
                    C2638l5 m12823a = m12823a(str, appLovinCommunicatorSubscriber);
                    if (m12823a != null) {
                        C2803p.m15046h("AppLovinCommunicator", "Attempting to re-subscribe subscriber (" + appLovinCommunicatorSubscriber + ") to topic (" + str + ")");
                        if (!m12823a.m12892c()) {
                            m12823a.m12890a(true);
                            AppLovinBroadcastManager.registerReceiver(m12823a, new IntentFilter(str));
                        }
                        return true;
                    }
                    C2638l5 c2638l5 = new C2638l5(str, appLovinCommunicatorSubscriber);
                    this.f24628a.add(c2638l5);
                    AppLovinBroadcastManager.registerReceiver(c2638l5, new IntentFilter(str));
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C2803p.m15046h("AppLovinCommunicator", "Unable to subscribe - invalid subscriber (" + appLovinCommunicatorSubscriber + ") or topic (" + str + ")");
        return false;
    }

    /* renamed from: a */
    private C2638l5 m12823a(String str, AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber) {
        for (C2638l5 c2638l5 : this.f24628a) {
            if (str.equals(c2638l5.m12891b()) && appLovinCommunicatorSubscriber.equals(c2638l5.m12889a())) {
                return c2638l5;
            }
        }
        return null;
    }
}
