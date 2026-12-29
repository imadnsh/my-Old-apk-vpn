package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.SessionTracker;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p000.RunnableC10073a52;

/* renamed from: com.applovin.impl.i0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2603i0 implements AppLovinBroadcastManager.Receiver {

    /* renamed from: c */
    private static final Set f24399c = new HashSet();

    /* renamed from: a */
    private final C2650m7 f24400a;

    /* renamed from: b */
    private final C2782l f24401b;

    private C2603i0(long j, boolean z, C2782l c2782l, Runnable runnable) {
        this.f24400a = C2650m7.m13036a(j, z, c2782l, new RunnableC10073a52(this, z, runnable, 1));
        this.f24401b = c2782l;
        f24399c.add(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    /* renamed from: b */
    public long m12542b() {
        return this.f24400a.m13047c();
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f24400a.m13048d();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.f24400a.m13049e();
        }
    }

    /* renamed from: a */
    public static C2603i0 m12537a(long j, C2782l c2782l, Runnable runnable) {
        return m12538a(j, false, c2782l, runnable);
    }

    /* renamed from: a */
    public static C2603i0 m12538a(long j, boolean z, C2782l c2782l, Runnable runnable) {
        return new C2603i0(j, z, c2782l, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12540a(boolean z, Runnable runnable) {
        if (!z) {
            m12541a();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public void m12541a() {
        this.f24400a.m13046a();
        AppLovinBroadcastManager.unregisterReceiver(this);
        f24399c.remove(this);
    }
}
