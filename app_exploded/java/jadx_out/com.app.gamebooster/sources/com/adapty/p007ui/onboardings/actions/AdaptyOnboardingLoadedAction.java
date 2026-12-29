package com.adapty.p007ui.onboardings.actions;

import com.adapty.p007ui.onboardings.AdaptyOnboardingMetaParams;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyOnboardingLoadedAction extends AdaptyOnboardingAction {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyOnboardingLoadedAction(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams) {
        super(adaptyOnboardingMetaParams, null);
        AbstractC10379bz0.m10865q(adaptyOnboardingMetaParams, "meta");
    }

    public String toString() {
        return "AdaptyOnboardingLoadedAction(meta=" + getMeta() + ")";
    }
}
