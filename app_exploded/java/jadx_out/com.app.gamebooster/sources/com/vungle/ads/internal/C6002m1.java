package com.vungle.ads.internal;

import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.Map;

/* renamed from: com.vungle.ads.internal.m1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6002m1 implements InterfaceC5864c1 {

    /* renamed from: a */
    public final /* synthetic */ C6252r1 f41935a;

    public C6002m1(C6252r1 c6252r1) {
        this.f41935a = c6252r1;
    }

    @Override // com.vungle.ads.internal.InterfaceC5864c1
    public final void onImpression(View view) {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAdInternal", "ImpressionTracker checked the native ad view become visible.");
        C6252r1 c6252r1 = this.f41935a;
        c6252r1.getClass();
        C6252r1.m28294a(c6252r1, "checkpoint.0");
        c6252r1.m28296a(11, (Map) null);
        C6252r1 c6252r12 = this.f41935a;
        long j = c6252r12.f42508r.get() ? 3L : 2L;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
        c6003m2.f41936c = Long.valueOf(j);
        AnalyticsClient.m27563a(analyticsClient, c6003m2, c6252r12.f42624m, 4);
        AbstractC6363v.m28583a("NativeAdInternal", "Log metric AD_VISIBILITY: " + j);
    }

    @Override // com.vungle.ads.internal.InterfaceC5864c1
    public final void onViewInvisible(View view) {
        if (this.f41935a.f42508r.getAndSet(true)) {
            return;
        }
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAdInternal", "ImpressionTracker checked the native ad view invisible on play, log AD_VISIBILITY_INVISIBLE.");
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
        c6003m2.f41936c = 1L;
        AnalyticsClient.m27563a(analyticsClient, c6003m2, this.f41935a.f42624m, 4);
    }
}
