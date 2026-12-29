package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;
import p000.QT0;

/* renamed from: com.vungle.ads.internal.model.f2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6037f2 {
    public static final C6031e2 Companion = new C6031e2();

    /* renamed from: a */
    public final Long f41985a;

    /* renamed from: b */
    public final Integer f41986b;

    public /* synthetic */ C6037f2(int i, Integer num, Long l) {
        this.f41985a = (i & 1) == 0 ? 1000L : l;
        if ((i & 2) == 0) {
            this.f41986b = 3;
        } else {
            this.f41986b = num;
        }
    }

    /* renamed from: a */
    public static final void m27895a(C6037f2 c6037f2, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        Integer num;
        Long l;
        AbstractC10379bz0.m10865q(c6037f2, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || (l = c6037f2.f41985a) == null || l.longValue() != 1000) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, QT0.f12489a, c6037f2.f41985a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || (num = c6037f2.f41986b) == null || num.intValue() != 3) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C8916Ex0.f3867a, c6037f2.f41986b);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6037f2)) {
            return false;
        }
        C6037f2 c6037f2 = (C6037f2) obj;
        return AbstractC10379bz0.m10859k(this.f41985a, c6037f2.f41985a) && AbstractC10379bz0.m10859k(this.f41986b, c6037f2.f41986b);
    }

    public final int hashCode() {
        Long l = this.f41985a;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.f41986b;
        return hashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("CleverCache(diskSize=");
        m17298a.append(this.f41985a);
        m17298a.append(", diskPercentage=");
        m17298a.append(this.f41986b);
        m17298a.append(')');
        return m17298a.toString();
    }
}
