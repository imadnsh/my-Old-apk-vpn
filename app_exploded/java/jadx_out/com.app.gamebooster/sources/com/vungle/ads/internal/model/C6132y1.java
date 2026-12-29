package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.ironsource.C5126m4;
import p000.AbstractC10379bz0;
import p000.AbstractC9028Gz0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.y1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6132y1 {
    public static final C6052i1 Companion = new C6052i1();

    /* renamed from: a */
    public final C6089p3 f42235a;

    /* renamed from: b */
    public final C6091q0 f42236b;

    /* renamed from: c */
    public final C6127x1 f42237c;

    /* renamed from: d */
    public C6097r1 f42238d;

    /* renamed from: e */
    public C6112u1 f42239e;

    public /* synthetic */ C6132y1(int i, C6089p3 c6089p3, C6091q0 c6091q0, C6127x1 c6127x1, C6097r1 c6097r1, C6112u1 c6112u1) {
        if (1 != (i & 1)) {
            AbstractC9028Gz0.m2870a0(i, 1, C6116v0.f42208a.getDescriptor());
            throw null;
        }
        this.f42235a = c6089p3;
        if ((i & 2) == 0) {
            this.f42236b = null;
        } else {
            this.f42236b = c6091q0;
        }
        if ((i & 4) == 0) {
            this.f42237c = null;
        } else {
            this.f42237c = c6127x1;
        }
        if ((i & 8) == 0) {
            this.f42238d = null;
        } else {
            this.f42238d = c6097r1;
        }
        if ((i & 16) == 0) {
            this.f42239e = null;
        } else {
            this.f42239e = c6112u1;
        }
    }

    /* renamed from: a */
    public static final void m28059a(C6132y1 c6132y1, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6132y1, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(interfaceC7592lC, "output");
        AbstractC10379bz0.m10865q(c9009Gp1, "serialDesc");
        interfaceC7592lC.mo3512k(c9009Gp1, 0, C6064k3.f42072a, c6132y1.f42235a);
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6132y1.f42236b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C6081o0.f42108a, c6132y1.f42236b);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6132y1.f42237c != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 2, C6117v1.f42210a, c6132y1.f42237c);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6132y1.f42238d != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 3, C6087p1.f42134a, c6132y1.f42238d);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6132y1.f42239e == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 4, C6102s1.f42175a, c6132y1.f42239e);
    }

    /* renamed from: b */
    public final C6097r1 m28063b() {
        return this.f42238d;
    }

    /* renamed from: c */
    public final C6112u1 m28064c() {
        return this.f42239e;
    }

    /* renamed from: d */
    public final C6127x1 m28065d() {
        return this.f42237c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6132y1)) {
            return false;
        }
        C6132y1 c6132y1 = (C6132y1) obj;
        return AbstractC10379bz0.m10859k(this.f42235a, c6132y1.f42235a) && AbstractC10379bz0.m10859k(this.f42236b, c6132y1.f42236b) && AbstractC10379bz0.m10859k(this.f42237c, c6132y1.f42237c) && AbstractC10379bz0.m10859k(this.f42238d, c6132y1.f42238d) && AbstractC10379bz0.m10859k(this.f42239e, c6132y1.f42239e);
    }

    public final int hashCode() {
        int hashCode = this.f42235a.hashCode() * 31;
        C6091q0 c6091q0 = this.f42236b;
        int hashCode2 = (hashCode + (c6091q0 == null ? 0 : c6091q0.hashCode())) * 31;
        C6127x1 c6127x1 = this.f42237c;
        int hashCode3 = (hashCode2 + (c6127x1 == null ? 0 : c6127x1.hashCode())) * 31;
        C6097r1 c6097r1 = this.f42238d;
        int hashCode4 = (hashCode3 + (c6097r1 == null ? 0 : c6097r1.hashCode())) * 31;
        C6112u1 c6112u1 = this.f42239e;
        return hashCode4 + (c6112u1 != null ? c6112u1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("CommonRequestBody(device=");
        m17298a.append(this.f42235a);
        m17298a.append(", app=");
        m17298a.append(this.f42236b);
        m17298a.append(", user=");
        m17298a.append(this.f42237c);
        m17298a.append(", ext=");
        m17298a.append(this.f42238d);
        m17298a.append(", request=");
        m17298a.append(this.f42239e);
        m17298a.append(')');
        return m17298a.toString();
    }

    public C6132y1(C6089p3 c6089p3, C6091q0 c6091q0, C6127x1 c6127x1, C6097r1 c6097r1, C6112u1 c6112u1) {
        AbstractC10379bz0.m10865q(c6089p3, C5126m4.i.f35930J);
        this.f42235a = c6089p3;
        this.f42236b = c6091q0;
        this.f42237c = c6127x1;
        this.f42238d = c6097r1;
        this.f42239e = c6112u1;
    }

    /* renamed from: a */
    public final C6089p3 m28060a() {
        return this.f42235a;
    }

    /* renamed from: a */
    public final void m28061a(C6097r1 c6097r1) {
        this.f42238d = c6097r1;
    }

    /* renamed from: a */
    public final void m28062a(C6112u1 c6112u1) {
        this.f42239e = c6112u1;
    }

    public /* synthetic */ C6132y1(C6089p3 c6089p3, C6091q0 c6091q0, C6127x1 c6127x1) {
        this(c6089p3, c6091q0, c6127x1, null, null);
    }
}
