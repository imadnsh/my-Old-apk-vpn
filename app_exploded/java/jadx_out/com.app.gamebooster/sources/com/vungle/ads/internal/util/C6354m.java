package com.vungle.ads.internal.util;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.p022ui.InterfaceC6311m;
import com.vungle.ads.internal.protos.Sdk;

/* renamed from: com.vungle.ads.internal.util.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6354m implements InterfaceC6311m {

    /* renamed from: a */
    public final C6362u f42770a;

    /* renamed from: b */
    public final InterfaceC6311m f42771b;

    public C6354m(C6362u c6362u, InterfaceC6311m interfaceC6311m) {
        this.f42770a = c6362u;
        this.f42771b = interfaceC6311m;
    }

    @Override // com.vungle.ads.internal.p022ui.InterfaceC6311m
    /* renamed from: a */
    public final void mo28246a(boolean z) {
        C6362u c6362u = this.f42770a;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        Sdk.SDKMetric.SDKMetricType sDKMetricType = Sdk.SDKMetric.SDKMetricType.DEEPLINK_OPEN_ATTEMPTED;
        StringBuilder m17298a = AbstractC3251l.m17298a("result=");
        m17298a.append(z ? "opened" : "failed");
        analyticsClient.m27575c(sDKMetricType, 0L, c6362u, m17298a.toString());
        InterfaceC6311m interfaceC6311m = this.f42771b;
        if (interfaceC6311m != null) {
            interfaceC6311m.mo28246a(z);
        }
    }
}
