package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.fpd.FirstPartyData;
import com.vungle.ads.fpd.FirstPartyData$$serializer;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.x1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6127x1 {
    public static final C6122w1 Companion = new C6122w1();

    /* renamed from: a */
    public C6067l1 f42224a;

    /* renamed from: b */
    public C6012b1 f42225b;

    /* renamed from: c */
    public C6030e1 f42226c;

    /* renamed from: d */
    public FirstPartyData f42227d;

    /* renamed from: e */
    public C6082o1 f42228e;

    public /* synthetic */ C6127x1(int i, C6067l1 c6067l1, C6012b1 c6012b1, C6030e1 c6030e1, FirstPartyData firstPartyData, C6082o1 c6082o1) {
        if ((i & 1) == 0) {
            this.f42224a = null;
        } else {
            this.f42224a = c6067l1;
        }
        if ((i & 2) == 0) {
            this.f42225b = null;
        } else {
            this.f42225b = c6012b1;
        }
        if ((i & 4) == 0) {
            this.f42226c = null;
        } else {
            this.f42226c = c6030e1;
        }
        if ((i & 8) == 0) {
            this.f42227d = null;
        } else {
            this.f42227d = firstPartyData;
        }
        if ((i & 16) == 0) {
            this.f42228e = null;
        } else {
            this.f42228e = c6082o1;
        }
    }

    /* renamed from: a */
    public static final void m28056a(C6127x1 c6127x1, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6127x1, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6127x1.f42224a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C6057j1.f42045a, c6127x1.f42224a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6127x1.f42225b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C6136z0.f42242a, c6127x1.f42225b);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6127x1.f42226c != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 2, C6018c1.f41958a, c6127x1.f42226c);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6127x1.f42227d != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 3, FirstPartyData$$serializer.INSTANCE, c6127x1.f42227d);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6127x1.f42228e == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 4, C6072m1.f42092a, c6127x1.f42228e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6127x1)) {
            return false;
        }
        C6127x1 c6127x1 = (C6127x1) obj;
        return AbstractC10379bz0.m10859k(this.f42224a, c6127x1.f42224a) && AbstractC10379bz0.m10859k(this.f42225b, c6127x1.f42225b) && AbstractC10379bz0.m10859k(this.f42226c, c6127x1.f42226c) && AbstractC10379bz0.m10859k(this.f42227d, c6127x1.f42227d) && AbstractC10379bz0.m10859k(this.f42228e, c6127x1.f42228e);
    }

    public final int hashCode() {
        C6067l1 c6067l1 = this.f42224a;
        int hashCode = (c6067l1 == null ? 0 : c6067l1.hashCode()) * 31;
        C6012b1 c6012b1 = this.f42225b;
        int hashCode2 = (hashCode + (c6012b1 == null ? 0 : c6012b1.f41954a.hashCode())) * 31;
        C6030e1 c6030e1 = this.f42226c;
        int hashCode3 = (hashCode2 + (c6030e1 == null ? 0 : c6030e1.hashCode())) * 31;
        FirstPartyData firstPartyData = this.f42227d;
        int hashCode4 = (hashCode3 + (firstPartyData == null ? 0 : firstPartyData.hashCode())) * 31;
        C6082o1 c6082o1 = this.f42228e;
        return hashCode4 + (c6082o1 != null ? c6082o1.f42110a.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("User(gdpr=");
        m17298a.append(this.f42224a);
        m17298a.append(", ccpa=");
        m17298a.append(this.f42225b);
        m17298a.append(", coppa=");
        m17298a.append(this.f42226c);
        m17298a.append(", fpd=");
        m17298a.append(this.f42227d);
        m17298a.append(", iab=");
        m17298a.append(this.f42228e);
        m17298a.append(')');
        return m17298a.toString();
    }

    public C6127x1(C6067l1 c6067l1, C6012b1 c6012b1, C6030e1 c6030e1, FirstPartyData firstPartyData, C6082o1 c6082o1) {
        this.f42224a = c6067l1;
        this.f42225b = c6012b1;
        this.f42226c = c6030e1;
        this.f42227d = firstPartyData;
        this.f42228e = c6082o1;
    }
}
