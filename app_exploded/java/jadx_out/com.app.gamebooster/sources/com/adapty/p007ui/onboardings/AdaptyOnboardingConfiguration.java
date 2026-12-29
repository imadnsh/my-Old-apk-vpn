package com.adapty.p007ui.onboardings;

import com.adapty.models.AdaptyOnboarding;
import com.adapty.models.AdaptyWebPresentation;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;", "", "onboarding", "Lcom/adapty/models/AdaptyOnboarding;", "externalUrlsPresentation", "Lcom/adapty/models/AdaptyWebPresentation;", "(Lcom/adapty/models/AdaptyOnboarding;Lcom/adapty/models/AdaptyWebPresentation;)V", "getExternalUrlsPresentation$adapty_ui_release", "()Lcom/adapty/models/AdaptyWebPresentation;", "isTrackingPurchases", "", "isTrackingPurchases$adapty_ui_release", "()Z", "getOnboarding$adapty_ui_release", "()Lcom/adapty/models/AdaptyOnboarding;", "requestedLocale", "", "getRequestedLocale$adapty_ui_release", "()Ljava/lang/String;", "url", "getUrl$adapty_ui_release", "variationId", "getVariationId$adapty_ui_release", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyOnboardingConfiguration {
    public static final int $stable = 8;
    private final AdaptyWebPresentation externalUrlsPresentation;
    private final AdaptyOnboarding onboarding;

    public AdaptyOnboardingConfiguration(AdaptyOnboarding adaptyOnboarding, AdaptyWebPresentation adaptyWebPresentation) {
        AbstractC10379bz0.m10865q(adaptyOnboarding, "onboarding");
        AbstractC10379bz0.m10865q(adaptyWebPresentation, "externalUrlsPresentation");
        this.onboarding = adaptyOnboarding;
        this.externalUrlsPresentation = adaptyWebPresentation;
    }

    /* renamed from: getExternalUrlsPresentation$adapty_ui_release, reason: from getter */
    public final /* synthetic */ AdaptyWebPresentation getExternalUrlsPresentation() {
        return this.externalUrlsPresentation;
    }

    /* renamed from: getOnboarding$adapty_ui_release, reason: from getter */
    public final /* synthetic */ AdaptyOnboarding getOnboarding() {
        return this.onboarding;
    }

    public final /* synthetic */ String getRequestedLocale$adapty_ui_release() {
        return this.onboarding.getRequestedLocale();
    }

    public final /* synthetic */ String getUrl$adapty_ui_release() {
        return this.onboarding.getViewConfig().getUrl();
    }

    public final /* synthetic */ String getVariationId$adapty_ui_release() {
        return this.onboarding.getVariationId();
    }

    public final /* synthetic */ boolean isTrackingPurchases$adapty_ui_release() {
        return this.onboarding.getPlacement().getIsTrackingPurchases();
    }
}
