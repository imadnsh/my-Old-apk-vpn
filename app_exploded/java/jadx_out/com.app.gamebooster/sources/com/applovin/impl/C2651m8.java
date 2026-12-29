package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.SessionTracker;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import p000.GD0;

/* renamed from: com.applovin.impl.m8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2651m8 {

    /* renamed from: f */
    private static final Set f24783f = new HashSet();

    /* renamed from: a */
    private final boolean f24784a;

    /* renamed from: b */
    private final C2782l f24785b;

    /* renamed from: c */
    private Runnable f24786c;

    /* renamed from: d */
    private final Object f24787d = new Object();

    /* renamed from: e */
    private final Timer f24788e;

    /* renamed from: com.applovin.impl.m8$a */
    public class a extends TimerTask {

        /* renamed from: com.applovin.impl.m8$a$a, reason: collision with other inner class name */
        public class C8613a implements AppLovinBroadcastManager.Receiver {
            public C8613a() {
            }

            @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
            public void onReceive(Intent intent, Map map) {
                AppLovinBroadcastManager.unregisterReceiver(this);
                C2651m8.this.m13054c();
            }
        }

        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (!C2651m8.this.f24785b.m14699o0().isApplicationPaused() || C2651m8.this.f24784a) {
                C2651m8.this.m13054c();
            } else {
                AppLovinBroadcastManager.registerReceiver(new C8613a(), new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
            }
        }
    }

    private C2651m8(long j, boolean z, C2782l c2782l, Runnable runnable) {
        Timer timer = new Timer();
        this.f24788e = timer;
        if (j < 0) {
            throw new IllegalArgumentException(GD0.m2529k("Cannot create wall clock timer. Invalid timer length: ", j));
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Sdk is null");
        }
        if (runnable == null) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Runnable is null.");
        }
        this.f24784a = z;
        this.f24785b = c2782l;
        this.f24786c = runnable;
        f24783f.add(this);
        timer.schedule(m13052b(), j);
    }

    /* renamed from: a */
    public static C2651m8 m13050a(long j, boolean z, C2782l c2782l, Runnable runnable) {
        return new C2651m8(j, z, c2782l, runnable);
    }

    /* renamed from: b */
    private TimerTask m13052b() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m13054c() {
        Runnable runnable = this.f24786c;
        if (runnable != null) {
            runnable.run();
            m13056a();
        }
    }

    /* renamed from: a */
    public void m13056a() {
        synchronized (this.f24787d) {
            this.f24788e.cancel();
            this.f24786c = null;
            f24783f.remove(this);
        }
    }
}
