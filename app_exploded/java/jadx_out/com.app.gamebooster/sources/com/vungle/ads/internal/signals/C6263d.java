package com.vungle.ads.internal.signals;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.model.C6039f4;
import java.util.Collections;
import java.util.List;
import p000.AbstractC11188gw2;
import p000.AbstractC12586pY0;
import p000.AbstractC13190tB0;
import p000.C14084yj1;
import p000.EI0;
import p000.GF0;
import p000.IF1;
import p000.InterfaceC13254te0;
import p000.JF1;

/* renamed from: com.vungle.ads.internal.signals.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6263d extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ C6269j f42547a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6263d(C6269j c6269j) {
        super(0);
        this.f42547a = c6269j;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        AbstractC13190tB0 abstractC13190tB0;
        StringBuilder m17298a = AbstractC3251l.m17298a("unclosedad: ");
        abstractC13190tB0 = this.f42547a.f42554b;
        List m28337c = this.f42547a.m28348b().m28337c();
        C14084yj1 c14084yj1 = abstractC13190tB0.f57602b;
        GF0 gf0 = GF0.f4863c;
        GF0 m29876I = AbstractC11188gw2.m29876I(IF1.m3439d(C6039f4.class));
        JF1 jf1 = IF1.f6249a;
        m17298a.append(abstractC13190tB0.m34609c(AbstractC12586pY0.m33263F(c14084yj1, jf1.mo3778l(jf1.mo3768b(List.class), Collections.singletonList(m29876I), false)), m28337c));
        return m17298a.toString();
    }
}
