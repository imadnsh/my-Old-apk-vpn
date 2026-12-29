package p000;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;

/* renamed from: hu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6724hu extends AbstractRunnableC7434iu {

    /* renamed from: c */
    public final /* synthetic */ Zu2 f46680c;

    /* renamed from: d */
    public final /* synthetic */ String f46681d;

    /* renamed from: e */
    public final /* synthetic */ boolean f46682e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6724hu(Zu2 zu2, String str, boolean z) {
        super(0);
        this.f46680c = zu2;
        this.f46681d = str;
        this.f46682e = z;
    }

    @Override // p000.AbstractRunnableC7434iu
    /* renamed from: b */
    public final void mo29858b() {
        Zu2 zu2 = this.f46680c;
        WorkDatabase workDatabase = zu2.f19691c;
        workDatabase.beginTransaction();
        try {
            Iterator it = ((C13144sv2) workDatabase.workSpecDao()).m34476j(this.f46681d).iterator();
            while (it.hasNext()) {
                AbstractRunnableC7434iu.m31346a(zu2, (String) it.next());
            }
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (this.f46682e) {
                AbstractC12071mM1.m32453b(zu2.f19690b, zu2.f19691c, zu2.f19693e);
            }
        } catch (Throwable th) {
            workDatabase.endTransaction();
            throw th;
        }
    }
}
