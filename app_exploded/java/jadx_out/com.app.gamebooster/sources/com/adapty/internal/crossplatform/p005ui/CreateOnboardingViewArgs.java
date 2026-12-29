package com.adapty.internal.crossplatform.p005ui;

import com.adapty.models.AdaptyOnboarding;
import com.adapty.models.AdaptyWebPresentation;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;", "", "onboarding", "Lcom/adapty/models/AdaptyOnboarding;", "externalUrlsPresentation", "Lcom/adapty/models/AdaptyWebPresentation;", "(Lcom/adapty/models/AdaptyOnboarding;Lcom/adapty/models/AdaptyWebPresentation;)V", "getExternalUrlsPresentation", "()Lcom/adapty/models/AdaptyWebPresentation;", "getOnboarding", "()Lcom/adapty/models/AdaptyOnboarding;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CreateOnboardingViewArgs {
    private final AdaptyWebPresentation externalUrlsPresentation;
    private final AdaptyOnboarding onboarding;

    public CreateOnboardingViewArgs(AdaptyOnboarding adaptyOnboarding, AdaptyWebPresentation adaptyWebPresentation) {
        AbstractC10379bz0.m10865q(adaptyOnboarding, "onboarding");
        this.onboarding = adaptyOnboarding;
        this.externalUrlsPresentation = adaptyWebPresentation;
    }

    public final AdaptyWebPresentation getExternalUrlsPresentation() {
        return this.externalUrlsPresentation;
    }

    public final AdaptyOnboarding getOnboarding() {
        return this.onboarding;
    }
}
