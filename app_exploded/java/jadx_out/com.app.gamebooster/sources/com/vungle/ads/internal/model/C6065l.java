package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C13488v12;
import p000.C1372Uh;
import p000.C8574zV;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6065l {
    public static final C6060k Companion = new C6060k();

    /* renamed from: a */
    public final Double f42074a;

    /* renamed from: b */
    public final List f42075b;

    /* renamed from: c */
    public final List f42076c;

    public /* synthetic */ C6065l(int i, Double d, List list, List list2) {
        if ((i & 1) == 0) {
            this.f42074a = null;
        } else {
            this.f42074a = d;
        }
        if ((i & 2) == 0) {
            this.f42075b = null;
        } else {
            this.f42075b = list;
        }
        if ((i & 4) == 0) {
            this.f42076c = null;
        } else {
            this.f42076c = list2;
        }
    }

    /* renamed from: a */
    public static final void m27930a(C6065l c6065l, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6065l, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6065l.f42074a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C8574zV.f61850a, c6065l.f42074a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6065l.f42075b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, new C1372Uh(C13488v12.f58779a, 0), c6065l.f42075b);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6065l.f42076c == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 2, new C1372Uh(C13488v12.f58779a, 0), c6065l.f42076c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6065l)) {
            return false;
        }
        C6065l c6065l = (C6065l) obj;
        return AbstractC10379bz0.m10859k(this.f42074a, c6065l.f42074a) && AbstractC10379bz0.m10859k(this.f42075b, c6065l.f42075b) && AbstractC10379bz0.m10859k(this.f42076c, c6065l.f42076c);
    }

    public final int hashCode() {
        Double d = this.f42074a;
        int hashCode = (d == null ? 0 : d.hashCode()) * 31;
        List list = this.f42075b;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f42076c;
        return hashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("CSBResponse(price=");
        m17298a.append(this.f42074a);
        m17298a.append(", nurls=");
        m17298a.append(this.f42075b);
        m17298a.append(", lurls=");
        m17298a.append(this.f42076c);
        m17298a.append(')');
        return m17298a.toString();
    }
}
