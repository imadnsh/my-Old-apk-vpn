package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C13488v12;
import p000.C1372Uh;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.s */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6100s {
    public static final C6095r Companion = new C6095r();

    /* renamed from: a */
    public final String f42170a;

    /* renamed from: b */
    public final String f42171b;

    /* renamed from: c */
    public final List f42172c;

    /* renamed from: d */
    public final String f42173d;

    public /* synthetic */ C6100s(int i, String str, String str2, List list, String str3) {
        if ((i & 1) == 0) {
            this.f42170a = null;
        } else {
            this.f42170a = str;
        }
        if ((i & 2) == 0) {
            this.f42171b = null;
        } else {
            this.f42171b = str2;
        }
        if ((i & 4) == 0) {
            this.f42172c = null;
        } else {
            this.f42172c = list;
        }
        if ((i & 8) == 0) {
            this.f42173d = null;
        } else {
            this.f42173d = str3;
        }
    }

    /* renamed from: a */
    public static final void m28027a(C6100s c6100s, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6100s, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6100s.f42170a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C13488v12.f58779a, c6100s.f42170a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6100s.f42171b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C13488v12.f58779a, c6100s.f42171b);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6100s.f42172c != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 2, new C1372Uh(C13488v12.f58779a, 0), c6100s.f42172c);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6100s.f42173d == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 3, C13488v12.f58779a, c6100s.f42173d);
    }

    /* renamed from: b */
    public final String m28029b() {
        return this.f42171b;
    }

    /* renamed from: c */
    public final List m28030c() {
        return this.f42172c;
    }

    /* renamed from: d */
    public final String m28031d() {
        return this.f42170a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6100s)) {
            return false;
        }
        C6100s c6100s = (C6100s) obj;
        return AbstractC10379bz0.m10859k(this.f42170a, c6100s.f42170a) && AbstractC10379bz0.m10859k(this.f42171b, c6100s.f42171b) && AbstractC10379bz0.m10859k(this.f42172c, c6100s.f42172c) && AbstractC10379bz0.m10859k(this.f42173d, c6100s.f42173d);
    }

    public final int hashCode() {
        String str = this.f42170a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f42171b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.f42172c;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.f42173d;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("EmbeddedBrowserConfig(storeViewPattern=");
        m17298a.append(this.f42170a);
        m17298a.append(", iiUrl=");
        m17298a.append(this.f42171b);
        m17298a.append(", schemeWhitelist=");
        m17298a.append(this.f42172c);
        m17298a.append(", appStoreUrlPattern=");
        return AbstractC5857c.m27631a(m17298a, this.f42173d, ')');
    }

    /* renamed from: a */
    public final String m28028a() {
        return this.f42173d;
    }
}
