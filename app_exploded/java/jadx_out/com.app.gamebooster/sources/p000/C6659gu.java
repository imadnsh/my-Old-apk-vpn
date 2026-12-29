package p000;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.UUID;

/* renamed from: gu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6659gu extends AbstractRunnableC7434iu {

    /* renamed from: c */
    public final /* synthetic */ int f45898c;

    /* renamed from: d */
    public final /* synthetic */ Zu2 f45899d;

    /* renamed from: e */
    public final /* synthetic */ Object f45900e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6659gu(Zu2 zu2, Object obj, int i) {
        super(0);
        this.f45898c = i;
        this.f45899d = zu2;
        this.f45900e = obj;
    }

    @Override // p000.AbstractRunnableC7434iu
    /* renamed from: b */
    public final void mo29858b() {
        WorkDatabase workDatabase;
        switch (this.f45898c) {
            case 0:
                Zu2 zu2 = this.f45899d;
                workDatabase = zu2.f19691c;
                workDatabase.beginTransaction();
                try {
                    AbstractRunnableC7434iu.m31346a(zu2, ((UUID) this.f45900e).toString());
                    workDatabase.setTransactionSuccessful();
                    workDatabase.endTransaction();
                    AbstractC12071mM1.m32453b(zu2.f19690b, zu2.f19691c, zu2.f19693e);
                    return;
                } finally {
                    workDatabase.endTransaction();
                }
            default:
                Zu2 zu22 = this.f45899d;
                workDatabase = zu22.f19691c;
                workDatabase.beginTransaction();
                try {
                    Iterator it = ((C13144sv2) workDatabase.workSpecDao()).m34477k((String) this.f45900e).iterator();
                    while (it.hasNext()) {
                        AbstractRunnableC7434iu.m31346a(zu22, (String) it.next());
                    }
                    workDatabase.setTransactionSuccessful();
                    workDatabase.endTransaction();
                    AbstractC12071mM1.m32453b(zu22.f19690b, zu22.f19691c, zu22.f19693e);
                    return;
                } catch (Throwable th) {
                    throw th;
                }
        }
    }
}
