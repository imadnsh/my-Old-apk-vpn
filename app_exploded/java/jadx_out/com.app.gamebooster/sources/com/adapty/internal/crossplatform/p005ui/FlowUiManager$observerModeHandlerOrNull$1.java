package com.adapty.internal.crossplatform.p005ui;

import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.C1531X5;

@Metadata(m32049d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m32050d2 = {"com/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", "Lcom/adapty/models/AdaptyPaywallProduct;", "product", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;", "onStartPurchase", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;", "onFinishPurchase", "LTi2;", "onPurchaseInitiated", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;)V", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;", "getRestoreHandler", "()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowUiManager$observerModeHandlerOrNull$1 implements AdaptyUiObserverModeHandler {
    final /* synthetic */ FlowUiData $currentData;
    final /* synthetic */ AdaptyUiEventListener $eventListener;
    final /* synthetic */ FlowUiManager this$0;

    public FlowUiManager$observerModeHandlerOrNull$1(FlowUiManager flowUiManager, AdaptyUiEventListener adaptyUiEventListener, FlowUiData flowUiData) {
        this.this$0 = flowUiManager;
        this.$eventListener = adaptyUiEventListener;
        this.$currentData = flowUiData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRestoreHandler$lambda$0(FlowUiManager flowUiManager, AdaptyUiEventListener adaptyUiEventListener, FlowUiData flowUiData, AdaptyUiObserverModeHandler.RestoreStartCallback restoreStartCallback, AdaptyUiObserverModeHandler.RestoreFinishCallback restoreFinishCallback) {
        String registerObserverRestore;
        AbstractC10379bz0.m10865q(flowUiManager, "this$0");
        AbstractC10379bz0.m10865q(adaptyUiEventListener, "$eventListener");
        AbstractC10379bz0.m10865q(flowUiData, "$currentData");
        AbstractC10379bz0.m10865q(restoreStartCallback, "onStartRestore");
        AbstractC10379bz0.m10865q(restoreFinishCallback, "onFinishRestore");
        registerObserverRestore = flowUiManager.registerObserverRestore(restoreStartCallback, restoreFinishCallback);
        adaptyUiEventListener.onEvent(new AdaptyUiEvent(AdaptyUiEventListener.FLOW_VIEW_OBSERVER_DID_INITIATE_RESTORE, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(AdaptyUiEventListener.VIEW, flowUiData.getView()), new Pair("event_id", registerObserverRestore)}));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler
    public AdaptyUiObserverModeHandler.RestoreHandler getRestoreHandler() {
        return new C1531X5(this.this$0, this.$eventListener, this.$currentData, 5);
    }

    @Override // com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler
    public void onPurchaseInitiated(AdaptyPaywallProduct product, AdaptyUiObserverModeHandler.PurchaseStartCallback onStartPurchase, AdaptyUiObserverModeHandler.PurchaseFinishCallback onFinishPurchase) {
        String registerObserverPurchase;
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(onStartPurchase, "onStartPurchase");
        AbstractC10379bz0.m10865q(onFinishPurchase, "onFinishPurchase");
        registerObserverPurchase = this.this$0.registerObserverPurchase(onStartPurchase, onFinishPurchase);
        this.$eventListener.onEvent(new AdaptyUiEvent(AdaptyUiEventListener.FLOW_VIEW_OBSERVER_DID_INITIATE_PURCHASE, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(AdaptyUiEventListener.VIEW, this.$currentData.getView()), new Pair("event_id", registerObserverPurchase), new Pair("product", product)}));
    }
}
