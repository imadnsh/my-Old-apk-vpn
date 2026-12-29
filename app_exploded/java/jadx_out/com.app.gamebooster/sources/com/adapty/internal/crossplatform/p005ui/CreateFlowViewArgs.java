package com.adapty.internal.crossplatform.p005ui;

import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.p007ui.AdaptyCustomAssets;
import com.adapty.utils.TimeInterval;
import com.ironsource.C3415H2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0002\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0011\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016¨\u0006\""}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;", "", "flow", "Lcom/adapty/models/AdaptyFlow;", "locale", "", C3415H2.f28559t, "Lcom/adapty/utils/TimeInterval;", "preloadProducts", "", "customTags", "", "customTimers", "customAssets", "Lcom/adapty/ui/AdaptyCustomAssets;", "productPurchaseParameters", "Lcom/adapty/models/AdaptyPurchaseParameters;", "enableSafeAreaPaddings", "(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;ZLjava/util/Map;Ljava/util/Map;Lcom/adapty/ui/AdaptyCustomAssets;Ljava/util/Map;Z)V", "getCustomAssets", "()Lcom/adapty/ui/AdaptyCustomAssets;", "getCustomTags", "()Ljava/util/Map;", "getCustomTimers", "getEnableSafeAreaPaddings", "()Z", "getFlow", "()Lcom/adapty/models/AdaptyFlow;", "getLoadTimeout", "()Lcom/adapty/utils/TimeInterval;", "getLocale", "()Ljava/lang/String;", "getPreloadProducts", "getProductPurchaseParameters", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class CreateFlowViewArgs {
    private final AdaptyCustomAssets customAssets;
    private final Map<String, String> customTags;
    private final Map<String, String> customTimers;
    private final boolean enableSafeAreaPaddings;
    private final AdaptyFlow flow;
    private final TimeInterval loadTimeout;
    private final String locale;
    private final boolean preloadProducts;
    private final Map<String, AdaptyPurchaseParameters> productPurchaseParameters;

    public CreateFlowViewArgs(AdaptyFlow adaptyFlow, String str, TimeInterval timeInterval, boolean z, Map<String, String> map, Map<String, String> map2, AdaptyCustomAssets adaptyCustomAssets, Map<String, AdaptyPurchaseParameters> map3, boolean z2) {
        AbstractC10379bz0.m10865q(adaptyFlow, "flow");
        this.flow = adaptyFlow;
        this.locale = str;
        this.loadTimeout = timeInterval;
        this.preloadProducts = z;
        this.customTags = map;
        this.customTimers = map2;
        this.customAssets = adaptyCustomAssets;
        this.productPurchaseParameters = map3;
        this.enableSafeAreaPaddings = z2;
    }

    public final AdaptyCustomAssets getCustomAssets() {
        return this.customAssets;
    }

    public final Map<String, String> getCustomTags() {
        return this.customTags;
    }

    public final Map<String, String> getCustomTimers() {
        return this.customTimers;
    }

    public final boolean getEnableSafeAreaPaddings() {
        return this.enableSafeAreaPaddings;
    }

    public final AdaptyFlow getFlow() {
        return this.flow;
    }

    public final TimeInterval getLoadTimeout() {
        return this.loadTimeout;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final boolean getPreloadProducts() {
        return this.preloadProducts;
    }

    public final Map<String, AdaptyPurchaseParameters> getProductPurchaseParameters() {
        return this.productPurchaseParameters;
    }
}
