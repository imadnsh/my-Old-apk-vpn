package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6034f {
    public static final C6028e Companion = new C6028e();

    /* renamed from: a */
    public final Integer f41981a;

    /* renamed from: b */
    public final Integer f41982b;

    public /* synthetic */ C6034f(int i, Integer num, Integer num2) {
        if ((i & 1) == 0) {
            this.f41981a = 0;
        } else {
            this.f41981a = num;
        }
        if ((i & 2) == 0) {
            this.f41982b = 0;
        } else {
            this.f41982b = num2;
        }
    }

    /* renamed from: a */
    public static final void m27894a(C6034f c6034f, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        Integer num;
        Integer num2;
        AbstractC10379bz0.m10865q(c6034f, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || (num2 = c6034f.f41981a) == null || num2.intValue() != 0) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C8916Ex0.f3867a, c6034f.f41981a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || (num = c6034f.f41982b) == null || num.intValue() != 0) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C8916Ex0.f3867a, c6034f.f41982b);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6034f)) {
            return false;
        }
        C6034f c6034f = (C6034f) obj;
        return AbstractC10379bz0.m10859k(this.f41981a, c6034f.f41981a) && AbstractC10379bz0.m10859k(this.f41982b, c6034f.f41982b);
    }

    public final int hashCode() {
        Integer num = this.f41981a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f41982b;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("AdSizeInfo(width=");
        m17298a.append(this.f41981a);
        m17298a.append(", height=");
        m17298a.append(this.f41982b);
        m17298a.append(')');
        return m17298a.toString();
    }
}
