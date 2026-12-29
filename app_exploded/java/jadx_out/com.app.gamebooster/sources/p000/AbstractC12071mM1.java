package p000;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: mM1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12071mM1 {

    /* renamed from: a */
    public static final String f52372a = C13996y80.m35990l("Schedulers");

    /* renamed from: a */
    public static void m32452a(C13144sv2 c13144sv2, C13252td1 c13252td1, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            c13252td1.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c13144sv2.m34483q(((C12655pv2) it.next()).f55187a, currentTimeMillis);
            }
        }
    }

    /* renamed from: b */
    public static void m32453b(C8087sD c8087sD, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        InterfaceC12818qv2 workSpecDao = workDatabase.workSpecDao();
        workDatabase.beginTransaction();
        try {
            C13144sv2 c13144sv2 = (C13144sv2) workSpecDao;
            ArrayList m34472f = c13144sv2.m34472f();
            m32452a(c13144sv2, c8087sD.f56811c, m34472f);
            C13144sv2 c13144sv22 = (C13144sv2) workSpecDao;
            ArrayList m34471e = c13144sv22.m34471e(c8087sD.f56818j);
            m32452a(c13144sv22, c8087sD.f56811c, m34471e);
            m34471e.addAll(m34472f);
            ArrayList m34470d = c13144sv22.m34470d();
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (m34471e.size() > 0) {
                C12655pv2[] c12655pv2Arr = (C12655pv2[]) m34471e.toArray(new C12655pv2[m34471e.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC11419iM1 interfaceC11419iM1 = (InterfaceC11419iM1) it.next();
                    if (interfaceC11419iM1.mo1949e()) {
                        interfaceC11419iM1.mo1947c(c12655pv2Arr);
                    }
                }
            }
            if (m34470d.size() > 0) {
                C12655pv2[] c12655pv2Arr2 = (C12655pv2[]) m34470d.toArray(new C12655pv2[m34470d.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC11419iM1 interfaceC11419iM12 = (InterfaceC11419iM1) it2.next();
                    if (!interfaceC11419iM12.mo1949e()) {
                        interfaceC11419iM12.mo1947c(c12655pv2Arr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.endTransaction();
            throw th;
        }
    }
}
