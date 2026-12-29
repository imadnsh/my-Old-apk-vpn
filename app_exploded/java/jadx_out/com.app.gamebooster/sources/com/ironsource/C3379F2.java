package com.ironsource;

import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;

/* renamed from: com.ironsource.F2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3379F2 implements InterfaceC3397G2 {

    /* renamed from: a */
    private final String f28389a;

    /* renamed from: b */
    private final InterfaceC3749Zd f28390b;

    public C3379F2(String str, InterfaceC3749Zd interfaceC3749Zd) {
        AbstractC10379bz0.m10865q(str, "encryptedAuctionResponse");
        AbstractC10379bz0.m10865q(interfaceC3749Zd, "providerName");
        this.f28389a = str;
        this.f28390b = interfaceC3749Zd;
    }

    @Override // com.ironsource.InterfaceC3397G2
    /* renamed from: a */
    public Object mo18289a() {
        Object m34972o;
        String m17587c = C3292A5.m17585b().m17587c();
        AbstractC10379bz0.m10864p(m17587c, "getMediationKey(...)");
        try {
            m34972o = new C3459Ja(new C3650U4(this.f28389a, m17587c)).mo18708a();
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            return C3343D2.f28247h.m18016a((JSONObject) m34972o, this.f28390b.value());
        }
        C3327C4.m17884d().m17887a(m31478a);
        return m31478a instanceof IllegalArgumentException ? AbstractC13426uh0.m34972o(new C5272r8(C3472K5.f28828a.m18811d())) : AbstractC13426uh0.m34972o(new C5272r8(C3472K5.f28828a.m18816h()));
    }
}
