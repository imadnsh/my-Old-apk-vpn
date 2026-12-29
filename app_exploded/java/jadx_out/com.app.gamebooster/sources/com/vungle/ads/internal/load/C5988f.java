package com.vungle.ads.internal.load;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;

/* renamed from: com.vungle.ads.internal.load.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5988f {

    /* renamed from: a */
    public final /* synthetic */ AbstractC5991i f41896a;

    /* renamed from: b */
    public final /* synthetic */ C6071m0 f41897b;

    public C5988f(AbstractC5991i abstractC5991i, C6071m0 c6071m0) {
        this.f41896a = abstractC5991i;
        this.f41897b = c6071m0;
    }

    /* renamed from: a */
    public final void m27831a() {
        this.f41896a.f41925y.mo28076d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AbstractC5991i abstractC5991i = this.f41896a;
        AnalyticsClient.m27564a(analyticsClient, abstractC5991i.f41925y, abstractC5991i.f41926z, 4);
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28588b("BaseAdLoader", "fail to load ad");
        this.f41896a.mo27857i();
        InterfaceC5983a interfaceC5983a = this.f41896a.f41911k;
        if (interfaceC5983a != null) {
            interfaceC5983a.onSuccess(this.f41897b);
        }
    }

    /* renamed from: b */
    public final void m27832b() {
        this.f41896a.f41925y.mo28076d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AbstractC5991i abstractC5991i = this.f41896a;
        AnalyticsClient.m27564a(analyticsClient, abstractC5991i.f41925y, abstractC5991i.f41926z, 4);
        this.f41896a.mo27857i();
        InterfaceC5983a interfaceC5983a = this.f41896a.f41911k;
        if (interfaceC5983a != null) {
            interfaceC5983a.onSuccess(this.f41897b);
        }
    }
}
