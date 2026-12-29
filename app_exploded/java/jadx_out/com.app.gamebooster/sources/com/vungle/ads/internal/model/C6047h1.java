package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.ironsource.C5216o9;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC9028Gz0;
import p000.C13488v12;
import p000.C9009Gp1;
import p000.GD0;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.h1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6047h1 {
    public static final C6042g1 Companion = new C6042g1();

    /* renamed from: a */
    public final double f41999a;

    /* renamed from: b */
    public final int f42000b;

    /* renamed from: c */
    public final boolean f42001c;

    /* renamed from: d */
    public final String f42002d;

    /* renamed from: e */
    public final String f42003e;

    /* renamed from: f */
    public final String f42004f;

    /* renamed from: g */
    public final String f42005g;

    public C6047h1(double d, int i, boolean z, String str, String str2, String str3, String str4) {
        AbstractC10379bz0.m10865q(str, "parentAuctionId");
        AbstractC10379bz0.m10865q(str2, C5216o9.f36920s);
        AbstractC10379bz0.m10865q(str3, "adUnitId");
        this.f41999a = d;
        this.f42000b = i;
        this.f42001c = z;
        this.f42002d = str;
        this.f42003e = str2;
        this.f42004f = str3;
        this.f42005g = str4;
    }

    /* renamed from: a */
    public static final void m27900a(C6047h1 c6047h1, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6047h1, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(interfaceC7592lC, "output");
        AbstractC10379bz0.m10865q(c9009Gp1, "serialDesc");
        interfaceC7592lC.mo3513l(c9009Gp1, 0, c6047h1.f41999a);
        interfaceC7592lC.mo3502B(1, c6047h1.f42000b, c9009Gp1);
        interfaceC7592lC.mo3511j(c9009Gp1, 2, c6047h1.f42001c);
        interfaceC7592lC.mo3516p(c9009Gp1, 3, c6047h1.f42002d);
        interfaceC7592lC.mo3516p(c9009Gp1, 4, c6047h1.f42003e);
        interfaceC7592lC.mo3516p(c9009Gp1, 5, c6047h1.f42004f);
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6047h1.f42005g == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 6, C13488v12.f58779a, c6047h1.f42005g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6047h1)) {
            return false;
        }
        C6047h1 c6047h1 = (C6047h1) obj;
        return Double.valueOf(this.f41999a).equals(Double.valueOf(c6047h1.f41999a)) && this.f42000b == c6047h1.f42000b && this.f42001c == c6047h1.f42001c && AbstractC10379bz0.m10859k(this.f42002d, c6047h1.f42002d) && AbstractC10379bz0.m10859k(this.f42003e, c6047h1.f42003e) && AbstractC10379bz0.m10859k(this.f42004f, c6047h1.f42004f) && AbstractC10379bz0.m10859k(this.f42005g, c6047h1.f42005g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int m2519a = GD0.m2519a(this.f42000b, Double.hashCode(this.f41999a) * 31, 31);
        boolean z = this.f42001c;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int m34585c = AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c((m2519a + i) * 31, 31, this.f42002d), 31, this.f42003e), 31, this.f42004f);
        String str = this.f42005g;
        return m34585c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("CSBParam(bidfloor=");
        m17298a.append(this.f41999a);
        m17298a.append(", phase=");
        m17298a.append(this.f42000b);
        m17298a.append(", isVXWinner=");
        m17298a.append(this.f42001c);
        m17298a.append(", parentAuctionId=");
        m17298a.append(this.f42002d);
        m17298a.append(", creativeId=");
        m17298a.append(this.f42003e);
        m17298a.append(", adUnitId=");
        m17298a.append(this.f42004f);
        m17298a.append(", ext=");
        return AbstractC5857c.m27631a(m17298a, this.f42005g, ')');
    }

    public /* synthetic */ C6047h1(int i, double d, int i2, boolean z, String str, String str2, String str3, String str4) {
        if (63 != (i & 63)) {
            AbstractC9028Gz0.m2870a0(i, 63, C6036f1.f41983a.getDescriptor());
            throw null;
        }
        this.f41999a = d;
        this.f42000b = i2;
        this.f42001c = z;
        this.f42002d = str;
        this.f42003e = str2;
        this.f42004f = str3;
        if ((i & 64) == 0) {
            this.f42005g = null;
        } else {
            this.f42005g = str4;
        }
    }
}
