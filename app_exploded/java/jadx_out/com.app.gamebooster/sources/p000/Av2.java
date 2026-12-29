package p000;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Av2 implements Runnable {

    /* renamed from: s */
    public static final String f671s = C13996y80.m35990l("WorkerWrapper");

    /* renamed from: a */
    public final Context f672a;

    /* renamed from: b */
    public final String f673b;

    /* renamed from: c */
    public final C12555pI1 f674c;

    /* renamed from: d */
    public final C12655pv2 f675d;

    /* renamed from: e */
    public BP0 f676e;

    /* renamed from: f */
    public final C10859ev2 f677f;

    /* renamed from: h */
    public final C8087sD f679h;

    /* renamed from: i */
    public final C13252td1 f680i;

    /* renamed from: j */
    public final C12971rs1 f681j;

    /* renamed from: k */
    public final WorkDatabase f682k;

    /* renamed from: l */
    public final InterfaceC12818qv2 f683l;

    /* renamed from: m */
    public final InterfaceC6694hR f684m;

    /* renamed from: n */
    public final ArrayList f685n;

    /* renamed from: o */
    public String f686o;

    /* renamed from: g */
    public AP0 f678g = new C13872xP0();

    /* renamed from: p */
    public final C12246nS1 f687p = new C12246nS1();

    /* renamed from: q */
    public final C12246nS1 f688q = new C12246nS1();

    /* renamed from: r */
    public volatile int f689r = -256;

    public Av2(C6773ig c6773ig) {
        this.f672a = (Context) c6773ig.f47235a;
        this.f677f = (C10859ev2) c6773ig.f47237c;
        this.f681j = (C12971rs1) c6773ig.f47236b;
        C12655pv2 c12655pv2 = (C12655pv2) c6773ig.f47240f;
        this.f675d = c12655pv2;
        this.f673b = c12655pv2.f55187a;
        this.f674c = (C12555pI1) c6773ig.f47242h;
        this.f676e = null;
        C8087sD c8087sD = (C8087sD) c6773ig.f47238d;
        this.f679h = c8087sD;
        this.f680i = c8087sD.f56811c;
        WorkDatabase workDatabase = (WorkDatabase) c6773ig.f47239e;
        this.f682k = workDatabase;
        this.f683l = workDatabase.workSpecDao();
        this.f684m = workDatabase.dependencyDao();
        this.f685n = (ArrayList) c6773ig.f47241g;
    }

    /* renamed from: a */
    public final void m374a(AP0 ap0) {
        boolean z = ap0 instanceof C14196zP0;
        C12655pv2 c12655pv2 = this.f675d;
        String str = f671s;
        if (!z) {
            if (ap0 instanceof C14034yP0) {
                C13996y80.m35989h().m35995k(str, "Worker result RETRY for " + this.f686o);
                m377d();
                return;
            }
            C13996y80.m35989h().m35995k(str, "Worker result FAILURE for " + this.f686o);
            if (c12655pv2.m33448c()) {
                m378e();
                return;
            } else {
                m381h();
                return;
            }
        }
        C13996y80.m35989h().m35995k(str, "Worker result SUCCESS for " + this.f686o);
        if (c12655pv2.m33448c()) {
            m378e();
            return;
        }
        InterfaceC6694hR interfaceC6694hR = this.f684m;
        String str2 = this.f673b;
        InterfaceC12818qv2 interfaceC12818qv2 = this.f683l;
        WorkDatabase workDatabase = this.f682k;
        workDatabase.beginTransaction();
        try {
            ((C13144sv2) interfaceC12818qv2).m34488v(Vu2.f16573c, str2);
            ((C13144sv2) interfaceC12818qv2).m34487u(str2, ((C14196zP0) this.f678g).f61817a);
            this.f680i.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = ((C11197gz2) interfaceC6694hR).m29966o(str2).iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (((C13144sv2) interfaceC12818qv2).m34475i(str3) == Vu2.f16575e && ((C11197gz2) interfaceC6694hR).m29967p(str3)) {
                    C13996y80.m35989h().m35995k(str, "Setting status to enqueued for " + str3);
                    ((C13144sv2) interfaceC12818qv2).m34488v(Vu2.f16571a, str3);
                    ((C13144sv2) interfaceC12818qv2).m34486t(str3, currentTimeMillis);
                }
            }
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            m379f(false);
        } catch (Throwable th) {
            workDatabase.endTransaction();
            m379f(false);
            throw th;
        }
    }

    /* renamed from: b */
    public final void m375b(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            C13144sv2 c13144sv2 = (C13144sv2) this.f683l;
            if (c13144sv2.m34475i(str2) != Vu2.f16576f) {
                c13144sv2.m34488v(Vu2.f16574d, str2);
            }
            linkedList.addAll(((C11197gz2) this.f684m).m29966o(str2));
        }
    }

    /* renamed from: c */
    public final void m376c() {
        if (m382i()) {
            return;
        }
        this.f682k.beginTransaction();
        try {
            Vu2 m34475i = ((C13144sv2) this.f683l).m34475i(this.f673b);
            ((RQ1) this.f682k.workProgressDao()).m6385c(this.f673b);
            if (m34475i == null) {
                m379f(false);
            } else if (m34475i == Vu2.f16572b) {
                m374a(this.f678g);
            } else if (!m34475i.m7782a()) {
                this.f689r = -512;
                m377d();
            }
            this.f682k.setTransactionSuccessful();
            this.f682k.endTransaction();
        } catch (Throwable th) {
            this.f682k.endTransaction();
            throw th;
        }
    }

    /* renamed from: d */
    public final void m377d() {
        String str = this.f673b;
        InterfaceC12818qv2 interfaceC12818qv2 = this.f683l;
        WorkDatabase workDatabase = this.f682k;
        workDatabase.beginTransaction();
        try {
            ((C13144sv2) interfaceC12818qv2).m34488v(Vu2.f16571a, str);
            this.f680i.getClass();
            ((C13144sv2) interfaceC12818qv2).m34486t(str, System.currentTimeMillis());
            ((C13144sv2) interfaceC12818qv2).m34484r(this.f675d.f55208v, str);
            ((C13144sv2) interfaceC12818qv2).m34483q(str, -1L);
            workDatabase.setTransactionSuccessful();
        } finally {
            workDatabase.endTransaction();
            m379f(true);
        }
    }

    /* renamed from: e */
    public final void m378e() {
        String str = this.f673b;
        InterfaceC12818qv2 interfaceC12818qv2 = this.f683l;
        WorkDatabase workDatabase = this.f682k;
        workDatabase.beginTransaction();
        try {
            this.f680i.getClass();
            ((C13144sv2) interfaceC12818qv2).m34486t(str, System.currentTimeMillis());
            ((C13144sv2) interfaceC12818qv2).m34488v(Vu2.f16571a, str);
            ((C13144sv2) interfaceC12818qv2).m34485s(str);
            ((C13144sv2) interfaceC12818qv2).m34484r(this.f675d.f55208v, str);
            ((C13144sv2) interfaceC12818qv2).m34481o(str);
            ((C13144sv2) interfaceC12818qv2).m34483q(str, -1L);
            workDatabase.setTransactionSuccessful();
        } finally {
            workDatabase.endTransaction();
            m379f(false);
        }
    }

    /* renamed from: f */
    public final void m379f(boolean z) {
        this.f682k.beginTransaction();
        try {
            if (!((C13144sv2) this.f682k.workSpecDao()).m34480n()) {
                AbstractC10023Zj1.m9042a(this.f672a, RescheduleReceiver.class, false);
            }
            if (z) {
                ((C13144sv2) this.f683l).m34488v(Vu2.f16571a, this.f673b);
                InterfaceC12818qv2 interfaceC12818qv2 = this.f683l;
                C13144sv2 c13144sv2 = (C13144sv2) interfaceC12818qv2;
                c13144sv2.m34489w(this.f689r, this.f673b);
                ((C13144sv2) this.f683l).m34483q(this.f673b, -1L);
            }
            this.f682k.setTransactionSuccessful();
            this.f682k.endTransaction();
            this.f687p.m32702h(Boolean.valueOf(z));
        } catch (Throwable th) {
            this.f682k.endTransaction();
            throw th;
        }
    }

    /* renamed from: g */
    public final void m380g() {
        C13144sv2 c13144sv2 = (C13144sv2) this.f683l;
        String str = this.f673b;
        Vu2 m34475i = c13144sv2.m34475i(str);
        Vu2 vu2 = Vu2.f16572b;
        String str2 = f671s;
        if (m34475i == vu2) {
            C13996y80.m35989h().m35991e(str2, "Status for " + str + " is RUNNING; not doing any work and rescheduling for later execution");
            m379f(true);
            return;
        }
        C13996y80.m35989h().m35991e(str2, "Status for " + str + " is " + m34475i + " ; not doing any work");
        m379f(false);
    }

    /* renamed from: h */
    public final void m381h() {
        InterfaceC12818qv2 interfaceC12818qv2 = this.f683l;
        String str = this.f673b;
        WorkDatabase workDatabase = this.f682k;
        workDatabase.beginTransaction();
        try {
            m375b(str);
            C8093sJ c8093sJ = ((C13872xP0) this.f678g).f60359a;
            ((C13144sv2) interfaceC12818qv2).m34484r(this.f675d.f55208v, str);
            ((C13144sv2) interfaceC12818qv2).m34487u(str, c8093sJ);
            workDatabase.setTransactionSuccessful();
        } finally {
            workDatabase.endTransaction();
            m379f(false);
        }
    }

    /* renamed from: i */
    public final boolean m382i() {
        if (this.f689r == -256) {
            return false;
        }
        C13996y80.m35989h().m35991e(f671s, "Work interrupted for " + this.f686o);
        if (((C13144sv2) this.f683l).m34475i(this.f673b) == null) {
            m379f(false);
        } else {
            m379f(!r0.m7782a());
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0092, code lost:
    
        if ((r4.f55188b == r11 && r4.f55197k > 0) != false) goto L31;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Av2.run():void");
    }
}
