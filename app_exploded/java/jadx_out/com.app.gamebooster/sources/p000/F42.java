package p000;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F42 implements InterfaceC9957Yd1, N20 {

    /* renamed from: j */
    public static final String f3956j = C13996y80.m35990l("SystemFgDispatcher");

    /* renamed from: a */
    public final Zu2 f3957a;

    /* renamed from: b */
    public final InterfaceC13503v62 f3958b;

    /* renamed from: c */
    public final Object f3959c = new Object();

    /* renamed from: d */
    public Tu2 f3960d;

    /* renamed from: e */
    public final LinkedHashMap f3961e;

    /* renamed from: f */
    public final HashMap f3962f;

    /* renamed from: g */
    public final HashMap f3963g;

    /* renamed from: h */
    public final C12835r11 f3964h;

    /* renamed from: i */
    public SystemForegroundService f3965i;

    public F42(Context context) {
        Zu2 m9092e = Zu2.m9092e(context);
        this.f3957a = m9092e;
        this.f3958b = m9092e.f19692d;
        this.f3960d = null;
        this.f3961e = new LinkedHashMap();
        this.f3963g = new HashMap();
        this.f3962f = new HashMap();
        this.f3964h = new C12835r11(m9092e.f19698j);
        m9092e.f19694f.m33981a(this);
    }

    /* renamed from: b */
    public static Intent m2079b(Context context, Tu2 tu2, C13574vc0 c13574vc0) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", c13574vc0.f59199a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c13574vc0.f59200b);
        intent.putExtra("KEY_NOTIFICATION", c13574vc0.f59201c);
        intent.putExtra("KEY_WORKSPEC_ID", tu2.f15078a);
        intent.putExtra("KEY_GENERATION", tu2.f15079b);
        return intent;
    }

    /* renamed from: c */
    public static Intent m2080c(Context context, Tu2 tu2, C13574vc0 c13574vc0) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", tu2.f15078a);
        intent.putExtra("KEY_GENERATION", tu2.f15079b);
        intent.putExtra("KEY_NOTIFICATION_ID", c13574vc0.f59199a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c13574vc0.f59200b);
        intent.putExtra("KEY_NOTIFICATION", c13574vc0.f59201c);
        return intent;
    }

    @Override // p000.N20
    /* renamed from: a */
    public final void mo441a(Tu2 tu2, boolean z) {
        Map.Entry entry;
        synchronized (this.f3959c) {
            try {
                ZA0 za0 = ((C12655pv2) this.f3962f.remove(tu2)) != null ? (ZA0) this.f3963g.remove(tu2) : null;
                if (za0 != null) {
                    za0.mo8854c(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C13574vc0 c13574vc0 = (C13574vc0) this.f3961e.remove(tu2);
        if (tu2.equals(this.f3960d)) {
            if (this.f3961e.size() > 0) {
                Iterator it = this.f3961e.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f3960d = (Tu2) entry.getKey();
                if (this.f3965i != null) {
                    C13574vc0 c13574vc02 = (C13574vc0) entry.getValue();
                    SystemForegroundService systemForegroundService = this.f3965i;
                    systemForegroundService.f21519b.post(new RunnableC0219DI(systemForegroundService, c13574vc02.f59199a, c13574vc02.f59201c, c13574vc02.f59200b));
                    SystemForegroundService systemForegroundService2 = this.f3965i;
                    systemForegroundService2.f21519b.post(new RunnableC8598zt(systemForegroundService2, c13574vc02.f59199a, 4));
                }
            } else {
                this.f3960d = null;
            }
        }
        SystemForegroundService systemForegroundService3 = this.f3965i;
        if (c13574vc0 == null || systemForegroundService3 == null) {
            return;
        }
        C13996y80.m35989h().m35991e(f3956j, "Removing Notification (id: " + c13574vc0.f59199a + ", workSpecId: " + tu2 + ", notificationType: " + c13574vc0.f59200b);
        systemForegroundService3.f21519b.post(new RunnableC8598zt(systemForegroundService3, c13574vc0.f59199a, 4));
    }

    @Override // p000.InterfaceC9957Yd1
    /* renamed from: d */
    public final void mo1948d(C12655pv2 c12655pv2, AbstractC8355wE abstractC8355wE) {
        if (abstractC8355wE instanceof C8289vE) {
            String str = c12655pv2.f55187a;
            C13996y80.m35989h().m35991e(f3956j, "Constraints unmet for WorkSpec " + str);
            Tu2 m8272a = Xo2.m8272a(c12655pv2);
            Zu2 zu2 = this.f3957a;
            InterfaceC13503v62 interfaceC13503v62 = zu2.f19692d;
            C12971rs1 c12971rs1 = zu2.f19694f;
            RZ1 rz1 = new RZ1(m8272a);
            AbstractC10379bz0.m10865q(c12971rs1, "processor");
            interfaceC13503v62.m35079a(new T02(c12971rs1, rz1, true, -512));
        }
    }

    /* renamed from: e */
    public final void m2081e(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Tu2 tu2 = new Tu2(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        C13996y80.m35989h().m35991e(f3956j, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null || this.f3965i == null) {
            return;
        }
        C13574vc0 c13574vc0 = new C13574vc0(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.f3961e;
        linkedHashMap.put(tu2, c13574vc0);
        if (this.f3960d == null) {
            this.f3960d = tu2;
            SystemForegroundService systemForegroundService = this.f3965i;
            systemForegroundService.f21519b.post(new RunnableC0219DI(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = this.f3965i;
        systemForegroundService2.f21519b.post(new RunnableC1112Qf(systemForegroundService2, intExtra, notification, 4));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i |= ((C13574vc0) ((Map.Entry) it.next()).getValue()).f59200b;
        }
        C13574vc0 c13574vc02 = (C13574vc0) linkedHashMap.get(this.f3960d);
        if (c13574vc02 != null) {
            SystemForegroundService systemForegroundService3 = this.f3965i;
            systemForegroundService3.f21519b.post(new RunnableC0219DI(systemForegroundService3, c13574vc02.f59199a, c13574vc02.f59201c, i));
        }
    }

    /* renamed from: f */
    public final void m2082f() {
        this.f3965i = null;
        synchronized (this.f3959c) {
            try {
                Iterator it = this.f3963g.values().iterator();
                while (it.hasNext()) {
                    ((ZA0) it.next()).mo8854c(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f3957a.f19694f.m33985f(this);
    }
}
