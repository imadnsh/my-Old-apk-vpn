package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.AbstractC9028Gz0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.y0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6131y0 {
    public static final C6126x0 Companion = new C6126x0();

    /* renamed from: a */
    public final int f42233a;

    /* renamed from: b */
    public final int f42234b;

    public C6131y0(int i, int i2) {
        this.f42233a = i;
        this.f42234b = i2;
    }

    /* renamed from: a */
    public static final void m28058a(C6131y0 c6131y0, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6131y0, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(interfaceC7592lC, "output");
        AbstractC10379bz0.m10865q(c9009Gp1, "serialDesc");
        interfaceC7592lC.mo3502B(0, c6131y0.f42233a, c9009Gp1);
        interfaceC7592lC.mo3502B(1, c6131y0.f42234b, c9009Gp1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6131y0)) {
            return false;
        }
        C6131y0 c6131y0 = (C6131y0) obj;
        return this.f42233a == c6131y0.f42233a && this.f42234b == c6131y0.f42234b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f42234b) + (Integer.hashCode(this.f42233a) * 31);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("AdSizeParam(width=");
        m17298a.append(this.f42233a);
        m17298a.append(", height=");
        return AbstractC8323vk.m35204o(m17298a, this.f42234b, ')');
    }

    public /* synthetic */ C6131y0(int i, int i2, int i3) {
        if (3 != (i & 3)) {
            AbstractC9028Gz0.m2870a0(i, 3, C6121w0.f42217a.getDescriptor());
            throw null;
        }
        this.f42233a = i2;
        this.f42234b = i3;
    }
}
