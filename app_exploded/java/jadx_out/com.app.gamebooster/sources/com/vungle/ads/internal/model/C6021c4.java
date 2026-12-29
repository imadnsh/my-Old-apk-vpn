package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.ironsource.C5126m4;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.AbstractC9028Gz0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.c4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6021c4 {
    public static final C6015b4 Companion = new C6015b4();

    /* renamed from: a */
    public final C6089p3 f41964a;

    /* renamed from: b */
    public final C6127x1 f41965b;

    /* renamed from: c */
    public final C6097r1 f41966c;

    /* renamed from: d */
    public final C6139z3 f41967d;

    /* renamed from: e */
    public final int f41968e;

    public /* synthetic */ C6021c4(int i, C6089p3 c6089p3, C6127x1 c6127x1, C6097r1 c6097r1, C6139z3 c6139z3, int i2) {
        if (17 != (i & 17)) {
            AbstractC9028Gz0.m2870a0(i, 17, C6009a4.f41944a.getDescriptor());
            throw null;
        }
        this.f41964a = c6089p3;
        if ((i & 2) == 0) {
            this.f41965b = null;
        } else {
            this.f41965b = c6127x1;
        }
        if ((i & 4) == 0) {
            this.f41966c = null;
        } else {
            this.f41966c = c6097r1;
        }
        if ((i & 8) == 0) {
            this.f41967d = null;
        } else {
            this.f41967d = c6139z3;
        }
        this.f41968e = i2;
    }

    /* renamed from: a */
    public static final void m27891a(C6021c4 c6021c4, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6021c4, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(interfaceC7592lC, "output");
        AbstractC10379bz0.m10865q(c9009Gp1, "serialDesc");
        interfaceC7592lC.mo3512k(c9009Gp1, 0, C6064k3.f42072a, c6021c4.f41964a);
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6021c4.f41965b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C6117v1.f42210a, c6021c4.f41965b);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6021c4.f41966c != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 2, C6087p1.f42134a, c6021c4.f41966c);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6021c4.f41967d != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 3, C6129x3.f42231a, c6021c4.f41967d);
        }
        interfaceC7592lC.mo3502B(4, c6021c4.f41968e, c9009Gp1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6021c4)) {
            return false;
        }
        C6021c4 c6021c4 = (C6021c4) obj;
        return AbstractC10379bz0.m10859k(this.f41964a, c6021c4.f41964a) && AbstractC10379bz0.m10859k(this.f41965b, c6021c4.f41965b) && AbstractC10379bz0.m10859k(this.f41966c, c6021c4.f41966c) && AbstractC10379bz0.m10859k(this.f41967d, c6021c4.f41967d) && this.f41968e == c6021c4.f41968e;
    }

    public final int hashCode() {
        int hashCode = this.f41964a.hashCode() * 31;
        C6127x1 c6127x1 = this.f41965b;
        int hashCode2 = (hashCode + (c6127x1 == null ? 0 : c6127x1.hashCode())) * 31;
        C6097r1 c6097r1 = this.f41966c;
        int hashCode3 = (hashCode2 + (c6097r1 == null ? 0 : c6097r1.hashCode())) * 31;
        C6139z3 c6139z3 = this.f41967d;
        return Integer.hashCode(this.f41968e) + ((hashCode3 + (c6139z3 != null ? c6139z3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("RtbToken(device=");
        m17298a.append(this.f41964a);
        m17298a.append(", user=");
        m17298a.append(this.f41965b);
        m17298a.append(", ext=");
        m17298a.append(this.f41966c);
        m17298a.append(", request=");
        m17298a.append(this.f41967d);
        m17298a.append(", ordinalView=");
        return AbstractC8323vk.m35204o(m17298a, this.f41968e, ')');
    }

    public C6021c4(C6089p3 c6089p3, C6127x1 c6127x1, C6097r1 c6097r1, C6139z3 c6139z3, int i) {
        AbstractC10379bz0.m10865q(c6089p3, C5126m4.i.f35930J);
        this.f41964a = c6089p3;
        this.f41965b = c6127x1;
        this.f41966c = c6097r1;
        this.f41967d = c6139z3;
        this.f41968e = i;
    }
}
