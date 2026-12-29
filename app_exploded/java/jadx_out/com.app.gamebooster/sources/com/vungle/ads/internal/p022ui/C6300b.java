package com.vungle.ads.internal.p022ui;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.presenter.C6235u;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6341b;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;

/* renamed from: com.vungle.ads.internal.ui.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6300b extends AbstractC6341b {

    /* renamed from: a */
    public final /* synthetic */ AbstractActivityC6310l f42629a;

    public C6300b(AbstractActivityC6310l abstractActivityC6310l) {
        this.f42629a = abstractActivityC6310l;
    }

    @Override // com.vungle.ads.internal.util.AbstractC6341b
    /* renamed from: a */
    public final void mo27629a() {
        C6235u c6235u = this.f42629a.f42644a;
        Long l = (c6235u == null || c6235u.f42450k) ? null : 1L;
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("AdActivity", "App is in background, status: " + l);
        if (l != null) {
            AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.AD_BACKGROUND_BEFORE_IMPRESSION, l.longValue(), this.f42629a.f42649f, null, 8);
        }
    }

    @Override // com.vungle.ads.internal.util.AbstractC6341b
    /* renamed from: b */
    public final void mo27630b() {
    }
}
