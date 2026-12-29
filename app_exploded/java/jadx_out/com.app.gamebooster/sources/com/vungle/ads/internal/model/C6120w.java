package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C13488v12;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.w */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6120w {
    public static final C6115v Companion = new C6115v();

    /* renamed from: a */
    public final String f42214a;

    /* renamed from: b */
    public final C6050i f42215b;

    /* renamed from: c */
    public final C6065l f42216c;

    public /* synthetic */ C6120w(int i, String str, C6050i c6050i, C6065l c6065l) {
        if ((i & 1) == 0) {
            this.f42214a = null;
        } else {
            this.f42214a = str;
        }
        if ((i & 2) == 0) {
            this.f42215b = null;
        } else {
            this.f42215b = c6050i;
        }
        if ((i & 4) == 0) {
            this.f42216c = null;
        } else {
            this.f42216c = c6065l;
        }
    }

    /* renamed from: a */
    public static final void m28044a(C6120w c6120w, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6120w, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6120w.f42214a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C13488v12.f58779a, c6120w.f42214a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6120w.f42215b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C6040g.f41991a, c6120w.f42215b);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6120w.f42216c == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 2, C6055j.f42040a, c6120w.f42216c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6120w)) {
            return false;
        }
        C6120w c6120w = (C6120w) obj;
        return AbstractC10379bz0.m10859k(this.f42214a, c6120w.f42214a) && AbstractC10379bz0.m10859k(this.f42215b, c6120w.f42215b) && AbstractC10379bz0.m10859k(this.f42216c, c6120w.f42216c);
    }

    public final int hashCode() {
        String str = this.f42214a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        C6050i c6050i = this.f42215b;
        int hashCode2 = (hashCode + (c6050i == null ? 0 : c6050i.hashCode())) * 31;
        C6065l c6065l = this.f42216c;
        return hashCode2 + (c6065l != null ? c6065l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("PlacementAdUnit(placementReferenceId=");
        m17298a.append(this.f42214a);
        m17298a.append(", adMarkup=");
        m17298a.append(this.f42215b);
        m17298a.append(", csb=");
        m17298a.append(this.f42216c);
        m17298a.append(')');
        return m17298a.toString();
    }
}
