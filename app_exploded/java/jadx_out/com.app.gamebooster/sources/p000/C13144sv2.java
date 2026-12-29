package p000;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import io.sentry.AbstractC6855S1;
import io.sentry.EnumC7236l3;
import io.sentry.InterfaceC7262p0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* renamed from: sv2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13144sv2 implements InterfaceC12818qv2 {

    /* renamed from: a */
    public final WorkDatabase_Impl f57366a;

    /* renamed from: b */
    public final C6759iR f57367b;

    /* renamed from: c */
    public final K42 f57368c;

    /* renamed from: d */
    public final K42 f57369d;

    /* renamed from: e */
    public final K42 f57370e;

    /* renamed from: f */
    public final K42 f57371f;

    /* renamed from: g */
    public final K42 f57372g;

    /* renamed from: h */
    public final K42 f57373h;

    /* renamed from: i */
    public final K42 f57374i;

    /* renamed from: j */
    public final K42 f57375j;

    /* renamed from: k */
    public final K42 f57376k;

    /* renamed from: l */
    public final K42 f57377l;

    /* renamed from: m */
    public final K42 f57378m;

    /* renamed from: n */
    public final K42 f57379n;

    public C13144sv2(WorkDatabase_Impl workDatabase_Impl) {
        this.f57366a = workDatabase_Impl;
        this.f57367b = new C6759iR(workDatabase_Impl, false, 5);
        new C12981rv2(workDatabase_Impl, 0);
        this.f57368c = new K42(workDatabase_Impl, 12);
        this.f57369d = new K42(workDatabase_Impl, 13);
        this.f57370e = new K42(workDatabase_Impl, 14);
        this.f57371f = new K42(workDatabase_Impl, 15);
        this.f57372g = new K42(workDatabase_Impl, 16);
        this.f57373h = new K42(workDatabase_Impl, 17);
        this.f57374i = new K42(workDatabase_Impl, 18);
        this.f57375j = new K42(workDatabase_Impl, 4);
        new K42(workDatabase_Impl, 5);
        this.f57376k = new K42(workDatabase_Impl, 6);
        this.f57377l = new K42(workDatabase_Impl, 7);
        this.f57378m = new K42(workDatabase_Impl, 8);
        new K42(workDatabase_Impl, 9);
        new K42(workDatabase_Impl, 10);
        this.f57379n = new K42(workDatabase_Impl, 11);
    }

    /* renamed from: a */
    public final void m34467a(HashMap hashMap) {
        int i;
        Set<String> keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            HashMap hashMap2 = new HashMap(AbstractC13372uJ1.MAX_BIND_PARAMETER_CNT);
            loop0: while (true) {
                i = 0;
                for (String str : keySet) {
                    hashMap2.put(str, (ArrayList) hashMap.get(str));
                    i++;
                    if (i == 999) {
                        break;
                    }
                }
                m34467a(hashMap2);
                hashMap2 = new HashMap(AbstractC13372uJ1.MAX_BIND_PARAMETER_CNT);
            }
            if (i > 0) {
                m34467a(hashMap2);
                return;
            }
            return;
        }
        StringBuilder m35205p = AbstractC8323vk.m35205p("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        AbstractC11188gw2.m29902g(size, m35205p);
        m35205p.append(")");
        C13698wJ1 m35348e = C13698wJ1.m35348e(size, m35205p.toString());
        int i2 = 1;
        for (String str2 : keySet) {
            if (str2 == null) {
                m35348e.mo30087a0(i2);
            } else {
                m35348e.mo30084J(i2, str2);
            }
            i2++;
        }
        Cursor m34696Q = AbstractC13263th0.m34696Q(this.f57366a, m35348e, false);
        try {
            int m34328D = AbstractC13100sh0.m34328D(m34696Q, "work_spec_id");
            if (m34328D == -1) {
                return;
            }
            while (m34696Q.moveToNext()) {
                ArrayList arrayList = (ArrayList) hashMap.get(m34696Q.getString(m34328D));
                if (arrayList != null) {
                    arrayList.add(C8093sJ.m34211a(m34696Q.isNull(0) ? null : m34696Q.getBlob(0)));
                }
            }
        } finally {
            m34696Q.close();
        }
    }

    /* renamed from: b */
    public final void m34468b(HashMap hashMap) {
        int i;
        Set<String> keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            HashMap hashMap2 = new HashMap(AbstractC13372uJ1.MAX_BIND_PARAMETER_CNT);
            loop0: while (true) {
                i = 0;
                for (String str : keySet) {
                    hashMap2.put(str, (ArrayList) hashMap.get(str));
                    i++;
                    if (i == 999) {
                        break;
                    }
                }
                m34468b(hashMap2);
                hashMap2 = new HashMap(AbstractC13372uJ1.MAX_BIND_PARAMETER_CNT);
            }
            if (i > 0) {
                m34468b(hashMap2);
                return;
            }
            return;
        }
        StringBuilder m35205p = AbstractC8323vk.m35205p("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        AbstractC11188gw2.m29902g(size, m35205p);
        m35205p.append(")");
        C13698wJ1 m35348e = C13698wJ1.m35348e(size, m35205p.toString());
        int i2 = 1;
        for (String str2 : keySet) {
            if (str2 == null) {
                m35348e.mo30087a0(i2);
            } else {
                m35348e.mo30084J(i2, str2);
            }
            i2++;
        }
        Cursor m34696Q = AbstractC13263th0.m34696Q(this.f57366a, m35348e, false);
        try {
            int m34328D = AbstractC13100sh0.m34328D(m34696Q, "work_spec_id");
            if (m34328D == -1) {
                return;
            }
            while (m34696Q.moveToNext()) {
                ArrayList arrayList = (ArrayList) hashMap.get(m34696Q.getString(m34328D));
                if (arrayList != null) {
                    arrayList.add(m34696Q.isNull(0) ? null : m34696Q.getString(0));
                }
            }
        } finally {
            m34696Q.close();
        }
    }

    /* renamed from: c */
    public final void m34469c(String str) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        K42 k42 = this.f57368c;
        A32 m2469a = k42.m2469a();
        if (str == null) {
            m2469a.mo30087a0(1);
        } else {
            m2469a.mo30084J(1, str);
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

    /* JADX WARN: Removed duplicated region for block: B:77:0x0281  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList m34470d() {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13144sv2.m34470d():java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0281  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList m34471e(int r79) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13144sv2.m34471e(int):java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x027c  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList m34472f() {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13144sv2.m34472f():java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x027c  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList m34473g() {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13144sv2.m34473g():java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x027c  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList m34474h() {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13144sv2.m34474h():java.util.ArrayList");
    }

    /* renamed from: i */
    public final Vu2 m34475i(String str) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        Vu2 vu2 = null;
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        C13698wJ1 m35348e = C13698wJ1.m35348e(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            m35348e.mo30087a0(1);
        } else {
            m35348e.mo30084J(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e, false);
        try {
            if (m34696Q.moveToFirst()) {
                Integer valueOf = m34696Q.isNull(0) ? null : Integer.valueOf(m34696Q.getInt(0));
                if (valueOf != null) {
                    vu2 = Yo2.m8699f(valueOf.intValue());
                }
            }
            return vu2;
        } finally {
            m34696Q.close();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            m35348e.release();
        }
    }

    /* renamed from: j */
    public final ArrayList m34476j(String str) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        C13698wJ1 m35348e = C13698wJ1.m35348e(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            m35348e.mo30087a0(1);
        } else {
            m35348e.mo30084J(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e, false);
        try {
            ArrayList arrayList = new ArrayList(m34696Q.getCount());
            while (m34696Q.moveToNext()) {
                arrayList.add(m34696Q.isNull(0) ? null : m34696Q.getString(0));
            }
            return arrayList;
        } finally {
            m34696Q.close();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            m35348e.release();
        }
    }

    /* renamed from: k */
    public final ArrayList m34477k(String str) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        C13698wJ1 m35348e = C13698wJ1.m35348e(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
        m35348e.mo30084J(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e, false);
        try {
            ArrayList arrayList = new ArrayList(m34696Q.getCount());
            while (m34696Q.moveToNext()) {
                arrayList.add(m34696Q.isNull(0) ? null : m34696Q.getString(0));
            }
            return arrayList;
        } finally {
            m34696Q.close();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            m35348e.release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x024b  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C12655pv2 m34478l(java.lang.String r77) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13144sv2.m34478l(java.lang.String):pv2");
    }

    /* renamed from: m */
    public final ArrayList m34479m(String str) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        C13698wJ1 m35348e = C13698wJ1.m35348e(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            m35348e.mo30087a0(1);
        } else {
            m35348e.mo30084J(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e, false);
        try {
            ArrayList arrayList = new ArrayList(m34696Q.getCount());
            while (m34696Q.moveToNext()) {
                String string = m34696Q.isNull(0) ? null : m34696Q.getString(0);
                Vu2 m8699f = Yo2.m8699f(m34696Q.getInt(1));
                AbstractC10379bz0.m10865q(string, "id");
                C12326nv2 c12326nv2 = new C12326nv2();
                c12326nv2.f53632a = string;
                c12326nv2.f53633b = m8699f;
                arrayList.add(c12326nv2);
            }
            return arrayList;
        } finally {
            m34696Q.close();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            m35348e.release();
        }
    }

    /* renamed from: n */
    public final boolean m34480n() {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        boolean z = false;
        C13698wJ1 m35348e = C13698wJ1.m35348e(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e, false);
        try {
            if (m34696Q.moveToFirst()) {
                if (m34696Q.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            m34696Q.close();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            m35348e.release();
        }
    }

    /* renamed from: o */
    public final void m34481o(String str) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        K42 k42 = this.f57371f;
        A32 m2469a = k42.m2469a();
        if (str == null) {
            m2469a.mo30087a0(1);
        } else {
            m2469a.mo30084J(1, str);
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

    /* renamed from: p */
    public final int m34482p(String str) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        K42 k42 = this.f57374i;
        A32 m2469a = k42.m2469a();
        if (str == null) {
            m2469a.mo30087a0(1);
        } else {
            m2469a.mo30084J(1, str);
        }
        workDatabase_Impl.beginTransaction();
        try {
            int mo76n = m2469a.mo76n();
            workDatabase_Impl.setTransactionSuccessful();
            if (mo31093w != null) {
                mo31093w.mo31071a(EnumC7236l3.OK);
            }
            return mo76n;
        } finally {
            workDatabase_Impl.endTransaction();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            k42.m2474l(m2469a);
        }
    }

    /* renamed from: q */
    public final int m34483q(String str, long j) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        K42 k42 = this.f57377l;
        A32 m2469a = k42.m2469a();
        m2469a.mo30085R(1, j);
        if (str == null) {
            m2469a.mo30087a0(2);
        } else {
            m2469a.mo30084J(2, str);
        }
        workDatabase_Impl.beginTransaction();
        try {
            int mo76n = m2469a.mo76n();
            workDatabase_Impl.setTransactionSuccessful();
            if (mo31093w != null) {
                mo31093w.mo31071a(EnumC7236l3.OK);
            }
            return mo76n;
        } finally {
            workDatabase_Impl.endTransaction();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            k42.m2474l(m2469a);
        }
    }

    /* renamed from: r */
    public final void m34484r(int i, String str) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        K42 k42 = this.f57376k;
        A32 m2469a = k42.m2469a();
        if (str == null) {
            m2469a.mo30087a0(1);
        } else {
            m2469a.mo30084J(1, str);
        }
        m2469a.mo30085R(2, i);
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

    /* renamed from: s */
    public final int m34485s(String str) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        K42 k42 = this.f57375j;
        A32 m2469a = k42.m2469a();
        if (str == null) {
            m2469a.mo30087a0(1);
        } else {
            m2469a.mo30084J(1, str);
        }
        workDatabase_Impl.beginTransaction();
        try {
            int mo76n = m2469a.mo76n();
            workDatabase_Impl.setTransactionSuccessful();
            if (mo31093w != null) {
                mo31093w.mo31071a(EnumC7236l3.OK);
            }
            return mo76n;
        } finally {
            workDatabase_Impl.endTransaction();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            k42.m2474l(m2469a);
        }
    }

    /* renamed from: t */
    public final void m34486t(String str, long j) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        K42 k42 = this.f57373h;
        A32 m2469a = k42.m2469a();
        m2469a.mo30085R(1, j);
        if (str == null) {
            m2469a.mo30087a0(2);
        } else {
            m2469a.mo30084J(2, str);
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

    /* renamed from: u */
    public final void m34487u(String str, C8093sJ c8093sJ) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        K42 k42 = this.f57372g;
        A32 m2469a = k42.m2469a();
        byte[] m34212e = C8093sJ.m34212e(c8093sJ);
        if (m34212e == null) {
            m2469a.mo30087a0(1);
        } else {
            m2469a.mo30086T(1, m34212e);
        }
        if (str == null) {
            m2469a.mo30087a0(2);
        } else {
            m2469a.mo30084J(2, str);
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

    /* renamed from: v */
    public final int m34488v(Vu2 vu2, String str) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        K42 k42 = this.f57369d;
        A32 m2469a = k42.m2469a();
        m2469a.mo30085R(1, Yo2.m8701h(vu2));
        if (str == null) {
            m2469a.mo30087a0(2);
        } else {
            m2469a.mo30084J(2, str);
        }
        workDatabase_Impl.beginTransaction();
        try {
            int mo76n = m2469a.mo76n();
            workDatabase_Impl.setTransactionSuccessful();
            if (mo31093w != null) {
                mo31093w.mo31071a(EnumC7236l3.OK);
            }
            return mo76n;
        } finally {
            workDatabase_Impl.endTransaction();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            k42.m2474l(m2469a);
        }
    }

    /* renamed from: w */
    public final void m34489w(int i, String str) {
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        WorkDatabase_Impl workDatabase_Impl = this.f57366a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        K42 k42 = this.f57379n;
        A32 m2469a = k42.m2469a();
        m2469a.mo30085R(1, i);
        if (str == null) {
            m2469a.mo30087a0(2);
        } else {
            m2469a.mo30084J(2, str);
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
}
