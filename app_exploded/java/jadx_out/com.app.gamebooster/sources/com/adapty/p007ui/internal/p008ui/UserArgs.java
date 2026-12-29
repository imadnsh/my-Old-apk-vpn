package com.adapty.p007ui.internal.p008ui;

import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.AdaptyCustomAssets;
import com.adapty.p007ui.AdaptyFlowInsets;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.utils.ProductLoadingFailureCallback;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.adapty.p007ui.listeners.AdaptyUiTimerResolver;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C12994s00;

@Metadata(m32049d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(BW\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0013\u001a\u00020\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006)"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/UserArgs;", "", "viewConfig", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "eventListener", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;", "userInsets", "Lcom/adapty/ui/AdaptyFlowInsets;", "customAssets", "Lcom/adapty/ui/AdaptyCustomAssets;", "tagResolver", "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "timerResolver", "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;", "observerModeHandler", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "", "Lcom/adapty/models/AdaptyPaywallProduct;", "productLoadingFailureCallback", "Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;)V", "getCustomAssets$adapty_ui_release", "()Lcom/adapty/ui/AdaptyCustomAssets;", "getEventListener$adapty_ui_release", "()Lcom/adapty/ui/listeners/AdaptyFlowEventListener;", "getObserverModeHandler$adapty_ui_release", "()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", "getProductLoadingFailureCallback$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;", "getProducts$adapty_ui_release", "()Ljava/util/List;", "getTagResolver$adapty_ui_release", "()Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "getTimerResolver$adapty_ui_release", "()Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;", "getUserInsets$adapty_ui_release", "()Lcom/adapty/ui/AdaptyFlowInsets;", "getViewConfig$adapty_ui_release", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UserArgs {
    private final AdaptyCustomAssets customAssets;
    private final AdaptyFlowEventListener eventListener;
    private final AdaptyUiObserverModeHandler observerModeHandler;
    private final ProductLoadingFailureCallback productLoadingFailureCallback;
    private final List<AdaptyPaywallProduct> products;
    private final AdaptyUiTagResolver tagResolver;
    private final AdaptyUiTimerResolver timerResolver;
    private final AdaptyFlowInsets userInsets;
    private final AdaptyUI.FlowConfiguration viewConfig;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(m32049d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J_\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/UserArgs$Companion;", "", "()V", "create", "Lcom/adapty/ui/internal/ui/UserArgs;", "viewConfig", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "eventListener", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;", "userInsets", "Lcom/adapty/ui/AdaptyFlowInsets;", "customAssets", "Lcom/adapty/ui/AdaptyCustomAssets;", "tagResolver", "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "timerResolver", "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;", "observerModeHandler", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "", "Lcom/adapty/models/AdaptyPaywallProduct;", "productLoadingFailureCallback", "Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;", "create$adapty_ui_release", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UserArgs create$adapty_ui_release(AdaptyUI.FlowConfiguration viewConfig, AdaptyFlowEventListener eventListener, AdaptyFlowInsets userInsets, AdaptyCustomAssets customAssets, AdaptyUiTagResolver tagResolver, AdaptyUiTimerResolver timerResolver, AdaptyUiObserverModeHandler observerModeHandler, List<AdaptyPaywallProduct> products, ProductLoadingFailureCallback productLoadingFailureCallback) {
            AbstractC10379bz0.m10865q(viewConfig, "viewConfig");
            AbstractC10379bz0.m10865q(eventListener, "eventListener");
            AbstractC10379bz0.m10865q(userInsets, "userInsets");
            AbstractC10379bz0.m10865q(customAssets, "customAssets");
            AbstractC10379bz0.m10865q(tagResolver, "tagResolver");
            AbstractC10379bz0.m10865q(timerResolver, "timerResolver");
            AbstractC10379bz0.m10865q(productLoadingFailureCallback, "productLoadingFailureCallback");
            return new UserArgs(viewConfig, eventListener, userInsets, customAssets, tagResolver, timerResolver, observerModeHandler, products == null ? C12994s00.f56619a : products, productLoadingFailureCallback);
        }

        private Companion() {
        }
    }

    public UserArgs(AdaptyUI.FlowConfiguration flowConfiguration, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, List<AdaptyPaywallProduct> list, ProductLoadingFailureCallback productLoadingFailureCallback) {
        AbstractC10379bz0.m10865q(flowConfiguration, "viewConfig");
        AbstractC10379bz0.m10865q(adaptyFlowEventListener, "eventListener");
        AbstractC10379bz0.m10865q(adaptyFlowInsets, "userInsets");
        AbstractC10379bz0.m10865q(adaptyCustomAssets, "customAssets");
        AbstractC10379bz0.m10865q(adaptyUiTagResolver, "tagResolver");
        AbstractC10379bz0.m10865q(adaptyUiTimerResolver, "timerResolver");
        AbstractC10379bz0.m10865q(list, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
        AbstractC10379bz0.m10865q(productLoadingFailureCallback, "productLoadingFailureCallback");
        this.viewConfig = flowConfiguration;
        this.eventListener = adaptyFlowEventListener;
        this.userInsets = adaptyFlowInsets;
        this.customAssets = adaptyCustomAssets;
        this.tagResolver = adaptyUiTagResolver;
        this.timerResolver = adaptyUiTimerResolver;
        this.observerModeHandler = adaptyUiObserverModeHandler;
        this.products = list;
        this.productLoadingFailureCallback = productLoadingFailureCallback;
    }

    /* renamed from: getCustomAssets$adapty_ui_release, reason: from getter */
    public final AdaptyCustomAssets getCustomAssets() {
        return this.customAssets;
    }

    /* renamed from: getEventListener$adapty_ui_release, reason: from getter */
    public final AdaptyFlowEventListener getEventListener() {
        return this.eventListener;
    }

    /* renamed from: getObserverModeHandler$adapty_ui_release, reason: from getter */
    public final AdaptyUiObserverModeHandler getObserverModeHandler() {
        return this.observerModeHandler;
    }

    /* renamed from: getProductLoadingFailureCallback$adapty_ui_release, reason: from getter */
    public final ProductLoadingFailureCallback getProductLoadingFailureCallback() {
        return this.productLoadingFailureCallback;
    }

    public final List<AdaptyPaywallProduct> getProducts$adapty_ui_release() {
        return this.products;
    }

    /* renamed from: getTagResolver$adapty_ui_release, reason: from getter */
    public final AdaptyUiTagResolver getTagResolver() {
        return this.tagResolver;
    }

    /* renamed from: getTimerResolver$adapty_ui_release, reason: from getter */
    public final AdaptyUiTimerResolver getTimerResolver() {
        return this.timerResolver;
    }

    /* renamed from: getUserInsets$adapty_ui_release, reason: from getter */
    public final AdaptyFlowInsets getUserInsets() {
        return this.userInsets;
    }

    /* renamed from: getViewConfig$adapty_ui_release, reason: from getter */
    public final AdaptyUI.FlowConfiguration getViewConfig() {
        return this.viewConfig;
    }
}
