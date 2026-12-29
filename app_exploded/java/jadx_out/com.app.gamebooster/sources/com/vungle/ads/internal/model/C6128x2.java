package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;
import p000.QT0;

/* renamed from: com.vungle.ads.internal.model.x2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6128x2 {
    public static final C6123w2 Companion = new C6123w2();

    /* renamed from: a */
    public final Integer f42229a;

    /* renamed from: b */
    public final Long f42230b;

    public /* synthetic */ C6128x2(int i, Integer num, Long l) {
        if ((i & 1) == 0) {
            this.f42229a = null;
        } else {
            this.f42229a = num;
        }
        if ((i & 2) == 0) {
            this.f42230b = null;
        } else {
            this.f42230b = l;
        }
    }

    /* renamed from: a */
    public static final void m28057a(C6128x2 c6128x2, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6128x2, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6128x2.f42229a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C8916Ex0.f3867a, c6128x2.f42229a);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6128x2.f42230b == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 1, QT0.f12489a, c6128x2.f42230b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6128x2)) {
            return false;
        }
        C6128x2 c6128x2 = (C6128x2) obj;
        return AbstractC10379bz0.m10859k(this.f42229a, c6128x2.f42229a) && AbstractC10379bz0.m10859k(this.f42230b, c6128x2.f42230b);
    }

    public final int hashCode() {
        Integer num = this.f42229a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.f42230b;
        return hashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("Batch(maxEvents=");
        m17298a.append(this.f42229a);
        m17298a.append(", flushIntervalSeconds=");
        m17298a.append(this.f42230b);
        m17298a.append(')');
        return m17298a.toString();
    }
}
