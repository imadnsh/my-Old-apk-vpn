package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C8125sp;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.j0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6056j0 {
    public static final C6051i0 Companion = new C6051i0();

    /* renamed from: a */
    public final Boolean f42042a;

    /* renamed from: b */
    public final Boolean f42043b;

    /* renamed from: c */
    public final Integer f42044c;

    public /* synthetic */ C6056j0(int i, Boolean bool, Boolean bool2, Integer num) {
        if ((i & 1) == 0) {
            this.f42042a = null;
        } else {
            this.f42042a = bool;
        }
        if ((i & 2) == 0) {
            this.f42043b = null;
        } else {
            this.f42043b = bool2;
        }
        if ((i & 4) == 0) {
            this.f42044c = null;
        } else {
            this.f42044c = num;
        }
    }

    /* renamed from: a */
    public static final void m27917a(C6056j0 c6056j0, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6056j0, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6056j0.f42042a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C8125sp.f57232a, c6056j0.f42042a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6056j0.f42043b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C8125sp.f57232a, c6056j0.f42043b);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6056j0.f42044c == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 2, C8916Ex0.f3867a, c6056j0.f42044c);
    }

    /* renamed from: b */
    public final Boolean m27919b() {
        return this.f42043b;
    }

    /* renamed from: c */
    public final Integer m27920c() {
        return this.f42044c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6056j0)) {
            return false;
        }
        C6056j0 c6056j0 = (C6056j0) obj;
        return AbstractC10379bz0.m10859k(this.f42042a, c6056j0.f42042a) && AbstractC10379bz0.m10859k(this.f42043b, c6056j0.f42043b) && AbstractC10379bz0.m10859k(this.f42044c, c6056j0.f42044c);
    }

    public final int hashCode() {
        Boolean bool = this.f42042a;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f42043b;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.f42044c;
        return hashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("WebViewSettings(allowFileAccessFromFileUrls=");
        m17298a.append(this.f42042a);
        m17298a.append(", allowUniversalAccessFromFileUrls=");
        m17298a.append(this.f42043b);
        m17298a.append(", layerType=");
        m17298a.append(this.f42044c);
        m17298a.append(')');
        return m17298a.toString();
    }

    /* renamed from: a */
    public final Boolean m27918a() {
        return this.f42042a;
    }
}
