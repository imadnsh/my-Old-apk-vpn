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

/* renamed from: com.vungle.ads.internal.model.z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6135z {
    public static final C6130y Companion = new C6130y();

    /* renamed from: a */
    public final Map f42240a;

    /* renamed from: b */
    public final Map f42241b;

    public /* synthetic */ C6135z(int i, Map map, Map map2) {
        if ((i & 1) == 0) {
            this.f42240a = null;
        } else {
            this.f42240a = map;
        }
        if ((i & 2) == 0) {
            this.f42241b = null;
        } else {
            this.f42241b = map2;
        }
    }

    /* renamed from: a */
    public static final void m28066a(C6135z c6135z, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6135z, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6135z.f42240a != null) {
            C13488v12 c13488v12 = C13488v12.f58779a;
            interfaceC7592lC.mo3517q(c9009Gp1, 0, new C8726Bj0(c13488v12, c13488v12, 1), c6135z.f42240a);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6135z.f42241b == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 1, new C8726Bj0(C13488v12.f58779a, C6070m.f42081a, 1), c6135z.f42241b);
    }

    /* renamed from: b */
    public final Map m28068b() {
        return this.f42240a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6135z)) {
            return false;
        }
        C6135z c6135z = (C6135z) obj;
        return AbstractC10379bz0.m10859k(this.f42240a, c6135z.f42240a) && AbstractC10379bz0.m10859k(this.f42241b, c6135z.f42241b);
    }

    public final int hashCode() {
        Map map = this.f42240a;
        int hashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map map2 = this.f42241b;
        return hashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("TemplateSettings(normalReplacements=");
        m17298a.append(this.f42240a);
        m17298a.append(", cacheableReplacements=");
        m17298a.append(this.f42241b);
        m17298a.append(')');
        return m17298a.toString();
    }

    /* renamed from: a */
    public final Map m28067a() {
        return this.f42241b;
    }
}
