package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.d0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6023d0 {
    public static final C6017c0 Companion = new C6017c0();

    /* renamed from: a */
    public final C6041g0 f41971a;

    public /* synthetic */ C6023d0(int i, C6041g0 c6041g0) {
        if ((i & 1) == 0) {
            this.f41971a = null;
        } else {
            this.f41971a = c6041g0;
        }
    }

    /* renamed from: a */
    public static final void m27892a(C6023d0 c6023d0, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6023d0, C3378F1.f28376o);
        if (!AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) && c6023d0.f41971a == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 0, C6029e0.f41978a, c6023d0.f41971a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6023d0) && AbstractC10379bz0.m10859k(this.f41971a, ((C6023d0) obj).f41971a);
    }

    public final int hashCode() {
        C6041g0 c6041g0 = this.f41971a;
        if (c6041g0 == null) {
            return 0;
        }
        return c6041g0.hashCode();
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("ViewAbility(om=");
        m17298a.append(this.f41971a);
        m17298a.append(')');
        return m17298a.toString();
    }
}
