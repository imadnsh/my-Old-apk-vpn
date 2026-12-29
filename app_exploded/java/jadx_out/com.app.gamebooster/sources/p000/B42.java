package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class B42 implements N20 {

    /* renamed from: k */
    public static final String f807k = C13996y80.m35990l("SystemAlarmDispatcher");

    /* renamed from: a */
    public final Context f808a;

    /* renamed from: b */
    public final InterfaceC13503v62 f809b;

    /* renamed from: c */
    public final C13959xv2 f810c;

    /* renamed from: d */
    public final C12971rs1 f811d;

    /* renamed from: e */
    public final Zu2 f812e;

    /* renamed from: f */
    public final C8552zA f813f;

    /* renamed from: g */
    public final ArrayList f814g;

    /* renamed from: h */
    public Intent f815h;

    /* renamed from: i */
    public SystemAlarmService f816i;

    /* renamed from: j */
    public final C11254hL1 f817j;

    public B42(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.f808a = applicationContext;
        PH1 ph1 = new PH1(3);
        Zu2 m9092e = Zu2.m9092e(systemAlarmService);
        C8087sD c8087sD = m9092e.f19690b;
        this.f812e = m9092e;
        this.f813f = new C8552zA(applicationContext, c8087sD.f56811c, ph1);
        this.f810c = new C13959xv2(c8087sD.f56814f);
        C12971rs1 c12971rs1 = m9092e.f19694f;
        this.f811d = c12971rs1;
        InterfaceC13503v62 interfaceC13503v62 = m9092e.f19692d;
        this.f809b = interfaceC13503v62;
        this.f817j = new C11254hL1(c12971rs1, interfaceC13503v62);
        c12971rs1.m33981a(this);
        this.f814g = new ArrayList();
        this.f815h = null;
    }

    /* renamed from: c */
    public static void m440c() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    @Override // p000.N20
    /* renamed from: a */
    public final void mo441a(Tu2 tu2, boolean z) {
        ExecutorC7559kp executorC7559kp = ((C10859ev2) this.f809b).f44479d;
        String str = C8552zA.f61700f;
        Intent intent = new Intent(this.f808a, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        C8552zA.m36292d(intent, tu2);
        executorC7559kp.execute(new RunnableC1112Qf(this, intent, 0, 3));
    }

    /* renamed from: b */
    public final void m442b(int i, Intent intent) {
        C13996y80 m35989h = C13996y80.m35989h();
        String str = f807k;
        m35989h.m35991e(str, "Adding command " + intent + " (" + i + ")");
        m440c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            C13996y80.m35989h().m35996m(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            m440c();
            synchronized (this.f814g) {
                try {
                    Iterator it = this.f814g.iterator();
                    while (it.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                            return;
                        }
                    }
                } finally {
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.f814g) {
            try {
                boolean isEmpty = this.f814g.isEmpty();
                this.f814g.add(intent);
                if (isEmpty) {
                    m443d();
                }
            } finally {
            }
        }
    }

    /* renamed from: d */
    public final void m443d() {
        m440c();
        PowerManager.WakeLock m8018a = Wq2.m8018a(this.f808a, "ProcessCommand");
        try {
            m8018a.acquire();
            this.f812e.f19692d.m35079a(new A42(this, 0));
        } finally {
            m8018a.release();
        }
    }
}
