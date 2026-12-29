package com.adapty.internal.crossplatform.p005ui;

import android.content.Context;
import com.adapty.p007ui.onboardings.AdaptyOnboardingView;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyUiOnboardingDialogFragment$onboardingView$2 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ AdaptyUiOnboardingDialogFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyUiOnboardingDialogFragment$onboardingView$2(AdaptyUiOnboardingDialogFragment adaptyUiOnboardingDialogFragment) {
        super(0);
        this.this$0 = adaptyUiOnboardingDialogFragment;
    }

    @Override // p000.InterfaceC13254te0
    public final AdaptyOnboardingView invoke() {
        Context requireContext = this.this$0.requireContext();
        AbstractC10379bz0.m10864p(requireContext, "requireContext()");
        return new AdaptyOnboardingView(requireContext, null, 0, 6, null);
    }
}
