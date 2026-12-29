package com.adapty.p007ui.internal.store;

import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\u000fHÆ\u0003J\t\u0010*\u001a\u00020\u0011HÆ\u0003JY\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u000202HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00063"}, m32050d2 = {"Lcom/adapty/ui/internal/store/FlowState;", "", "config", "Lcom/adapty/ui/internal/store/ConfigState;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "Lcom/adapty/ui/internal/store/ProductsState;", ViewConfigurationMapper.ASSETS, "Lcom/adapty/ui/internal/store/AssetsState;", "texts", "Lcom/adapty/ui/internal/store/TextsState;", FirebaseAnalytics.Event.PURCHASE, "Lcom/adapty/ui/internal/store/PurchaseFlowState;", "restore", "Lcom/adapty/ui/internal/store/RestoreFlowState;", "navigation", "Lcom/adapty/ui/internal/store/NavigationState;", "ui", "Lcom/adapty/ui/internal/store/UiState;", "(Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;)V", "getAssets", "()Lcom/adapty/ui/internal/store/AssetsState;", "getConfig", "()Lcom/adapty/ui/internal/store/ConfigState;", "getNavigation", "()Lcom/adapty/ui/internal/store/NavigationState;", "getProducts", "()Lcom/adapty/ui/internal/store/ProductsState;", "getPurchase", "()Lcom/adapty/ui/internal/store/PurchaseFlowState;", "getRestore", "()Lcom/adapty/ui/internal/store/RestoreFlowState;", "getTexts", "()Lcom/adapty/ui/internal/store/TextsState;", "getUi", "()Lcom/adapty/ui/internal/store/UiState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class FlowState {
    private final AssetsState assets;
    private final ConfigState config;
    private final NavigationState navigation;
    private final ProductsState products;
    private final PurchaseFlowState purchase;
    private final RestoreFlowState restore;
    private final TextsState texts;
    private final UiState ui;

    public FlowState(ConfigState configState, ProductsState productsState, AssetsState assetsState, TextsState textsState, PurchaseFlowState purchaseFlowState, RestoreFlowState restoreFlowState, NavigationState navigationState, UiState uiState) {
        AbstractC10379bz0.m10865q(configState, "config");
        AbstractC10379bz0.m10865q(productsState, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
        AbstractC10379bz0.m10865q(assetsState, ViewConfigurationMapper.ASSETS);
        AbstractC10379bz0.m10865q(textsState, "texts");
        AbstractC10379bz0.m10865q(purchaseFlowState, FirebaseAnalytics.Event.PURCHASE);
        AbstractC10379bz0.m10865q(restoreFlowState, "restore");
        AbstractC10379bz0.m10865q(navigationState, "navigation");
        AbstractC10379bz0.m10865q(uiState, "ui");
        this.config = configState;
        this.products = productsState;
        this.assets = assetsState;
        this.texts = textsState;
        this.purchase = purchaseFlowState;
        this.restore = restoreFlowState;
        this.navigation = navigationState;
        this.ui = uiState;
    }

    public static /* synthetic */ FlowState copy$default(FlowState flowState, ConfigState configState, ProductsState productsState, AssetsState assetsState, TextsState textsState, PurchaseFlowState purchaseFlowState, RestoreFlowState restoreFlowState, NavigationState navigationState, UiState uiState, int i, Object obj) {
        if ((i & 1) != 0) {
            configState = flowState.config;
        }
        if ((i & 2) != 0) {
            productsState = flowState.products;
        }
        if ((i & 4) != 0) {
            assetsState = flowState.assets;
        }
        if ((i & 8) != 0) {
            textsState = flowState.texts;
        }
        if ((i & 16) != 0) {
            purchaseFlowState = flowState.purchase;
        }
        if ((i & 32) != 0) {
            restoreFlowState = flowState.restore;
        }
        if ((i & 64) != 0) {
            navigationState = flowState.navigation;
        }
        if ((i & 128) != 0) {
            uiState = flowState.ui;
        }
        NavigationState navigationState2 = navigationState;
        UiState uiState2 = uiState;
        PurchaseFlowState purchaseFlowState2 = purchaseFlowState;
        RestoreFlowState restoreFlowState2 = restoreFlowState;
        return flowState.copy(configState, productsState, assetsState, textsState, purchaseFlowState2, restoreFlowState2, navigationState2, uiState2);
    }

    /* renamed from: component1, reason: from getter */
    public final ConfigState getConfig() {
        return this.config;
    }

    /* renamed from: component2, reason: from getter */
    public final ProductsState getProducts() {
        return this.products;
    }

    /* renamed from: component3, reason: from getter */
    public final AssetsState getAssets() {
        return this.assets;
    }

    /* renamed from: component4, reason: from getter */
    public final TextsState getTexts() {
        return this.texts;
    }

    /* renamed from: component5, reason: from getter */
    public final PurchaseFlowState getPurchase() {
        return this.purchase;
    }

    /* renamed from: component6, reason: from getter */
    public final RestoreFlowState getRestore() {
        return this.restore;
    }

    /* renamed from: component7, reason: from getter */
    public final NavigationState getNavigation() {
        return this.navigation;
    }

    /* renamed from: component8, reason: from getter */
    public final UiState getUi() {
        return this.ui;
    }

    public final FlowState copy(ConfigState config, ProductsState products, AssetsState assets, TextsState texts, PurchaseFlowState purchase, RestoreFlowState restore, NavigationState navigation, UiState ui) {
        AbstractC10379bz0.m10865q(config, "config");
        AbstractC10379bz0.m10865q(products, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
        AbstractC10379bz0.m10865q(assets, ViewConfigurationMapper.ASSETS);
        AbstractC10379bz0.m10865q(texts, "texts");
        AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
        AbstractC10379bz0.m10865q(restore, "restore");
        AbstractC10379bz0.m10865q(navigation, "navigation");
        AbstractC10379bz0.m10865q(ui, "ui");
        return new FlowState(config, products, assets, texts, purchase, restore, navigation, ui);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowState)) {
            return false;
        }
        FlowState flowState = (FlowState) other;
        return AbstractC10379bz0.m10859k(this.config, flowState.config) && AbstractC10379bz0.m10859k(this.products, flowState.products) && AbstractC10379bz0.m10859k(this.assets, flowState.assets) && AbstractC10379bz0.m10859k(this.texts, flowState.texts) && AbstractC10379bz0.m10859k(this.purchase, flowState.purchase) && AbstractC10379bz0.m10859k(this.restore, flowState.restore) && AbstractC10379bz0.m10859k(this.navigation, flowState.navigation) && AbstractC10379bz0.m10859k(this.ui, flowState.ui);
    }

    public final AssetsState getAssets() {
        return this.assets;
    }

    public final ConfigState getConfig() {
        return this.config;
    }

    public final NavigationState getNavigation() {
        return this.navigation;
    }

    public final ProductsState getProducts() {
        return this.products;
    }

    public final PurchaseFlowState getPurchase() {
        return this.purchase;
    }

    public final RestoreFlowState getRestore() {
        return this.restore;
    }

    public final TextsState getTexts() {
        return this.texts;
    }

    public final UiState getUi() {
        return this.ui;
    }

    public int hashCode() {
        return this.ui.hashCode() + ((this.navigation.hashCode() + ((this.restore.hashCode() + ((this.purchase.hashCode() + ((this.texts.hashCode() + ((this.assets.hashCode() + ((this.products.hashCode() + (this.config.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "FlowState(config=" + this.config + ", products=" + this.products + ", assets=" + this.assets + ", texts=" + this.texts + ", purchase=" + this.purchase + ", restore=" + this.restore + ", navigation=" + this.navigation + ", ui=" + this.ui + ")";
    }
}
