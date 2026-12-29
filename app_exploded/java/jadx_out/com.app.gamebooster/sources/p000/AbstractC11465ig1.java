package p000;

import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import p000.C9799Vf1;

/* renamed from: ig1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC11465ig1 {
    /* renamed from: a */
    public static final boolean m30363a(C9799Vf1 c9799Vf1, C9799Vf1.C1435b c1435b, List list, QD0 qd0, boolean z) {
        String externalId;
        boolean z2;
        AbstractC10379bz0.m10865q(c1435b, "startingOp");
        AbstractC10379bz0.m10865q(list, "ops");
        if (!z || (externalId = c1435b.f16409a.getExternalId()) == null) {
            return false;
        }
        synchronized (qd0.f12330b) {
            qd0.m5941a();
            z2 = qd0.f12330b.remove(externalId) != null;
            if (z2) {
                ((C11987lr1) qd0.f12329a).m32329e(new JSONObject(AbstractC10949fW0.m29448u0(qd0.f12330b)).toString(), "OneSignal", "PREFS_OS_JWT_TOKENS");
            }
        }
        if (z2) {
            C8663Ae1 c8663Ae1 = C8663Ae1.f381a;
            PD0 pd0 = new PD0(qd0, externalId, null);
            c8663Ae1.getClass();
            C8663Ae1.m257a(pd0);
        }
        PS0.m5636c("Operation execution failed with 401 Unauthorized, JWT invalidated for user: " + externalId + ". Operations re-queued.", null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uq2 uq2 = ((C9799Vf1.C1435b) it.next()).f16410b;
            if (uq2 != null) {
                uq2.m7429a(Boolean.FALSE);
            }
        }
        synchronized (c9799Vf1.f16401h) {
            for (C9799Vf1.C1435b c1435b2 : AbstractC8207tz.m34812h1(list)) {
                c9799Vf1.f16401h.add(0, new C9799Vf1.C1435b(c1435b2.f16409a, null, c1435b2.f16411c, c1435b2.f16412d));
            }
        }
        return true;
    }
}
