package p000;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class A42 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f47a;

    /* renamed from: b */
    public final B42 f48b;

    public /* synthetic */ A42(B42 b42, int i) {
        this.f47a = i;
        this.f48b = b42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExecutorC7559kp executorC7559kp;
        A42 a42;
        boolean isEmpty;
        boolean isEmpty2;
        switch (this.f47a) {
            case 0:
                synchronized (this.f48b.f814g) {
                    B42 b42 = this.f48b;
                    b42.f815h = (Intent) b42.f814g.get(0);
                }
                Intent intent = this.f48b.f815h;
                if (intent != null) {
                    String action = intent.getAction();
                    int intExtra = this.f48b.f815h.getIntExtra("KEY_START_ID", 0);
                    C13996y80 m35989h = C13996y80.m35989h();
                    String str = B42.f807k;
                    m35989h.m35991e(str, "Processing command " + this.f48b.f815h + ", " + intExtra);
                    PowerManager.WakeLock m8018a = Wq2.m8018a(this.f48b.f808a, action + " (" + intExtra + ")");
                    try {
                        C13996y80.m35989h().m35991e(str, "Acquiring operation wake lock (" + action + ") " + m8018a);
                        m8018a.acquire();
                        B42 b422 = this.f48b;
                        b422.f813f.m36293b(b422.f815h, intExtra, b422);
                        C13996y80.m35989h().m35991e(str, "Releasing operation wake lock (" + action + ") " + m8018a);
                        m8018a.release();
                        B42 b423 = this.f48b;
                        executorC7559kp = ((C10859ev2) b423.f809b).f44479d;
                        a42 = new A42(b423, 1);
                    } catch (Throwable th) {
                        try {
                            C13996y80 m35989h2 = C13996y80.m35989h();
                            String str2 = B42.f807k;
                            m35989h2.m35993g(str2, "Unexpected error in onHandleIntent", th);
                            C13996y80.m35989h().m35991e(str2, "Releasing operation wake lock (" + action + ") " + m8018a);
                            m8018a.release();
                            B42 b424 = this.f48b;
                            executorC7559kp = ((C10859ev2) b424.f809b).f44479d;
                            a42 = new A42(b424, 1);
                        } catch (Throwable th2) {
                            C13996y80.m35989h().m35991e(B42.f807k, "Releasing operation wake lock (" + action + ") " + m8018a);
                            m8018a.release();
                            B42 b425 = this.f48b;
                            ((C10859ev2) b425.f809b).f44479d.execute(new A42(b425, 1));
                            throw th2;
                        }
                    }
                    executorC7559kp.execute(a42);
                    return;
                }
                return;
            default:
                B42 b426 = this.f48b;
                C13996y80 m35989h3 = C13996y80.m35989h();
                String str3 = B42.f807k;
                m35989h3.m35991e(str3, "Checking if commands are complete.");
                B42.m440c();
                synchronized (b426.f814g) {
                    try {
                        if (b426.f815h != null) {
                            C13996y80.m35989h().m35991e(str3, "Removing command " + b426.f815h);
                            if (!((Intent) b426.f814g.remove(0)).equals(b426.f815h)) {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                            b426.f815h = null;
                        }
                        DQ1 dq1 = ((C10859ev2) b426.f809b).f44476a;
                        C8552zA c8552zA = b426.f813f;
                        synchronized (c8552zA.f61703c) {
                            isEmpty = c8552zA.f61702b.isEmpty();
                        }
                        if (isEmpty && b426.f814g.isEmpty()) {
                            synchronized (dq1.f2667e) {
                                isEmpty2 = dq1.f2665c.isEmpty();
                            }
                            if (isEmpty2) {
                                C13996y80.m35989h().m35991e(str3, "No more commands & intents.");
                                SystemAlarmService systemAlarmService = b426.f816i;
                                if (systemAlarmService != null) {
                                    systemAlarmService.m10459a();
                                }
                            }
                        }
                        if (!b426.f814g.isEmpty()) {
                            b426.m443d();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
        }
    }
}
