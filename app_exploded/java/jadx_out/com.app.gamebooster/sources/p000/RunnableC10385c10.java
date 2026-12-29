package p000;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: c10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC10385c10 implements Runnable {

    /* renamed from: c */
    public static final String f22220c = C13996y80.m35990l("EnqueueRunnable");

    /* renamed from: a */
    public final Lu2 f22221a;

    /* renamed from: b */
    public final C11197gz2 f22222b;

    public RunnableC10385c10(Lu2 lu2, C11197gz2 c11197gz2) {
        this.f22221a = lu2;
        this.f22222b = c11197gz2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0204  */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.List] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m10926a(p000.Lu2 r29) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RunnableC10385c10.m10926a(Lu2):boolean");
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        C11197gz2 c11197gz2 = this.f22222b;
        Lu2 lu2 = this.f22221a;
        Zu2 zu2 = lu2.f9016a;
        try {
            HashSet hashSet = new HashSet();
            hashSet.addAll(lu2.f9020e);
            HashSet m4578e = Lu2.m4578e(lu2);
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    hashSet.removeAll(lu2.f9020e);
                    z = false;
                    break;
                } else if (m4578e.contains((String) it.next())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                throw new IllegalStateException("WorkContinuation has cycles (" + lu2 + ")");
            }
            WorkDatabase workDatabase = zu2.f19691c;
            workDatabase.beginTransaction();
            try {
                AbstractC0677K8.m4043r(workDatabase, zu2.f19690b, lu2);
                boolean m10926a = m10926a(lu2);
                workDatabase.setTransactionSuccessful();
                if (m10926a) {
                    AbstractC10023Zj1.m9042a(zu2.f19689a, RescheduleReceiver.class, true);
                    AbstractC12071mM1.m32453b(zu2.f19690b, zu2.f19691c, zu2.f19693e);
                }
                c11197gz2.m29968q(C11197gz2.f45976d);
            } finally {
                workDatabase.endTransaction();
            }
        } catch (Throwable th) {
            c11197gz2.m29968q(new C9151Jf1(th));
        }
    }
}
