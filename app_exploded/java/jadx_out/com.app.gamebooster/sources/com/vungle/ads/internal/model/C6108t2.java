package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.t2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6108t2 {
    public static final C6098r2 Companion = new C6098r2();

    /* renamed from: a */
    public final Integer f42185a;

    public /* synthetic */ C6108t2(int i, Integer num) {
        if ((i & 1) == 0) {
            this.f42185a = null;
        } else {
            this.f42185a = num;
        }
    }

    /* renamed from: a */
    public static final void m28032a(C6108t2 c6108t2, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6108t2, C3378F1.f28376o);
        if (!AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) && c6108t2.f42185a == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 0, C8916Ex0.f3867a, c6108t2.f42185a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6108t2) && AbstractC10379bz0.m10859k(this.f42185a, ((C6108t2) obj).f42185a);
    }

    public final int hashCode() {
        Integer num = this.f42185a;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("IABSettings(tcfStatus=");
        m17298a.append(this.f42185a);
        m17298a.append(')');
        return m17298a.toString();
    }
}
