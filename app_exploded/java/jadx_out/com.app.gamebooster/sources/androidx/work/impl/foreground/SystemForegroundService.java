package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.UUID;
import p000.AbstractServiceC10770eO0;
import p000.C13996y80;
import p000.C6659gu;
import p000.F42;
import p000.RunnableC12529p80;
import p000.Zu2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class SystemForegroundService extends AbstractServiceC10770eO0 {

    /* renamed from: f */
    public static final String f21518f = C13996y80.m35990l("SystemFgService");

    /* renamed from: b */
    public Handler f21519b;

    /* renamed from: c */
    public boolean f21520c;

    /* renamed from: d */
    public F42 f21521d;

    /* renamed from: e */
    public NotificationManager f21522e;

    /* renamed from: a */
    public final void m10461a() {
        this.f21519b = new Handler(Looper.getMainLooper());
        this.f21522e = (NotificationManager) getApplicationContext().getSystemService("notification");
        F42 f42 = new F42(getApplicationContext());
        this.f21521d = f42;
        if (f42.f3965i != null) {
            C13996y80.m35989h().m35992f(F42.f3956j, "A callback already exists.");
        } else {
            f42.f3965i = this;
        }
    }

    @Override // p000.AbstractServiceC10770eO0, android.app.Service
    public final void onCreate() {
        super.onCreate();
        m10461a();
    }

    @Override // p000.AbstractServiceC10770eO0, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f21521d.m2082f();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        boolean z = this.f21520c;
        String str = f21518f;
        if (z) {
            C13996y80.m35989h().m35995k(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f21521d.m2082f();
            m10461a();
            this.f21520c = false;
        }
        if (intent == null) {
            return 3;
        }
        F42 f42 = this.f21521d;
        f42.getClass();
        String str2 = F42.f3956j;
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            C13996y80.m35989h().m35995k(str2, "Started foreground service " + intent);
            f42.f3958b.m35079a(new RunnableC12529p80(14, f42, intent.getStringExtra("KEY_WORKSPEC_ID")));
            f42.m2081e(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            f42.m2081e(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            C13996y80.m35989h().m35995k(str2, "Stopping foreground service");
            SystemForegroundService systemForegroundService = f42.f3965i;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.f21520c = true;
            C13996y80.m35989h().m35991e(str, "All commands completed.");
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf();
            return 3;
        }
        C13996y80.m35989h().m35995k(str2, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        Zu2 zu2 = f42.f3957a;
        UUID fromString = UUID.fromString(stringExtra);
        zu2.getClass();
        zu2.f19692d.m35079a(new C6659gu(zu2, fromString, 0));
        return 3;
    }
}
