package com.vungle.ads.internal.p022ui;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.model.C6039f4;
import com.vungle.ads.internal.p022ui.view.InterfaceC6326f;
import com.vungle.ads.internal.presenter.C6235u;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;

/* renamed from: com.vungle.ads.internal.ui.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6306h implements InterfaceC6326f {

    /* renamed from: a */
    public final /* synthetic */ AbstractActivityC6310l f42637a;

    /* renamed from: b */
    public final /* synthetic */ Lazy f42638b;

    public C6306h(AbstractActivityC6310l abstractActivityC6310l, Lazy lazy) {
        this.f42637a = abstractActivityC6310l;
        this.f42638b = lazy;
    }

    @Override // com.vungle.ads.internal.p022ui.view.InterfaceC6326f
    public final void close() {
        C6235u c6235u = this.f42637a.f42644a;
        Long l = (c6235u == null || c6235u.f42450k) ? null : 1L;
        if (l != null) {
            AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.AD_CLOSED_BEFORE_IMPRESSION, l.longValue(), this.f42637a.f42649f, null, 8);
        }
        C6039f4 c6039f4 = this.f42637a.f42645b;
        if (c6039f4 != null) {
            AbstractActivityC6310l.m28416a(this.f42638b).m28349b(c6039f4);
        }
        this.f42637a.finish();
    }
}
