package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C13488v12;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;
import p000.QT0;

/* renamed from: com.vungle.ads.internal.model.r1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6097r1 {
    public static final C6092q1 Companion = new C6092q1();

    /* renamed from: a */
    public final String f42165a;

    /* renamed from: b */
    public String f42166b;

    /* renamed from: c */
    public final Long f42167c;

    public /* synthetic */ C6097r1(int i, String str, String str2, Long l) {
        if ((i & 1) == 0) {
            this.f42165a = null;
        } else {
            this.f42165a = str;
        }
        if ((i & 2) == 0) {
            this.f42166b = null;
        } else {
            this.f42166b = str2;
        }
        if ((i & 4) == 0) {
            this.f42167c = null;
        } else {
            this.f42167c = l;
        }
    }

    /* renamed from: a */
    public static final void m28026a(C6097r1 c6097r1, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6097r1, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6097r1.f42165a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C13488v12.f58779a, c6097r1.f42165a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6097r1.f42166b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C13488v12.f58779a, c6097r1.f42166b);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6097r1.f42167c == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 2, QT0.f12489a, c6097r1.f42167c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6097r1)) {
            return false;
        }
        C6097r1 c6097r1 = (C6097r1) obj;
        return AbstractC10379bz0.m10859k(this.f42165a, c6097r1.f42165a) && AbstractC10379bz0.m10859k(this.f42166b, c6097r1.f42166b) && AbstractC10379bz0.m10859k(this.f42167c, c6097r1.f42167c);
    }

    public final int hashCode() {
        String str = this.f42165a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f42166b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f42167c;
        return hashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("RequestExt(configExtension=");
        m17298a.append(this.f42165a);
        m17298a.append(", signals=");
        m17298a.append(this.f42166b);
        m17298a.append(", configLastValidatedTimestamp=");
        m17298a.append(this.f42167c);
        m17298a.append(')');
        return m17298a.toString();
    }

    public C6097r1(String str, String str2, Long l) {
        this.f42165a = str;
        this.f42166b = str2;
        this.f42167c = l;
    }
}
