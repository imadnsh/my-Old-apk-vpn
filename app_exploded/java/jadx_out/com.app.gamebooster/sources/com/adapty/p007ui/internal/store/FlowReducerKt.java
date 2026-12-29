package com.adapty.p007ui.internal.store;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyPurchaseResult;
import com.adapty.models.AdaptyWebPresentation;
import com.adapty.p007ui.AdaptyCustomAssets;
import com.adapty.p007ui.AdaptyCustomImageAsset;
import com.adapty.p007ui.AdaptyCustomVideoAsset;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.UserArgs;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.store.Effect;
import com.adapty.p007ui.internal.store.LoadingStatus;
import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.store.PurchaseFlowState;
import com.adapty.p007ui.internal.store.RestoreFlowState;
import com.adapty.p007ui.internal.utils.ConstsKt;
import com.adapty.p007ui.internal.utils.FlowMode;
import com.adapty.p007ui.internal.utils.FlowModeKt;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.utils.AdaptyLogLevel;
import com.ironsource.C5126m4;
import com.unity3d.ads.BuildConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11112gW0;
import p000.AbstractC11920lS1;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.C10987fk0;
import p000.C12994s00;
import p000.E12;
import p000.U51;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000P\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u001a\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a$\u0010\u0006\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\tH\u0002\u001a \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0002\u001a*\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\u001a&\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00180\bH\u0002\u001a&\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0012*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002¨\u0006\u001d"}, m32050d2 = {"customAssetId", "", "id", "extractPlainText", "richText", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;", "findFlowProductId", "items", "", "Lcom/adapty/models/AdaptyPaywallProduct;", "product", "focusChangeEffects", "", "Lcom/adapty/ui/internal/store/Effect;", "state", "Lcom/adapty/ui/internal/store/FlowState;", "newFocusId", "reduce", "Lkotlin/Pair;", "message", "Lcom/adapty/ui/internal/store/Message;", "resolveTextParam", "value", "texts", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;", "resolvePendingSelections", "Lcom/adapty/ui/internal/store/ProductsState;", "flowShown", "", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FlowReducerKt {
    private static final String customAssetId(String str) {
        return E12.m1724k0(str, ConstsKt.DARK_THEME_ASSET_SUFFIX, false) ? AbstractC13814x12.m35623i1(str, ConstsKt.DARK_THEME_ASSET_SUFFIX, str).concat("$$custom@dark") : str.concat(ConstsKt.CUSTOM_ASSET_SUFFIX);
    }

    private static final String extractPlainText(AdaptyUI.FlowConfiguration.RichText richText) {
        List<AdaptyUI.FlowConfiguration.RichText.Item> items$adapty_ui_release = richText.getItems$adapty_ui_release();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items$adapty_ui_release) {
            if (obj instanceof AdaptyUI.FlowConfiguration.RichText.Item.Text) {
                arrayList.add(obj);
            }
        }
        String m34802X0 = AbstractC8207tz.m34802X0(arrayList, "", null, null, FlowReducerKt$extractPlainText$1.INSTANCE, 30);
        if (m34802X0.length() > 0) {
            return m34802X0;
        }
        return null;
    }

    private static final String findFlowProductId(Map<String, AdaptyPaywallProduct> map, AdaptyPaywallProduct adaptyPaywallProduct) {
        Object obj;
        String str;
        Iterator<T> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Map.Entry) obj).getValue() == adaptyPaywallProduct) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        return (entry == null || (str = (String) entry.getKey()) == null) ? adaptyPaywallProduct.getVendorProductId() : str;
    }

    private static final List<Effect> focusChangeEffects(FlowState flowState, String str) {
        AdaptyUI.FlowConfiguration.Screen screen;
        List<Action> onFocusChange;
        Map m29437j0 = AbstractC10949fW0.m29437j0(new Pair("focusId", str), new Pair("oldFocusId", flowState.getUi().getCurrentFocusId()));
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, NavigationEntry> entry : flowState.getNavigation().getEntries().entrySet()) {
            String key = entry.getKey();
            NavigationEntry value = entry.getValue();
            AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig = (AdaptyUI.FlowConfiguration.NavigatorConfig) flowState.getConfig().getViewConfig().getNavigators().get(key);
            if (navigatorConfig != null && (((screen = flowState.getConfig().getViewConfig().getScreens().getScreens().get(value.getScreenType())) != null && (onFocusChange = screen.getOnFocusChange$adapty_ui_release()) != null) || (onFocusChange = navigatorConfig.getOnFocusChange()) != null)) {
                List<Action> list = onFocusChange;
                ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                for (Action action : list) {
                    arrayList2.add(new Action(action.getFunc(), AbstractC10949fW0.m29441n0(action.getParams$adapty_ui_release(), m29437j0), action.getScope()));
                }
                arrayList.add(new Effect.ExecuteJSActions(arrayList2, value));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v152, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.util.List] */
    public static final Pair<FlowState, List<Effect>> reduce(FlowState flowState, Message message) {
        Map<String, AdaptyPaywallProduct> map;
        Object obj;
        String str;
        NavigationEntry copy$default;
        String str2;
        String str3;
        AbstractC10379bz0.m10865q(flowState, "state");
        AbstractC10379bz0.m10865q(message, "message");
        if (message instanceof Message.ActionsRequested) {
            Message.ActionsRequested actionsRequested = (Message.ActionsRequested) message;
            return U51.m7236I(flowState, Uv2.m7483R(new Effect.ExecuteJSActions(actionsRequested.getActions(), actionsRequested.getScreen())));
        }
        if (message instanceof Message.ToggleChanged) {
            Message.ToggleChanged toggleChanged = (Message.ToggleChanged) message;
            return U51.m7236I(flowState, Uv2.m7483R(new Effect.SetJSValue(toggleChanged.getBinding(), Boolean.valueOf(toggleChanged.getValue()), toggleChanged.getScreen())));
        }
        if (message instanceof Message.ValueChanged) {
            Message.ValueChanged valueChanged = (Message.ValueChanged) message;
            return U51.m7236I(flowState, Uv2.m7483R(new Effect.SetJSValue(valueChanged.getBinding(), valueChanged.getValue(), valueChanged.getScreen())));
        }
        if (message instanceof Message.TimerCompleted) {
            Message.TimerCompleted timerCompleted = (Message.TimerCompleted) message;
            ArrayList m7487V = Uv2.m7487V(new Effect.ExecuteJSActions(timerCompleted.getActions(), timerCompleted.getScreen()));
            if (timerCompleted.getTimerId() != null) {
                m7487V.add(new Effect.InvokeTimerCallback(timerCompleted.getTimerId()));
            }
            return U51.m7236I(flowState, m7487V);
        }
        boolean z = message instanceof Message.JSCallback.PurchaseProduct;
        C12994s00 c12994s00 = C12994s00.f56619a;
        if (z) {
            if (!(flowState.getPurchase() instanceof PurchaseFlowState.Idle)) {
                return U51.m7236I(flowState, c12994s00);
            }
            Message.JSCallback.PurchaseProduct purchaseProduct = (Message.JSCallback.PurchaseProduct) message;
            AdaptyPaywallProduct adaptyPaywallProduct = flowState.getProducts().getItems().get(purchaseProduct.getProductId());
            if (adaptyPaywallProduct == null) {
                return U51.m7236I(flowState, c12994s00);
            }
            if (!FlowModeKt.isLive(flowState.getConfig().getViewConfig().getMode())) {
                return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), flowState.getConfig().getViewConfig().getShowPurchaseLoader(), false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 127, null), Uv2.m7484S(new Effect.SendSDKEvent.WillPurchase(purchaseProduct.getProductId()), new Effect.PreviewPurchase(purchaseProduct.getProductId(), purchaseProduct.getCallbackId())));
            }
            boolean showPurchaseLoader = flowState.getConfig().getViewConfig().getShowPurchaseLoader();
            String callbackId = purchaseProduct.getCallbackId();
            Effect.SendSDKEvent.WillPurchase willPurchase = new Effect.SendSDKEvent.WillPurchase(purchaseProduct.getProductId());
            if (flowState.getConfig().isObserverMode() && flowState.getConfig().getObserverModeHandler() != null) {
                return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, new PurchaseFlowState.ObserverModeInitiated(adaptyPaywallProduct, callbackId), null, null, null, TelnetCommand.EOR, null), Uv2.m7484S(willPurchase, new Effect.InitiateObserverModePurchase(adaptyPaywallProduct, flowState.getConfig().getObserverModeHandler())));
            }
            if (flowState.getConfig().isObserverMode() && flowState.getConfig().getObserverModeHandler() == null) {
                return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, new PurchaseFlowState.AwaitingParams(adaptyPaywallProduct, callbackId), null, null, UiState.copy$default(flowState.getUi(), showPurchaseLoader, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 111, null), Uv2.m7484S(willPurchase, Effect.ObserverModeWarning.MissingHandler.INSTANCE, new Effect.AwaitPurchaseParams(adaptyPaywallProduct)));
            }
            ArrayList m7487V2 = Uv2.m7487V(willPurchase);
            if (flowState.getConfig().getObserverModeHandler() != null) {
                m7487V2.add(Effect.ObserverModeWarning.HandlerInFullMode.INSTANCE);
            }
            m7487V2.add(new Effect.AwaitPurchaseParams(adaptyPaywallProduct));
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, new PurchaseFlowState.AwaitingParams(adaptyPaywallProduct, callbackId), null, null, UiState.copy$default(flowState.getUi(), showPurchaseLoader, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 111, null), m7487V2);
        }
        if (message instanceof Message.PurchaseParamsReceived) {
            PurchaseFlowState purchase = flowState.getPurchase();
            PurchaseFlowState.AwaitingParams awaitingParams = purchase instanceof PurchaseFlowState.AwaitingParams ? (PurchaseFlowState.AwaitingParams) purchase : null;
            Message.PurchaseParamsReceived purchaseParamsReceived = (Message.PurchaseParamsReceived) message;
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, new PurchaseFlowState.InProgress(purchaseParamsReceived.getProduct(), awaitingParams != null ? awaitingParams.getCallbackId() : null), null, null, null, TelnetCommand.EOR, null), Uv2.m7484S(new Effect.NotifyListener.PurchaseStarted(purchaseParamsReceived.getProduct()), new Effect.StartPurchaseFlow(purchaseParamsReceived.getProduct(), purchaseParamsReceived.getParams())));
        }
        String str4 = "success";
        if (message instanceof Message.PurchaseSucceeded) {
            Message.PurchaseSucceeded purchaseSucceeded = (Message.PurchaseSucceeded) message;
            String findFlowProductId = findFlowProductId(flowState.getProducts().getItems(), purchaseSucceeded.getProduct());
            AdaptyPurchaseResult result = purchaseSucceeded.getResult();
            if (!(result instanceof AdaptyPurchaseResult.Success)) {
                if (result instanceof AdaptyPurchaseResult.UserCanceled) {
                    str4 = "userCanceled";
                } else {
                    if (!(result instanceof AdaptyPurchaseResult.Pending)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str4 = "pending";
                }
            }
            PurchaseFlowState purchase2 = flowState.getPurchase();
            PurchaseFlowState.InProgress inProgress = purchase2 instanceof PurchaseFlowState.InProgress ? (PurchaseFlowState.InProgress) purchase2 : null;
            String callbackId2 = inProgress != null ? inProgress.getCallbackId() : null;
            ArrayList m7487V3 = Uv2.m7487V(new Effect.SendSDKEvent.DidPurchase(findFlowProductId, str4), new Effect.NotifyListener.PurchaseFinished(purchaseSucceeded.getResult(), purchaseSucceeded.getProduct()));
            if (callbackId2 != null) {
                m7487V3.add(new Effect.InvokeJSPurchaseCallback(callbackId2, findFlowProductId, str4));
            }
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, PurchaseFlowState.Idle.INSTANCE, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 111, null), m7487V3);
        }
        if (message instanceof Message.PurchaseFailed) {
            Message.PurchaseFailed purchaseFailed = (Message.PurchaseFailed) message;
            String findFlowProductId2 = findFlowProductId(flowState.getProducts().getItems(), purchaseFailed.getProduct());
            PurchaseFlowState purchase3 = flowState.getPurchase();
            PurchaseFlowState.InProgress inProgress2 = purchase3 instanceof PurchaseFlowState.InProgress ? (PurchaseFlowState.InProgress) purchase3 : null;
            String callbackId3 = inProgress2 != null ? inProgress2.getCallbackId() : null;
            ArrayList m7487V4 = Uv2.m7487V(new Effect.SendSDKEvent.DidPurchase(findFlowProductId2, C5126m4.g.f35853e), new Effect.NotifyListener.PurchaseFailed(purchaseFailed.getError(), purchaseFailed.getProduct()));
            if (callbackId3 != null) {
                m7487V4.add(new Effect.InvokeJSPurchaseCallback(callbackId3, findFlowProductId2, C5126m4.g.f35853e));
            }
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, PurchaseFlowState.Idle.INSTANCE, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 111, null), m7487V4);
        }
        if (message instanceof Message.JSCallback.WebPurchaseProduct) {
            if (!FlowModeKt.isLive(flowState.getConfig().getViewConfig().getMode())) {
                Message.JSCallback.WebPurchaseProduct webPurchaseProduct = (Message.JSCallback.WebPurchaseProduct) message;
                return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), flowState.getConfig().getViewConfig().getShowPurchaseLoader(), false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 127, null), Uv2.m7484S(new Effect.SendSDKEvent.WillPurchase(webPurchaseProduct.getProductId()), new Effect.PreviewPurchase(webPurchaseProduct.getProductId(), webPurchaseProduct.getCallbackId())));
            }
            Message.JSCallback.WebPurchaseProduct webPurchaseProduct2 = (Message.JSCallback.WebPurchaseProduct) message;
            AdaptyPaywallProduct adaptyPaywallProduct2 = flowState.getProducts().getItems().get(webPurchaseProduct2.getProductId());
            return adaptyPaywallProduct2 == null ? U51.m7236I(flowState, c12994s00) : U51.m7236I(flowState, Uv2.m7483R(new Effect.StartWebPurchase(adaptyPaywallProduct2, ((FlowMode.Live) flowState.getConfig().getViewConfig().getMode()).getFlow(), webPurchaseProduct2.getOpenIn())));
        }
        if (message instanceof Message.JSCallback.RestorePurchases) {
            if (!(flowState.getRestore() instanceof RestoreFlowState.Idle)) {
                return U51.m7236I(flowState, c12994s00);
            }
            if (!FlowModeKt.isLive(flowState.getConfig().getViewConfig().getMode())) {
                return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), flowState.getConfig().getViewConfig().getShowRestoreLoader(), false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 127, null), Uv2.m7484S(Effect.SendSDKEvent.WillRestorePurchases.INSTANCE, new Effect.PreviewRestore(((Message.JSCallback.RestorePurchases) message).getCallbackId())));
            }
            boolean showRestoreLoader = flowState.getConfig().getViewConfig().getShowRestoreLoader();
            String callbackId4 = ((Message.JSCallback.RestorePurchases) message).getCallbackId();
            Effect.SendSDKEvent.WillRestorePurchases willRestorePurchases = Effect.SendSDKEvent.WillRestorePurchases.INSTANCE;
            if (flowState.getConfig().isObserverMode() && flowState.getConfig().getObserverModeHandler() != null) {
                AdaptyUiObserverModeHandler.RestoreHandler restoreHandler = flowState.getConfig().getObserverModeHandler().getRestoreHandler();
                return restoreHandler != null ? U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, new RestoreFlowState.ObserverModeInitiated(callbackId4), null, null, 223, null), Uv2.m7484S(willRestorePurchases, new Effect.InitiateObserverModeRestore(restoreHandler))) : U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, new RestoreFlowState.InProgress(callbackId4), null, UiState.copy$default(flowState.getUi(), showRestoreLoader, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 95, null), Uv2.m7484S(willRestorePurchases, Effect.ObserverModeWarning.MissingRestoreHandler.INSTANCE, Effect.NotifyListener.RestoreStarted.INSTANCE, Effect.StartRestoreFlow.INSTANCE));
            }
            if (flowState.getConfig().isObserverMode() && flowState.getConfig().getObserverModeHandler() == null) {
                return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, new RestoreFlowState.InProgress(callbackId4), null, UiState.copy$default(flowState.getUi(), showRestoreLoader, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 95, null), Uv2.m7484S(willRestorePurchases, Effect.ObserverModeWarning.MissingRestoreHandler.INSTANCE, Effect.NotifyListener.RestoreStarted.INSTANCE, Effect.StartRestoreFlow.INSTANCE));
            }
            ArrayList m7487V5 = Uv2.m7487V(willRestorePurchases);
            if (flowState.getConfig().getObserverModeHandler() != null) {
                m7487V5.add(Effect.ObserverModeWarning.HandlerInFullMode.INSTANCE);
            }
            m7487V5.add(Effect.NotifyListener.RestoreStarted.INSTANCE);
            m7487V5.add(Effect.StartRestoreFlow.INSTANCE);
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, new RestoreFlowState.InProgress(callbackId4), null, UiState.copy$default(flowState.getUi(), showRestoreLoader, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 95, null), m7487V5);
        }
        if (message instanceof Message.RestoreSucceeded) {
            RestoreFlowState restore = flowState.getRestore();
            RestoreFlowState.InProgress inProgress3 = restore instanceof RestoreFlowState.InProgress ? (RestoreFlowState.InProgress) restore : null;
            String callbackId5 = inProgress3 != null ? inProgress3.getCallbackId() : null;
            ArrayList m7487V6 = Uv2.m7487V(new Effect.SendSDKEvent.DidRestorePurchases("success"), new Effect.NotifyListener.RestoreSucceeded(((Message.RestoreSucceeded) message).getProfile()));
            if (callbackId5 != null) {
                m7487V6.add(new Effect.InvokeJSRestoreCallback(callbackId5, "success"));
            }
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, RestoreFlowState.Idle.INSTANCE, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 95, null), m7487V6);
        }
        if (message instanceof Message.RestoreFailed) {
            RestoreFlowState restore2 = flowState.getRestore();
            RestoreFlowState.InProgress inProgress4 = restore2 instanceof RestoreFlowState.InProgress ? (RestoreFlowState.InProgress) restore2 : null;
            String callbackId6 = inProgress4 != null ? inProgress4.getCallbackId() : null;
            ArrayList m7487V7 = Uv2.m7487V(new Effect.SendSDKEvent.DidRestorePurchases(C5126m4.g.f35853e), new Effect.NotifyListener.RestoreFailed(((Message.RestoreFailed) message).getError()));
            if (callbackId6 != null) {
                m7487V7.add(new Effect.InvokeJSRestoreCallback(callbackId6, C5126m4.g.f35853e));
            }
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, RestoreFlowState.Idle.INSTANCE, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 95, null), m7487V7);
        }
        if (message instanceof Message.ObserverPurchaseStarted) {
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), flowState.getConfig().getViewConfig().getShowPurchaseLoader(), false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 127, null), c12994s00);
        }
        C12994s00 c12994s002 = c12994s00;
        if (message instanceof Message.ObserverPurchaseFinished) {
            PurchaseFlowState purchase4 = flowState.getPurchase();
            PurchaseFlowState.ObserverModeInitiated observerModeInitiated = purchase4 instanceof PurchaseFlowState.ObserverModeInitiated ? (PurchaseFlowState.ObserverModeInitiated) purchase4 : null;
            String callbackId7 = observerModeInitiated != null ? observerModeInitiated.getCallbackId() : null;
            String findFlowProductId3 = findFlowProductId(flowState.getProducts().getItems(), ((Message.ObserverPurchaseFinished) message).getProduct());
            ArrayList arrayList = new ArrayList();
            if (callbackId7 != null) {
                arrayList.add(new Effect.InvokeJSPurchaseCallback(callbackId7, findFlowProductId3, "success"));
            }
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, PurchaseFlowState.Idle.INSTANCE, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 111, null), arrayList);
        }
        if (message instanceof Message.ObserverRestoreStarted) {
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), flowState.getConfig().getViewConfig().getShowRestoreLoader(), false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 127, null), c12994s002);
        }
        if (message instanceof Message.ObserverRestoreFinished) {
            RestoreFlowState restore3 = flowState.getRestore();
            RestoreFlowState.ObserverModeInitiated observerModeInitiated2 = restore3 instanceof RestoreFlowState.ObserverModeInitiated ? (RestoreFlowState.ObserverModeInitiated) restore3 : null;
            String callbackId8 = observerModeInitiated2 != null ? observerModeInitiated2.getCallbackId() : null;
            ArrayList arrayList2 = new ArrayList();
            if (callbackId8 != null) {
                arrayList2.add(new Effect.InvokeJSRestoreCallback(callbackId8, "success"));
            }
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, RestoreFlowState.Idle.INSTANCE, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 95, null), arrayList2);
        }
        if (message instanceof Message.PreviewPurchaseCompleted) {
            Message.PreviewPurchaseCompleted previewPurchaseCompleted = (Message.PreviewPurchaseCompleted) message;
            ArrayList m7487V8 = Uv2.m7487V(new Effect.SendSDKEvent.DidPurchase(previewPurchaseCompleted.getProductId(), "success"));
            if (previewPurchaseCompleted.getCallbackId() != null) {
                m7487V8.add(new Effect.InvokeJSPurchaseCallback(previewPurchaseCompleted.getCallbackId(), previewPurchaseCompleted.getProductId(), "success"));
            }
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 127, null), m7487V8);
        }
        if (message instanceof Message.PreviewRestoreCompleted) {
            ArrayList m7487V9 = Uv2.m7487V(new Effect.SendSDKEvent.DidRestorePurchases("success"));
            Message.PreviewRestoreCompleted previewRestoreCompleted = (Message.PreviewRestoreCompleted) message;
            if (previewRestoreCompleted.getCallbackId() != null) {
                m7487V9.add(new Effect.InvokeJSRestoreCallback(previewRestoreCompleted.getCallbackId(), "success"));
            }
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 127, null), m7487V9);
        }
        if (message instanceof Message.JSCallback.OpenUrl) {
            Message.JSCallback.OpenUrl openUrl = (Message.JSCallback.OpenUrl) message;
            Message.JSCallback.OpenUrl.Source source = openUrl.getSource();
            if (source instanceof Message.JSCallback.OpenUrl.Source.Url) {
                str3 = ((Message.JSCallback.OpenUrl.Source.Url) source).getUrl();
            } else {
                if (!(source instanceof Message.JSCallback.OpenUrl.Source.StringId)) {
                    throw new NoWhenBranchMatchedException();
                }
                Message.JSCallback.OpenUrl.Source.StringId stringId = (Message.JSCallback.OpenUrl.Source.StringId) source;
                String resolveTextParam = resolveTextParam(stringId.getStringId(), flowState.getTexts().getItems());
                if (resolveTextParam == null) {
                    return U51.m7236I(flowState, Uv2.m7483R(new Effect.NotifyListener.OnError(LibraryGroupInternalsKt.adaptyError$default(null, AbstractC8323vk.m35203n("open-url action string id '", stringId.getStringId(), "' did not resolve to a URL"), AdaptyErrorCode.INVALID_ACTION_URL, 1, null))));
                }
                str3 = resolveTextParam;
            }
            return U51.m7236I(flowState, Uv2.m7483R(new Effect.NotifyListener.ActionPerformed(new AdaptyUI.Action.OpenUrl(str3, AbstractC10379bz0.m10859k(openUrl.getOpenIn(), "browser_in_app") ? AdaptyWebPresentation.InAppBrowser : AdaptyWebPresentation.ExternalBrowser))));
        }
        if (message instanceof Message.JSCallback.CustomAction) {
            return U51.m7236I(flowState, Uv2.m7483R(new Effect.NotifyListener.ActionPerformed(new AdaptyUI.Action.Custom(((Message.JSCallback.CustomAction) message).getId()))));
        }
        if (message instanceof Message.JSCallback.CloseAll) {
            return U51.m7236I(flowState, Uv2.m7483R(new Effect.NotifyListener.ActionPerformed(AdaptyUI.Action.Close.INSTANCE)));
        }
        if (message instanceof Message.JSCallback.SelectProduct) {
            Message.JSCallback.SelectProduct selectProduct = (Message.JSCallback.SelectProduct) message;
            AdaptyPaywallProduct adaptyPaywallProduct3 = flowState.getProducts().getItems().get(selectProduct.getProductId());
            boolean isLegacyFormat = flowState.getConfig().getViewConfig().getIsLegacyFormat();
            return (adaptyPaywallProduct3 == null || (isLegacyFormat && !flowState.getUi().getFlowShown())) ? isLegacyFormat ? U51.m7236I(FlowState.copy$default(flowState, null, ProductsState.copy$default(flowState.getProducts(), null, null, AbstractC11920lS1.m32221u0(flowState.getProducts().getPendingSelectedProductIds(), selectProduct.getProductId()), 3, null), null, null, null, null, null, null, TelnetCommand.f54354DO, null), c12994s002) : U51.m7236I(flowState, c12994s002) : U51.m7236I(flowState, Uv2.m7483R(new Effect.NotifyListener.ProductSelected(adaptyPaywallProduct3)));
        }
        if (message instanceof Message.JSCallback.OpenScreen) {
            ?? navigators = flowState.getConfig().getViewConfig().getNavigators();
            Message.JSCallback.OpenScreen openScreen = (Message.JSCallback.OpenScreen) message;
            String navigatorId = openScreen.getEntry().getNavigatorId();
            if (navigators.containsKey(navigatorId)) {
                str = navigatorId;
            } else {
                str = BuildConfig.FLAVOR;
                if (!navigators.containsKey(BuildConfig.FLAVOR)) {
                    str = null;
                }
            }
            if (str == null) {
                UtilsKt.log(AdaptyLogLevel.ERROR, new FlowReducerKt$reduce$1(navigatorId));
                return U51.m7236I(flowState, Uv2.m7483R(new Effect.NotifyListener.OnError(LibraryGroupInternalsKt.adaptyError$default(null, AbstractC8323vk.m35203n("navigator '", navigatorId, "' was not found in the view configuration and no 'default' navigator is available"), AdaptyErrorCode.NAVIGATOR_NOT_FOUND, 1, null))));
            }
            if (AbstractC10379bz0.m10859k(str, navigatorId)) {
                copy$default = openScreen.getEntry();
                str2 = str;
            } else {
                String str5 = str;
                copy$default = NavigationEntry.copy$default(openScreen.getEntry(), null, null, null, str5, null, 0L, 55, null);
                str2 = str5;
            }
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, NavigationState.copy$default(flowState.getNavigation(), null, null, AbstractC10949fW0.m29442o0(flowState.getNavigation().getPending(), U51.m7236I(str2, copy$default)), 3, null), null, 191, null), Uv2.m7483R(Effect.RefreshStateCache.INSTANCE));
        }
        if (message instanceof Message.FlushPendingNavigation) {
            Map<String, NavigationEntry> pending = flowState.getNavigation().getPending();
            return pending.isEmpty() ? U51.m7236I(flowState, c12994s002) : U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, new NavigationState(AbstractC10949fW0.m29441n0(flowState.getNavigation().getEntries(), pending), null, null, 6, null), null, 191, null), c12994s002);
        }
        if (message instanceof Message.JSCallback.MoveScroll) {
            Message.JSCallback.MoveScroll moveScroll = (Message.JSCallback.MoveScroll) message;
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, new ScrollCommand(moveScroll.getInstanceId(), moveScroll.getKind(), moveScroll.getValue()), null, null, null, 0, null, 251, null), 127, null), c12994s002);
        }
        if (message instanceof Message.JSCallback.SetTimer) {
            Message.JSCallback.SetTimer setTimer = (Message.JSCallback.SetTimer) message;
            if (setTimer.getEndAtMs() != null) {
                TimerSetCommand timerSetCommand = new TimerSetCommand(setTimer.getEndAtMs().longValue() / 1000);
                long longValue = setTimer.getEndAtMs().longValue() - System.currentTimeMillis();
                return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, AbstractC10949fW0.m29442o0(flowState.getUi().getTimerCommands(), U51.m7236I(setTimer.getTimerId(), timerSetCommand)), null, null, 0, null, TelnetCommand.f54355EC, null), 127, null), Uv2.m7483R(new Effect.ScheduleTimerCallback(setTimer.getTimerId(), longValue < 0 ? 0L : longValue)));
            }
            if (setTimer.getDurationSeconds() == null) {
                return U51.m7236I(flowState, c12994s002);
            }
            String behavior = setTimer.getBehavior();
            if (behavior == null) {
                behavior = "restart";
            }
            if (AbstractC10379bz0.m10859k(behavior, "continue")) {
                long currentTimeMillis = System.currentTimeMillis() / 1000;
                TimerSetCommand timerSetCommand2 = flowState.getUi().getTimerCommands().get(setTimer.getTimerId());
                if (timerSetCommand2 != null && timerSetCommand2.getEndAtSeconds() > currentTimeMillis) {
                    return U51.m7236I(flowState, c12994s002);
                }
            }
            return U51.m7236I(flowState, Uv2.m7483R(new Effect.ResolveTimerCommand(setTimer.getTimerId(), setTimer.getDurationSeconds().longValue(), behavior, flowState.getConfig().getPlacementId(), flowState.getConfig().getTimerResolver())));
        }
        if (message instanceof Message.TimerCommandResolved) {
            Message.TimerCommandResolved timerCommandResolved = (Message.TimerCommandResolved) message;
            TimerSetCommand timerSetCommand3 = new TimerSetCommand(timerCommandResolved.getEndAtSeconds());
            long endAtSeconds = (timerCommandResolved.getEndAtSeconds() * 1000) - System.currentTimeMillis();
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, AbstractC10949fW0.m29442o0(flowState.getUi().getTimerCommands(), U51.m7236I(timerCommandResolved.getTimerId(), timerSetCommand3)), null, null, 0, null, TelnetCommand.f54355EC, null), 127, null), Uv2.m7483R(new Effect.ScheduleTimerCallback(timerCommandResolved.getTimerId(), endAtSeconds < 0 ? 0L : endAtSeconds)));
        }
        if (message instanceof Message.TimerCallbackExpired) {
            return U51.m7236I(flowState, Uv2.m7483R(new Effect.InvokeTimerCallback(((Message.TimerCallbackExpired) message).getTimerId())));
        }
        if (message instanceof Message.JSCallback.ChangeFocus) {
            Message.JSCallback.ChangeFocus changeFocus = (Message.JSCallback.ChangeFocus) message;
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, new FocusCommand(changeFocus.getFocusId()), changeFocus.getFocusId(), 0, null, 207, null), 127, null), focusChangeEffects(flowState, changeFocus.getFocusId()));
        }
        if (message instanceof Message.FocusChanged) {
            Message.FocusChanged focusChanged = (Message.FocusChanged) message;
            return AbstractC10379bz0.m10859k(flowState.getUi().getCurrentFocusId(), focusChanged.getFocusId()) ? U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, flowState.getUi().getFocusGeneration() + 1, null, 191, null), 127, null), c12994s002) : U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, focusChanged.getFocusId(), flowState.getUi().getFocusGeneration() + 1, null, 159, null), 127, null), focusChangeEffects(flowState, focusChanged.getFocusId()));
        }
        if (message instanceof Message.FocusLost) {
            Message.FocusLost focusLost = (Message.FocusLost) message;
            return !AbstractC10379bz0.m10859k(flowState.getUi().getCurrentFocusId(), focusLost.getFocusId()) ? U51.m7236I(flowState, c12994s002) : U51.m7236I(flowState, Uv2.m7483R(new Effect.VerifyFocusLost(focusLost.getFocusId(), flowState.getUi().getFocusGeneration())));
        }
        if (message instanceof Message.FocusLostConfirmed) {
            Message.FocusLostConfirmed focusLostConfirmed = (Message.FocusLostConfirmed) message;
            return (AbstractC10379bz0.m10859k(flowState.getUi().getCurrentFocusId(), focusLostConfirmed.getFocusId()) && flowState.getUi().getFocusGeneration() == focusLostConfirmed.getGeneration()) ? U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, 223, null), 127, null), focusChangeEffects(flowState, null)) : U51.m7236I(flowState, c12994s002);
        }
        if (message instanceof Message.ScrollCommandConsumed) {
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, 251, null), 127, null), c12994s002);
        }
        if (message instanceof Message.FocusCommandConsumed) {
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, TelnetCommand.EOR, null), 127, null), c12994s002);
        }
        if (message instanceof Message.JSCallback.SendAnalyticsEvent) {
            Message.JSCallback.SendAnalyticsEvent sendAnalyticsEvent = (Message.JSCallback.SendAnalyticsEvent) message;
            Object obj2 = sendAnalyticsEvent.getParams().get("isBackendEvent");
            Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            boolean booleanValue = bool != null ? bool.booleanValue() : true;
            Object obj3 = sendAnalyticsEvent.getParams().get("isCustomerEvent");
            Boolean bool2 = obj3 instanceof Boolean ? (Boolean) obj3 : null;
            boolean booleanValue2 = bool2 != null ? bool2.booleanValue() : false;
            ArrayList arrayList3 = new ArrayList();
            if (booleanValue && FlowModeKt.isLive(flowState.getConfig().getViewConfig().getMode())) {
                arrayList3.add(new Effect.LogFlowEvent(((FlowMode.Live) flowState.getConfig().getViewConfig().getMode()).getFlow(), flowState.getConfig().getViewConfig().getId(), sendAnalyticsEvent.getName(), sendAnalyticsEvent.getParams()));
            }
            if (booleanValue2) {
                arrayList3.add(new Effect.NotifyListener.AnalyticEvent(sendAnalyticsEvent.getName(), sendAnalyticsEvent.getParams()));
            }
            return U51.m7236I(flowState, arrayList3);
        }
        if (message instanceof Message.JSCallback.SendEvents) {
            Iterator it = flowState.getNavigation().getEntries().values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC10379bz0.m10859k(((NavigationEntry) obj).getScreenInstanceId(), ((Message.JSCallback.SendEvents) message).getInstanceId())) {
                    break;
                }
            }
            NavigationEntry navigationEntry = (NavigationEntry) obj;
            Long valueOf = navigationEntry != null ? Long.valueOf(navigationEntry.getEpoch()) : null;
            Message.JSCallback.SendEvents sendEvents = (Message.JSCallback.SendEvents) message;
            return (sendEvents.getInstanceId() == null || valueOf != null) ? U51.m7236I(flowState, Uv2.m7483R(new Effect.PublishCustomEvents(sendEvents.getEventIds(), sendEvents.getInstanceId(), valueOf))) : U51.m7236I(flowState, c12994s002);
        }
        if (message instanceof Message.JSCallback.ShowAppRate) {
            return U51.m7236I(flowState, Uv2.m7483R(Effect.NotifyListener.ShowAppRate.INSTANCE));
        }
        if (message instanceof Message.JSCallback.ShowAlertDialog) {
            if (flowState.getUi().getAlertDialog() != null) {
                UtilsKt.log(AdaptyLogLevel.WARN, FlowReducerKt$reduce$2.INSTANCE);
                return U51.m7236I(flowState, c12994s002);
            }
            Message.JSCallback.ShowAlertDialog showAlertDialog = (Message.JSCallback.ShowAlertDialog) message;
            return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, new AlertDialogState(showAlertDialog.getTitle(), showAlertDialog.getMessage(), showAlertDialog.getActions(), showAlertDialog.getCallbackId()), 127, null), 127, null), c12994s002);
        }
        if (message instanceof Message.JSCallback.ShowRequestPermission) {
            Message.JSCallback.ShowRequestPermission showRequestPermission = (Message.JSCallback.ShowRequestPermission) message;
            return U51.m7236I(flowState, Uv2.m7483R(new Effect.NotifyListener.ShowRequestPermission(showRequestPermission.getPermission(), showRequestPermission.getCustomArgs(), showRequestPermission.getCallbackId())));
        }
        if (message instanceof Message.JSCallback.CloseScreen) {
            Message.JSCallback.CloseScreen closeScreen = (Message.JSCallback.CloseScreen) message;
            NavigationEntry navigationEntry2 = flowState.getNavigation().getEntries().get(closeScreen.getNavigatorId());
            return navigationEntry2 == null ? U51.m7236I(flowState, c12994s002) : U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, NavigationState.copy$default(flowState.getNavigation(), AbstractC10949fW0.m29438k0(closeScreen.getNavigatorId(), flowState.getNavigation().getEntries()), AbstractC10949fW0.m29442o0(flowState.getNavigation().getClosingEntries(), U51.m7236I(closeScreen.getNavigatorId(), new ClosingNavigator(navigationEntry2, closeScreen.getTransitionId()))), null, 4, null), null, 191, null), c12994s002);
        }
        if (!(message instanceof Message.DataUpdated)) {
            if (message instanceof Message.ProductsLoaded) {
                LinkedHashMap m29441n0 = AbstractC10949fW0.m29441n0(flowState.getProducts().getItems(), ((Message.ProductsLoaded) message).getProducts());
                Pair<ProductsState, List<Effect>> resolvePendingSelections = resolvePendingSelections(ProductsState.copy$default(flowState.getProducts(), m29441n0, LoadingStatus.Loaded.INSTANCE, null, 4, null), flowState.getUi().getFlowShown());
                return U51.m7236I(FlowState.copy$default(flowState, null, (ProductsState) resolvePendingSelections.f51157a, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 125, null), AbstractC8207tz.m34810f1((List) resolvePendingSelections.f51158b, Uv2.m7484S(new Effect.UpdateJSProducts(m29441n0), Effect.SendSDKEvent.ProductsLoaded.INSTANCE)));
            }
            if (message instanceof Message.ProductsLoadFailed) {
                return U51.m7236I(FlowState.copy$default(flowState, null, ProductsState.copy$default(flowState.getProducts(), null, new LoadingStatus.Error(((Message.ProductsLoadFailed) message).getError()), null, 5, null), null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, TelnetCommand.DONT, null), 125, null), c12994s002);
            }
            if (message instanceof Message.AssetLoaded) {
                Message.AssetLoaded assetLoaded = (Message.AssetLoaded) message;
                return U51.m7236I(FlowState.copy$default(flowState, null, null, new AssetsState(AbstractC10949fW0.m29442o0(flowState.getAssets().getItems(), U51.m7236I(assetLoaded.getId(), assetLoaded.getAsset()))), null, null, null, null, null, 251, null), c12994s002);
            }
            if (message instanceof Message.TextsUpdated) {
                return U51.m7236I(FlowState.copy$default(flowState, null, null, null, new TextsState(AbstractC10949fW0.m29441n0(flowState.getTexts().getItems(), ((Message.TextsUpdated) message).getTexts())), null, null, null, null, TelnetCommand.f54355EC, null), c12994s002);
            }
            if (message instanceof Message.AssetsUpdated) {
                return U51.m7236I(FlowState.copy$default(flowState, null, null, new AssetsState(AbstractC10949fW0.m29441n0(flowState.getAssets().getItems(), ((Message.AssetsUpdated) message).getAssets())), null, null, null, null, null, 251, null), c12994s002);
            }
            if (message instanceof Message.NavigatorAppeared) {
                return U51.m7236I(flowState, c12994s002);
            }
            if (message instanceof Message.NavigatorDismissed) {
                return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, NavigationState.copy$default(flowState.getNavigation(), null, AbstractC10949fW0.m29438k0(((Message.NavigatorDismissed) message).getNavigatorId(), flowState.getNavigation().getClosingEntries()), null, 5, null), null, 191, null), c12994s002);
            }
            if (message instanceof Message.FlowEntered) {
                ArrayList m7487V10 = Uv2.m7487V(Effect.NotifyListener.FlowShown.INSTANCE);
                if (FlowModeKt.isLive(flowState.getConfig().getViewConfig().getMode()) && flowState.getConfig().getViewConfig().getIsLegacyFormat()) {
                    m7487V10.add(0, new Effect.LogShowFlow(((FlowMode.Live) flowState.getConfig().getViewConfig().getMode()).getFlow()));
                }
                Pair<ProductsState, List<Effect>> resolvePendingSelections2 = resolvePendingSelections(flowState.getProducts(), true);
                return U51.m7236I(FlowState.copy$default(flowState, null, (ProductsState) resolvePendingSelections2.f51157a, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, true, null, null, null, null, 0, null, TelnetCommand.f54354DO, null), 125, null), AbstractC8207tz.m34810f1((List) resolvePendingSelections2.f51158b, m7487V10));
            }
            if (message instanceof Message.FlowExited) {
                return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, new NavigationState(null, null, null, 7, null), UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, TelnetCommand.f54354DO, null), 63, null), Uv2.m7484S(Effect.ClearActionHandler.INSTANCE, Effect.NotifyListener.FlowClosed.INSTANCE));
            }
            if (message instanceof Message.AlertDialogResolved) {
                Message.AlertDialogResolved alertDialogResolved = (Message.AlertDialogResolved) message;
                if (alertDialogResolved.getCallbackId() != null) {
                    c12994s002 = Uv2.m7483R(new Effect.InvokeJSAlertCallback(alertDialogResolved.getCallbackId(), alertDialogResolved.getActionId()));
                }
                return U51.m7236I(FlowState.copy$default(flowState, null, null, null, null, null, null, null, UiState.copy$default(flowState.getUi(), false, false, null, null, null, null, 0, null, 127, null), 127, null), c12994s002);
            }
            if (message instanceof Message.JSAlertCallbackInvoked) {
                Message.JSAlertCallbackInvoked jSAlertCallbackInvoked = (Message.JSAlertCallbackInvoked) message;
                return U51.m7236I(flowState, Uv2.m7483R(new Effect.InvokeJSAlertCallback(jSAlertCallbackInvoked.getCallbackId(), jSAlertCallbackInvoked.getActionId())));
            }
            if (message instanceof Message.JSPermissionCallbackInvoked) {
                Message.JSPermissionCallbackInvoked jSPermissionCallbackInvoked = (Message.JSPermissionCallbackInvoked) message;
                return U51.m7236I(flowState, Uv2.m7483R(new Effect.InvokeJSPermissionCallback(jSPermissionCallbackInvoked.getCallbackId(), jSPermissionCallbackInvoked.getPermission(), jSPermissionCallbackInvoked.getCustomArgs(), jSPermissionCallbackInvoked.getGranted(), jSPermissionCallbackInvoked.getDetailResult())));
            }
            if (message instanceof Message.JSError) {
                return U51.m7236I(flowState, Uv2.m7483R(new Effect.NotifyListener.OnError(LibraryGroupInternalsKt.adaptyError$default(null, ((Message.JSError) message).getMessage(), AdaptyErrorCode.JS_EXCEPTION, 1, null))));
            }
            if (!(message instanceof Message.UIError)) {
                throw new NoWhenBranchMatchedException();
            }
            Message.UIError uIError = (Message.UIError) message;
            return U51.m7236I(flowState, Uv2.m7483R(new Effect.NotifyListener.OnError(LibraryGroupInternalsKt.adaptyError$default(null, uIError.getMessage(), uIError.getCode(), 1, null))));
        }
        UserArgs newData = ((Message.DataUpdated) message).getNewData();
        AdaptyUI.FlowConfiguration viewConfig = newData.getViewConfig();
        FlowMode mode = viewConfig.getMode();
        ConfigState configState = new ConfigState(viewConfig, flowState.getConfig().isObserverMode(), mode.getPlacementId(), newData.getObserverModeHandler(), newData.getEventListener(), newData.getUserInsets(), newData.getCustomAssets(), newData.getTagResolver(), newData.getTimerResolver(), newData.getProductLoadingFailureCallback());
        if (FlowModeKt.isLive(mode)) {
            map = FlowStateFactoryKt.associateProductsToIds(newData.getProducts$adapty_ui_release(), ((FlowMode.Live) mode).getFlow());
        } else {
            List<AdaptyPaywallProduct> products$adapty_ui_release = newData.getProducts$adapty_ui_release();
            LinkedHashMap linkedHashMap = new LinkedHashMap(C10987fk0.m29577m(AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(products$adapty_ui_release, 10))));
            for (Object obj4 : products$adapty_ui_release) {
                linkedHashMap.put(FlowStateFactoryKt.resolveProductKey((AdaptyPaywallProduct) obj4), obj4);
            }
            map = linkedHashMap;
        }
        LinkedHashMap m29441n02 = AbstractC10949fW0.m29441n0(flowState.getProducts().getItems(), map);
        Map<String, AdaptyUI.FlowConfiguration.Asset> buildLocalAssetsMap = FlowStateFactoryKt.buildLocalAssetsMap(viewConfig, newData.getCustomAssets());
        Map assets = viewConfig.getAssets();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : assets.entrySet()) {
            if (((AdaptyUI.FlowConfiguration.Asset) entry.getValue()) instanceof AdaptyUI.FlowConfiguration.Asset.RemoteImage) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Set<String> keySet = linkedHashMap2.keySet();
        LinkedHashMap m29450w0 = AbstractC10949fW0.m29450w0(AbstractC10949fW0.m29441n0(flowState.getAssets().getItems(), buildLocalAssetsMap));
        for (String str6 : keySet) {
            AdaptyUI.FlowConfiguration.Asset asset = flowState.getAssets().getItems().get(str6);
            if (asset != null) {
                m29450w0.put(str6, asset);
            }
            String customAssetId = customAssetId(str6);
            AdaptyUI.FlowConfiguration.Asset asset2 = flowState.getAssets().getItems().get(customAssetId);
            if (asset2 != null) {
                m29450w0.put(customAssetId, asset2);
            }
        }
        Pair<ProductsState, List<Effect>> resolvePendingSelections3 = resolvePendingSelections(ProductsState.copy$default(flowState.getProducts(), m29441n02, !m29441n02.isEmpty() ? LoadingStatus.Loaded.INSTANCE : flowState.getProducts().getLoadingStatus(), null, 4, null), flowState.getUi().getFlowShown());
        ProductsState productsState = (ProductsState) resolvePendingSelections3.f51157a;
        List list = (List) resolvePendingSelections3.f51158b;
        FlowState copy$default2 = FlowState.copy$default(flowState, configState, productsState, new AssetsState(m29450w0), new TextsState(viewConfig.getTexts()), null, null, null, null, 240, null);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(list);
        AdaptyCustomAssets customAssets = newData.getCustomAssets();
        if (FlowModeKt.isLive(mode) && m29441n02.isEmpty()) {
            arrayList4.add(new Effect.LoadProducts(((FlowMode.Live) mode).getFlow(), newData.getProductLoadingFailureCallback()));
        }
        if (!m29441n02.isEmpty() && !AbstractC10379bz0.m10859k(m29441n02, flowState.getProducts().getItems())) {
            arrayList4.add(new Effect.UpdateJSProducts(m29441n02));
        }
        for (Map.Entry entry2 : viewConfig.getAssets().entrySet()) {
            String str7 = (String) entry2.getKey();
            AdaptyUI.FlowConfiguration.Asset asset3 = (AdaptyUI.FlowConfiguration.Asset) entry2.getValue();
            if (asset3 instanceof AdaptyUI.FlowConfiguration.Asset.RemoteImage) {
                arrayList4.add(new Effect.LoadRemoteImage((AdaptyUI.FlowConfiguration.Asset.RemoteImage) asset3, str7));
                String customId = asset3.getCustomId();
                AdaptyCustomImageAsset<?> image$adapty_ui_release = customId != null ? customAssets.getImage$adapty_ui_release(customId) : null;
                if (image$adapty_ui_release instanceof AdaptyCustomImageAsset.Remote) {
                    arrayList4.add(new Effect.LoadRemoteImage(((AdaptyCustomImageAsset.Remote) image$adapty_ui_release).getValue$adapty_ui_release(), customAssetId(str7)));
                }
            }
            if (asset3 instanceof AdaptyUI.FlowConfiguration.Asset.Image) {
                String customId2 = asset3.getCustomId();
                AdaptyCustomImageAsset<?> image$adapty_ui_release2 = customId2 != null ? customAssets.getImage$adapty_ui_release(customId2) : null;
                if (image$adapty_ui_release2 instanceof AdaptyCustomImageAsset.Remote) {
                    arrayList4.add(new Effect.LoadRemoteImage(((AdaptyCustomImageAsset.Remote) image$adapty_ui_release2).getValue$adapty_ui_release(), customAssetId(str7)));
                }
            }
            if (asset3 instanceof AdaptyUI.FlowConfiguration.Asset.Video) {
                String customId3 = asset3.getCustomId();
                AdaptyCustomVideoAsset video$adapty_ui_release = customId3 != null ? customAssets.getVideo$adapty_ui_release(customId3) : null;
                if (video$adapty_ui_release != null) {
                    AdaptyCustomImageAsset<?> preview$adapty_ui_release = video$adapty_ui_release.getPreview$adapty_ui_release();
                    if (preview$adapty_ui_release instanceof AdaptyCustomImageAsset.Remote) {
                        arrayList4.add(new Effect.LoadRemoteImage(((AdaptyCustomImageAsset.Remote) preview$adapty_ui_release).getValue$adapty_ui_release(), customAssetId(str7)));
                    }
                }
            }
        }
        arrayList4.add(new Effect.UpdateTagResolver(configState.getTagResolver()));
        return U51.m7236I(copy$default2, arrayList4);
    }

    private static final Pair<ProductsState, List<Effect>> resolvePendingSelections(ProductsState productsState, boolean z) {
        C12994s00 c12994s00 = C12994s00.f56619a;
        if (!z || productsState.getPendingSelectedProductIds().isEmpty()) {
            return new Pair<>(productsState, c12994s00);
        }
        Set<String> pendingSelectedProductIds = productsState.getPendingSelectedProductIds();
        ArrayList arrayList = new ArrayList();
        for (Object obj : pendingSelectedProductIds) {
            if (productsState.getItems().containsKey((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return new Pair<>(productsState, c12994s00);
        }
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new Effect.NotifyListener.ProductSelected((AdaptyPaywallProduct) AbstractC10949fW0.m29435h0((String) it.next(), productsState.getItems())));
        }
        return new Pair<>(ProductsState.copy$default(productsState, null, null, AbstractC11920lS1.m32219s0(productsState.getPendingSelectedProductIds(), AbstractC8207tz.m34829y1(arrayList)), 3, null), arrayList2);
    }

    private static final String resolveTextParam(String str, Map<String, AdaptyUI.FlowConfiguration.TextItem> map) {
        AdaptyUI.FlowConfiguration.TextItem textItem = map.get(str);
        if (textItem == null) {
            return null;
        }
        String extractPlainText = extractPlainText(textItem.getValue());
        if (extractPlainText != null) {
            return extractPlainText;
        }
        AdaptyUI.FlowConfiguration.RichText fallback = textItem.getFallback();
        if (fallback != null) {
            return extractPlainText(fallback);
        }
        return null;
    }
}
