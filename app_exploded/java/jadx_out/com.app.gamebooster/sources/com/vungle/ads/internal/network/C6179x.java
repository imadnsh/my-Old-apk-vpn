package com.vungle.ads.internal.network;

import com.vungle.ads.UserAgentError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6143n2;
import com.vungle.ads.internal.platform.C6199c;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6362u;
import p000.InterfaceC0082BE;

/* renamed from: com.vungle.ads.internal.network.x */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6179x implements InterfaceC0082BE {

    /* renamed from: a */
    public final /* synthetic */ VungleApiClient f42337a;

    /* renamed from: b */
    public final /* synthetic */ C6143n2 f42338b;

    public C6179x(VungleApiClient vungleApiClient, C6143n2 c6143n2) {
        this.f42337a = vungleApiClient;
        this.f42338b = c6143n2;
    }

    @Override // p000.InterfaceC0082BE
    public final void accept(Object obj) {
        String str;
        String str2 = (String) obj;
        if ((str2 == null || str2.length() == 0) && ((str = this.f42337a.f42265i) == null || str.length() == 0)) {
            ((C6199c) this.f42337a.f42258b).getClass();
            str2 = System.getProperty("http.agent");
        }
        if (str2 == null || str2.length() == 0) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28588b("VungleApiClient", "All UA sources failed, logging USER_AGENT_ERROR");
            new UserAgentError().logErrorNoReturnValue$vungle_ads_release();
        } else {
            this.f42338b.mo28076d();
            AnalyticsClient.m27564a(AnalyticsClient.INSTANCE, this.f42338b, (C6362u) null, 6);
            this.f42337a.f42265i = str2;
        }
    }
}
