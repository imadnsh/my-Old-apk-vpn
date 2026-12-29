package com.vungle.ads.internal;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.presenter.InterfaceC6213e0;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.x0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6377x0 {

    /* renamed from: a */
    public final C6071m0 f42802a;

    /* renamed from: b */
    public final C6124w3 f42803b;

    /* renamed from: c */
    public final InterfaceC6213e0 f42804c;

    public C6377x0(C6071m0 c6071m0, C6124w3 c6124w3, InterfaceC6213e0 interfaceC6213e0) {
        AbstractC10379bz0.m10865q(c6071m0, "adPayload");
        AbstractC10379bz0.m10865q(c6124w3, "placement");
        this.f42802a = c6071m0;
        this.f42803b = c6124w3;
        this.f42804c = interfaceC6213e0;
    }

    /* renamed from: a */
    public final C6071m0 m28597a() {
        return this.f42802a;
    }

    /* renamed from: b */
    public final C6124w3 m28598b() {
        return this.f42803b;
    }

    /* renamed from: c */
    public final InterfaceC6213e0 m28599c() {
        return this.f42804c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6377x0)) {
            return false;
        }
        C6377x0 c6377x0 = (C6377x0) obj;
        return AbstractC10379bz0.m10859k(this.f42802a, c6377x0.f42802a) && AbstractC10379bz0.m10859k(this.f42803b, c6377x0.f42803b) && AbstractC10379bz0.m10859k(this.f42804c, c6377x0.f42804c);
    }

    public final int hashCode() {
        int hashCode = (this.f42803b.hashCode() + (this.f42802a.hashCode() * 31)) * 31;
        InterfaceC6213e0 interfaceC6213e0 = this.f42804c;
        return hashCode + (interfaceC6213e0 == null ? 0 : interfaceC6213e0.hashCode());
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("PendingData(adPayload=");
        m17298a.append(this.f42802a);
        m17298a.append(", placement=");
        m17298a.append(this.f42803b);
        m17298a.append(", presenterDelegate=");
        m17298a.append(this.f42804c);
        m17298a.append(')');
        return m17298a.toString();
    }
}
