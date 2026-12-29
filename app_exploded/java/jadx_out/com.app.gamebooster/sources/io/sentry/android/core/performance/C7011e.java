package io.sentry.android.core.performance;

import android.app.ApplicationStartInfo;
import android.os.Build;
import android.os.MessageQueue;
import android.os.SystemClock;
import androidx.media3.common.C1848C;
import io.sentry.C7157d;
import io.sentry.C7265p3;
import io.sentry.C7315q3;
import io.sentry.C7425y2;
import io.sentry.EnumC6812H1;
import io.sentry.EnumC7236l3;
import io.sentry.InterfaceC7317r0;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.C6958i;
import io.sentry.android.core.C7032y;
import io.sentry.protocol.EnumC7278H;
import io.sentry.util.C7385a;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p000.C10502cl2;

/* renamed from: io.sentry.android.core.performance.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7011e implements MessageQueue.IdleHandler {

    /* renamed from: a */
    public final /* synthetic */ C7013g f48166a;

    public /* synthetic */ C7011e(C7013g c7013g) {
        this.f48166a = c7013g;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        Map startupTimestamps;
        C7425y2 c7425y2;
        C7013g c7013g = this.f48166a;
        c7013g.f48172c = SystemClock.uptimeMillis();
        c7013g.f48185p.set(false);
        if (c7013g.f48183n.get() == 0 && (c7013g.f48187r == null || !AbstractC6925S.m30760q())) {
            c7013g.f48171b = Boolean.FALSE;
            if (c7013g.f48170a == EnumC7012f.UNKNOWN) {
                c7013g.f48170a = EnumC7012f.COLD;
            }
            C7032y c7032y = c7013g.f48178i;
            if (c7032y != null && c7032y.f48278i.get()) {
                c7013g.f48178i.close();
                c7013g.f48178i = null;
            }
            C6958i c6958i = c7013g.f48179j;
            if (c6958i != null && c6958i.f47959i) {
                c6958i.mo30622b(true);
                c7013g.f48179j = null;
            }
            C10502cl2 c10502cl2 = c7013g.f48187r;
            if (c10502cl2 != null && c7013g.f48186q.compareAndSet(false, true)) {
                C7014h c7014h = c7013g.f48175f;
                if (c7014h.m30864e()) {
                    c7013g.m30859i(c7014h.m30860a() + c7014h.f48196c);
                } else {
                    ApplicationStartInfo applicationStartInfo = c7013g.f48192w;
                    if (applicationStartInfo != null && Build.VERSION.SDK_INT >= 35) {
                        try {
                            startupTimestamps = applicationStartInfo.getStartupTimestamps();
                            Long l = (Long) startupTimestamps.get(2);
                            if (l != null) {
                                c7013g.m30859i(TimeUnit.NANOSECONDS.toMillis(l.longValue()));
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    c7013g.m30859i(C7013g.f48168y);
                }
                ActivityLifecycleIntegration activityLifecycleIntegration = (ActivityLifecycleIntegration) c10502cl2.f22762b;
                if (activityLifecycleIntegration.f47644c != null && activityLifecycleIntegration.f47645d != null && activityLifecycleIntegration.f47646e) {
                    C7013g m30851c = C7013g.m30851c();
                    m30851c.f48180k = null;
                    C7014h c7014h2 = m30851c.f48173d;
                    if (!c7014h2.m30863d() || !c7014h2.m30864e()) {
                        c7014h2 = m30851c.f48174e;
                    }
                    if (c7014h2.m30863d() && c7014h2.m30864e()) {
                        C7425y2 m30861b = c7014h2.m30861b();
                        if (c7014h2.m30864e()) {
                            c7425y2 = new C7425y2((c7014h2.m30863d() ? c7014h2.m30860a() + c7014h2.f48195b : 0L) * C1848C.MICROS_PER_SECOND);
                        } else {
                            c7425y2 = null;
                        }
                        if (m30861b != null && c7425y2 != null) {
                            m30851c.f48191v = c7425y2;
                            C7385a c7385a = (C7385a) m30851c.f48193x.f48805b;
                            c7385a.m31259c();
                            c7385a.close();
                            if (m30851c.f48182m) {
                                C7013g m30851c2 = C7013g.m30851c();
                                C7315q3 c7315q3 = new C7315q3();
                                c7315q3.f48855b = EnumC6812H1.OFF;
                                c7315q3.f48854a = m30861b;
                                c7315q3.f48857d = "auto.app.start";
                                c7315q3.f49190e = false;
                                InterfaceC7317r0 mo30573x = activityLifecycleIntegration.f47644c.mo30573x(new C7265p3("App Start", EnumC7278H.COMPONENT, "app.start", null), c7315q3);
                                String m30854a = m30851c2.m30854a();
                                if (m30854a != null) {
                                    mo30573x.mo31083m(m30854a, "app.vitals.start.reason");
                                }
                                m30851c2.f48188s = mo30573x.mo31090t().f48759a;
                                m30851c2.f48189t = mo30573x.mo31072b().m30683a();
                                C7157d mo31084n = mo30573x.mo31084n();
                                m30851c2.f48190u = mo31084n != null ? mo31084n.f48659a : null;
                                mo30573x.mo31092v(EnumC7236l3.OK, c7425y2);
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
