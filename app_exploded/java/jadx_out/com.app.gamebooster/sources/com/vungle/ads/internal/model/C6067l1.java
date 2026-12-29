package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC9028Gz0;
import p000.AbstractC9327Mm1;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.l1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6067l1 {
    public static final C6062k1 Companion = new C6062k1();

    /* renamed from: a */
    public final String f42077a;

    /* renamed from: b */
    public final String f42078b;

    /* renamed from: c */
    public final long f42079c;

    /* renamed from: d */
    public final String f42080d;

    public /* synthetic */ C6067l1(int i, String str, String str2, long j, String str3) {
        if (15 != (i & 15)) {
            AbstractC9028Gz0.m2870a0(i, 15, C6057j1.f42045a.getDescriptor());
            throw null;
        }
        this.f42077a = str;
        this.f42078b = str2;
        this.f42079c = j;
        this.f42080d = str3;
    }

    /* renamed from: a */
    public static final void m27931a(C6067l1 c6067l1, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6067l1, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(interfaceC7592lC, "output");
        AbstractC10379bz0.m10865q(c9009Gp1, "serialDesc");
        interfaceC7592lC.mo3516p(c9009Gp1, 0, c6067l1.f42077a);
        interfaceC7592lC.mo3516p(c9009Gp1, 1, c6067l1.f42078b);
        interfaceC7592lC.mo3510g(c9009Gp1, 2, c6067l1.f42079c);
        interfaceC7592lC.mo3516p(c9009Gp1, 3, c6067l1.f42080d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6067l1)) {
            return false;
        }
        C6067l1 c6067l1 = (C6067l1) obj;
        return AbstractC10379bz0.m10859k(this.f42077a, c6067l1.f42077a) && AbstractC10379bz0.m10859k(this.f42078b, c6067l1.f42078b) && this.f42079c == c6067l1.f42079c && AbstractC10379bz0.m10859k(this.f42080d, c6067l1.f42080d);
    }

    public final int hashCode() {
        return this.f42080d.hashCode() + AbstractC9327Mm1.m4799f(AbstractC13186t92.m34585c(this.f42077a.hashCode() * 31, 31, this.f42078b), 31, this.f42079c);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("GDPR(consentStatus=");
        m17298a.append(this.f42077a);
        m17298a.append(", consentSource=");
        m17298a.append(this.f42078b);
        m17298a.append(", consentTimestamp=");
        m17298a.append(this.f42079c);
        m17298a.append(", consentMessageVersion=");
        return AbstractC5857c.m27631a(m17298a, this.f42080d, ')');
    }

    public C6067l1(long j, String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "consentStatus");
        AbstractC10379bz0.m10865q(str2, "consentSource");
        AbstractC10379bz0.m10865q(str3, "consentMessageVersion");
        this.f42077a = str;
        this.f42078b = str2;
        this.f42079c = j;
        this.f42080d = str3;
    }
}
