package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C13488v12;
import p000.C8125sp;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.g0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6041g0 {
    public static final C6035f0 Companion = new C6035f0();

    /* renamed from: a */
    public final Boolean f41993a;

    /* renamed from: b */
    public final String f41994b;

    public /* synthetic */ C6041g0(int i, Boolean bool, String str) {
        if ((i & 1) == 0) {
            this.f41993a = null;
        } else {
            this.f41993a = bool;
        }
        if ((i & 2) == 0) {
            this.f41994b = null;
        } else {
            this.f41994b = str;
        }
    }

    /* renamed from: a */
    public static final void m27899a(C6041g0 c6041g0, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6041g0, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6041g0.f41993a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C8125sp.f57232a, c6041g0.f41993a);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6041g0.f41994b == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 1, C13488v12.f58779a, c6041g0.f41994b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6041g0)) {
            return false;
        }
        C6041g0 c6041g0 = (C6041g0) obj;
        return AbstractC10379bz0.m10859k(this.f41993a, c6041g0.f41993a) && AbstractC10379bz0.m10859k(this.f41994b, c6041g0.f41994b);
    }

    public final int hashCode() {
        Boolean bool = this.f41993a;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.f41994b;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("ViewAbilityInfo(isEnabled=");
        m17298a.append(this.f41993a);
        m17298a.append(", extraVast=");
        return AbstractC5857c.m27631a(m17298a, this.f41994b, ')');
    }
}
