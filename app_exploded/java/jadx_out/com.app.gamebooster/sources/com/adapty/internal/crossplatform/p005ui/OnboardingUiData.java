package com.adapty.internal.crossplatform.p005ui;

import com.adapty.p007ui.onboardings.AdaptyOnboardingConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u0086\u0002J\t\u0010\f\u001a\u00020\u0005H\u0086\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;", "", "config", "Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;", AdaptyUiEventListener.VIEW, "Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)V", "getConfig", "()Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;", "getView", "()Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;", "component1", "component2", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OnboardingUiData {
    private final AdaptyOnboardingConfiguration config;
    private final AdaptyUiOnboardingView view;

    public OnboardingUiData(AdaptyOnboardingConfiguration adaptyOnboardingConfiguration, AdaptyUiOnboardingView adaptyUiOnboardingView) {
        AbstractC10379bz0.m10865q(adaptyOnboardingConfiguration, "config");
        AbstractC10379bz0.m10865q(adaptyUiOnboardingView, AdaptyUiEventListener.VIEW);
        this.config = adaptyOnboardingConfiguration;
        this.view = adaptyUiOnboardingView;
    }

    /* renamed from: component1, reason: from getter */
    public final AdaptyOnboardingConfiguration getConfig() {
        return this.config;
    }

    /* renamed from: component2, reason: from getter */
    public final AdaptyUiOnboardingView getView() {
        return this.view;
    }

    public final AdaptyOnboardingConfiguration getConfig() {
        return this.config;
    }

    public final AdaptyUiOnboardingView getView() {
        return this.view;
    }
}
