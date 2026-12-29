package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.BidTokenCallback;
import com.vungle.ads.SdkVersionTooLow;
import com.vungle.ads.VungleAds;
import com.vungle.ads.internal.bidding.C5858d;
import com.vungle.ads.internal.bidding.C5861g;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6342b0;
import com.vungle.ads.internal.util.C6362u;
import kotlin.Lazy;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.OM0;
import p000.RunnableC11336hr2;

/* renamed from: com.vungle.ads.internal.a3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5850a3 {
    /* renamed from: a */
    public static void m27627a(Context context, BidTokenCallback bidTokenCallback) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(bidTokenCallback, "callback");
        if (AbstractC6342b0.m28504a()) {
            new SdkVersionTooLow("RTB: SDK is supported only for API versions 25 and above.").logErrorNoReturnValue$vungle_ads_release();
            bidTokenCallback.onBidTokenError("RTB: SDK is supported only for API versions 25 and above.");
            return;
        }
        if (!VungleAds.INSTANCE.isInitialized()) {
            PrivacyManager privacyManager = PrivacyManager.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            AbstractC10379bz0.m10864p(applicationContext, "context.applicationContext");
            privacyManager.m28290a(applicationContext);
        }
        OM0 om0 = OM0.f10861a;
        ((C5934d) AbstractC13019s81.m34079V(om0, new C6387z2(context)).getValue()).m27771a().execute(new RunnableC11336hr2(13, bidTokenCallback, AbstractC13019s81.m34079V(om0, new C6383y2(context))));
    }

    /* renamed from: a */
    public static final void m27628a(BidTokenCallback bidTokenCallback, Lazy lazy) {
        AbstractC10379bz0.m10865q(bidTokenCallback, "$callback");
        AbstractC10379bz0.m10865q(lazy, "$bidTokenEncoder$delegate");
        C6143n2 c6143n2 = new C6143n2(Sdk.SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS);
        c6143n2.mo28077e();
        C5858d m27635b = ((C5861g) lazy.getValue()).m27635b();
        c6143n2.mo28076d();
        if (m27635b.m27632a().length() > 0) {
            bidTokenCallback.onBidTokenCollected(m27635b.m27632a());
        } else {
            c6143n2.m27800a(Sdk.SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS);
            c6143n2.m27801a(m27635b.m27633b());
            bidTokenCallback.onBidTokenError(m27635b.m27633b());
        }
        AnalyticsClient.m27564a(AnalyticsClient.INSTANCE, c6143n2, (C6362u) null, 6);
    }
}
