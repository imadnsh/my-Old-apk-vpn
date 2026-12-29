package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC9028Gz0;
import p000.C13488v12;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.w3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6124w3 {
    public static final C6119v3 Companion = new C6119v3();

    /* renamed from: a */
    public final String f42219a;

    /* renamed from: b */
    public final boolean f42220b;

    /* renamed from: c */
    public final String f42221c;

    public /* synthetic */ C6124w3(int i, String str, boolean z, String str2) {
        if (1 != (i & 1)) {
            AbstractC9028Gz0.m2870a0(i, 1, C6114u3.f42206a.getDescriptor());
            throw null;
        }
        this.f42219a = str;
        if ((i & 2) == 0) {
            this.f42220b = false;
        } else {
            this.f42220b = z;
        }
        if ((i & 4) == 0) {
            this.f42221c = null;
        } else {
            this.f42221c = str2;
        }
    }

    /* renamed from: a */
    public static final void m28045a(C6124w3 c6124w3, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6124w3, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(interfaceC7592lC, "output");
        AbstractC10379bz0.m10865q(c9009Gp1, "serialDesc");
        interfaceC7592lC.mo3516p(c9009Gp1, 0, c6124w3.f42219a);
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6124w3.f42220b) {
            interfaceC7592lC.mo3511j(c9009Gp1, 1, c6124w3.f42220b);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6124w3.f42221c == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 2, C13488v12.f58779a, c6124w3.f42221c);
    }

    /* renamed from: b */
    public final String m28047b() {
        return this.f42219a;
    }

    /* renamed from: c */
    public final String m28048c() {
        return this.f42221c;
    }

    /* renamed from: d */
    public final boolean m28049d() {
        return AbstractC10379bz0.m10859k(this.f42221c, "appopen");
    }

    /* renamed from: e */
    public final boolean m28050e() {
        return AbstractC10379bz0.m10859k(this.f42221c, "banner");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6124w3)) {
            return false;
        }
        C6124w3 c6124w3 = (C6124w3) obj;
        return AbstractC10379bz0.m10859k(this.f42219a, c6124w3.f42219a) && this.f42220b == c6124w3.f42220b && AbstractC10379bz0.m10859k(this.f42221c, c6124w3.f42221c);
    }

    /* renamed from: f */
    public final boolean m28051f() {
        return AbstractC10379bz0.m10859k(this.f42221c, "in_line");
    }

    /* renamed from: g */
    public final boolean m28052g() {
        return AbstractC10379bz0.m10859k(this.f42221c, "interstitial");
    }

    /* renamed from: h */
    public final boolean m28053h() {
        return AbstractC10379bz0.m10859k(this.f42221c, "mrec");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = this.f42219a.hashCode() * 31;
        boolean z = this.f42220b;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        String str = this.f42221c;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    /* renamed from: i */
    public final boolean m28054i() {
        return AbstractC10379bz0.m10859k(this.f42221c, "native");
    }

    /* renamed from: j */
    public final boolean m28055j() {
        return AbstractC10379bz0.m10859k(this.f42221c, "rewarded");
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("Placement(referenceId=");
        m17298a.append(this.f42219a);
        m17298a.append(", headerBidding=");
        m17298a.append(this.f42220b);
        m17298a.append(", type=");
        return AbstractC5857c.m27631a(m17298a, this.f42221c, ')');
    }

    public C6124w3(String str, String str2, boolean z) {
        AbstractC10379bz0.m10865q(str, "referenceId");
        this.f42219a = str;
        this.f42220b = z;
        this.f42221c = str2;
    }

    /* renamed from: a */
    public final boolean m28046a() {
        return this.f42220b;
    }

    public /* synthetic */ C6124w3(String str) {
        this(str, null, false);
    }
}
