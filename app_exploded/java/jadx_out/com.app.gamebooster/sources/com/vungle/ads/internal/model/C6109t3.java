package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C13488v12;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.t3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6109t3 {
    public static final C6104s3 Companion = new C6104s3();

    /* renamed from: a */
    public final String f42186a;

    /* renamed from: b */
    public final String f42187b;

    /* renamed from: c */
    public final String f42188c;

    public /* synthetic */ C6109t3(int i, String str, String str2, String str3) {
        if ((i & 1) == 0) {
            this.f42186a = null;
        } else {
            this.f42186a = str;
        }
        if ((i & 2) == 0) {
            this.f42187b = null;
        } else {
            this.f42187b = str2;
        }
        if ((i & 4) == 0) {
            this.f42188c = null;
        } else {
            this.f42188c = str3;
        }
    }

    /* renamed from: a */
    public static final void m28033a(C6109t3 c6109t3, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6109t3, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6109t3.f42186a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C13488v12.f58779a, c6109t3.f42186a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6109t3.f42187b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C13488v12.f58779a, c6109t3.f42187b);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6109t3.f42188c == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 2, C13488v12.f58779a, c6109t3.f42188c);
    }

    /* renamed from: b */
    public final String m28035b() {
        return this.f42187b;
    }

    /* renamed from: c */
    public final String m28036c() {
        return this.f42188c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6109t3)) {
            return false;
        }
        C6109t3 c6109t3 = (C6109t3) obj;
        return AbstractC10379bz0.m10859k(this.f42186a, c6109t3.f42186a) && AbstractC10379bz0.m10859k(this.f42187b, c6109t3.f42187b) && AbstractC10379bz0.m10859k(this.f42188c, c6109t3.f42188c);
    }

    public final int hashCode() {
        String str = this.f42186a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f42187b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f42188c;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("OmSdkData(params=");
        m17298a.append(this.f42186a);
        m17298a.append(", vendorKey=");
        m17298a.append(this.f42187b);
        m17298a.append(", vendorURL=");
        return AbstractC5857c.m27631a(m17298a, this.f42188c, ')');
    }

    /* renamed from: a */
    public final String m28034a() {
        return this.f42186a;
    }
}
