package com.adapty.p007ui.onboardings.actions;

import com.adapty.p007ui.onboardings.AdaptyOnboardingMetaParams;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingOpenPaywallAction;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;", "actionId", "", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "(Ljava/lang/String;Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V", "getActionId", "()Ljava/lang/String;", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyOnboardingOpenPaywallAction extends AdaptyOnboardingAction {
    public static final int $stable = 0;
    private final String actionId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyOnboardingOpenPaywallAction(String str, AdaptyOnboardingMetaParams adaptyOnboardingMetaParams) {
        super(adaptyOnboardingMetaParams, null);
        AbstractC10379bz0.m10865q(str, "actionId");
        AbstractC10379bz0.m10865q(adaptyOnboardingMetaParams, "meta");
        this.actionId = str;
    }

    public final String getActionId() {
        return this.actionId;
    }

    public String toString() {
        return "AdaptyOnboardingOpenPaywallAction(actionId='" + this.actionId + "', meta=" + getMeta() + ")";
    }
}
