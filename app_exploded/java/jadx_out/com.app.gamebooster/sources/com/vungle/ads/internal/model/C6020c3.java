package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C13488v12;
import p000.C8726Bj0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.c3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6020c3 {
    public static final C6133y2 Companion = new C6133y2();

    /* renamed from: a */
    public final Map f41962a;

    /* renamed from: b */
    public final C6128x2 f41963b;

    public /* synthetic */ C6020c3(int i, Map map, C6128x2 c6128x2) {
        if ((i & 1) == 0) {
            this.f41962a = null;
        } else {
            this.f41962a = map;
        }
        if ((i & 2) == 0) {
            this.f41963b = null;
        } else {
            this.f41963b = c6128x2;
        }
    }

    /* renamed from: a */
    public static final void m27889a(C6020c3 c6020c3, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6020c3, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6020c3.f41962a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, new C8726Bj0(C13488v12.f58779a, AbstractC10379bz0.m10824G(C6138z2.f42246a), 1), c6020c3.f41962a);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6020c3.f41963b == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 1, C6118v2.f42212a, c6020c3.f41963b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6020c3)) {
            return false;
        }
        C6020c3 c6020c3 = (C6020c3) obj;
        return AbstractC10379bz0.m10859k(this.f41962a, c6020c3.f41962a) && AbstractC10379bz0.m10859k(this.f41963b, c6020c3.f41963b);
    }

    public final int hashCode() {
        Map map = this.f41962a;
        int hashCode = (map == null ? 0 : map.hashCode()) * 31;
        C6128x2 c6128x2 = this.f41963b;
        return hashCode + (c6128x2 != null ? c6128x2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("IlrdSettings(sources=");
        m17298a.append(this.f41962a);
        m17298a.append(", batch=");
        m17298a.append(this.f41963b);
        m17298a.append(')');
        return m17298a.toString();
    }

    /* renamed from: a */
    public final Map m27890a() {
        return this.f41962a;
    }
}
