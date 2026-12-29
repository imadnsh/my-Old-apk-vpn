package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C13488v12;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.b3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6014b3 {
    public static final C6008a3 Companion = new C6008a3();

    /* renamed from: a */
    public final String f41955a;

    public /* synthetic */ C6014b3(int i, String str) {
        if ((i & 1) == 0) {
            this.f41955a = null;
        } else {
            this.f41955a = str;
        }
    }

    /* renamed from: a */
    public static final void m27886a(C6014b3 c6014b3, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6014b3, C3378F1.f28376o);
        if (!AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) && c6014b3.f41955a == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 0, C13488v12.f58779a, c6014b3.f41955a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6014b3) && AbstractC10379bz0.m10859k(this.f41955a, ((C6014b3) obj).f41955a);
    }

    public final int hashCode() {
        String str = this.f41955a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return AbstractC5857c.m27631a(AbstractC3251l.m17298a("IlrdSource(subscriberId="), this.f41955a, ')');
    }

    /* renamed from: a */
    public final String m27887a() {
        return this.f41955a;
    }
}
