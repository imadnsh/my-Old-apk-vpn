package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.AdaptyCustomAssets;
import com.adapty.p007ui.AdaptyFlowInsets;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.utils.ProductLoadingFailureCallback;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.adapty.p007ui.listeners.AdaptyUiTimerResolver;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0015HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\t\u00100\u001a\u00020\rHÆ\u0003J\t\u00101\u001a\u00020\u000fHÆ\u0003J\t\u00102\u001a\u00020\u0011HÆ\u0003J\t\u00103\u001a\u00020\u0013HÆ\u0003Jo\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0013\u00105\u001a\u00020\u00052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006:"}, m32050d2 = {"Lcom/adapty/ui/internal/store/ConfigState;", "", "viewConfig", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "isObserverMode", "", "placementId", "", "observerModeHandler", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", "eventListener", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;", "userInsets", "Lcom/adapty/ui/AdaptyFlowInsets;", "customAssets", "Lcom/adapty/ui/AdaptyCustomAssets;", "tagResolver", "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "timerResolver", "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;", "productLoadingFailureCallback", "Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;ZLjava/lang/String;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;)V", "getCustomAssets", "()Lcom/adapty/ui/AdaptyCustomAssets;", "getEventListener", "()Lcom/adapty/ui/listeners/AdaptyFlowEventListener;", "()Z", "getObserverModeHandler", "()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", "getPlacementId", "()Ljava/lang/String;", "getProductLoadingFailureCallback", "()Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;", "getTagResolver", "()Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "getTimerResolver", "()Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;", "getUserInsets", "()Lcom/adapty/ui/AdaptyFlowInsets;", "getViewConfig", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", C5266r2.f37146d, "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class ConfigState {
    private final AdaptyCustomAssets customAssets;
    private final AdaptyFlowEventListener eventListener;
    private final boolean isObserverMode;
    private final AdaptyUiObserverModeHandler observerModeHandler;
    private final String placementId;
    private final ProductLoadingFailureCallback productLoadingFailureCallback;
    private final AdaptyUiTagResolver tagResolver;
    private final AdaptyUiTimerResolver timerResolver;
    private final AdaptyFlowInsets userInsets;
    private final AdaptyUI.FlowConfiguration viewConfig;

    public ConfigState(AdaptyUI.FlowConfiguration flowConfiguration, boolean z, String str, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, ProductLoadingFailureCallback productLoadingFailureCallback) {
        AbstractC10379bz0.m10865q(flowConfiguration, "viewConfig");
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(adaptyFlowEventListener, "eventListener");
        AbstractC10379bz0.m10865q(adaptyFlowInsets, "userInsets");
        AbstractC10379bz0.m10865q(adaptyCustomAssets, "customAssets");
        AbstractC10379bz0.m10865q(adaptyUiTagResolver, "tagResolver");
        AbstractC10379bz0.m10865q(adaptyUiTimerResolver, "timerResolver");
        AbstractC10379bz0.m10865q(productLoadingFailureCallback, "productLoadingFailureCallback");
        this.viewConfig = flowConfiguration;
        this.isObserverMode = z;
        this.placementId = str;
        this.observerModeHandler = adaptyUiObserverModeHandler;
        this.eventListener = adaptyFlowEventListener;
        this.userInsets = adaptyFlowInsets;
        this.customAssets = adaptyCustomAssets;
        this.tagResolver = adaptyUiTagResolver;
        this.timerResolver = adaptyUiTimerResolver;
        this.productLoadingFailureCallback = productLoadingFailureCallback;
    }

    public static /* synthetic */ ConfigState copy$default(ConfigState configState, AdaptyUI.FlowConfiguration flowConfiguration, boolean z, String str, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, ProductLoadingFailureCallback productLoadingFailureCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            flowConfiguration = configState.viewConfig;
        }
        if ((i & 2) != 0) {
            z = configState.isObserverMode;
        }
        if ((i & 4) != 0) {
            str = configState.placementId;
        }
        if ((i & 8) != 0) {
            adaptyUiObserverModeHandler = configState.observerModeHandler;
        }
        if ((i & 16) != 0) {
            adaptyFlowEventListener = configState.eventListener;
        }
        if ((i & 32) != 0) {
            adaptyFlowInsets = configState.userInsets;
        }
        if ((i & 64) != 0) {
            adaptyCustomAssets = configState.customAssets;
        }
        if ((i & 128) != 0) {
            adaptyUiTagResolver = configState.tagResolver;
        }
        if ((i & 256) != 0) {
            adaptyUiTimerResolver = configState.timerResolver;
        }
        if ((i & 512) != 0) {
            productLoadingFailureCallback = configState.productLoadingFailureCallback;
        }
        AdaptyUiTimerResolver adaptyUiTimerResolver2 = adaptyUiTimerResolver;
        ProductLoadingFailureCallback productLoadingFailureCallback2 = productLoadingFailureCallback;
        AdaptyCustomAssets adaptyCustomAssets2 = adaptyCustomAssets;
        AdaptyUiTagResolver adaptyUiTagResolver2 = adaptyUiTagResolver;
        AdaptyFlowEventListener adaptyFlowEventListener2 = adaptyFlowEventListener;
        AdaptyFlowInsets adaptyFlowInsets2 = adaptyFlowInsets;
        return configState.copy(flowConfiguration, z, str, adaptyUiObserverModeHandler, adaptyFlowEventListener2, adaptyFlowInsets2, adaptyCustomAssets2, adaptyUiTagResolver2, adaptyUiTimerResolver2, productLoadingFailureCallback2);
    }

    /* renamed from: component1, reason: from getter */
    public final AdaptyUI.FlowConfiguration getViewConfig() {
        return this.viewConfig;
    }

    /* renamed from: component10, reason: from getter */
    public final ProductLoadingFailureCallback getProductLoadingFailureCallback() {
        return this.productLoadingFailureCallback;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsObserverMode() {
        return this.isObserverMode;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPlacementId() {
        return this.placementId;
    }

    /* renamed from: component4, reason: from getter */
    public final AdaptyUiObserverModeHandler getObserverModeHandler() {
        return this.observerModeHandler;
    }

    /* renamed from: component5, reason: from getter */
    public final AdaptyFlowEventListener getEventListener() {
        return this.eventListener;
    }

    /* renamed from: component6, reason: from getter */
    public final AdaptyFlowInsets getUserInsets() {
        return this.userInsets;
    }

    /* renamed from: component7, reason: from getter */
    public final AdaptyCustomAssets getCustomAssets() {
        return this.customAssets;
    }

    /* renamed from: component8, reason: from getter */
    public final AdaptyUiTagResolver getTagResolver() {
        return this.tagResolver;
    }

    /* renamed from: component9, reason: from getter */
    public final AdaptyUiTimerResolver getTimerResolver() {
        return this.timerResolver;
    }

    public final ConfigState copy(AdaptyUI.FlowConfiguration viewConfig, boolean isObserverMode, String placementId, AdaptyUiObserverModeHandler observerModeHandler, AdaptyFlowEventListener eventListener, AdaptyFlowInsets userInsets, AdaptyCustomAssets customAssets, AdaptyUiTagResolver tagResolver, AdaptyUiTimerResolver timerResolver, ProductLoadingFailureCallback productLoadingFailureCallback) {
        AbstractC10379bz0.m10865q(viewConfig, "viewConfig");
        AbstractC10379bz0.m10865q(placementId, "placementId");
        AbstractC10379bz0.m10865q(eventListener, "eventListener");
        AbstractC10379bz0.m10865q(userInsets, "userInsets");
        AbstractC10379bz0.m10865q(customAssets, "customAssets");
        AbstractC10379bz0.m10865q(tagResolver, "tagResolver");
        AbstractC10379bz0.m10865q(timerResolver, "timerResolver");
        AbstractC10379bz0.m10865q(productLoadingFailureCallback, "productLoadingFailureCallback");
        return new ConfigState(viewConfig, isObserverMode, placementId, observerModeHandler, eventListener, userInsets, customAssets, tagResolver, timerResolver, productLoadingFailureCallback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigState)) {
            return false;
        }
        ConfigState configState = (ConfigState) other;
        return AbstractC10379bz0.m10859k(this.viewConfig, configState.viewConfig) && this.isObserverMode == configState.isObserverMode && AbstractC10379bz0.m10859k(this.placementId, configState.placementId) && AbstractC10379bz0.m10859k(this.observerModeHandler, configState.observerModeHandler) && AbstractC10379bz0.m10859k(this.eventListener, configState.eventListener) && AbstractC10379bz0.m10859k(this.userInsets, configState.userInsets) && AbstractC10379bz0.m10859k(this.customAssets, configState.customAssets) && AbstractC10379bz0.m10859k(this.tagResolver, configState.tagResolver) && AbstractC10379bz0.m10859k(this.timerResolver, configState.timerResolver) && AbstractC10379bz0.m10859k(this.productLoadingFailureCallback, configState.productLoadingFailureCallback);
    }

    public final AdaptyCustomAssets getCustomAssets() {
        return this.customAssets;
    }

    public final AdaptyFlowEventListener getEventListener() {
        return this.eventListener;
    }

    public final AdaptyUiObserverModeHandler getObserverModeHandler() {
        return this.observerModeHandler;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public final ProductLoadingFailureCallback getProductLoadingFailureCallback() {
        return this.productLoadingFailureCallback;
    }

    public final AdaptyUiTagResolver getTagResolver() {
        return this.tagResolver;
    }

    public final AdaptyUiTimerResolver getTimerResolver() {
        return this.timerResolver;
    }

    public final AdaptyFlowInsets getUserInsets() {
        return this.userInsets;
    }

    public final AdaptyUI.FlowConfiguration getViewConfig() {
        return this.viewConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.viewConfig.hashCode() * 31;
        boolean z = this.isObserverMode;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int m34585c = AbstractC13186t92.m34585c((hashCode + i) * 31, 31, this.placementId);
        AdaptyUiObserverModeHandler adaptyUiObserverModeHandler = this.observerModeHandler;
        return this.productLoadingFailureCallback.hashCode() + ((this.timerResolver.hashCode() + ((this.tagResolver.hashCode() + ((this.customAssets.hashCode() + ((this.userInsets.hashCode() + ((this.eventListener.hashCode() + ((m34585c + (adaptyUiObserverModeHandler == null ? 0 : adaptyUiObserverModeHandler.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final boolean isObserverMode() {
        return this.isObserverMode;
    }

    public String toString() {
        return "ConfigState(viewConfig=" + this.viewConfig + ", isObserverMode=" + this.isObserverMode + ", placementId=" + this.placementId + ", observerModeHandler=" + this.observerModeHandler + ", eventListener=" + this.eventListener + ", userInsets=" + this.userInsets + ", customAssets=" + this.customAssets + ", tagResolver=" + this.tagResolver + ", timerResolver=" + this.timerResolver + ", productLoadingFailureCallback=" + this.productLoadingFailureCallback + ")";
    }
}
