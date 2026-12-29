package com.vungle.ads.internal.load;

import com.vungle.ads.APIFailedStatusCodeError;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.AdRetryError;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.network.C6170o;
import com.vungle.ads.internal.network.InterfaceC6144a;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.RunnableC6909J0;
import p000.AbstractC10379bz0;
import p000.RunnableC12808qs1;

/* renamed from: com.vungle.ads.internal.load.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5993k implements InterfaceC6144a {

    /* renamed from: a */
    public final /* synthetic */ C5994l f41927a;

    /* renamed from: b */
    public final /* synthetic */ C6124w3 f41928b;

    public C5993k(C5994l c5994l, C6124w3 c6124w3) {
        this.f41927a = c5994l;
        this.f41928b = c6124w3;
    }

    @Override // com.vungle.ads.internal.network.InterfaceC6144a
    /* renamed from: a */
    public final void mo27864a(C6170o c6170o) {
        C5994l c5994l = this.f41927a;
        ((C5934d) c5994l.f41903c).f41792b.execute(new RunnableC12808qs1(c5994l, this.f41928b, c6170o, 27));
    }

    /* renamed from: a */
    public static final void m27862a(C5994l c5994l, C6124w3 c6124w3, C6170o c6170o) {
        AbstractC10379bz0.m10865q(c5994l, "this$0");
        AbstractC10379bz0.m10865q(c6124w3, "$placement");
        if (c5994l.m27856h().m28093b(c6124w3.m28047b()) > 0) {
            c5994l.m27846a(new AdRetryError().setLogEntry$vungle_ads_release(c5994l.m27853e()).logError$vungle_ads_release());
            return;
        }
        if (c6170o != null && !c6170o.m28134c()) {
            c5994l.m27846a(new APIFailedStatusCodeError(c5994l.mo27861l() + " API: " + c6170o.m28133b()).setLogEntry$vungle_ads_release(c5994l.m27853e()).logError$vungle_ads_release());
            return;
        }
        C6071m0 c6071m0 = c6170o != null ? (C6071m0) c6170o.m28132a() : null;
        if ((c6071m0 != null ? c6071m0.m27950c() : null) == null) {
            c5994l.m27846a(new AdResponseEmptyError(c5994l.mo27861l() + " ad response is empty").setLogEntry$vungle_ads_release(c5994l.m27853e()).logError$vungle_ads_release());
            return;
        }
        c5994l.m27848a(c6071m0, new C6003m2(Sdk.SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_AD_LOAD));
    }

    @Override // com.vungle.ads.internal.network.InterfaceC6144a
    /* renamed from: a */
    public final void mo27865a(Throwable th) {
        C5994l c5994l = this.f41927a;
        ((C5934d) c5994l.f41903c).f41792b.execute(new RunnableC6909J0(13, c5994l, th));
    }

    /* renamed from: a */
    public static final void m27863a(C5994l c5994l, Throwable th) {
        AbstractC10379bz0.m10865q(c5994l, "this$0");
        c5994l.m27846a(C5994l.m27866a(c5994l, th).setLogEntry$vungle_ads_release(c5994l.m27853e()).logError$vungle_ads_release());
    }
}
