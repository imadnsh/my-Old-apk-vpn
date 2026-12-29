package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;
import p000.QT0;

/* renamed from: com.vungle.ads.internal.model.j2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6058j2 {
    public static final C6053i2 Companion = new C6053i2();

    /* renamed from: a */
    public final Long f42047a;

    public /* synthetic */ C6058j2(int i, Long l) {
        if ((i & 1) == 0) {
            this.f42047a = null;
        } else {
            this.f42047a = l;
        }
    }

    /* renamed from: a */
    public static final void m27921a(C6058j2 c6058j2, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6058j2, C3378F1.f28376o);
        if (!AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) && c6058j2.f42047a == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 0, QT0.f12489a, c6058j2.f42047a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6058j2) && AbstractC10379bz0.m10859k(this.f42047a, ((C6058j2) obj).f42047a);
    }

    public final int hashCode() {
        Long l = this.f42047a;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("ConfigSettings(refreshTime=");
        m17298a.append(this.f42047a);
        m17298a.append(')');
        return m17298a.toString();
    }

    /* renamed from: a */
    public final Long m27922a() {
        return this.f42047a;
    }
}
