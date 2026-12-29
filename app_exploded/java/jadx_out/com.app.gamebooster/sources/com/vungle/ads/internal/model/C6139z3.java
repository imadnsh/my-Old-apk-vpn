package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C13488v12;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.z3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6139z3 {
    public static final C6134y3 Companion = new C6134y3();

    /* renamed from: a */
    public final String f42248a;

    /* renamed from: b */
    public final String f42249b;

    public /* synthetic */ C6139z3(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.f42248a = null;
        } else {
            this.f42248a = str;
        }
        if ((i & 2) == 0) {
            this.f42249b = null;
        } else {
            this.f42249b = str2;
        }
    }

    /* renamed from: a */
    public static final void m28069a(C6139z3 c6139z3, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6139z3, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6139z3.f42248a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C13488v12.f58779a, c6139z3.f42248a);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6139z3.f42249b == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 1, C13488v12.f58779a, c6139z3.f42249b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6139z3)) {
            return false;
        }
        C6139z3 c6139z3 = (C6139z3) obj;
        return AbstractC10379bz0.m10859k(this.f42248a, c6139z3.f42248a) && AbstractC10379bz0.m10859k(this.f42249b, c6139z3.f42249b);
    }

    public final int hashCode() {
        String str = this.f42248a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f42249b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("RtbRequest(sdkUserAgent=");
        m17298a.append(this.f42248a);
        m17298a.append(", mediationName=");
        return AbstractC5857c.m27631a(m17298a, this.f42249b, ')');
    }

    public C6139z3(String str) {
        this.f42248a = str;
        this.f42249b = "";
    }
}
