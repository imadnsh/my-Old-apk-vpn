package com.adapty.p007ui.onboardings.actions;

import com.adapty.p007ui.onboardings.AdaptyOnboardingMetaParams;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedAction;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;", "elementId", "", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "params", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;", "(Ljava/lang/String;Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;)V", "getElementId", "()Ljava/lang/String;", "getParams", "()Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyOnboardingStateUpdatedAction extends AdaptyOnboardingAction {
    public static final int $stable = 0;
    private final String elementId;
    private final AdaptyOnboardingStateUpdatedParams params;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyOnboardingStateUpdatedAction(String str, AdaptyOnboardingMetaParams adaptyOnboardingMetaParams, AdaptyOnboardingStateUpdatedParams adaptyOnboardingStateUpdatedParams) {
        super(adaptyOnboardingMetaParams, null);
        AbstractC10379bz0.m10865q(str, "elementId");
        AbstractC10379bz0.m10865q(adaptyOnboardingMetaParams, "meta");
        AbstractC10379bz0.m10865q(adaptyOnboardingStateUpdatedParams, "params");
        this.elementId = str;
        this.params = adaptyOnboardingStateUpdatedParams;
    }

    public final String getElementId() {
        return this.elementId;
    }

    public final AdaptyOnboardingStateUpdatedParams getParams() {
        return this.params;
    }

    public String toString() {
        return "AdaptyOnboardingStateUpdatedAction(elementId='" + this.elementId + "', meta=" + getMeta() + ", params=" + this.params + ")";
    }
}
