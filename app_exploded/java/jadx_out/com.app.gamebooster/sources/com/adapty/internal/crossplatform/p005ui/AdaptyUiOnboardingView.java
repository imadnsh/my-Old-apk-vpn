package com.adapty.internal.crossplatform.p005ui;

import com.adapty.models.AdaptyOnboarding;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8432xM;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;", "", "onboarding", "Lcom/adapty/models/AdaptyOnboarding;", "id", "", "(Lcom/adapty/models/AdaptyOnboarding;Ljava/lang/String;)V", "placementId", "variationId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getPlacementId", "getVariationId", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AdaptyUiOnboardingView {
    private final String id;
    private final String placementId;
    private final String variationId;

    public AdaptyUiOnboardingView(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(str2, "placementId");
        AbstractC10379bz0.m10865q(str3, "variationId");
        this.id = str;
        this.placementId = str2;
        this.variationId = str3;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public final String getVariationId() {
        return this.variationId;
    }

    public /* synthetic */ AdaptyUiOnboardingView(AdaptyOnboarding adaptyOnboarding, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(adaptyOnboarding, (i & 2) != 0 ? AbstractC8432xM.m35719e("randomUUID().toString()") : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptyUiOnboardingView(AdaptyOnboarding adaptyOnboarding, String str) {
        this(str, adaptyOnboarding.getPlacement().getId(), adaptyOnboarding.getVariationId());
        AbstractC10379bz0.m10865q(adaptyOnboarding, "onboarding");
        AbstractC10379bz0.m10865q(str, "id");
    }
}
