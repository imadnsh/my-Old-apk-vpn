package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C13488v12;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.m2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6073m2 {
    public static final C6068l2 Companion = new C6068l2();

    /* renamed from: a */
    public final String f42094a;

    /* renamed from: b */
    public final String f42095b;

    /* renamed from: c */
    public final String f42096c;

    /* renamed from: d */
    public final String f42097d;

    /* renamed from: e */
    public final String f42098e;

    /* renamed from: f */
    public final String f42099f;

    public /* synthetic */ C6073m2(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        if ((i & 1) == 0) {
            this.f42094a = null;
        } else {
            this.f42094a = str;
        }
        if ((i & 2) == 0) {
            this.f42095b = null;
        } else {
            this.f42095b = str2;
        }
        if ((i & 4) == 0) {
            this.f42096c = null;
        } else {
            this.f42096c = str3;
        }
        if ((i & 8) == 0) {
            this.f42097d = null;
        } else {
            this.f42097d = str4;
        }
        if ((i & 16) == 0) {
            this.f42098e = null;
        } else {
            this.f42098e = str5;
        }
        if ((i & 32) == 0) {
            this.f42099f = null;
        } else {
            this.f42099f = str6;
        }
    }

    /* renamed from: a */
    public static final void m27974a(C6073m2 c6073m2, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6073m2, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6073m2.f42094a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C13488v12.f58779a, c6073m2.f42094a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6073m2.f42095b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C13488v12.f58779a, c6073m2.f42095b);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6073m2.f42096c != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 2, C13488v12.f58779a, c6073m2.f42096c);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6073m2.f42097d != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 3, C13488v12.f58779a, c6073m2.f42097d);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6073m2.f42098e != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 4, C13488v12.f58779a, c6073m2.f42098e);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6073m2.f42099f == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 5, C13488v12.f58779a, c6073m2.f42099f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6073m2)) {
            return false;
        }
        C6073m2 c6073m2 = (C6073m2) obj;
        return AbstractC10379bz0.m10859k(this.f42094a, c6073m2.f42094a) && AbstractC10379bz0.m10859k(this.f42095b, c6073m2.f42095b) && AbstractC10379bz0.m10859k(this.f42096c, c6073m2.f42096c) && AbstractC10379bz0.m10859k(this.f42097d, c6073m2.f42097d) && AbstractC10379bz0.m10859k(this.f42098e, c6073m2.f42098e) && AbstractC10379bz0.m10859k(this.f42099f, c6073m2.f42099f);
    }

    public final int hashCode() {
        String str = this.f42094a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f42095b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f42096c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f42097d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f42098e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f42099f;
        return hashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("Endpoints(adsEndpoint=");
        m17298a.append(this.f42094a);
        m17298a.append(", riEndpoint=");
        m17298a.append(this.f42095b);
        m17298a.append(", errorLogsEndpoint=");
        m17298a.append(this.f42096c);
        m17298a.append(", metricsEndpoint=");
        m17298a.append(this.f42097d);
        m17298a.append(", csbEndpoint=");
        m17298a.append(this.f42098e);
        m17298a.append(", ilrdEndpoint=");
        return AbstractC5857c.m27631a(m17298a, this.f42099f, ')');
    }
}
