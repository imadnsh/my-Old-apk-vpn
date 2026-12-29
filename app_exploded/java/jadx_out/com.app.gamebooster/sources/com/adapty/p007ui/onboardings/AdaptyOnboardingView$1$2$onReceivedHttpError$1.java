package com.adapty.p007ui.onboardings;

import android.webkit.WebResourceResponse;
import com.adapty.p007ui.onboardings.internal.util.UtilKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC8323vk;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyOnboardingView$1$2$onReceivedHttpError$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ WebResourceResponse $errorResponse;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyOnboardingView$1$2$onReceivedHttpError$1(WebResourceResponse webResourceResponse) {
        super(0);
        this.$errorResponse = webResourceResponse;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        return AbstractC8323vk.m35203n("UI v4.0.2 error: onReceivedHttpError: ", UtilKt.toLog(this.$errorResponse), ")");
    }
}
