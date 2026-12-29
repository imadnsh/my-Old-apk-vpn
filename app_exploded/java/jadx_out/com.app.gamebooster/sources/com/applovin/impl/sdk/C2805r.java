package com.applovin.impl.sdk;

import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: com.applovin.impl.sdk.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
class C2805r {

    /* renamed from: a */
    private final Queue f25952a = new LinkedList();

    /* renamed from: b */
    private final Object f25953b = new Object();

    /* renamed from: a */
    public void m15069a(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f25953b) {
            try {
                if (m15070b() <= 25) {
                    this.f25952a.offer(appLovinAdImpl);
                } else {
                    C2803p.m15046h("AppLovinSdk", "Maximum queue capacity reached - discarding ad...");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public int m15070b() {
        int size;
        synchronized (this.f25953b) {
            size = this.f25952a.size();
        }
        return size;
    }

    /* renamed from: c */
    public boolean m15072c() {
        boolean z;
        synchronized (this.f25953b) {
            z = m15070b() == 0;
        }
        return z;
    }

    /* renamed from: d */
    public AppLovinAdImpl m15073d() {
        AppLovinAdImpl appLovinAdImpl;
        synchronized (this.f25953b) {
            appLovinAdImpl = (AppLovinAdImpl) this.f25952a.peek();
        }
        return appLovinAdImpl;
    }

    /* renamed from: b */
    public void m15071b(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f25953b) {
            this.f25952a.remove(appLovinAdImpl);
        }
    }

    /* renamed from: a */
    public AppLovinAdImpl m15068a() {
        AppLovinAdImpl appLovinAdImpl;
        synchronized (this.f25953b) {
            try {
                appLovinAdImpl = !m15072c() ? (AppLovinAdImpl) this.f25952a.poll() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return appLovinAdImpl;
    }
}
