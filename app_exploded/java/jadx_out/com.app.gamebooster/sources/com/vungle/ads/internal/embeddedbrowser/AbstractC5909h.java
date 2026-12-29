package com.vungle.ads.internal.embeddedbrowser;

import android.content.Context;
import com.ironsource.C5242pg;
import com.vungle.ads.internal.p022ui.InterfaceC6311m;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6355n;
import com.vungle.ads.internal.util.C6362u;
import p000.AbstractC10379bz0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC5909h {
    /* renamed from: a */
    public static void m27729a(Context context, String str, String str2, AbstractC5902d0 abstractC5902d0, EnumC5906f0 enumC5906f0, C6362u c6362u, InterfaceC6311m interfaceC6311m, C5919o c5919o, Object obj, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(abstractC5902d0, "resolution");
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        AbstractC10379bz0.m10865q(c5919o, "coordinator");
        AbstractC10379bz0.m10865q(obj, "owner");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "onAdClick");
        AbstractC10379bz0.m10865q(interfaceC13254te02, C5242pg.f37036k);
        if ((abstractC5902d0 instanceof C5896a0) && c5919o.m27753c()) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("EmbeddedBrowserClickFlow", "browser already active, click consumed");
            return;
        }
        if (str2 != null && C6355n.m28537a(str2, null, context, c6362u, interfaceC6311m, true)) {
            interfaceC13254te0.invoke();
            interfaceC13254te02.invoke();
            return;
        }
        C5928x m27719a = AbstractC5908g0.m27719a(abstractC5902d0, enumC5906f0, c6362u);
        boolean z2 = false;
        if (m27719a != null && AbstractC5905f.m27712a(context, str, m27719a)) {
            AbstractC5908g0.m27723a(enumC5906f0, c6362u, EnumC5903e.CLICK_URL, EnumC5907g.ADVERTISER, false);
            interfaceC13254te0.invoke();
            interfaceC13254te02.invoke();
            return;
        }
        if (m27719a != null && c5919o.m27751a(context, m27719a, enumC5906f0, c6362u, obj, str, interfaceC13254te02)) {
            z2 = true;
        }
        interfaceC13254te0.invoke();
        if (!z2 && C6355n.m28538a(null, str, context, c6362u, null, true, 16)) {
            interfaceC13254te02.invoke();
        }
    }
}
