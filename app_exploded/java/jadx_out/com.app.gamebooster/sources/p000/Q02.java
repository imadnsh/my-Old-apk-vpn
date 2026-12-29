package p000;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import io.sentry.AbstractC6855S1;
import io.sentry.EnumC7236l3;
import io.sentry.InterfaceC7262p0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q02 extends AbstractRunnableC7434iu {

    /* renamed from: c */
    public final /* synthetic */ int f12148c;

    /* renamed from: d */
    public final /* synthetic */ Zu2 f12149d;

    /* renamed from: e */
    public final /* synthetic */ String f12150e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q02(Zu2 zu2, String str, int i) {
        super(1);
        this.f12148c = i;
        this.f12149d = zu2;
        this.f12150e = str;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000.AbstractRunnableC7434iu
    /* renamed from: c */
    public final List mo5844c() {
        WorkDatabase_Impl workDatabase_Impl;
        InterfaceC7262p0 mo31093w;
        switch (this.f12148c) {
            case 0:
                C13144sv2 c13144sv2 = (C13144sv2) this.f12149d.f19691c.workSpecDao();
                workDatabase_Impl = c13144sv2.f57366a;
                InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
                mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
                C13698wJ1 m35348e = C13698wJ1.m35348e(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)");
                m35348e.mo30084J(1, this.f12150e);
                workDatabase_Impl.assertNotSuspendingTransaction();
                workDatabase_Impl.beginTransaction();
                try {
                    Cursor m34696Q = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e, true);
                    try {
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        while (m34696Q.moveToNext()) {
                            String string = m34696Q.getString(0);
                            if (((ArrayList) hashMap.get(string)) == null) {
                                hashMap.put(string, new ArrayList());
                            }
                            String string2 = m34696Q.getString(0);
                            if (((ArrayList) hashMap2.get(string2)) == null) {
                                hashMap2.put(string2, new ArrayList());
                            }
                        }
                        m34696Q.moveToPosition(-1);
                        c13144sv2.m34468b(hashMap);
                        c13144sv2.m34467a(hashMap2);
                        ArrayList arrayList = new ArrayList(m34696Q.getCount());
                        while (m34696Q.moveToNext()) {
                            String string3 = m34696Q.isNull(0) ? null : m34696Q.getString(0);
                            Vu2 m8699f = Yo2.m8699f(m34696Q.getInt(1));
                            C8093sJ m34211a = C8093sJ.m34211a(m34696Q.isNull(2) ? null : m34696Q.getBlob(2));
                            int i = m34696Q.getInt(3);
                            int i2 = m34696Q.getInt(4);
                            long j = m34696Q.getLong(13);
                            long j2 = m34696Q.getLong(14);
                            long j3 = m34696Q.getLong(15);
                            int m8696c = Yo2.m8696c(m34696Q.getInt(16));
                            long j4 = m34696Q.getLong(17);
                            long j5 = m34696Q.getLong(18);
                            int i3 = m34696Q.getInt(19);
                            long j6 = m34696Q.getLong(20);
                            int i4 = m34696Q.getInt(21);
                            C7876pE c7876pE = new C7876pE(Yo2.m8697d(m34696Q.getInt(5)), m34696Q.getInt(6) != 0, m34696Q.getInt(7) != 0, m34696Q.getInt(8) != 0, m34696Q.getInt(9) != 0, m34696Q.getLong(10), m34696Q.getLong(11), Yo2.m8694a(m34696Q.isNull(12) ? null : m34696Q.getBlob(12)));
                            ArrayList arrayList2 = (ArrayList) hashMap.get(m34696Q.getString(0));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList3 = (ArrayList) hashMap2.get(m34696Q.getString(0));
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList.add(new C12492ov2(string3, m8699f, m34211a, j, j2, j3, c7876pE, i, m8696c, j4, j5, i3, i2, j6, i4, arrayList2, arrayList3));
                        }
                        workDatabase_Impl.setTransactionSuccessful();
                        if (mo31093w != null) {
                            mo31093w.mo31071a(EnumC7236l3.OK);
                        }
                        m34696Q.close();
                        m35348e.release();
                        workDatabase_Impl.endTransaction();
                        if (mo31093w != null) {
                            mo31093w.mo31075e();
                        }
                        return (List) C12655pv2.f55186y.apply(arrayList);
                    } catch (Throwable th) {
                        m34696Q.close();
                        m35348e.release();
                        throw th;
                    }
                } finally {
                    workDatabase_Impl.endTransaction();
                    if (mo31093w != null) {
                        mo31093w.mo31075e();
                    }
                }
            default:
                C13144sv2 c13144sv22 = (C13144sv2) this.f12149d.f19691c.workSpecDao();
                workDatabase_Impl = c13144sv22.f57366a;
                InterfaceC7262p0 m30602e2 = AbstractC6855S1.m30602e();
                mo31093w = m30602e2 != null ? m30602e2.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
                C13698wJ1 m35348e2 = C13698wJ1.m35348e(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                String str = this.f12150e;
                if (str == null) {
                    m35348e2.mo30087a0(1);
                } else {
                    m35348e2.mo30084J(1, str);
                }
                workDatabase_Impl.assertNotSuspendingTransaction();
                workDatabase_Impl.beginTransaction();
                try {
                    Cursor m34696Q2 = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e2, true);
                    try {
                        HashMap hashMap3 = new HashMap();
                        HashMap hashMap4 = new HashMap();
                        while (m34696Q2.moveToNext()) {
                            String string4 = m34696Q2.getString(0);
                            if (((ArrayList) hashMap3.get(string4)) == null) {
                                hashMap3.put(string4, new ArrayList());
                            }
                            String string5 = m34696Q2.getString(0);
                            if (((ArrayList) hashMap4.get(string5)) == null) {
                                hashMap4.put(string5, new ArrayList());
                            }
                        }
                        m34696Q2.moveToPosition(-1);
                        c13144sv22.m34468b(hashMap3);
                        c13144sv22.m34467a(hashMap4);
                        ArrayList arrayList4 = new ArrayList(m34696Q2.getCount());
                        while (m34696Q2.moveToNext()) {
                            String string6 = m34696Q2.isNull(0) ? null : m34696Q2.getString(0);
                            Vu2 m8699f2 = Yo2.m8699f(m34696Q2.getInt(1));
                            C8093sJ m34211a2 = C8093sJ.m34211a(m34696Q2.isNull(2) ? null : m34696Q2.getBlob(2));
                            int i5 = m34696Q2.getInt(3);
                            int i6 = m34696Q2.getInt(4);
                            long j7 = m34696Q2.getLong(13);
                            long j8 = m34696Q2.getLong(14);
                            long j9 = m34696Q2.getLong(15);
                            int m8696c2 = Yo2.m8696c(m34696Q2.getInt(16));
                            long j10 = m34696Q2.getLong(17);
                            long j11 = m34696Q2.getLong(18);
                            int i7 = m34696Q2.getInt(19);
                            long j12 = m34696Q2.getLong(20);
                            int i8 = m34696Q2.getInt(21);
                            C7876pE c7876pE2 = new C7876pE(Yo2.m8697d(m34696Q2.getInt(5)), m34696Q2.getInt(6) != 0, m34696Q2.getInt(7) != 0, m34696Q2.getInt(8) != 0, m34696Q2.getInt(9) != 0, m34696Q2.getLong(10), m34696Q2.getLong(11), Yo2.m8694a(m34696Q2.isNull(12) ? null : m34696Q2.getBlob(12)));
                            ArrayList arrayList5 = (ArrayList) hashMap3.get(m34696Q2.getString(0));
                            if (arrayList5 == null) {
                                arrayList5 = new ArrayList();
                            }
                            ArrayList arrayList6 = (ArrayList) hashMap4.get(m34696Q2.getString(0));
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList4.add(new C12492ov2(string6, m8699f2, m34211a2, j7, j8, j9, c7876pE2, i5, m8696c2, j10, j11, i7, i6, j12, i8, arrayList5, arrayList6));
                        }
                        workDatabase_Impl.setTransactionSuccessful();
                        if (mo31093w != null) {
                            mo31093w.mo31071a(EnumC7236l3.OK);
                        }
                        m34696Q2.close();
                        m35348e2.release();
                        return (List) C12655pv2.f55186y.apply(arrayList4);
                    } catch (Throwable th2) {
                        m34696Q2.close();
                        m35348e2.release();
                        throw th2;
                    }
                } finally {
                    workDatabase_Impl.endTransaction();
                    if (mo31093w != null) {
                        mo31093w.mo31075e();
                    }
                }
        }
    }
}
