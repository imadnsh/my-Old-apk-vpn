package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C13488v12;
import p000.C8125sp;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.p2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6088p2 {
    public static final C6083o2 Companion = new C6083o2();

    /* renamed from: a */
    public final Boolean f42136a;

    /* renamed from: b */
    public final String f42137b;

    /* renamed from: c */
    public final String f42138c;

    /* renamed from: d */
    public final String f42139d;

    /* renamed from: e */
    public final String f42140e;

    /* renamed from: f */
    public final String f42141f;

    public /* synthetic */ C6088p2(int i, Boolean bool, String str, String str2, String str3, String str4, String str5) {
        if ((i & 1) == 0) {
            this.f42136a = null;
        } else {
            this.f42136a = bool;
        }
        if ((i & 2) == 0) {
            this.f42137b = null;
        } else {
            this.f42137b = str;
        }
        if ((i & 4) == 0) {
            this.f42138c = null;
        } else {
            this.f42138c = str2;
        }
        if ((i & 8) == 0) {
            this.f42139d = null;
        } else {
            this.f42139d = str3;
        }
        if ((i & 16) == 0) {
            this.f42140e = null;
        } else {
            this.f42140e = str4;
        }
        if ((i & 32) == 0) {
            this.f42141f = null;
        } else {
            this.f42141f = str5;
        }
    }

    /* renamed from: a */
    public static final void m28010a(C6088p2 c6088p2, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6088p2, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6088p2.f42136a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C8125sp.f57232a, c6088p2.f42136a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6088p2.f42137b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C13488v12.f58779a, c6088p2.f42137b);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6088p2.f42138c != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 2, C13488v12.f58779a, c6088p2.f42138c);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6088p2.f42139d != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 3, C13488v12.f58779a, c6088p2.f42139d);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6088p2.f42140e != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 4, C13488v12.f58779a, c6088p2.f42140e);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6088p2.f42141f == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 5, C13488v12.f58779a, c6088p2.f42141f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6088p2)) {
            return false;
        }
        C6088p2 c6088p2 = (C6088p2) obj;
        return AbstractC10379bz0.m10859k(this.f42136a, c6088p2.f42136a) && AbstractC10379bz0.m10859k(this.f42137b, c6088p2.f42137b) && AbstractC10379bz0.m10859k(this.f42138c, c6088p2.f42138c) && AbstractC10379bz0.m10859k(this.f42139d, c6088p2.f42139d) && AbstractC10379bz0.m10859k(this.f42140e, c6088p2.f42140e) && AbstractC10379bz0.m10859k(this.f42141f, c6088p2.f42141f);
    }

    public final int hashCode() {
        Boolean bool = this.f42136a;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.f42137b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f42138c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f42139d;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f42140e;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f42141f;
        return hashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("GDPRSettings(isCountryDataProtected=");
        m17298a.append(this.f42136a);
        m17298a.append(", consentTitle=");
        m17298a.append(this.f42137b);
        m17298a.append(", consentMessage=");
        m17298a.append(this.f42138c);
        m17298a.append(", consentMessageVersion=");
        m17298a.append(this.f42139d);
        m17298a.append(", buttonAccept=");
        m17298a.append(this.f42140e);
        m17298a.append(", buttonDeny=");
        return AbstractC5857c.m27631a(m17298a, this.f42141f, ')');
    }
}
