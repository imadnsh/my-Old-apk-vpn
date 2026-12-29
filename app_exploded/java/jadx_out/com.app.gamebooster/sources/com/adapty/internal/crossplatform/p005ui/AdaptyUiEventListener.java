package com.adapty.internal.crossplatform.p005ui;

import android.content.Context;
import com.adapty.errors.AdaptyError;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyProductSubscriptionDetails;
import com.adapty.models.AdaptyProfile;
import com.adapty.models.AdaptyPurchaseResult;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC7626li;
import p000.AbstractC8323vk;

@Metadata(m32049d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000 =2\u00020\u0001:\u0001=B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0013J'\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010#J+\u0010+\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010#J5\u00103\u001a\u00020\n2\u0006\u0010/\u001a\u00020.2\u0014\u00102\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u000101002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\n2\u0006\u00106\u001a\u000205H&¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;", "Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;", "Lcom/adapty/internal/crossplatform/ui/FlowUiData;", "currentData", "<init>", "(Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V", "Lcom/adapty/ui/AdaptyUI$Action;", "action", "Landroid/content/Context;", "context", "LTi2;", "onActionPerformed", "(Lcom/adapty/ui/AdaptyUI$Action;Landroid/content/Context;)V", "", "onBackPressed", "(Landroid/content/Context;)Z", "Lcom/adapty/models/AdaptyPaywallProduct;", "product", "onProductSelected", "(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V", "Lcom/adapty/errors/AdaptyError;", "error", "onPurchaseFailure", "(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V", "onPurchaseStarted", "Lcom/adapty/models/AdaptyPurchaseResult;", "purchaseResult", "onPurchaseFinished", "(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V", "onLoadingProductsFailure", "(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)Z", "onError", "(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V", "onRestoreFailure", "onRestoreStarted", "(Landroid/content/Context;)V", "Lcom/adapty/models/AdaptyProfile;", "profile", "onRestoreSuccess", "(Lcom/adapty/models/AdaptyProfile;Landroid/content/Context;)V", "onFlowClosed", "()V", "onFlowShown", "onFinishWebPaymentNavigation", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V", "onShowAppRate", "", "name", "", "", "params", "onAnalyticEvent", "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;", "event", "onEvent", "(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V", "Lcom/adapty/internal/crossplatform/ui/FlowUiData;", "Ljava/util/concurrent/atomic/AtomicInteger;", "retryCounter", "Ljava/util/concurrent/atomic/AtomicInteger;", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AdaptyUiEventListener extends AdaptyFlowDefaultEventListener {
    public static final String ACTION = "action";
    public static final String ACTION_ID = "action_id";
    public static final String CUSTOM_ARGS = "custom_args";
    public static final String ERROR = "error";
    public static final String EVENT = "event";
    public static final String EVENT_ID = "event_id";
    public static final String FLOW_VIEW_DID_APPEAR = "flow_view_did_appear";
    public static final String FLOW_VIEW_DID_ASK_PERMISSION = "flow_view_did_ask_permission";
    public static final String FLOW_VIEW_DID_DISAPPEAR = "flow_view_did_disappear";
    public static final String FLOW_VIEW_DID_FAIL_LOADING_PRODUCTS = "flow_view_did_fail_loading_products";
    public static final String FLOW_VIEW_DID_FAIL_PURCHASE = "flow_view_did_fail_purchase";
    public static final String FLOW_VIEW_DID_FAIL_RESTORE = "flow_view_did_fail_restore";
    public static final String FLOW_VIEW_DID_FINISH_PURCHASE = "flow_view_did_finish_purchase";
    public static final String FLOW_VIEW_DID_FINISH_RESTORE = "flow_view_did_finish_restore";
    public static final String FLOW_VIEW_DID_FINISH_WEB_PAYMENT_NAVIGATION = "flow_view_did_finish_web_payment_navigation";
    public static final String FLOW_VIEW_DID_PERFORM_ACTION = "flow_view_did_perform_action";
    public static final String FLOW_VIEW_DID_RECEIVE_ANALYTIC_EVENT = "flow_view_did_receive_analytic_event";
    public static final String FLOW_VIEW_DID_RECEIVE_ERROR = "flow_view_did_receive_error";
    public static final String FLOW_VIEW_DID_REQUEST_APP_REVIEW = "flow_view_did_request_app_review";
    public static final String FLOW_VIEW_DID_SELECT_PRODUCT = "flow_view_did_select_product";
    public static final String FLOW_VIEW_DID_START_PURCHASE = "flow_view_did_start_purchase";
    public static final String FLOW_VIEW_DID_START_RESTORE = "flow_view_did_start_restore";
    public static final String FLOW_VIEW_OBSERVER_DID_INITIATE_PURCHASE = "flow_view_observer_did_initiate_purchase";
    public static final String FLOW_VIEW_OBSERVER_DID_INITIATE_RESTORE = "flow_view_observer_did_initiate_restore";
    public static final String META = "meta";
    public static final String NAME = "name";
    public static final String PARAMS = "params";
    public static final String PERMISSION = "permission";
    public static final String PRODUCT = "product";
    public static final String PRODUCT_ID = "product_id";
    public static final String PROFILE = "profile";
    public static final String PURCHASE_RESULT = "purchased_result";
    public static final String VIEW = "view";
    private final FlowUiData currentData;
    private final AtomicInteger retryCounter;

    public AdaptyUiEventListener(FlowUiData flowUiData) {
        AbstractC10379bz0.m10865q(flowUiData, "currentData");
        this.currentData = flowUiData;
        this.retryCounter = new AtomicInteger();
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onActionPerformed(AdaptyUI.Action action, Context context) {
        AbstractC10379bz0.m10865q(action, "action");
        AbstractC10379bz0.m10865q(context, "context");
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_PERFORM_ACTION, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView()), new Pair("action", action)}));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onAnalyticEvent(String name, Map<String, ? extends Object> params, Context context) {
        AbstractC10379bz0.m10865q(name, "name");
        AbstractC10379bz0.m10865q(params, "params");
        AbstractC10379bz0.m10865q(context, "context");
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_RECEIVE_ANALYTIC_EVENT, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView()), new Pair("name", name), new Pair("params", params)}));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public boolean onBackPressed(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_PERFORM_ACTION, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView()), new Pair("action", AbstractC0804Lz.m4599p("type", "system_back"))}));
        return true;
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onError(AdaptyError error, Context context) {
        AbstractC10379bz0.m10865q(error, "error");
        AbstractC10379bz0.m10865q(context, "context");
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_RECEIVE_ERROR, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView()), new Pair("error", error)}));
    }

    public abstract void onEvent(AdaptyUiEvent event);

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onFinishWebPaymentNavigation(AdaptyPaywallProduct product, AdaptyError error, Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        Pair[] pairArr = (Pair[]) AbstractC7626li.m32302u0(new Pair[]{new Pair(VIEW, this.currentData.getView()), product != null ? new Pair("product", product) : null, error != null ? new Pair("error", error) : null}).toArray(new Pair[0]);
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_FINISH_WEB_PAYMENT_NAVIGATION, (Pair<String, ? extends Object>[]) Arrays.copyOf(pairArr, pairArr.length)));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onFlowClosed() {
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_DISAPPEAR, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView())}));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onFlowShown(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_APPEAR, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView())}));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public boolean onLoadingProductsFailure(AdaptyError error, Context context) {
        AbstractC10379bz0.m10865q(error, "error");
        AbstractC10379bz0.m10865q(context, "context");
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_FAIL_LOADING_PRODUCTS, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView()), new Pair("error", error)}));
        return this.retryCounter.incrementAndGet() <= 3;
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onProductSelected(AdaptyPaywallProduct product, Context context) {
        String vendorProductId;
        String basePlanId;
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
        Pair pair = new Pair(VIEW, this.currentData.getView());
        AdaptyProductSubscriptionDetails subscriptionDetails = product.getSubscriptionDetails();
        if (subscriptionDetails == null || (basePlanId = subscriptionDetails.getBasePlanId()) == null || (vendorProductId = AbstractC8323vk.m35212w(basePlanId, ":", product.getVendorProductId())) == null) {
            vendorProductId = product.getVendorProductId();
        }
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_SELECT_PRODUCT, (Pair<String, ? extends Object>[]) new Pair[]{pair, new Pair("product_id", vendorProductId)}));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onPurchaseFailure(AdaptyError error, AdaptyPaywallProduct product, Context context) {
        AbstractC10379bz0.m10865q(error, "error");
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_FAIL_PURCHASE, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView()), new Pair("product", product), new Pair("error", error)}));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onPurchaseFinished(AdaptyPurchaseResult purchaseResult, AdaptyPaywallProduct product, Context context) {
        AbstractC10379bz0.m10865q(purchaseResult, "purchaseResult");
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_FINISH_PURCHASE, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView()), new Pair("product", product), new Pair(PURCHASE_RESULT, purchaseResult)}));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onPurchaseStarted(AdaptyPaywallProduct product, Context context) {
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_START_PURCHASE, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView()), new Pair("product", product)}));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onRestoreFailure(AdaptyError error, Context context) {
        AbstractC10379bz0.m10865q(error, "error");
        AbstractC10379bz0.m10865q(context, "context");
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_FAIL_RESTORE, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView()), new Pair("error", error)}));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onRestoreStarted(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_START_RESTORE, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView())}));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onRestoreSuccess(AdaptyProfile profile, Context context) {
        AbstractC10379bz0.m10865q(profile, "profile");
        AbstractC10379bz0.m10865q(context, "context");
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_FINISH_RESTORE, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView()), new Pair("profile", profile)}));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onShowAppRate(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        onEvent(new AdaptyUiEvent(FLOW_VIEW_DID_REQUEST_APP_REVIEW, (Pair<String, ? extends Object>[]) new Pair[]{new Pair(VIEW, this.currentData.getView())}));
    }
}
