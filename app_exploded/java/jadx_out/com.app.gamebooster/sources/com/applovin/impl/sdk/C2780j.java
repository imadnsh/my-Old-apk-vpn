package com.applovin.impl.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000.RunnableC0042Ae;

/* renamed from: com.applovin.impl.sdk.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2780j extends BroadcastReceiver implements AppLovinBroadcastManager.Receiver {

    /* renamed from: h */
    public static int f25680h = -1;

    /* renamed from: i */
    private static final Float f25681i = Float.valueOf(15.0f);

    /* renamed from: a */
    private final AudioManager f25682a;

    /* renamed from: b */
    private final Context f25683b;

    /* renamed from: c */
    private final C2782l f25684c;

    /* renamed from: d */
    private final Set f25685d = new HashSet();

    /* renamed from: e */
    private final Object f25686e = new Object();

    /* renamed from: f */
    private boolean f25687f;

    /* renamed from: g */
    private int f25688g;

    /* renamed from: com.applovin.impl.sdk.j$a */
    public interface a {
        /* renamed from: a */
        void mo14543a(int i);
    }

    public C2780j(C2782l c2782l) {
        this.f25684c = c2782l;
        Context m14609p = C2782l.m14609p();
        this.f25683b = m14609p;
        this.f25682a = (AudioManager) m14609p.getSystemService("audio");
    }

    /* renamed from: a */
    public static boolean m14534a(int i) {
        return i == 0 || i == 1;
    }

    /* renamed from: d */
    private void m14537d() {
        this.f25684c.m14635Q();
        if (C2803p.m15039a()) {
            this.f25684c.m14635Q().m15050a("AudioSessionManager", "Observing ringer mode...");
        }
        this.f25688g = f25680h;
        this.f25683b.registerReceiver(this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    /* renamed from: e */
    private void m14538e() {
        this.f25684c.m14635Q();
        if (C2803p.m15039a()) {
            this.f25684c.m14635Q().m15050a("AudioSessionManager", "Stopping observation of mute switch state...");
        }
        this.f25683b.unregisterReceiver(this);
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    /* renamed from: c */
    public int m14542c() {
        return this.f25682a.getRingerMode();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
            m14535b(this.f25682a.getRingerMode());
        }
    }

    /* renamed from: a */
    private Float m14532a() {
        if (this.f25682a == null) {
            return f25681i;
        }
        try {
            return Float.valueOf(r0.getStreamMaxVolume(3));
        } catch (Throwable th) {
            this.f25684c.m14635Q();
            if (C2803p.m15039a()) {
                this.f25684c.m14635Q().m15051a("AudioSessionManager", "Unable to collect the maximum device volume", th);
            }
            return f25681i;
        }
    }

    /* renamed from: b */
    public Float m14540b() {
        if (this.f25682a == null) {
            return null;
        }
        try {
            return Float.valueOf(r0.getStreamVolume(3) / m14532a().floatValue());
        } catch (Throwable th) {
            this.f25684c.m14635Q();
            if (C2803p.m15039a()) {
                this.f25684c.m14635Q().m15051a("AudioSessionManager", "Unable to collect device volume", th);
            }
            return null;
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f25687f = true;
            this.f25688g = this.f25682a.getRingerMode();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.f25687f = false;
            if (this.f25688g != this.f25682a.getRingerMode()) {
                this.f25688g = f25680h;
                m14535b(this.f25682a.getRingerMode());
            }
        }
    }

    /* renamed from: b */
    public void m14541b(a aVar) {
        synchronized (this.f25686e) {
            try {
                if (this.f25685d.contains(aVar)) {
                    this.f25685d.remove(aVar);
                    if (this.f25685d.isEmpty()) {
                        m14538e();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m14539a(a aVar) {
        synchronized (this.f25686e) {
            try {
                if (this.f25685d.contains(aVar)) {
                    return;
                }
                this.f25685d.add(aVar);
                if (this.f25685d.size() == 1) {
                    m14537d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    private void m14535b(int i) {
        if (this.f25687f) {
            return;
        }
        this.f25684c.m14635Q();
        if (C2803p.m15039a()) {
            this.f25684c.m14635Q().m15050a("AudioSessionManager", "Ringer mode is " + i);
        }
        synchronized (this.f25686e) {
            try {
                Iterator it = this.f25685d.iterator();
                while (it.hasNext()) {
                    AppLovinSdkUtils.runOnUiThread(new RunnableC0042Ae((a) it.next(), i, 15));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
