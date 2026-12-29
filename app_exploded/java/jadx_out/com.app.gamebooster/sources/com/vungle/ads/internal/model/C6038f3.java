package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C8125sp;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.f3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6038f3 {
    public static final C6032e3 Companion = new C6032e3();

    /* renamed from: a */
    public final Integer f41987a;

    /* renamed from: b */
    public final Boolean f41988b;

    public /* synthetic */ C6038f3(int i, Integer num, Boolean bool) {
        if ((i & 1) == 0) {
            this.f41987a = null;
        } else {
            this.f41987a = num;
        }
        if ((i & 2) == 0) {
            this.f41988b = null;
        } else {
            this.f41988b = bool;
        }
    }

    /* renamed from: a */
    public static final void m27896a(C6038f3 c6038f3, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6038f3, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6038f3.f41987a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C8916Ex0.f3867a, c6038f3.f41987a);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6038f3.f41988b == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 1, C8125sp.f57232a, c6038f3.f41988b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6038f3)) {
            return false;
        }
        C6038f3 c6038f3 = (C6038f3) obj;
        return AbstractC10379bz0.m10859k(this.f41987a, c6038f3.f41987a) && AbstractC10379bz0.m10859k(this.f41988b, c6038f3.f41988b);
    }

    public final int hashCode() {
        Integer num = this.f41987a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.f41988b;
        return hashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("LogMetricsSettings(errorLogLevel=");
        m17298a.append(this.f41987a);
        m17298a.append(", metricsEnabled=");
        m17298a.append(this.f41988b);
        m17298a.append(')');
        return m17298a.toString();
    }
}
