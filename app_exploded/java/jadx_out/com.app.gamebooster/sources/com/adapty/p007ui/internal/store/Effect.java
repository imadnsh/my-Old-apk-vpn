package com.adapty.p007ui.internal.store;

import com.adapty.errors.AdaptyError;
import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyProfile;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.models.AdaptyPurchaseResult;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.utils.ProductLoadingFailureCallback;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.adapty.p007ui.listeners.AdaptyUiTimerResolver;
import com.adapty.utils.AdaptyLogLevel;
import com.ironsource.C5266r2;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;

@Metadata(m32049d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u001e\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f\u0082\u0001\u001e !\"#$%&'()*+,-./0123456789:;<=¨\u0006>"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect;", "", "AwaitPurchaseParams", "ClearActionHandler", "ExecuteJSActions", "InitiateObserverModePurchase", "InitiateObserverModeRestore", "InvokeJSAlertCallback", "InvokeJSPermissionCallback", "InvokeJSPurchaseCallback", "InvokeJSRestoreCallback", "InvokeTimerCallback", "LoadProducts", "LoadRemoteImage", "LogFlowEvent", "LogShowFlow", "NotifyListener", "ObserverModeWarning", "PreviewPurchase", "PreviewRestore", "PublishCustomEvents", "RefreshStateCache", "ResolveTimerCommand", "ScheduleTimerCallback", "SendSDKEvent", "SetJSValue", "StartPurchaseFlow", "StartRestoreFlow", "StartWebPurchase", "UpdateJSProducts", "UpdateTagResolver", "VerifyFocusLost", "Lcom/adapty/ui/internal/store/Effect$AwaitPurchaseParams;", "Lcom/adapty/ui/internal/store/Effect$ClearActionHandler;", "Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;", "Lcom/adapty/ui/internal/store/Effect$InitiateObserverModePurchase;", "Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;", "Lcom/adapty/ui/internal/store/Effect$InvokeJSAlertCallback;", "Lcom/adapty/ui/internal/store/Effect$InvokeJSPermissionCallback;", "Lcom/adapty/ui/internal/store/Effect$InvokeJSPurchaseCallback;", "Lcom/adapty/ui/internal/store/Effect$InvokeJSRestoreCallback;", "Lcom/adapty/ui/internal/store/Effect$InvokeTimerCallback;", "Lcom/adapty/ui/internal/store/Effect$LoadProducts;", "Lcom/adapty/ui/internal/store/Effect$LoadRemoteImage;", "Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;", "Lcom/adapty/ui/internal/store/Effect$LogShowFlow;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;", "Lcom/adapty/ui/internal/store/Effect$PreviewPurchase;", "Lcom/adapty/ui/internal/store/Effect$PreviewRestore;", "Lcom/adapty/ui/internal/store/Effect$PublishCustomEvents;", "Lcom/adapty/ui/internal/store/Effect$RefreshStateCache;", "Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;", "Lcom/adapty/ui/internal/store/Effect$ScheduleTimerCallback;", "Lcom/adapty/ui/internal/store/Effect$SendSDKEvent;", "Lcom/adapty/ui/internal/store/Effect$SetJSValue;", "Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;", "Lcom/adapty/ui/internal/store/Effect$StartRestoreFlow;", "Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;", "Lcom/adapty/ui/internal/store/Effect$UpdateJSProducts;", "Lcom/adapty/ui/internal/store/Effect$UpdateTagResolver;", "Lcom/adapty/ui/internal/store/Effect$VerifyFocusLost;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface Effect {

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$AwaitPurchaseParams;", "Lcom/adapty/ui/internal/store/Effect;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "(Lcom/adapty/models/AdaptyPaywallProduct;)V", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class AwaitPurchaseParams implements Effect {
        public static final int $stable = 8;
        private final AdaptyPaywallProduct product;

        public AwaitPurchaseParams(AdaptyPaywallProduct adaptyPaywallProduct) {
            AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
            this.product = adaptyPaywallProduct;
        }

        public static /* synthetic */ AwaitPurchaseParams copy$default(AwaitPurchaseParams awaitPurchaseParams, AdaptyPaywallProduct adaptyPaywallProduct, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyPaywallProduct = awaitPurchaseParams.product;
            }
            return awaitPurchaseParams.copy(adaptyPaywallProduct);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public final AwaitPurchaseParams copy(AdaptyPaywallProduct product) {
            AbstractC10379bz0.m10865q(product, "product");
            return new AwaitPurchaseParams(product);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AwaitPurchaseParams) && AbstractC10379bz0.m10859k(this.product, ((AwaitPurchaseParams) other).product);
        }

        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public int hashCode() {
            return this.product.hashCode();
        }

        public String toString() {
            return "AwaitPurchaseParams(product=" + this.product + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$ClearActionHandler;", "Lcom/adapty/ui/internal/store/Effect;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ClearActionHandler implements Effect {
        public static final int $stable = 0;
        public static final ClearActionHandler INSTANCE = new ClearActionHandler();

        private ClearActionHandler() {
        }
    }

    @Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;", "Lcom/adapty/ui/internal/store/Effect;", "actions", "", "Lcom/adapty/ui/internal/ui/element/Action;", "screen", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V", "getActions", "()Ljava/util/List;", "getScreen", "()Lcom/adapty/ui/internal/ui/NavigationEntry;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class ExecuteJSActions implements Effect {
        public static final int $stable = 8;
        private final List<Action> actions;
        private final NavigationEntry screen;

        public ExecuteJSActions(List<Action> list, NavigationEntry navigationEntry) {
            AbstractC10379bz0.m10865q(list, "actions");
            AbstractC10379bz0.m10865q(navigationEntry, "screen");
            this.actions = list;
            this.screen = navigationEntry;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ExecuteJSActions copy$default(ExecuteJSActions executeJSActions, List list, NavigationEntry navigationEntry, int i, Object obj) {
            if ((i & 1) != 0) {
                list = executeJSActions.actions;
            }
            if ((i & 2) != 0) {
                navigationEntry = executeJSActions.screen;
            }
            return executeJSActions.copy(list, navigationEntry);
        }

        public final List<Action> component1() {
            return this.actions;
        }

        /* renamed from: component2, reason: from getter */
        public final NavigationEntry getScreen() {
            return this.screen;
        }

        public final ExecuteJSActions copy(List<Action> actions, NavigationEntry screen) {
            AbstractC10379bz0.m10865q(actions, "actions");
            AbstractC10379bz0.m10865q(screen, "screen");
            return new ExecuteJSActions(actions, screen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExecuteJSActions)) {
                return false;
            }
            ExecuteJSActions executeJSActions = (ExecuteJSActions) other;
            return AbstractC10379bz0.m10859k(this.actions, executeJSActions.actions) && AbstractC10379bz0.m10859k(this.screen, executeJSActions.screen);
        }

        public final List<Action> getActions() {
            return this.actions;
        }

        public final NavigationEntry getScreen() {
            return this.screen;
        }

        public int hashCode() {
            return this.screen.hashCode() + (this.actions.hashCode() * 31);
        }

        public String toString() {
            return "ExecuteJSActions(actions=" + this.actions + ", screen=" + this.screen + ")";
        }
    }

    @Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$InitiateObserverModePurchase;", "Lcom/adapty/ui/internal/store/Effect;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "handler", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)V", "getHandler", "()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class InitiateObserverModePurchase implements Effect {
        public static final int $stable = 8;
        private final AdaptyUiObserverModeHandler handler;
        private final AdaptyPaywallProduct product;

        public InitiateObserverModePurchase(AdaptyPaywallProduct adaptyPaywallProduct, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler) {
            AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
            AbstractC10379bz0.m10865q(adaptyUiObserverModeHandler, "handler");
            this.product = adaptyPaywallProduct;
            this.handler = adaptyUiObserverModeHandler;
        }

        public static /* synthetic */ InitiateObserverModePurchase copy$default(InitiateObserverModePurchase initiateObserverModePurchase, AdaptyPaywallProduct adaptyPaywallProduct, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyPaywallProduct = initiateObserverModePurchase.product;
            }
            if ((i & 2) != 0) {
                adaptyUiObserverModeHandler = initiateObserverModePurchase.handler;
            }
            return initiateObserverModePurchase.copy(adaptyPaywallProduct, adaptyUiObserverModeHandler);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        /* renamed from: component2, reason: from getter */
        public final AdaptyUiObserverModeHandler getHandler() {
            return this.handler;
        }

        public final InitiateObserverModePurchase copy(AdaptyPaywallProduct product, AdaptyUiObserverModeHandler handler) {
            AbstractC10379bz0.m10865q(product, "product");
            AbstractC10379bz0.m10865q(handler, "handler");
            return new InitiateObserverModePurchase(product, handler);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InitiateObserverModePurchase)) {
                return false;
            }
            InitiateObserverModePurchase initiateObserverModePurchase = (InitiateObserverModePurchase) other;
            return AbstractC10379bz0.m10859k(this.product, initiateObserverModePurchase.product) && AbstractC10379bz0.m10859k(this.handler, initiateObserverModePurchase.handler);
        }

        public final AdaptyUiObserverModeHandler getHandler() {
            return this.handler;
        }

        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public int hashCode() {
            return this.handler.hashCode() + (this.product.hashCode() * 31);
        }

        public String toString() {
            return "InitiateObserverModePurchase(product=" + this.product + ", handler=" + this.handler + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;", "Lcom/adapty/ui/internal/store/Effect;", "restoreHandler", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;", "(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;)V", "getRestoreHandler", "()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class InitiateObserverModeRestore implements Effect {
        public static final int $stable = 8;
        private final AdaptyUiObserverModeHandler.RestoreHandler restoreHandler;

        public InitiateObserverModeRestore(AdaptyUiObserverModeHandler.RestoreHandler restoreHandler) {
            AbstractC10379bz0.m10865q(restoreHandler, "restoreHandler");
            this.restoreHandler = restoreHandler;
        }

        public static /* synthetic */ InitiateObserverModeRestore copy$default(InitiateObserverModeRestore initiateObserverModeRestore, AdaptyUiObserverModeHandler.RestoreHandler restoreHandler, int i, Object obj) {
            if ((i & 1) != 0) {
                restoreHandler = initiateObserverModeRestore.restoreHandler;
            }
            return initiateObserverModeRestore.copy(restoreHandler);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyUiObserverModeHandler.RestoreHandler getRestoreHandler() {
            return this.restoreHandler;
        }

        public final InitiateObserverModeRestore copy(AdaptyUiObserverModeHandler.RestoreHandler restoreHandler) {
            AbstractC10379bz0.m10865q(restoreHandler, "restoreHandler");
            return new InitiateObserverModeRestore(restoreHandler);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InitiateObserverModeRestore) && AbstractC10379bz0.m10859k(this.restoreHandler, ((InitiateObserverModeRestore) other).restoreHandler);
        }

        public final AdaptyUiObserverModeHandler.RestoreHandler getRestoreHandler() {
            return this.restoreHandler;
        }

        public int hashCode() {
            return this.restoreHandler.hashCode();
        }

        public String toString() {
            return "InitiateObserverModeRestore(restoreHandler=" + this.restoreHandler + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$InvokeJSAlertCallback;", "Lcom/adapty/ui/internal/store/Effect;", "callbackId", "", "actionId", "(Ljava/lang/String;Ljava/lang/String;)V", "getActionId", "()Ljava/lang/String;", "getCallbackId", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class InvokeJSAlertCallback implements Effect {
        public static final int $stable = 0;
        private final String actionId;
        private final String callbackId;

        public InvokeJSAlertCallback(String str, String str2) {
            AbstractC10379bz0.m10865q(str, "callbackId");
            this.callbackId = str;
            this.actionId = str2;
        }

        public static /* synthetic */ InvokeJSAlertCallback copy$default(InvokeJSAlertCallback invokeJSAlertCallback, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = invokeJSAlertCallback.callbackId;
            }
            if ((i & 2) != 0) {
                str2 = invokeJSAlertCallback.actionId;
            }
            return invokeJSAlertCallback.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        public final InvokeJSAlertCallback copy(String callbackId, String actionId) {
            AbstractC10379bz0.m10865q(callbackId, "callbackId");
            return new InvokeJSAlertCallback(callbackId, actionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvokeJSAlertCallback)) {
                return false;
            }
            InvokeJSAlertCallback invokeJSAlertCallback = (InvokeJSAlertCallback) other;
            return AbstractC10379bz0.m10859k(this.callbackId, invokeJSAlertCallback.callbackId) && AbstractC10379bz0.m10859k(this.actionId, invokeJSAlertCallback.actionId);
        }

        public final String getActionId() {
            return this.actionId;
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public int hashCode() {
            int hashCode = this.callbackId.hashCode() * 31;
            String str = this.actionId;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return AbstractC0804Lz.m4594k("InvokeJSAlertCallback(callbackId=", this.callbackId, ", actionId=", this.actionId, ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$InvokeJSPermissionCallback;", "Lcom/adapty/ui/internal/store/Effect;", "callbackId", "", AdaptyUiEventListener.PERMISSION, "customArgs", "", "granted", "", "detailResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getCustomArgs", "()Ljava/util/Map;", "getDetailResult", "getGranted", "()Z", "getPermission", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class InvokeJSPermissionCallback implements Effect {
        public static final int $stable = 8;
        private final String callbackId;
        private final Map<String, String> customArgs;
        private final String detailResult;
        private final boolean granted;
        private final String permission;

        public InvokeJSPermissionCallback(String str, String str2, Map<String, String> map, boolean z, String str3) {
            AbstractC10379bz0.m10865q(str, "callbackId");
            this.callbackId = str;
            this.permission = str2;
            this.customArgs = map;
            this.granted = z;
            this.detailResult = str3;
        }

        public static /* synthetic */ InvokeJSPermissionCallback copy$default(InvokeJSPermissionCallback invokeJSPermissionCallback, String str, String str2, Map map, boolean z, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = invokeJSPermissionCallback.callbackId;
            }
            if ((i & 2) != 0) {
                str2 = invokeJSPermissionCallback.permission;
            }
            if ((i & 4) != 0) {
                map = invokeJSPermissionCallback.customArgs;
            }
            if ((i & 8) != 0) {
                z = invokeJSPermissionCallback.granted;
            }
            if ((i & 16) != 0) {
                str3 = invokeJSPermissionCallback.detailResult;
            }
            String str4 = str3;
            Map map2 = map;
            return invokeJSPermissionCallback.copy(str, str2, map2, z, str4);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPermission() {
            return this.permission;
        }

        public final Map<String, String> component3() {
            return this.customArgs;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getGranted() {
            return this.granted;
        }

        /* renamed from: component5, reason: from getter */
        public final String getDetailResult() {
            return this.detailResult;
        }

        public final InvokeJSPermissionCallback copy(String callbackId, String permission, Map<String, String> customArgs, boolean granted, String detailResult) {
            AbstractC10379bz0.m10865q(callbackId, "callbackId");
            return new InvokeJSPermissionCallback(callbackId, permission, customArgs, granted, detailResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvokeJSPermissionCallback)) {
                return false;
            }
            InvokeJSPermissionCallback invokeJSPermissionCallback = (InvokeJSPermissionCallback) other;
            return AbstractC10379bz0.m10859k(this.callbackId, invokeJSPermissionCallback.callbackId) && AbstractC10379bz0.m10859k(this.permission, invokeJSPermissionCallback.permission) && AbstractC10379bz0.m10859k(this.customArgs, invokeJSPermissionCallback.customArgs) && this.granted == invokeJSPermissionCallback.granted && AbstractC10379bz0.m10859k(this.detailResult, invokeJSPermissionCallback.detailResult);
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public final Map<String, String> getCustomArgs() {
            return this.customArgs;
        }

        public final String getDetailResult() {
            return this.detailResult;
        }

        public final boolean getGranted() {
            return this.granted;
        }

        public final String getPermission() {
            return this.permission;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode = this.callbackId.hashCode() * 31;
            String str = this.permission;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Map<String, String> map = this.customArgs;
            int hashCode3 = (hashCode2 + (map == null ? 0 : map.hashCode())) * 31;
            boolean z = this.granted;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int i2 = (hashCode3 + i) * 31;
            String str2 = this.detailResult;
            return i2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            String str = this.callbackId;
            String str2 = this.permission;
            Map<String, String> map = this.customArgs;
            boolean z = this.granted;
            String str3 = this.detailResult;
            StringBuilder m34593k = AbstractC13186t92.m34593k("InvokeJSPermissionCallback(callbackId=", str, ", permission=", str2, ", customArgs=");
            m34593k.append(map);
            m34593k.append(", granted=");
            m34593k.append(z);
            m34593k.append(", detailResult=");
            return AbstractC0804Lz.m4595l(str3, ")", m34593k);
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$InvokeJSPurchaseCallback;", "Lcom/adapty/ui/internal/store/Effect;", "callbackId", "", InAppPurchaseMetaData.KEY_PRODUCT_ID, "result", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getProductId", "getResult", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class InvokeJSPurchaseCallback implements Effect {
        public static final int $stable = 0;
        private final String callbackId;
        private final String productId;
        private final String result;

        public InvokeJSPurchaseCallback(String str, String str2, String str3) {
            AbstractC10379bz0.m10865q(str, "callbackId");
            AbstractC10379bz0.m10865q(str2, InAppPurchaseMetaData.KEY_PRODUCT_ID);
            AbstractC10379bz0.m10865q(str3, "result");
            this.callbackId = str;
            this.productId = str2;
            this.result = str3;
        }

        public static /* synthetic */ InvokeJSPurchaseCallback copy$default(InvokeJSPurchaseCallback invokeJSPurchaseCallback, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = invokeJSPurchaseCallback.callbackId;
            }
            if ((i & 2) != 0) {
                str2 = invokeJSPurchaseCallback.productId;
            }
            if ((i & 4) != 0) {
                str3 = invokeJSPurchaseCallback.result;
            }
            return invokeJSPurchaseCallback.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getResult() {
            return this.result;
        }

        public final InvokeJSPurchaseCallback copy(String callbackId, String productId, String result) {
            AbstractC10379bz0.m10865q(callbackId, "callbackId");
            AbstractC10379bz0.m10865q(productId, InAppPurchaseMetaData.KEY_PRODUCT_ID);
            AbstractC10379bz0.m10865q(result, "result");
            return new InvokeJSPurchaseCallback(callbackId, productId, result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvokeJSPurchaseCallback)) {
                return false;
            }
            InvokeJSPurchaseCallback invokeJSPurchaseCallback = (InvokeJSPurchaseCallback) other;
            return AbstractC10379bz0.m10859k(this.callbackId, invokeJSPurchaseCallback.callbackId) && AbstractC10379bz0.m10859k(this.productId, invokeJSPurchaseCallback.productId) && AbstractC10379bz0.m10859k(this.result, invokeJSPurchaseCallback.result);
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public final String getProductId() {
            return this.productId;
        }

        public final String getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode() + AbstractC13186t92.m34585c(this.callbackId.hashCode() * 31, 31, this.productId);
        }

        public String toString() {
            return AbstractC0804Lz.m4595l(this.result, ")", AbstractC13186t92.m34593k("InvokeJSPurchaseCallback(callbackId=", this.callbackId, ", productId=", this.productId, ", result="));
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$InvokeJSRestoreCallback;", "Lcom/adapty/ui/internal/store/Effect;", "callbackId", "", "result", "(Ljava/lang/String;Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getResult", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class InvokeJSRestoreCallback implements Effect {
        public static final int $stable = 0;
        private final String callbackId;
        private final String result;

        public InvokeJSRestoreCallback(String str, String str2) {
            AbstractC10379bz0.m10865q(str, "callbackId");
            AbstractC10379bz0.m10865q(str2, "result");
            this.callbackId = str;
            this.result = str2;
        }

        public static /* synthetic */ InvokeJSRestoreCallback copy$default(InvokeJSRestoreCallback invokeJSRestoreCallback, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = invokeJSRestoreCallback.callbackId;
            }
            if ((i & 2) != 0) {
                str2 = invokeJSRestoreCallback.result;
            }
            return invokeJSRestoreCallback.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getResult() {
            return this.result;
        }

        public final InvokeJSRestoreCallback copy(String callbackId, String result) {
            AbstractC10379bz0.m10865q(callbackId, "callbackId");
            AbstractC10379bz0.m10865q(result, "result");
            return new InvokeJSRestoreCallback(callbackId, result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvokeJSRestoreCallback)) {
                return false;
            }
            InvokeJSRestoreCallback invokeJSRestoreCallback = (InvokeJSRestoreCallback) other;
            return AbstractC10379bz0.m10859k(this.callbackId, invokeJSRestoreCallback.callbackId) && AbstractC10379bz0.m10859k(this.result, invokeJSRestoreCallback.result);
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public final String getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode() + (this.callbackId.hashCode() * 31);
        }

        public String toString() {
            return AbstractC0804Lz.m4594k("InvokeJSRestoreCallback(callbackId=", this.callbackId, ", result=", this.result, ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$InvokeTimerCallback;", "Lcom/adapty/ui/internal/store/Effect;", "timerId", "", "(Ljava/lang/String;)V", "getTimerId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class InvokeTimerCallback implements Effect {
        public static final int $stable = 0;
        private final String timerId;

        public InvokeTimerCallback(String str) {
            AbstractC10379bz0.m10865q(str, "timerId");
            this.timerId = str;
        }

        public static /* synthetic */ InvokeTimerCallback copy$default(InvokeTimerCallback invokeTimerCallback, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = invokeTimerCallback.timerId;
            }
            return invokeTimerCallback.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTimerId() {
            return this.timerId;
        }

        public final InvokeTimerCallback copy(String timerId) {
            AbstractC10379bz0.m10865q(timerId, "timerId");
            return new InvokeTimerCallback(timerId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InvokeTimerCallback) && AbstractC10379bz0.m10859k(this.timerId, ((InvokeTimerCallback) other).timerId);
        }

        public final String getTimerId() {
            return this.timerId;
        }

        public int hashCode() {
            return this.timerId.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("InvokeTimerCallback(timerId=", this.timerId, ")");
        }
    }

    @Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$LoadProducts;", "Lcom/adapty/ui/internal/store/Effect;", "flow", "Lcom/adapty/models/AdaptyFlow;", "failureCallback", "Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;", "(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;)V", "getFailureCallback", "()Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;", "getFlow", "()Lcom/adapty/models/AdaptyFlow;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class LoadProducts implements Effect {
        public static final int $stable = 8;
        private final ProductLoadingFailureCallback failureCallback;
        private final AdaptyFlow flow;

        public LoadProducts(AdaptyFlow adaptyFlow, ProductLoadingFailureCallback productLoadingFailureCallback) {
            AbstractC10379bz0.m10865q(adaptyFlow, "flow");
            AbstractC10379bz0.m10865q(productLoadingFailureCallback, "failureCallback");
            this.flow = adaptyFlow;
            this.failureCallback = productLoadingFailureCallback;
        }

        public static /* synthetic */ LoadProducts copy$default(LoadProducts loadProducts, AdaptyFlow adaptyFlow, ProductLoadingFailureCallback productLoadingFailureCallback, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyFlow = loadProducts.flow;
            }
            if ((i & 2) != 0) {
                productLoadingFailureCallback = loadProducts.failureCallback;
            }
            return loadProducts.copy(adaptyFlow, productLoadingFailureCallback);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyFlow getFlow() {
            return this.flow;
        }

        /* renamed from: component2, reason: from getter */
        public final ProductLoadingFailureCallback getFailureCallback() {
            return this.failureCallback;
        }

        public final LoadProducts copy(AdaptyFlow flow, ProductLoadingFailureCallback failureCallback) {
            AbstractC10379bz0.m10865q(flow, "flow");
            AbstractC10379bz0.m10865q(failureCallback, "failureCallback");
            return new LoadProducts(flow, failureCallback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadProducts)) {
                return false;
            }
            LoadProducts loadProducts = (LoadProducts) other;
            return AbstractC10379bz0.m10859k(this.flow, loadProducts.flow) && AbstractC10379bz0.m10859k(this.failureCallback, loadProducts.failureCallback);
        }

        public final ProductLoadingFailureCallback getFailureCallback() {
            return this.failureCallback;
        }

        public final AdaptyFlow getFlow() {
            return this.flow;
        }

        public int hashCode() {
            return this.failureCallback.hashCode() + (this.flow.hashCode() * 31);
        }

        public String toString() {
            return "LoadProducts(flow=" + this.flow + ", failureCallback=" + this.failureCallback + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$LoadRemoteImage;", "Lcom/adapty/ui/internal/store/Effect;", "remoteImage", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;", "assetId", "", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getRemoteImage", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class LoadRemoteImage implements Effect {
        public static final int $stable = 0;
        private final String assetId;
        private final AdaptyUI.FlowConfiguration.Asset.RemoteImage remoteImage;

        public LoadRemoteImage(AdaptyUI.FlowConfiguration.Asset.RemoteImage remoteImage, String str) {
            AbstractC10379bz0.m10865q(remoteImage, "remoteImage");
            AbstractC10379bz0.m10865q(str, "assetId");
            this.remoteImage = remoteImage;
            this.assetId = str;
        }

        public static /* synthetic */ LoadRemoteImage copy$default(LoadRemoteImage loadRemoteImage, AdaptyUI.FlowConfiguration.Asset.RemoteImage remoteImage, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                remoteImage = loadRemoteImage.remoteImage;
            }
            if ((i & 2) != 0) {
                str = loadRemoteImage.assetId;
            }
            return loadRemoteImage.copy(remoteImage, str);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyUI.FlowConfiguration.Asset.RemoteImage getRemoteImage() {
            return this.remoteImage;
        }

        /* renamed from: component2, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        public final LoadRemoteImage copy(AdaptyUI.FlowConfiguration.Asset.RemoteImage remoteImage, String assetId) {
            AbstractC10379bz0.m10865q(remoteImage, "remoteImage");
            AbstractC10379bz0.m10865q(assetId, "assetId");
            return new LoadRemoteImage(remoteImage, assetId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadRemoteImage)) {
                return false;
            }
            LoadRemoteImage loadRemoteImage = (LoadRemoteImage) other;
            return AbstractC10379bz0.m10859k(this.remoteImage, loadRemoteImage.remoteImage) && AbstractC10379bz0.m10859k(this.assetId, loadRemoteImage.assetId);
        }

        public final String getAssetId() {
            return this.assetId;
        }

        public final AdaptyUI.FlowConfiguration.Asset.RemoteImage getRemoteImage() {
            return this.remoteImage;
        }

        public int hashCode() {
            return this.assetId.hashCode() + (this.remoteImage.hashCode() * 31);
        }

        public String toString() {
            return "LoadRemoteImage(remoteImage=" + this.remoteImage + ", assetId=" + this.assetId + ")";
        }
    }

    @Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0\bHÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001d"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;", "Lcom/adapty/ui/internal/store/Effect;", "flow", "Lcom/adapty/models/AdaptyFlow;", "viewConfigurationId", "", "name", "params", "", "", "(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getFlow", "()Lcom/adapty/models/AdaptyFlow;", "getName", "()Ljava/lang/String;", "getParams", "()Ljava/util/Map;", "getViewConfigurationId", "component1", "component2", "component3", "component4", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class LogFlowEvent implements Effect {
        public static final int $stable = 8;
        private final AdaptyFlow flow;
        private final String name;
        private final Map<String, Object> params;
        private final String viewConfigurationId;

        public LogFlowEvent(AdaptyFlow adaptyFlow, String str, String str2, Map<String, ? extends Object> map) {
            AbstractC10379bz0.m10865q(adaptyFlow, "flow");
            AbstractC10379bz0.m10865q(str, "viewConfigurationId");
            AbstractC10379bz0.m10865q(str2, "name");
            AbstractC10379bz0.m10865q(map, "params");
            this.flow = adaptyFlow;
            this.viewConfigurationId = str;
            this.name = str2;
            this.params = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LogFlowEvent copy$default(LogFlowEvent logFlowEvent, AdaptyFlow adaptyFlow, String str, String str2, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyFlow = logFlowEvent.flow;
            }
            if ((i & 2) != 0) {
                str = logFlowEvent.viewConfigurationId;
            }
            if ((i & 4) != 0) {
                str2 = logFlowEvent.name;
            }
            if ((i & 8) != 0) {
                map = logFlowEvent.params;
            }
            return logFlowEvent.copy(adaptyFlow, str, str2, map);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyFlow getFlow() {
            return this.flow;
        }

        /* renamed from: component2, reason: from getter */
        public final String getViewConfigurationId() {
            return this.viewConfigurationId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final Map<String, Object> component4() {
            return this.params;
        }

        public final LogFlowEvent copy(AdaptyFlow flow, String viewConfigurationId, String name, Map<String, ? extends Object> params) {
            AbstractC10379bz0.m10865q(flow, "flow");
            AbstractC10379bz0.m10865q(viewConfigurationId, "viewConfigurationId");
            AbstractC10379bz0.m10865q(name, "name");
            AbstractC10379bz0.m10865q(params, "params");
            return new LogFlowEvent(flow, viewConfigurationId, name, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LogFlowEvent)) {
                return false;
            }
            LogFlowEvent logFlowEvent = (LogFlowEvent) other;
            return AbstractC10379bz0.m10859k(this.flow, logFlowEvent.flow) && AbstractC10379bz0.m10859k(this.viewConfigurationId, logFlowEvent.viewConfigurationId) && AbstractC10379bz0.m10859k(this.name, logFlowEvent.name) && AbstractC10379bz0.m10859k(this.params, logFlowEvent.params);
        }

        public final AdaptyFlow getFlow() {
            return this.flow;
        }

        public final String getName() {
            return this.name;
        }

        public final Map<String, Object> getParams() {
            return this.params;
        }

        public final String getViewConfigurationId() {
            return this.viewConfigurationId;
        }

        public int hashCode() {
            return this.params.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.flow.hashCode() * 31, 31, this.viewConfigurationId), 31, this.name);
        }

        public String toString() {
            return "LogFlowEvent(flow=" + this.flow + ", viewConfigurationId=" + this.viewConfigurationId + ", name=" + this.name + ", params=" + this.params + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$LogShowFlow;", "Lcom/adapty/ui/internal/store/Effect;", "flow", "Lcom/adapty/models/AdaptyFlow;", "(Lcom/adapty/models/AdaptyFlow;)V", "getFlow", "()Lcom/adapty/models/AdaptyFlow;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class LogShowFlow implements Effect {
        public static final int $stable = 8;
        private final AdaptyFlow flow;

        public LogShowFlow(AdaptyFlow adaptyFlow) {
            AbstractC10379bz0.m10865q(adaptyFlow, "flow");
            this.flow = adaptyFlow;
        }

        public static /* synthetic */ LogShowFlow copy$default(LogShowFlow logShowFlow, AdaptyFlow adaptyFlow, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyFlow = logShowFlow.flow;
            }
            return logShowFlow.copy(adaptyFlow);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyFlow getFlow() {
            return this.flow;
        }

        public final LogShowFlow copy(AdaptyFlow flow) {
            AbstractC10379bz0.m10865q(flow, "flow");
            return new LogShowFlow(flow);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LogShowFlow) && AbstractC10379bz0.m10859k(this.flow, ((LogShowFlow) other).flow);
        }

        public final AdaptyFlow getFlow() {
            return this.flow;
        }

        public int hashCode() {
            return this.flow.hashCode();
        }

        public String toString() {
            return "LogShowFlow(flow=" + this.flow + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000e\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0082\u0001\u000e\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "Lcom/adapty/ui/internal/store/Effect;", "ActionPerformed", "AnalyticEvent", "FlowClosed", "FlowShown", "OnError", "ProductSelected", "PurchaseFailed", "PurchaseFinished", "PurchaseStarted", "RestoreFailed", "RestoreStarted", "RestoreSucceeded", "ShowAppRate", "ShowRequestPermission", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$AnalyticEvent;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$FlowClosed;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$FlowShown;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$OnError;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$ProductSelected;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFailed;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFinished;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseStarted;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreFailed;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreStarted;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreSucceeded;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowAppRate;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowRequestPermission;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface NotifyListener extends Effect {

        @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "action", "Lcom/adapty/ui/AdaptyUI$Action;", "(Lcom/adapty/ui/AdaptyUI$Action;)V", "getAction", "()Lcom/adapty/ui/AdaptyUI$Action;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class ActionPerformed implements NotifyListener {
            public static final int $stable = 0;
            private final AdaptyUI.Action action;

            public ActionPerformed(AdaptyUI.Action action) {
                AbstractC10379bz0.m10865q(action, "action");
                this.action = action;
            }

            public static /* synthetic */ ActionPerformed copy$default(ActionPerformed actionPerformed, AdaptyUI.Action action, int i, Object obj) {
                if ((i & 1) != 0) {
                    action = actionPerformed.action;
                }
                return actionPerformed.copy(action);
            }

            /* renamed from: component1, reason: from getter */
            public final AdaptyUI.Action getAction() {
                return this.action;
            }

            public final ActionPerformed copy(AdaptyUI.Action action) {
                AbstractC10379bz0.m10865q(action, "action");
                return new ActionPerformed(action);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ActionPerformed) && AbstractC10379bz0.m10859k(this.action, ((ActionPerformed) other).action);
            }

            public final AdaptyUI.Action getAction() {
                return this.action;
            }

            public int hashCode() {
                return this.action.hashCode();
            }

            public String toString() {
                return "ActionPerformed(action=" + this.action + ")";
            }
        }

        @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0003J+\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$AnalyticEvent;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "name", "", "params", "", "", "(Ljava/lang/String;Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "getParams", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class AnalyticEvent implements NotifyListener {
            public static final int $stable = 8;
            private final String name;
            private final Map<String, Object> params;

            public AnalyticEvent(String str, Map<String, ? extends Object> map) {
                AbstractC10379bz0.m10865q(str, "name");
                AbstractC10379bz0.m10865q(map, "params");
                this.name = str;
                this.params = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AnalyticEvent copy$default(AnalyticEvent analyticEvent, String str, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = analyticEvent.name;
                }
                if ((i & 2) != 0) {
                    map = analyticEvent.params;
                }
                return analyticEvent.copy(str, map);
            }

            /* renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            public final Map<String, Object> component2() {
                return this.params;
            }

            public final AnalyticEvent copy(String name, Map<String, ? extends Object> params) {
                AbstractC10379bz0.m10865q(name, "name");
                AbstractC10379bz0.m10865q(params, "params");
                return new AnalyticEvent(name, params);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AnalyticEvent)) {
                    return false;
                }
                AnalyticEvent analyticEvent = (AnalyticEvent) other;
                return AbstractC10379bz0.m10859k(this.name, analyticEvent.name) && AbstractC10379bz0.m10859k(this.params, analyticEvent.params);
            }

            public final String getName() {
                return this.name;
            }

            public final Map<String, Object> getParams() {
                return this.params;
            }

            public int hashCode() {
                return this.params.hashCode() + (this.name.hashCode() * 31);
            }

            public String toString() {
                return "AnalyticEvent(name=" + this.name + ", params=" + this.params + ")";
            }
        }

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$FlowClosed;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class FlowClosed implements NotifyListener {
            public static final int $stable = 0;
            public static final FlowClosed INSTANCE = new FlowClosed();

            private FlowClosed() {
            }
        }

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$FlowShown;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class FlowShown implements NotifyListener {
            public static final int $stable = 0;
            public static final FlowShown INSTANCE = new FlowShown();

            private FlowShown() {
            }
        }

        @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$OnError;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "error", "Lcom/adapty/errors/AdaptyError;", "(Lcom/adapty/errors/AdaptyError;)V", "getError", "()Lcom/adapty/errors/AdaptyError;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class OnError implements NotifyListener {
            public static final int $stable = 8;
            private final AdaptyError error;

            public OnError(AdaptyError adaptyError) {
                AbstractC10379bz0.m10865q(adaptyError, "error");
                this.error = adaptyError;
            }

            public static /* synthetic */ OnError copy$default(OnError onError, AdaptyError adaptyError, int i, Object obj) {
                if ((i & 1) != 0) {
                    adaptyError = onError.error;
                }
                return onError.copy(adaptyError);
            }

            /* renamed from: component1, reason: from getter */
            public final AdaptyError getError() {
                return this.error;
            }

            public final OnError copy(AdaptyError error) {
                AbstractC10379bz0.m10865q(error, "error");
                return new OnError(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnError) && AbstractC10379bz0.m10859k(this.error, ((OnError) other).error);
            }

            public final AdaptyError getError() {
                return this.error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "OnError(error=" + this.error + ")";
            }
        }

        @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$ProductSelected;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "(Lcom/adapty/models/AdaptyPaywallProduct;)V", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class ProductSelected implements NotifyListener {
            public static final int $stable = 8;
            private final AdaptyPaywallProduct product;

            public ProductSelected(AdaptyPaywallProduct adaptyPaywallProduct) {
                AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
                this.product = adaptyPaywallProduct;
            }

            public static /* synthetic */ ProductSelected copy$default(ProductSelected productSelected, AdaptyPaywallProduct adaptyPaywallProduct, int i, Object obj) {
                if ((i & 1) != 0) {
                    adaptyPaywallProduct = productSelected.product;
                }
                return productSelected.copy(adaptyPaywallProduct);
            }

            /* renamed from: component1, reason: from getter */
            public final AdaptyPaywallProduct getProduct() {
                return this.product;
            }

            public final ProductSelected copy(AdaptyPaywallProduct product) {
                AbstractC10379bz0.m10865q(product, "product");
                return new ProductSelected(product);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ProductSelected) && AbstractC10379bz0.m10859k(this.product, ((ProductSelected) other).product);
            }

            public final AdaptyPaywallProduct getProduct() {
                return this.product;
            }

            public int hashCode() {
                return this.product.hashCode();
            }

            public String toString() {
                return "ProductSelected(product=" + this.product + ")";
            }
        }

        @Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFailed;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "error", "Lcom/adapty/errors/AdaptyError;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;)V", "getError", "()Lcom/adapty/errors/AdaptyError;", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class PurchaseFailed implements NotifyListener {
            public static final int $stable = 8;
            private final AdaptyError error;
            private final AdaptyPaywallProduct product;

            public PurchaseFailed(AdaptyError adaptyError, AdaptyPaywallProduct adaptyPaywallProduct) {
                AbstractC10379bz0.m10865q(adaptyError, "error");
                AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
                this.error = adaptyError;
                this.product = adaptyPaywallProduct;
            }

            public static /* synthetic */ PurchaseFailed copy$default(PurchaseFailed purchaseFailed, AdaptyError adaptyError, AdaptyPaywallProduct adaptyPaywallProduct, int i, Object obj) {
                if ((i & 1) != 0) {
                    adaptyError = purchaseFailed.error;
                }
                if ((i & 2) != 0) {
                    adaptyPaywallProduct = purchaseFailed.product;
                }
                return purchaseFailed.copy(adaptyError, adaptyPaywallProduct);
            }

            /* renamed from: component1, reason: from getter */
            public final AdaptyError getError() {
                return this.error;
            }

            /* renamed from: component2, reason: from getter */
            public final AdaptyPaywallProduct getProduct() {
                return this.product;
            }

            public final PurchaseFailed copy(AdaptyError error, AdaptyPaywallProduct product) {
                AbstractC10379bz0.m10865q(error, "error");
                AbstractC10379bz0.m10865q(product, "product");
                return new PurchaseFailed(error, product);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PurchaseFailed)) {
                    return false;
                }
                PurchaseFailed purchaseFailed = (PurchaseFailed) other;
                return AbstractC10379bz0.m10859k(this.error, purchaseFailed.error) && AbstractC10379bz0.m10859k(this.product, purchaseFailed.product);
            }

            public final AdaptyError getError() {
                return this.error;
            }

            public final AdaptyPaywallProduct getProduct() {
                return this.product;
            }

            public int hashCode() {
                return this.product.hashCode() + (this.error.hashCode() * 31);
            }

            public String toString() {
                return "PurchaseFailed(error=" + this.error + ", product=" + this.product + ")";
            }
        }

        @Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFinished;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "result", "Lcom/adapty/models/AdaptyPurchaseResult;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;)V", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "getResult", "()Lcom/adapty/models/AdaptyPurchaseResult;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class PurchaseFinished implements NotifyListener {
            public static final int $stable = 8;
            private final AdaptyPaywallProduct product;
            private final AdaptyPurchaseResult result;

            public PurchaseFinished(AdaptyPurchaseResult adaptyPurchaseResult, AdaptyPaywallProduct adaptyPaywallProduct) {
                AbstractC10379bz0.m10865q(adaptyPurchaseResult, "result");
                AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
                this.result = adaptyPurchaseResult;
                this.product = adaptyPaywallProduct;
            }

            public static /* synthetic */ PurchaseFinished copy$default(PurchaseFinished purchaseFinished, AdaptyPurchaseResult adaptyPurchaseResult, AdaptyPaywallProduct adaptyPaywallProduct, int i, Object obj) {
                if ((i & 1) != 0) {
                    adaptyPurchaseResult = purchaseFinished.result;
                }
                if ((i & 2) != 0) {
                    adaptyPaywallProduct = purchaseFinished.product;
                }
                return purchaseFinished.copy(adaptyPurchaseResult, adaptyPaywallProduct);
            }

            /* renamed from: component1, reason: from getter */
            public final AdaptyPurchaseResult getResult() {
                return this.result;
            }

            /* renamed from: component2, reason: from getter */
            public final AdaptyPaywallProduct getProduct() {
                return this.product;
            }

            public final PurchaseFinished copy(AdaptyPurchaseResult result, AdaptyPaywallProduct product) {
                AbstractC10379bz0.m10865q(result, "result");
                AbstractC10379bz0.m10865q(product, "product");
                return new PurchaseFinished(result, product);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PurchaseFinished)) {
                    return false;
                }
                PurchaseFinished purchaseFinished = (PurchaseFinished) other;
                return AbstractC10379bz0.m10859k(this.result, purchaseFinished.result) && AbstractC10379bz0.m10859k(this.product, purchaseFinished.product);
            }

            public final AdaptyPaywallProduct getProduct() {
                return this.product;
            }

            public final AdaptyPurchaseResult getResult() {
                return this.result;
            }

            public int hashCode() {
                return this.product.hashCode() + (this.result.hashCode() * 31);
            }

            public String toString() {
                return "PurchaseFinished(result=" + this.result + ", product=" + this.product + ")";
            }
        }

        @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseStarted;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "(Lcom/adapty/models/AdaptyPaywallProduct;)V", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class PurchaseStarted implements NotifyListener {
            public static final int $stable = 8;
            private final AdaptyPaywallProduct product;

            public PurchaseStarted(AdaptyPaywallProduct adaptyPaywallProduct) {
                AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
                this.product = adaptyPaywallProduct;
            }

            public static /* synthetic */ PurchaseStarted copy$default(PurchaseStarted purchaseStarted, AdaptyPaywallProduct adaptyPaywallProduct, int i, Object obj) {
                if ((i & 1) != 0) {
                    adaptyPaywallProduct = purchaseStarted.product;
                }
                return purchaseStarted.copy(adaptyPaywallProduct);
            }

            /* renamed from: component1, reason: from getter */
            public final AdaptyPaywallProduct getProduct() {
                return this.product;
            }

            public final PurchaseStarted copy(AdaptyPaywallProduct product) {
                AbstractC10379bz0.m10865q(product, "product");
                return new PurchaseStarted(product);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PurchaseStarted) && AbstractC10379bz0.m10859k(this.product, ((PurchaseStarted) other).product);
            }

            public final AdaptyPaywallProduct getProduct() {
                return this.product;
            }

            public int hashCode() {
                return this.product.hashCode();
            }

            public String toString() {
                return "PurchaseStarted(product=" + this.product + ")";
            }
        }

        @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreFailed;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "error", "Lcom/adapty/errors/AdaptyError;", "(Lcom/adapty/errors/AdaptyError;)V", "getError", "()Lcom/adapty/errors/AdaptyError;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class RestoreFailed implements NotifyListener {
            public static final int $stable = 8;
            private final AdaptyError error;

            public RestoreFailed(AdaptyError adaptyError) {
                AbstractC10379bz0.m10865q(adaptyError, "error");
                this.error = adaptyError;
            }

            public static /* synthetic */ RestoreFailed copy$default(RestoreFailed restoreFailed, AdaptyError adaptyError, int i, Object obj) {
                if ((i & 1) != 0) {
                    adaptyError = restoreFailed.error;
                }
                return restoreFailed.copy(adaptyError);
            }

            /* renamed from: component1, reason: from getter */
            public final AdaptyError getError() {
                return this.error;
            }

            public final RestoreFailed copy(AdaptyError error) {
                AbstractC10379bz0.m10865q(error, "error");
                return new RestoreFailed(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RestoreFailed) && AbstractC10379bz0.m10859k(this.error, ((RestoreFailed) other).error);
            }

            public final AdaptyError getError() {
                return this.error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "RestoreFailed(error=" + this.error + ")";
            }
        }

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreStarted;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class RestoreStarted implements NotifyListener {
            public static final int $stable = 0;
            public static final RestoreStarted INSTANCE = new RestoreStarted();

            private RestoreStarted() {
            }
        }

        @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreSucceeded;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "profile", "Lcom/adapty/models/AdaptyProfile;", "(Lcom/adapty/models/AdaptyProfile;)V", "getProfile", "()Lcom/adapty/models/AdaptyProfile;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class RestoreSucceeded implements NotifyListener {
            public static final int $stable = 8;
            private final AdaptyProfile profile;

            public RestoreSucceeded(AdaptyProfile adaptyProfile) {
                AbstractC10379bz0.m10865q(adaptyProfile, "profile");
                this.profile = adaptyProfile;
            }

            public static /* synthetic */ RestoreSucceeded copy$default(RestoreSucceeded restoreSucceeded, AdaptyProfile adaptyProfile, int i, Object obj) {
                if ((i & 1) != 0) {
                    adaptyProfile = restoreSucceeded.profile;
                }
                return restoreSucceeded.copy(adaptyProfile);
            }

            /* renamed from: component1, reason: from getter */
            public final AdaptyProfile getProfile() {
                return this.profile;
            }

            public final RestoreSucceeded copy(AdaptyProfile profile) {
                AbstractC10379bz0.m10865q(profile, "profile");
                return new RestoreSucceeded(profile);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RestoreSucceeded) && AbstractC10379bz0.m10859k(this.profile, ((RestoreSucceeded) other).profile);
            }

            public final AdaptyProfile getProfile() {
                return this.profile;
            }

            public int hashCode() {
                return this.profile.hashCode();
            }

            public String toString() {
                return "RestoreSucceeded(profile=" + this.profile + ")";
            }
        }

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowAppRate;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class ShowAppRate implements NotifyListener {
            public static final int $stable = 0;
            public static final ShowAppRate INSTANCE = new ShowAppRate();

            private ShowAppRate() {
            }
        }

        @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowRequestPermission;", "Lcom/adapty/ui/internal/store/Effect$NotifyListener;", AdaptyUiEventListener.PERMISSION, "", "customArgs", "", "callbackId", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getCustomArgs", "()Ljava/util/Map;", "getPermission", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class ShowRequestPermission implements NotifyListener {
            public static final int $stable = 8;
            private final String callbackId;
            private final Map<String, String> customArgs;
            private final String permission;

            public ShowRequestPermission(String str, Map<String, String> map, String str2) {
                this.permission = str;
                this.customArgs = map;
                this.callbackId = str2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ShowRequestPermission copy$default(ShowRequestPermission showRequestPermission, String str, Map map, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = showRequestPermission.permission;
                }
                if ((i & 2) != 0) {
                    map = showRequestPermission.customArgs;
                }
                if ((i & 4) != 0) {
                    str2 = showRequestPermission.callbackId;
                }
                return showRequestPermission.copy(str, map, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getPermission() {
                return this.permission;
            }

            public final Map<String, String> component2() {
                return this.customArgs;
            }

            /* renamed from: component3, reason: from getter */
            public final String getCallbackId() {
                return this.callbackId;
            }

            public final ShowRequestPermission copy(String permission, Map<String, String> customArgs, String callbackId) {
                return new ShowRequestPermission(permission, customArgs, callbackId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ShowRequestPermission)) {
                    return false;
                }
                ShowRequestPermission showRequestPermission = (ShowRequestPermission) other;
                return AbstractC10379bz0.m10859k(this.permission, showRequestPermission.permission) && AbstractC10379bz0.m10859k(this.customArgs, showRequestPermission.customArgs) && AbstractC10379bz0.m10859k(this.callbackId, showRequestPermission.callbackId);
            }

            public final String getCallbackId() {
                return this.callbackId;
            }

            public final Map<String, String> getCustomArgs() {
                return this.customArgs;
            }

            public final String getPermission() {
                return this.permission;
            }

            public int hashCode() {
                String str = this.permission;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                Map<String, String> map = this.customArgs;
                int hashCode2 = (hashCode + (map == null ? 0 : map.hashCode())) * 31;
                String str2 = this.callbackId;
                return hashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                String str = this.permission;
                Map<String, String> map = this.customArgs;
                String str2 = this.callbackId;
                StringBuilder sb = new StringBuilder("ShowRequestPermission(permission=");
                sb.append(str);
                sb.append(", customArgs=");
                sb.append(map);
                sb.append(", callbackId=");
                return AbstractC0804Lz.m4595l(str2, ")", sb);
            }
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u000b\f\rB\u0017\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0003\u000e\u000f\u0010¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;", "Lcom/adapty/ui/internal/store/Effect;", "message", "", "level", "Lcom/adapty/utils/AdaptyLogLevel;", "(Ljava/lang/String;Lcom/adapty/utils/AdaptyLogLevel;)V", "getLevel", "()Lcom/adapty/utils/AdaptyLogLevel;", "getMessage", "()Ljava/lang/String;", "HandlerInFullMode", "MissingHandler", "MissingRestoreHandler", "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$HandlerInFullMode;", "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingHandler;", "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class ObserverModeWarning implements Effect {
        public static final int $stable = 8;
        private final AdaptyLogLevel level;
        private final String message;

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$HandlerInFullMode;", "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class HandlerInFullMode extends ObserverModeWarning {
            public static final int $stable = 0;
            public static final HandlerInFullMode INSTANCE = new HandlerInFullMode();

            private HandlerInFullMode() {
                super("You should not pass observerModeHandler if you're using Adapty in Full Mode", AdaptyLogLevel.WARN, null);
            }
        }

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingHandler;", "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class MissingHandler extends ObserverModeWarning {
            public static final int $stable = 0;
            public static final MissingHandler INSTANCE = new MissingHandler();

            private MissingHandler() {
                super("In order to handle purchases in Observer Mode enabled, provide the observerModeHandler!", AdaptyLogLevel.WARN, null);
            }
        }

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;", "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class MissingRestoreHandler extends ObserverModeWarning {
            public static final int $stable = 0;
            public static final MissingRestoreHandler INSTANCE = new MissingRestoreHandler();

            private MissingRestoreHandler() {
                super("To handle restore manually in Observer Mode, implement getRestoreHandler() in observerModeHandler", AdaptyLogLevel.VERBOSE, null);
            }
        }

        public /* synthetic */ ObserverModeWarning(String str, AdaptyLogLevel adaptyLogLevel, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, adaptyLogLevel);
        }

        public final AdaptyLogLevel getLevel() {
            return this.level;
        }

        public final String getMessage() {
            return this.message;
        }

        private ObserverModeWarning(String str, AdaptyLogLevel adaptyLogLevel) {
            this.message = str;
            this.level = adaptyLogLevel;
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$PreviewPurchase;", "Lcom/adapty/ui/internal/store/Effect;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "callbackId", "(Ljava/lang/String;Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getProductId", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class PreviewPurchase implements Effect {
        public static final int $stable = 0;
        private final String callbackId;
        private final String productId;

        public PreviewPurchase(String str, String str2) {
            AbstractC10379bz0.m10865q(str, InAppPurchaseMetaData.KEY_PRODUCT_ID);
            this.productId = str;
            this.callbackId = str2;
        }

        public static /* synthetic */ PreviewPurchase copy$default(PreviewPurchase previewPurchase, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = previewPurchase.productId;
            }
            if ((i & 2) != 0) {
                str2 = previewPurchase.callbackId;
            }
            return previewPurchase.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        public final PreviewPurchase copy(String productId, String callbackId) {
            AbstractC10379bz0.m10865q(productId, InAppPurchaseMetaData.KEY_PRODUCT_ID);
            return new PreviewPurchase(productId, callbackId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreviewPurchase)) {
                return false;
            }
            PreviewPurchase previewPurchase = (PreviewPurchase) other;
            return AbstractC10379bz0.m10859k(this.productId, previewPurchase.productId) && AbstractC10379bz0.m10859k(this.callbackId, previewPurchase.callbackId);
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            int hashCode = this.productId.hashCode() * 31;
            String str = this.callbackId;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return AbstractC0804Lz.m4594k("PreviewPurchase(productId=", this.productId, ", callbackId=", this.callbackId, ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$PreviewRestore;", "Lcom/adapty/ui/internal/store/Effect;", "callbackId", "", "(Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class PreviewRestore implements Effect {
        public static final int $stable = 0;
        private final String callbackId;

        public PreviewRestore(String str) {
            this.callbackId = str;
        }

        public static /* synthetic */ PreviewRestore copy$default(PreviewRestore previewRestore, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = previewRestore.callbackId;
            }
            return previewRestore.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        public final PreviewRestore copy(String callbackId) {
            return new PreviewRestore(callbackId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PreviewRestore) && AbstractC10379bz0.m10859k(this.callbackId, ((PreviewRestore) other).callbackId);
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public int hashCode() {
            String str = this.callbackId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("PreviewRestore(callbackId=", this.callbackId, ")");
        }
    }

    @Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\nJ6\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$PublishCustomEvents;", "Lcom/adapty/ui/internal/store/Effect;", "eventIds", "", "", "instanceId", "epoch", "", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;)V", "getEpoch", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEventIds", "()Ljava/util/List;", "getInstanceId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;)Lcom/adapty/ui/internal/store/Effect$PublishCustomEvents;", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class PublishCustomEvents implements Effect {
        public static final int $stable = 8;
        private final Long epoch;
        private final List<String> eventIds;
        private final String instanceId;

        public PublishCustomEvents(List<String> list, String str, Long l) {
            AbstractC10379bz0.m10865q(list, "eventIds");
            this.eventIds = list;
            this.instanceId = str;
            this.epoch = l;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PublishCustomEvents copy$default(PublishCustomEvents publishCustomEvents, List list, String str, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                list = publishCustomEvents.eventIds;
            }
            if ((i & 2) != 0) {
                str = publishCustomEvents.instanceId;
            }
            if ((i & 4) != 0) {
                l = publishCustomEvents.epoch;
            }
            return publishCustomEvents.copy(list, str, l);
        }

        public final List<String> component1() {
            return this.eventIds;
        }

        /* renamed from: component2, reason: from getter */
        public final String getInstanceId() {
            return this.instanceId;
        }

        /* renamed from: component3, reason: from getter */
        public final Long getEpoch() {
            return this.epoch;
        }

        public final PublishCustomEvents copy(List<String> eventIds, String instanceId, Long epoch) {
            AbstractC10379bz0.m10865q(eventIds, "eventIds");
            return new PublishCustomEvents(eventIds, instanceId, epoch);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PublishCustomEvents)) {
                return false;
            }
            PublishCustomEvents publishCustomEvents = (PublishCustomEvents) other;
            return AbstractC10379bz0.m10859k(this.eventIds, publishCustomEvents.eventIds) && AbstractC10379bz0.m10859k(this.instanceId, publishCustomEvents.instanceId) && AbstractC10379bz0.m10859k(this.epoch, publishCustomEvents.epoch);
        }

        public final Long getEpoch() {
            return this.epoch;
        }

        public final List<String> getEventIds() {
            return this.eventIds;
        }

        public final String getInstanceId() {
            return this.instanceId;
        }

        public int hashCode() {
            int hashCode = this.eventIds.hashCode() * 31;
            String str = this.instanceId;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Long l = this.epoch;
            return hashCode2 + (l != null ? l.hashCode() : 0);
        }

        public String toString() {
            return "PublishCustomEvents(eventIds=" + this.eventIds + ", instanceId=" + this.instanceId + ", epoch=" + this.epoch + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$RefreshStateCache;", "Lcom/adapty/ui/internal/store/Effect;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class RefreshStateCache implements Effect {
        public static final int $stable = 0;
        public static final RefreshStateCache INSTANCE = new RefreshStateCache();

        private RefreshStateCache() {
        }
    }

    @Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;", "Lcom/adapty/ui/internal/store/Effect;", "timerId", "", "durationSeconds", "", "behavior", "placementId", "timerResolver", "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;)V", "getBehavior", "()Ljava/lang/String;", "getDurationSeconds", "()J", "getPlacementId", "getTimerId", "getTimerResolver", "()Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class ResolveTimerCommand implements Effect {
        public static final int $stable = 8;
        private final String behavior;
        private final long durationSeconds;
        private final String placementId;
        private final String timerId;
        private final AdaptyUiTimerResolver timerResolver;

        public ResolveTimerCommand(String str, long j, String str2, String str3, AdaptyUiTimerResolver adaptyUiTimerResolver) {
            AbstractC10379bz0.m10865q(str, "timerId");
            AbstractC10379bz0.m10865q(str2, "behavior");
            AbstractC10379bz0.m10865q(str3, "placementId");
            AbstractC10379bz0.m10865q(adaptyUiTimerResolver, "timerResolver");
            this.timerId = str;
            this.durationSeconds = j;
            this.behavior = str2;
            this.placementId = str3;
            this.timerResolver = adaptyUiTimerResolver;
        }

        public static /* synthetic */ ResolveTimerCommand copy$default(ResolveTimerCommand resolveTimerCommand, String str, long j, String str2, String str3, AdaptyUiTimerResolver adaptyUiTimerResolver, int i, Object obj) {
            if ((i & 1) != 0) {
                str = resolveTimerCommand.timerId;
            }
            if ((i & 2) != 0) {
                j = resolveTimerCommand.durationSeconds;
            }
            if ((i & 4) != 0) {
                str2 = resolveTimerCommand.behavior;
            }
            if ((i & 8) != 0) {
                str3 = resolveTimerCommand.placementId;
            }
            if ((i & 16) != 0) {
                adaptyUiTimerResolver = resolveTimerCommand.timerResolver;
            }
            AdaptyUiTimerResolver adaptyUiTimerResolver2 = adaptyUiTimerResolver;
            String str4 = str2;
            return resolveTimerCommand.copy(str, j, str4, str3, adaptyUiTimerResolver2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTimerId() {
            return this.timerId;
        }

        /* renamed from: component2, reason: from getter */
        public final long getDurationSeconds() {
            return this.durationSeconds;
        }

        /* renamed from: component3, reason: from getter */
        public final String getBehavior() {
            return this.behavior;
        }

        /* renamed from: component4, reason: from getter */
        public final String getPlacementId() {
            return this.placementId;
        }

        /* renamed from: component5, reason: from getter */
        public final AdaptyUiTimerResolver getTimerResolver() {
            return this.timerResolver;
        }

        public final ResolveTimerCommand copy(String timerId, long durationSeconds, String behavior, String placementId, AdaptyUiTimerResolver timerResolver) {
            AbstractC10379bz0.m10865q(timerId, "timerId");
            AbstractC10379bz0.m10865q(behavior, "behavior");
            AbstractC10379bz0.m10865q(placementId, "placementId");
            AbstractC10379bz0.m10865q(timerResolver, "timerResolver");
            return new ResolveTimerCommand(timerId, durationSeconds, behavior, placementId, timerResolver);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResolveTimerCommand)) {
                return false;
            }
            ResolveTimerCommand resolveTimerCommand = (ResolveTimerCommand) other;
            return AbstractC10379bz0.m10859k(this.timerId, resolveTimerCommand.timerId) && this.durationSeconds == resolveTimerCommand.durationSeconds && AbstractC10379bz0.m10859k(this.behavior, resolveTimerCommand.behavior) && AbstractC10379bz0.m10859k(this.placementId, resolveTimerCommand.placementId) && AbstractC10379bz0.m10859k(this.timerResolver, resolveTimerCommand.timerResolver);
        }

        public final String getBehavior() {
            return this.behavior;
        }

        public final long getDurationSeconds() {
            return this.durationSeconds;
        }

        public final String getPlacementId() {
            return this.placementId;
        }

        public final String getTimerId() {
            return this.timerId;
        }

        public final AdaptyUiTimerResolver getTimerResolver() {
            return this.timerResolver;
        }

        public int hashCode() {
            return this.timerResolver.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC9327Mm1.m4799f(this.timerId.hashCode() * 31, 31, this.durationSeconds), 31, this.behavior), 31, this.placementId);
        }

        public String toString() {
            String str = this.timerId;
            long j = this.durationSeconds;
            String str2 = this.behavior;
            String str3 = this.placementId;
            AdaptyUiTimerResolver adaptyUiTimerResolver = this.timerResolver;
            StringBuilder sb = new StringBuilder("ResolveTimerCommand(timerId=");
            sb.append(str);
            sb.append(", durationSeconds=");
            sb.append(j);
            AbstractC8323vk.m35210u(sb, ", behavior=", str2, ", placementId=", str3);
            sb.append(", timerResolver=");
            sb.append(adaptyUiTimerResolver);
            sb.append(")");
            return sb.toString();
        }
    }

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$ScheduleTimerCallback;", "Lcom/adapty/ui/internal/store/Effect;", "timerId", "", "delayMs", "", "(Ljava/lang/String;J)V", "getDelayMs", "()J", "getTimerId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class ScheduleTimerCallback implements Effect {
        public static final int $stable = 0;
        private final long delayMs;
        private final String timerId;

        public ScheduleTimerCallback(String str, long j) {
            AbstractC10379bz0.m10865q(str, "timerId");
            this.timerId = str;
            this.delayMs = j;
        }

        public static /* synthetic */ ScheduleTimerCallback copy$default(ScheduleTimerCallback scheduleTimerCallback, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = scheduleTimerCallback.timerId;
            }
            if ((i & 2) != 0) {
                j = scheduleTimerCallback.delayMs;
            }
            return scheduleTimerCallback.copy(str, j);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTimerId() {
            return this.timerId;
        }

        /* renamed from: component2, reason: from getter */
        public final long getDelayMs() {
            return this.delayMs;
        }

        public final ScheduleTimerCallback copy(String timerId, long delayMs) {
            AbstractC10379bz0.m10865q(timerId, "timerId");
            return new ScheduleTimerCallback(timerId, delayMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScheduleTimerCallback)) {
                return false;
            }
            ScheduleTimerCallback scheduleTimerCallback = (ScheduleTimerCallback) other;
            return AbstractC10379bz0.m10859k(this.timerId, scheduleTimerCallback.timerId) && this.delayMs == scheduleTimerCallback.delayMs;
        }

        public final long getDelayMs() {
            return this.delayMs;
        }

        public final String getTimerId() {
            return this.timerId;
        }

        public int hashCode() {
            return Long.hashCode(this.delayMs) + (this.timerId.hashCode() * 31);
        }

        public String toString() {
            return "ScheduleTimerCallback(timerId=" + this.timerId + ", delayMs=" + this.delayMs + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$SendSDKEvent;", "Lcom/adapty/ui/internal/store/Effect;", "()V", "DidPurchase", "DidRestorePurchases", "ProductsLoaded", "WillPurchase", "WillRestorePurchases", "Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidPurchase;", "Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidRestorePurchases;", "Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$ProductsLoaded;", "Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillPurchase;", "Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillRestorePurchases;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class SendSDKEvent implements Effect {
        public static final int $stable = 0;

        @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidPurchase;", "Lcom/adapty/ui/internal/store/Effect$SendSDKEvent;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "result", "(Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getResult", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class DidPurchase extends SendSDKEvent {
            public static final int $stable = 0;
            private final String productId;
            private final String result;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DidPurchase(String str, String str2) {
                super(null);
                AbstractC10379bz0.m10865q(str, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                AbstractC10379bz0.m10865q(str2, "result");
                this.productId = str;
                this.result = str2;
            }

            public static /* synthetic */ DidPurchase copy$default(DidPurchase didPurchase, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = didPurchase.productId;
                }
                if ((i & 2) != 0) {
                    str2 = didPurchase.result;
                }
                return didPurchase.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            /* renamed from: component2, reason: from getter */
            public final String getResult() {
                return this.result;
            }

            public final DidPurchase copy(String productId, String result) {
                AbstractC10379bz0.m10865q(productId, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                AbstractC10379bz0.m10865q(result, "result");
                return new DidPurchase(productId, result);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DidPurchase)) {
                    return false;
                }
                DidPurchase didPurchase = (DidPurchase) other;
                return AbstractC10379bz0.m10859k(this.productId, didPurchase.productId) && AbstractC10379bz0.m10859k(this.result, didPurchase.result);
            }

            public final String getProductId() {
                return this.productId;
            }

            public final String getResult() {
                return this.result;
            }

            public int hashCode() {
                return this.result.hashCode() + (this.productId.hashCode() * 31);
            }

            public String toString() {
                return AbstractC0804Lz.m4594k("DidPurchase(productId=", this.productId, ", result=", this.result, ")");
            }
        }

        @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidRestorePurchases;", "Lcom/adapty/ui/internal/store/Effect$SendSDKEvent;", "result", "", "(Ljava/lang/String;)V", "getResult", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class DidRestorePurchases extends SendSDKEvent {
            public static final int $stable = 0;
            private final String result;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DidRestorePurchases(String str) {
                super(null);
                AbstractC10379bz0.m10865q(str, "result");
                this.result = str;
            }

            public static /* synthetic */ DidRestorePurchases copy$default(DidRestorePurchases didRestorePurchases, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = didRestorePurchases.result;
                }
                return didRestorePurchases.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getResult() {
                return this.result;
            }

            public final DidRestorePurchases copy(String result) {
                AbstractC10379bz0.m10865q(result, "result");
                return new DidRestorePurchases(result);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DidRestorePurchases) && AbstractC10379bz0.m10859k(this.result, ((DidRestorePurchases) other).result);
            }

            public final String getResult() {
                return this.result;
            }

            public int hashCode() {
                return this.result.hashCode();
            }

            public String toString() {
                return AbstractC8323vk.m35203n("DidRestorePurchases(result=", this.result, ")");
            }
        }

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$ProductsLoaded;", "Lcom/adapty/ui/internal/store/Effect$SendSDKEvent;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class ProductsLoaded extends SendSDKEvent {
            public static final int $stable = 0;
            public static final ProductsLoaded INSTANCE = new ProductsLoaded();

            private ProductsLoaded() {
                super(null);
            }
        }

        @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillPurchase;", "Lcom/adapty/ui/internal/store/Effect$SendSDKEvent;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "(Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class WillPurchase extends SendSDKEvent {
            public static final int $stable = 0;
            private final String productId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WillPurchase(String str) {
                super(null);
                AbstractC10379bz0.m10865q(str, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                this.productId = str;
            }

            public static /* synthetic */ WillPurchase copy$default(WillPurchase willPurchase, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = willPurchase.productId;
                }
                return willPurchase.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            public final WillPurchase copy(String productId) {
                AbstractC10379bz0.m10865q(productId, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                return new WillPurchase(productId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WillPurchase) && AbstractC10379bz0.m10859k(this.productId, ((WillPurchase) other).productId);
            }

            public final String getProductId() {
                return this.productId;
            }

            public int hashCode() {
                return this.productId.hashCode();
            }

            public String toString() {
                return AbstractC8323vk.m35203n("WillPurchase(productId=", this.productId, ")");
            }
        }

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillRestorePurchases;", "Lcom/adapty/ui/internal/store/Effect$SendSDKEvent;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class WillRestorePurchases extends SendSDKEvent {
            public static final int $stable = 0;
            public static final WillRestorePurchases INSTANCE = new WillRestorePurchases();

            private WillRestorePurchases() {
                super(null);
            }
        }

        public /* synthetic */ SendSDKEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private SendSDKEvent() {
        }
    }

    @Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$SetJSValue;", "Lcom/adapty/ui/internal/store/Effect;", "binding", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "value", "", "screen", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;)V", "getBinding", "()Lcom/adapty/ui/internal/utils/TwoWayBinding;", "getScreen", "()Lcom/adapty/ui/internal/ui/NavigationEntry;", "getValue", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class SetJSValue implements Effect {
        public static final int $stable = 8;
        private final TwoWayBinding binding;
        private final NavigationEntry screen;
        private final Object value;

        public SetJSValue(TwoWayBinding twoWayBinding, Object obj, NavigationEntry navigationEntry) {
            AbstractC10379bz0.m10865q(twoWayBinding, "binding");
            AbstractC10379bz0.m10865q(navigationEntry, "screen");
            this.binding = twoWayBinding;
            this.value = obj;
            this.screen = navigationEntry;
        }

        public static /* synthetic */ SetJSValue copy$default(SetJSValue setJSValue, TwoWayBinding twoWayBinding, Object obj, NavigationEntry navigationEntry, int i, Object obj2) {
            if ((i & 1) != 0) {
                twoWayBinding = setJSValue.binding;
            }
            if ((i & 2) != 0) {
                obj = setJSValue.value;
            }
            if ((i & 4) != 0) {
                navigationEntry = setJSValue.screen;
            }
            return setJSValue.copy(twoWayBinding, obj, navigationEntry);
        }

        /* renamed from: component1, reason: from getter */
        public final TwoWayBinding getBinding() {
            return this.binding;
        }

        /* renamed from: component2, reason: from getter */
        public final Object getValue() {
            return this.value;
        }

        /* renamed from: component3, reason: from getter */
        public final NavigationEntry getScreen() {
            return this.screen;
        }

        public final SetJSValue copy(TwoWayBinding binding, Object value, NavigationEntry screen) {
            AbstractC10379bz0.m10865q(binding, "binding");
            AbstractC10379bz0.m10865q(screen, "screen");
            return new SetJSValue(binding, value, screen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetJSValue)) {
                return false;
            }
            SetJSValue setJSValue = (SetJSValue) other;
            return AbstractC10379bz0.m10859k(this.binding, setJSValue.binding) && AbstractC10379bz0.m10859k(this.value, setJSValue.value) && AbstractC10379bz0.m10859k(this.screen, setJSValue.screen);
        }

        public final TwoWayBinding getBinding() {
            return this.binding;
        }

        public final NavigationEntry getScreen() {
            return this.screen;
        }

        public final Object getValue() {
            return this.value;
        }

        public int hashCode() {
            int hashCode = this.binding.hashCode() * 31;
            Object obj = this.value;
            return this.screen.hashCode() + ((hashCode + (obj == null ? 0 : obj.hashCode())) * 31);
        }

        public String toString() {
            return "SetJSValue(binding=" + this.binding + ", value=" + this.value + ", screen=" + this.screen + ")";
        }
    }

    @Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;", "Lcom/adapty/ui/internal/store/Effect;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "params", "Lcom/adapty/models/AdaptyPurchaseParameters;", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPurchaseParameters;)V", "getParams", "()Lcom/adapty/models/AdaptyPurchaseParameters;", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class StartPurchaseFlow implements Effect {
        public static final int $stable = 8;
        private final AdaptyPurchaseParameters params;
        private final AdaptyPaywallProduct product;

        public StartPurchaseFlow(AdaptyPaywallProduct adaptyPaywallProduct, AdaptyPurchaseParameters adaptyPurchaseParameters) {
            AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
            AbstractC10379bz0.m10865q(adaptyPurchaseParameters, "params");
            this.product = adaptyPaywallProduct;
            this.params = adaptyPurchaseParameters;
        }

        public static /* synthetic */ StartPurchaseFlow copy$default(StartPurchaseFlow startPurchaseFlow, AdaptyPaywallProduct adaptyPaywallProduct, AdaptyPurchaseParameters adaptyPurchaseParameters, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyPaywallProduct = startPurchaseFlow.product;
            }
            if ((i & 2) != 0) {
                adaptyPurchaseParameters = startPurchaseFlow.params;
            }
            return startPurchaseFlow.copy(adaptyPaywallProduct, adaptyPurchaseParameters);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        /* renamed from: component2, reason: from getter */
        public final AdaptyPurchaseParameters getParams() {
            return this.params;
        }

        public final StartPurchaseFlow copy(AdaptyPaywallProduct product, AdaptyPurchaseParameters params) {
            AbstractC10379bz0.m10865q(product, "product");
            AbstractC10379bz0.m10865q(params, "params");
            return new StartPurchaseFlow(product, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartPurchaseFlow)) {
                return false;
            }
            StartPurchaseFlow startPurchaseFlow = (StartPurchaseFlow) other;
            return AbstractC10379bz0.m10859k(this.product, startPurchaseFlow.product) && AbstractC10379bz0.m10859k(this.params, startPurchaseFlow.params);
        }

        public final AdaptyPurchaseParameters getParams() {
            return this.params;
        }

        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public int hashCode() {
            return this.params.hashCode() + (this.product.hashCode() * 31);
        }

        public String toString() {
            return "StartPurchaseFlow(product=" + this.product + ", params=" + this.params + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$StartRestoreFlow;", "Lcom/adapty/ui/internal/store/Effect;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class StartRestoreFlow implements Effect {
        public static final int $stable = 0;
        public static final StartRestoreFlow INSTANCE = new StartRestoreFlow();

        private StartRestoreFlow() {
        }
    }

    @Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;", "Lcom/adapty/ui/internal/store/Effect;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "flow", "Lcom/adapty/models/AdaptyFlow;", "openIn", "", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;)V", "getFlow", "()Lcom/adapty/models/AdaptyFlow;", "getOpenIn", "()Ljava/lang/String;", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class StartWebPurchase implements Effect {
        public static final int $stable = 8;
        private final AdaptyFlow flow;
        private final String openIn;
        private final AdaptyPaywallProduct product;

        public StartWebPurchase(AdaptyPaywallProduct adaptyPaywallProduct, AdaptyFlow adaptyFlow, String str) {
            AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
            AbstractC10379bz0.m10865q(adaptyFlow, "flow");
            this.product = adaptyPaywallProduct;
            this.flow = adaptyFlow;
            this.openIn = str;
        }

        public static /* synthetic */ StartWebPurchase copy$default(StartWebPurchase startWebPurchase, AdaptyPaywallProduct adaptyPaywallProduct, AdaptyFlow adaptyFlow, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyPaywallProduct = startWebPurchase.product;
            }
            if ((i & 2) != 0) {
                adaptyFlow = startWebPurchase.flow;
            }
            if ((i & 4) != 0) {
                str = startWebPurchase.openIn;
            }
            return startWebPurchase.copy(adaptyPaywallProduct, adaptyFlow, str);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        /* renamed from: component2, reason: from getter */
        public final AdaptyFlow getFlow() {
            return this.flow;
        }

        /* renamed from: component3, reason: from getter */
        public final String getOpenIn() {
            return this.openIn;
        }

        public final StartWebPurchase copy(AdaptyPaywallProduct product, AdaptyFlow flow, String openIn) {
            AbstractC10379bz0.m10865q(product, "product");
            AbstractC10379bz0.m10865q(flow, "flow");
            return new StartWebPurchase(product, flow, openIn);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartWebPurchase)) {
                return false;
            }
            StartWebPurchase startWebPurchase = (StartWebPurchase) other;
            return AbstractC10379bz0.m10859k(this.product, startWebPurchase.product) && AbstractC10379bz0.m10859k(this.flow, startWebPurchase.flow) && AbstractC10379bz0.m10859k(this.openIn, startWebPurchase.openIn);
        }

        public final AdaptyFlow getFlow() {
            return this.flow;
        }

        public final String getOpenIn() {
            return this.openIn;
        }

        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public int hashCode() {
            int hashCode = (this.flow.hashCode() + (this.product.hashCode() * 31)) * 31;
            String str = this.openIn;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            AdaptyPaywallProduct adaptyPaywallProduct = this.product;
            AdaptyFlow adaptyFlow = this.flow;
            String str = this.openIn;
            StringBuilder sb = new StringBuilder("StartWebPurchase(product=");
            sb.append(adaptyPaywallProduct);
            sb.append(", flow=");
            sb.append(adaptyFlow);
            sb.append(", openIn=");
            return AbstractC0804Lz.m4595l(str, ")", sb);
        }
    }

    @Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$UpdateJSProducts;", "Lcom/adapty/ui/internal/store/Effect;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "", "", "Lcom/adapty/models/AdaptyPaywallProduct;", "(Ljava/util/Map;)V", "getProducts", "()Ljava/util/Map;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class UpdateJSProducts implements Effect {
        public static final int $stable = 8;
        private final Map<String, AdaptyPaywallProduct> products;

        public UpdateJSProducts(Map<String, AdaptyPaywallProduct> map) {
            AbstractC10379bz0.m10865q(map, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
            this.products = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpdateJSProducts copy$default(UpdateJSProducts updateJSProducts, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = updateJSProducts.products;
            }
            return updateJSProducts.copy(map);
        }

        public final Map<String, AdaptyPaywallProduct> component1() {
            return this.products;
        }

        public final UpdateJSProducts copy(Map<String, AdaptyPaywallProduct> products) {
            AbstractC10379bz0.m10865q(products, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
            return new UpdateJSProducts(products);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateJSProducts) && AbstractC10379bz0.m10859k(this.products, ((UpdateJSProducts) other).products);
        }

        public final Map<String, AdaptyPaywallProduct> getProducts() {
            return this.products;
        }

        public int hashCode() {
            return this.products.hashCode();
        }

        public String toString() {
            return "UpdateJSProducts(products=" + this.products + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$UpdateTagResolver;", "Lcom/adapty/ui/internal/store/Effect;", "resolver", "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "(Lcom/adapty/ui/listeners/AdaptyUiTagResolver;)V", "getResolver", "()Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class UpdateTagResolver implements Effect {
        public static final int $stable = 8;
        private final AdaptyUiTagResolver resolver;

        public UpdateTagResolver(AdaptyUiTagResolver adaptyUiTagResolver) {
            AbstractC10379bz0.m10865q(adaptyUiTagResolver, "resolver");
            this.resolver = adaptyUiTagResolver;
        }

        public static /* synthetic */ UpdateTagResolver copy$default(UpdateTagResolver updateTagResolver, AdaptyUiTagResolver adaptyUiTagResolver, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyUiTagResolver = updateTagResolver.resolver;
            }
            return updateTagResolver.copy(adaptyUiTagResolver);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyUiTagResolver getResolver() {
            return this.resolver;
        }

        public final UpdateTagResolver copy(AdaptyUiTagResolver resolver) {
            AbstractC10379bz0.m10865q(resolver, "resolver");
            return new UpdateTagResolver(resolver);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateTagResolver) && AbstractC10379bz0.m10859k(this.resolver, ((UpdateTagResolver) other).resolver);
        }

        public final AdaptyUiTagResolver getResolver() {
            return this.resolver;
        }

        public int hashCode() {
            return this.resolver.hashCode();
        }

        public String toString() {
            return "UpdateTagResolver(resolver=" + this.resolver + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/ui/internal/store/Effect$VerifyFocusLost;", "Lcom/adapty/ui/internal/store/Effect;", "focusId", "", "generation", "", "(Ljava/lang/String;I)V", "getFocusId", "()Ljava/lang/String;", "getGeneration", "()I", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class VerifyFocusLost implements Effect {
        public static final int $stable = 0;
        private final String focusId;
        private final int generation;

        public VerifyFocusLost(String str, int i) {
            AbstractC10379bz0.m10865q(str, "focusId");
            this.focusId = str;
            this.generation = i;
        }

        public static /* synthetic */ VerifyFocusLost copy$default(VerifyFocusLost verifyFocusLost, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = verifyFocusLost.focusId;
            }
            if ((i2 & 2) != 0) {
                i = verifyFocusLost.generation;
            }
            return verifyFocusLost.copy(str, i);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFocusId() {
            return this.focusId;
        }

        /* renamed from: component2, reason: from getter */
        public final int getGeneration() {
            return this.generation;
        }

        public final VerifyFocusLost copy(String focusId, int generation) {
            AbstractC10379bz0.m10865q(focusId, "focusId");
            return new VerifyFocusLost(focusId, generation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerifyFocusLost)) {
                return false;
            }
            VerifyFocusLost verifyFocusLost = (VerifyFocusLost) other;
            return AbstractC10379bz0.m10859k(this.focusId, verifyFocusLost.focusId) && this.generation == verifyFocusLost.generation;
        }

        public final String getFocusId() {
            return this.focusId;
        }

        public final int getGeneration() {
            return this.generation;
        }

        public int hashCode() {
            return Integer.hashCode(this.generation) + (this.focusId.hashCode() * 31);
        }

        public String toString() {
            return "VerifyFocusLost(focusId=" + this.focusId + ", generation=" + this.generation + ")";
        }
    }
}
