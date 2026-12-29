package com.adapty.p007ui.onboardings.actions;

import com.adapty.p007ui.onboardings.AdaptyOnboardingMetaParams;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;", "", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V", "getMeta", "()Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCloseAction;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingCustomAction;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AdaptyOnboardingAction {
    public static final int $stable = 0;
    private final AdaptyOnboardingMetaParams meta;

    public /* synthetic */ AdaptyOnboardingAction(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams, DefaultConstructorMarker defaultConstructorMarker) {
        this(adaptyOnboardingMetaParams);
    }

    public final AdaptyOnboardingMetaParams getMeta() {
        return this.meta;
    }

    private AdaptyOnboardingAction(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams) {
        this.meta = adaptyOnboardingMetaParams;
    }
}
