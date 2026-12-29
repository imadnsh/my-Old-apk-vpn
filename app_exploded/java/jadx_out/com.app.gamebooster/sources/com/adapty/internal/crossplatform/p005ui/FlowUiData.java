package com.adapty.internal.crossplatform.p005ui;

import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.p007ui.AdaptyCustomAssets;
import com.adapty.p007ui.AdaptyUI;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001B/\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bBy\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u0016J\t\u0010%\u001a\u00020\u0003H\u0086\u0002J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0086\u0002J\u0017\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0086\u0002J\u0017\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0086\u0002J\u000b\u0010)\u001a\u0004\u0018\u00010\u0013H\u0086\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006*"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/FlowUiData;", "", "config", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "", "Lcom/adapty/models/AdaptyPaywallProduct;", "createFlowViewArgs", "Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;", AdaptyUiEventListener.VIEW, "Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;)V", "productPurchaseParams", "", "", "Lcom/adapty/models/AdaptyPurchaseParameters;", "customTags", "customTimers", "customAssets", "Lcom/adapty/ui/AdaptyCustomAssets;", "enableSafeAreaPaddings", "", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Lcom/adapty/ui/AdaptyCustomAssets;ZLcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;)V", "getConfig", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "getCustomAssets", "()Lcom/adapty/ui/AdaptyCustomAssets;", "getCustomTags", "()Ljava/util/Map;", "getCustomTimers", "getEnableSafeAreaPaddings", "()Z", "getProductPurchaseParams", "getProducts", "()Ljava/util/List;", "getView", "()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;", "component1", "component2", "component3", "component4", "component5", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FlowUiData {
    private final AdaptyUI.FlowConfiguration config;
    private final AdaptyCustomAssets customAssets;
    private final Map<String, String> customTags;
    private final Map<String, String> customTimers;
    private final boolean enableSafeAreaPaddings;
    private final Map<String, AdaptyPurchaseParameters> productPurchaseParams;
    private final List<AdaptyPaywallProduct> products;
    private final AdaptyUiFlowView view;

    public FlowUiData(AdaptyUI.FlowConfiguration flowConfiguration, List<AdaptyPaywallProduct> list, Map<String, AdaptyPurchaseParameters> map, Map<String, String> map2, Map<String, String> map3, AdaptyCustomAssets adaptyCustomAssets, boolean z, AdaptyUiFlowView adaptyUiFlowView) {
        AbstractC10379bz0.m10865q(flowConfiguration, "config");
        AbstractC10379bz0.m10865q(adaptyUiFlowView, AdaptyUiEventListener.VIEW);
        this.config = flowConfiguration;
        this.products = list;
        this.productPurchaseParams = map;
        this.customTags = map2;
        this.customTimers = map3;
        this.customAssets = adaptyCustomAssets;
        this.enableSafeAreaPaddings = z;
        this.view = adaptyUiFlowView;
    }

    /* renamed from: component1, reason: from getter */
    public final AdaptyUI.FlowConfiguration getConfig() {
        return this.config;
    }

    public final List<AdaptyPaywallProduct> component2() {
        return this.products;
    }

    public final Map<String, String> component3() {
        return this.customTags;
    }

    public final Map<String, String> component4() {
        return this.customTimers;
    }

    /* renamed from: component5, reason: from getter */
    public final AdaptyCustomAssets getCustomAssets() {
        return this.customAssets;
    }

    public final AdaptyUI.FlowConfiguration getConfig() {
        return this.config;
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

    public final Map<String, AdaptyPurchaseParameters> getProductPurchaseParams() {
        return this.productPurchaseParams;
    }

    public final List<AdaptyPaywallProduct> getProducts() {
        return this.products;
    }

    public final AdaptyUiFlowView getView() {
        return this.view;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlowUiData(AdaptyUI.FlowConfiguration flowConfiguration, List<AdaptyPaywallProduct> list, CreateFlowViewArgs createFlowViewArgs, AdaptyUiFlowView adaptyUiFlowView) {
        this(flowConfiguration, list, createFlowViewArgs.getProductPurchaseParameters(), createFlowViewArgs.getCustomTags(), createFlowViewArgs.getCustomTimers(), createFlowViewArgs.getCustomAssets(), createFlowViewArgs.getEnableSafeAreaPaddings(), adaptyUiFlowView);
        AbstractC10379bz0.m10865q(flowConfiguration, "config");
        AbstractC10379bz0.m10865q(createFlowViewArgs, "createFlowViewArgs");
        AbstractC10379bz0.m10865q(adaptyUiFlowView, AdaptyUiEventListener.VIEW);
    }
}
