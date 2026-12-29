package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C13488v12;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6080o {
    public static final C6075n Companion = new C6075n();

    /* renamed from: a */
    public final String f42106a;

    /* renamed from: b */
    public final String f42107b;

    public /* synthetic */ C6080o(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.f42106a = null;
        } else {
            this.f42106a = str;
        }
        if ((i & 2) == 0) {
            this.f42107b = null;
        } else {
            this.f42107b = str2;
        }
    }

    /* renamed from: a */
    public static final void m27979a(C6080o c6080o, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6080o, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6080o.f42106a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C13488v12.f58779a, c6080o.f42106a);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6080o.f42107b == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 1, C13488v12.f58779a, c6080o.f42107b);
    }

    /* renamed from: b */
    public final String m27981b() {
        return this.f42106a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6080o)) {
            return false;
        }
        C6080o c6080o = (C6080o) obj;
        return AbstractC10379bz0.m10859k(this.f42106a, c6080o.f42106a) && AbstractC10379bz0.m10859k(this.f42107b, c6080o.f42107b);
    }

    public final int hashCode() {
        String str = this.f42106a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f42107b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("CacheableReplacement(url=");
        m17298a.append(this.f42106a);
        m17298a.append(", extension=");
        return AbstractC5857c.m27631a(m17298a, this.f42107b, ')');
    }

    /* renamed from: a */
    public final String m27980a() {
        return this.f42107b;
    }
}
