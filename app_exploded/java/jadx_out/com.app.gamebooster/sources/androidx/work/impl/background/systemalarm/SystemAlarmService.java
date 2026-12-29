package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import java.util.LinkedHashMap;
import java.util.Map;
import p000.AbstractServiceC10770eO0;
import p000.B42;
import p000.C13996y80;
import p000.Wq2;
import p000.Xq2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class SystemAlarmService extends AbstractServiceC10770eO0 {

    /* renamed from: d */
    public static final String f21509d = C13996y80.m35990l("SystemAlarmService");

    /* renamed from: b */
    public B42 f21510b;

    /* renamed from: c */
    public boolean f21511c;

    /* renamed from: a */
    public final void m10459a() {
        this.f21511c = true;
        C13996y80.m35989h().m35991e(f21509d, "All commands completed in dispatcher");
        String str = Wq2.f17213a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (Xq2.f18017a) {
            linkedHashMap.putAll(Xq2.f18018b);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str2 = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                C13996y80.m35989h().m35996m(Wq2.f17213a, "WakeLock held for " + str2);
            }
        }
        stopSelf();
    }

    @Override // p000.AbstractServiceC10770eO0, android.app.Service
    public final void onCreate() {
        super.onCreate();
        B42 b42 = new B42(this);
        this.f21510b = b42;
        if (b42.f816i != null) {
            C13996y80.m35989h().m35992f(B42.f807k, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            b42.f816i = this;
        }
        this.f21511c = false;
    }

    @Override // p000.AbstractServiceC10770eO0, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f21511c = true;
        B42 b42 = this.f21510b;
        b42.getClass();
        C13996y80.m35989h().m35991e(B42.f807k, "Destroying SystemAlarmDispatcher");
        b42.f811d.m33985f(b42);
        b42.f816i = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.f21511c) {
            C13996y80.m35989h().m35995k(f21509d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            B42 b42 = this.f21510b;
            b42.getClass();
            C13996y80 m35989h = C13996y80.m35989h();
            String str = B42.f807k;
            m35989h.m35991e(str, "Destroying SystemAlarmDispatcher");
            b42.f811d.m33985f(b42);
            b42.f816i = null;
            B42 b422 = new B42(this);
            this.f21510b = b422;
            if (b422.f816i != null) {
                C13996y80.m35989h().m35992f(str, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                b422.f816i = this;
            }
            this.f21511c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f21510b.m442b(i2, intent);
        return 3;
    }
}
