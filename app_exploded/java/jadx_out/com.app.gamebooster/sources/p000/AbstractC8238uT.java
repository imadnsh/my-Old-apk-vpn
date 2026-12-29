package p000;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import io.sentry.AbstractC6855S1;
import io.sentry.InterfaceC7262p0;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.p027io.IOUtils;

/* renamed from: uT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8238uT {

    /* renamed from: a */
    public static final String f58455a;

    static {
        String m35990l = C13996y80.m35990l("DiagnosticsWrkr");
        AbstractC10379bz0.m10864p(m35990l, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f58455a = m35990l;
    }

    /* renamed from: a */
    public static final String m34906a(InterfaceC11185gv2 interfaceC11185gv2, InterfaceC13470uv2 interfaceC13470uv2, J42 j42, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C12655pv2 c12655pv2 = (C12655pv2) it.next();
            Tu2 m8272a = Xo2.m8272a(c12655pv2);
            String str = c12655pv2.f55187a;
            I42 m6388f = ((RQ1) j42).m6388f(m8272a);
            Integer valueOf = m6388f != null ? Integer.valueOf(m6388f.f6179c) : null;
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) ((PH1) interfaceC11185gv2).f11464a;
            InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
            InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkNameDao") : null;
            C13698wJ1 m35348e = C13698wJ1.m35348e(1, "SELECT name FROM workname WHERE work_spec_id=?");
            if (str == null) {
                m35348e.mo30087a0(1);
            } else {
                m35348e.mo30084J(1, str);
            }
            workDatabase_Impl.assertNotSuspendingTransaction();
            Cursor m34696Q = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e, false);
            try {
                ArrayList arrayList2 = new ArrayList(m34696Q.getCount());
                while (m34696Q.moveToNext()) {
                    arrayList2.add(m34696Q.isNull(0) ? null : m34696Q.getString(0));
                }
                m34696Q.close();
                if (mo31093w != null) {
                    mo31093w.mo31075e();
                }
                m35348e.release();
                String m34802X0 = AbstractC8207tz.m34802X0(arrayList2, ",", null, null, null, 62);
                String m34802X02 = AbstractC8207tz.m34802X0(((C11250hJ1) interfaceC13470uv2).m30030j(str), ",", null, null, null, 62);
                StringBuilder m4597n = AbstractC0804Lz.m4597n(IOUtils.LINE_SEPARATOR_UNIX, str, "\t ");
                m4597n.append(c12655pv2.f55189c);
                m4597n.append("\t ");
                m4597n.append(valueOf);
                m4597n.append("\t ");
                m4597n.append(c12655pv2.f55188b.name());
                m4597n.append("\t ");
                m4597n.append(m34802X0);
                m4597n.append("\t ");
                m4597n.append(m34802X02);
                m4597n.append('\t');
                sb.append(m4597n.toString());
            } catch (Throwable th) {
                m34696Q.close();
                if (mo31093w != null) {
                    mo31093w.mo31075e();
                }
                m35348e.release();
                throw th;
            }
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
