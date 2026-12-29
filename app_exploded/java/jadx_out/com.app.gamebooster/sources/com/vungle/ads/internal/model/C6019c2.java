package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C8125sp;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;
import p000.QT0;

/* renamed from: com.vungle.ads.internal.model.c2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6019c2 {
    public static final C6013b2 Companion = new C6013b2();

    /* renamed from: a */
    public final Boolean f41960a;

    /* renamed from: b */
    public final Long f41961b;

    public /* synthetic */ C6019c2(int i, Boolean bool, Long l) {
        this.f41960a = (i & 1) == 0 ? Boolean.FALSE : bool;
        if ((i & 2) == 0) {
            this.f41961b = Long.MAX_VALUE;
        } else {
            this.f41961b = l;
        }
    }

    /* renamed from: a */
    public static final void m27888a(C6019c2 c6019c2, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        Long l;
        AbstractC10379bz0.m10865q(c6019c2, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || !AbstractC10379bz0.m10859k(c6019c2.f41960a, Boolean.FALSE)) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C8125sp.f57232a, c6019c2.f41960a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || (l = c6019c2.f41961b) == null || l.longValue() != Long.MAX_VALUE) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, QT0.f12489a, c6019c2.f41961b);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6019c2)) {
            return false;
        }
        C6019c2 c6019c2 = (C6019c2) obj;
        return AbstractC10379bz0.m10859k(this.f41960a, c6019c2.f41960a) && AbstractC10379bz0.m10859k(this.f41961b, c6019c2.f41961b);
    }

    public final int hashCode() {
        Boolean bool = this.f41960a;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.f41961b;
        return hashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("AutoRedirect(allowAutoRedirect=");
        m17298a.append(this.f41960a);
        m17298a.append(", afterClickDuration=");
        m17298a.append(this.f41961b);
        m17298a.append(')');
        return m17298a.toString();
    }
}
