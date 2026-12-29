package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC9028Gz0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.o1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6082o1 {
    public static final C6077n1 Companion = new C6077n1();

    /* renamed from: a */
    public final String f42110a;

    public /* synthetic */ C6082o1(int i, String str) {
        if (1 == (i & 1)) {
            this.f42110a = str;
        } else {
            AbstractC9028Gz0.m2870a0(i, 1, C6072m1.f42092a.getDescriptor());
            throw null;
        }
    }

    /* renamed from: a */
    public static final void m27982a(C6082o1 c6082o1, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6082o1, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(interfaceC7592lC, "output");
        AbstractC10379bz0.m10865q(c9009Gp1, "serialDesc");
        interfaceC7592lC.mo3516p(c9009Gp1, 0, c6082o1.f42110a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6082o1) && AbstractC10379bz0.m10859k(this.f42110a, ((C6082o1) obj).f42110a);
    }

    public final int hashCode() {
        return this.f42110a.hashCode();
    }

    public final String toString() {
        return AbstractC5857c.m27631a(AbstractC3251l.m17298a("IAB(tcf="), this.f42110a, ')');
    }

    public C6082o1(String str) {
        AbstractC10379bz0.m10865q(str, "tcf");
        this.f42110a = str;
    }
}
