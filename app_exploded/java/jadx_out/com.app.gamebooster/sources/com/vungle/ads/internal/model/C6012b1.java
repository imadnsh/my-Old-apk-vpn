package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC9028Gz0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.b1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6012b1 {
    public static final C6006a1 Companion = new C6006a1();

    /* renamed from: a */
    public final String f41954a;

    public /* synthetic */ C6012b1(int i, String str) {
        if (1 == (i & 1)) {
            this.f41954a = str;
        } else {
            AbstractC9028Gz0.m2870a0(i, 1, C6136z0.f42242a.getDescriptor());
            throw null;
        }
    }

    /* renamed from: a */
    public static final void m27885a(C6012b1 c6012b1, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6012b1, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(interfaceC7592lC, "output");
        AbstractC10379bz0.m10865q(c9009Gp1, "serialDesc");
        interfaceC7592lC.mo3516p(c9009Gp1, 0, c6012b1.f41954a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6012b1) && AbstractC10379bz0.m10859k(this.f41954a, ((C6012b1) obj).f41954a);
    }

    public final int hashCode() {
        return this.f41954a.hashCode();
    }

    public final String toString() {
        return AbstractC5857c.m27631a(AbstractC3251l.m17298a("CCPA(status="), this.f41954a, ')');
    }

    public C6012b1(String str) {
        AbstractC10379bz0.m10865q(str, "status");
        this.f41954a = str;
    }
}
