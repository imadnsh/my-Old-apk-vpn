package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.i3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6054i3 {
    public static final C6049h3 Companion = new C6049h3();

    /* renamed from: a */
    public final C6088p2 f42038a;

    /* renamed from: b */
    public final C6108t2 f42039b;

    public /* synthetic */ C6054i3(int i, C6088p2 c6088p2, C6108t2 c6108t2) {
        if ((i & 1) == 0) {
            this.f42038a = null;
        } else {
            this.f42038a = c6088p2;
        }
        if ((i & 2) == 0) {
            this.f42039b = null;
        } else {
            this.f42039b = c6108t2;
        }
    }

    /* renamed from: a */
    public static final void m27916a(C6054i3 c6054i3, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6054i3, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6054i3.f42038a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C6078n2.f42104a, c6054i3.f42038a);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6054i3.f42039b == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 1, C6093q2.f42158a, c6054i3.f42039b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6054i3)) {
            return false;
        }
        C6054i3 c6054i3 = (C6054i3) obj;
        return AbstractC10379bz0.m10859k(this.f42038a, c6054i3.f42038a) && AbstractC10379bz0.m10859k(this.f42039b, c6054i3.f42039b);
    }

    public final int hashCode() {
        C6088p2 c6088p2 = this.f42038a;
        int hashCode = (c6088p2 == null ? 0 : c6088p2.hashCode()) * 31;
        C6108t2 c6108t2 = this.f42039b;
        return hashCode + (c6108t2 != null ? c6108t2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("UserPrivacy(gdpr=");
        m17298a.append(this.f42038a);
        m17298a.append(", iab=");
        m17298a.append(this.f42039b);
        m17298a.append(')');
        return m17298a.toString();
    }
}
