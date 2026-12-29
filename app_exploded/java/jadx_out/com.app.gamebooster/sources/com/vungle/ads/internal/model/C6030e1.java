package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC9028Gz0;
import p000.C8125sp;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.e1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6030e1 {
    public static final C6024d1 Companion = new C6024d1();

    /* renamed from: a */
    public final Boolean f41980a;

    public /* synthetic */ C6030e1(int i, Boolean bool) {
        if (1 == (i & 1)) {
            this.f41980a = bool;
        } else {
            AbstractC9028Gz0.m2870a0(i, 1, C6018c1.f41958a.getDescriptor());
            throw null;
        }
    }

    /* renamed from: a */
    public static final void m27893a(C6030e1 c6030e1, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6030e1, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(interfaceC7592lC, "output");
        AbstractC10379bz0.m10865q(c9009Gp1, "serialDesc");
        interfaceC7592lC.mo3517q(c9009Gp1, 0, C8125sp.f57232a, c6030e1.f41980a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6030e1) && AbstractC10379bz0.m10859k(this.f41980a, ((C6030e1) obj).f41980a);
    }

    public final int hashCode() {
        Boolean bool = this.f41980a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("COPPA(isCoppa=");
        m17298a.append(this.f41980a);
        m17298a.append(')');
        return m17298a.toString();
    }

    public C6030e1(Boolean bool) {
        this.f41980a = bool;
    }
}
