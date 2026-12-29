package p000;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import io.sentry.AbstractC6855S1;
import io.sentry.EnumC7236l3;
import io.sentry.InterfaceC7262p0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: iu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractRunnableC7434iu implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f49608a;

    /* renamed from: b */
    public final Object f49609b;

    public AbstractRunnableC7434iu(int i) {
        this.f49608a = i;
        switch (i) {
            case 1:
                this.f49609b = new C12246nS1();
                break;
            default:
                this.f49609b = new C11197gz2(1, (byte) 0);
                break;
        }
    }

    /* renamed from: a */
    public static void m31346a(Zu2 zu2, String str) {
        Av2 m33982b;
        WorkDatabase workDatabase = zu2.f19691c;
        InterfaceC12818qv2 workSpecDao = workDatabase.workSpecDao();
        InterfaceC6694hR dependencyDao = workDatabase.dependencyDao();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            C13144sv2 c13144sv2 = (C13144sv2) workSpecDao;
            Vu2 m34475i = c13144sv2.m34475i(str2);
            if (m34475i != Vu2.f16573c && m34475i != Vu2.f16574d) {
                K42 k42 = c13144sv2.f57370e;
                WorkDatabase_Impl workDatabase_Impl = c13144sv2.f57366a;
                InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
                InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
                workDatabase_Impl.assertNotSuspendingTransaction();
                A32 m2469a = k42.m2469a();
                if (str2 == null) {
                    m2469a.mo30087a0(1);
                } else {
                    m2469a.mo30084J(1, str2);
                }
                workDatabase_Impl.beginTransaction();
                try {
                    m2469a.mo76n();
                    workDatabase_Impl.setTransactionSuccessful();
                    if (mo31093w != null) {
                        mo31093w.mo31071a(EnumC7236l3.OK);
                    }
                } finally {
                    workDatabase_Impl.endTransaction();
                    if (mo31093w != null) {
                        mo31093w.mo31075e();
                    }
                    k42.m2474l(m2469a);
                }
            }
            linkedList.addAll(((C11197gz2) dependencyDao).m29966o(str2));
        }
        C12971rs1 c12971rs1 = zu2.f19694f;
        synchronized (c12971rs1.f56509k) {
            C13996y80.m35989h().m35991e(C12971rs1.f56498l, "Processor cancelling " + str);
            c12971rs1.f56507i.add(str);
            m33982b = c12971rs1.m33982b(str);
        }
        C12971rs1.m33980d(str, m33982b, 1);
        Iterator it = zu2.f19693e.iterator();
        while (it.hasNext()) {
            ((InterfaceC11419iM1) it.next()).mo1946b(str);
        }
    }

    /* renamed from: b */
    public abstract void mo29858b();

    /* renamed from: c */
    public abstract List mo5844c();

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f49608a) {
            case 0:
                C11197gz2 c11197gz2 = (C11197gz2) this.f49609b;
                try {
                    mo29858b();
                    c11197gz2.m29968q(C11197gz2.f45976d);
                    break;
                } catch (Throwable th) {
                    c11197gz2.m29968q(new C9151Jf1(th));
                    return;
                }
            default:
                C12246nS1 c12246nS1 = (C12246nS1) this.f49609b;
                try {
                    c12246nS1.m32702h(mo5844c());
                    break;
                } catch (Throwable th2) {
                    c12246nS1.m32703i(th2);
                }
        }
    }
}
