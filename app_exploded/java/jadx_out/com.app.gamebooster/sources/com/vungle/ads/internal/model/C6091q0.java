package com.vungle.ads.internal.model;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC9028Gz0;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.model.q0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6091q0 {
    public static final C6086p0 Companion = new C6086p0();

    /* renamed from: a */
    public final String f42155a;

    /* renamed from: b */
    public final String f42156b;

    /* renamed from: c */
    public final String f42157c;

    public /* synthetic */ C6091q0(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            AbstractC9028Gz0.m2870a0(i, 7, C6081o0.f42108a.getDescriptor());
            throw null;
        }
        this.f42155a = str;
        this.f42156b = str2;
        this.f42157c = str3;
    }

    /* renamed from: a */
    public static final void m28023a(C6091q0 c6091q0, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6091q0, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(interfaceC7592lC, "output");
        AbstractC10379bz0.m10865q(c9009Gp1, "serialDesc");
        interfaceC7592lC.mo3516p(c9009Gp1, 0, c6091q0.f42155a);
        interfaceC7592lC.mo3516p(c9009Gp1, 1, c6091q0.f42156b);
        interfaceC7592lC.mo3516p(c9009Gp1, 2, c6091q0.f42157c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6091q0)) {
            return false;
        }
        C6091q0 c6091q0 = (C6091q0) obj;
        return AbstractC10379bz0.m10859k(this.f42155a, c6091q0.f42155a) && AbstractC10379bz0.m10859k(this.f42156b, c6091q0.f42156b) && AbstractC10379bz0.m10859k(this.f42157c, c6091q0.f42157c);
    }

    public final int hashCode() {
        return this.f42157c.hashCode() + AbstractC13186t92.m34585c(this.f42155a.hashCode() * 31, 31, this.f42156b);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("AppNode(bundle=");
        m17298a.append(this.f42155a);
        m17298a.append(", ver=");
        m17298a.append(this.f42156b);
        m17298a.append(", appId=");
        return AbstractC5857c.m27631a(m17298a, this.f42157c, ')');
    }

    public C6091q0(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "bundle");
        AbstractC10379bz0.m10865q(str2, "ver");
        AbstractC10379bz0.m10865q(str3, RemoteConfigConstants.RequestFieldKey.APP_ID);
        this.f42155a = str;
        this.f42156b = str2;
        this.f42157c = str3;
    }
}
