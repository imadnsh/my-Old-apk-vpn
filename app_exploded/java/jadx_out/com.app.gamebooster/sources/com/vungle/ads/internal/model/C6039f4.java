package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC9028Gz0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.f4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6039f4 {
    public static final C6033e4 Companion = new C6033e4();

    /* renamed from: a */
    public final String f41989a;

    /* renamed from: b */
    public String f41990b;

    public /* synthetic */ C6039f4(int i, String str, String str2) {
        if (1 != (i & 1)) {
            AbstractC9028Gz0.m2870a0(i, 1, C6027d4.f41976a.getDescriptor());
            throw null;
        }
        this.f41989a = str;
        if ((i & 2) == 0) {
            this.f41990b = "";
        } else {
            this.f41990b = str2;
        }
    }

    /* renamed from: a */
    public static final void m27897a(C6039f4 c6039f4, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6039f4, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(interfaceC7592lC, "output");
        AbstractC10379bz0.m10865q(c9009Gp1, "serialDesc");
        interfaceC7592lC.mo3516p(c9009Gp1, 0, c6039f4.f41989a);
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && AbstractC10379bz0.m10859k(c6039f4.f41990b, "")) {
            return;
        }
        interfaceC7592lC.mo3516p(c9009Gp1, 1, c6039f4.f41990b);
    }

    public final boolean equals(Object obj) {
        if (obj != null && C6039f4.class.equals(obj.getClass())) {
            C6039f4 c6039f4 = (C6039f4) obj;
            if (AbstractC10379bz0.m10859k(this.f41989a, c6039f4.f41989a) && AbstractC10379bz0.m10859k(this.f41990b, c6039f4.f41990b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f41990b.hashCode() + (this.f41989a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("UnclosedAd(eventId=");
        m17298a.append(this.f41989a);
        m17298a.append(", sessionId=");
        return AbstractC5857c.m27631a(m17298a, this.f41990b, ')');
    }

    public C6039f4(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "eventId");
        AbstractC10379bz0.m10865q(str2, "sessionId");
        this.f41989a = str;
        this.f41990b = str2;
    }

    /* renamed from: a */
    public final void m27898a(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        this.f41990b = str;
    }

    public /* synthetic */ C6039f4(String str) {
        this(str, "");
    }
}
