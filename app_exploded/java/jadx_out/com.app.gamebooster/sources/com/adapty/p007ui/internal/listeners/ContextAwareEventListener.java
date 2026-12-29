package com.adapty.p007ui.internal.listeners;

import android.content.Context;
import com.adapty.errors.AdaptyError;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyProfile;
import com.adapty.models.AdaptyPurchaseResult;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010#J'\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010!J\u001f\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u00102J5\u00108\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0006\u0012\u0004\u0018\u000106052\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010!J?\u0010?\u001a\u00020\u000b2\b\u0010;\u001a\u0004\u0018\u0001032\u0014\u0010<\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000203\u0018\u0001052\u0006\u0010>\u001a\u00020=2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010AR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010BR\u0011\u0010\n\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006E"}, m32050d2 = {"Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;", "delegate", "Lkotlin/Function0;", "Landroid/content/Context;", "contextProvider", "<init>", "(Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lte0;)V", "Lcom/adapty/ui/AdaptyUI$Action;", "action", "context", "LTi2;", "onActionPerformed", "(Lcom/adapty/ui/AdaptyUI$Action;Landroid/content/Context;)V", "", "onBackPressed", "(Landroid/content/Context;)Z", "Lcom/adapty/models/AdaptyPaywallProduct;", "product", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;", "onPurchaseParamsReceived", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;", "onAwaitingPurchaseParams", "(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;)Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;", "Lcom/adapty/errors/AdaptyError;", "error", "onFinishWebPaymentNavigation", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V", "onLoadingProductsFailure", "(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)Z", "onFlowClosed", "()V", "onFlowShown", "(Landroid/content/Context;)V", "onProductSelected", "(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V", "onPurchaseFailure", "(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V", "onPurchaseStarted", "Lcom/adapty/models/AdaptyPurchaseResult;", "purchaseResult", "onPurchaseFinished", "(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V", "onError", "(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V", "onRestoreFailure", "onRestoreStarted", "Lcom/adapty/models/AdaptyProfile;", "profile", "onRestoreSuccess", "(Lcom/adapty/models/AdaptyProfile;Landroid/content/Context;)V", "", "name", "", "", "params", "onAnalyticEvent", "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V", "onShowAppRate", AdaptyUiEventListener.PERMISSION, "customArgs", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;", "callback", "onShowRequestPermission", "(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;Landroid/content/Context;)V", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;", "Lte0;", "getContext", "()Landroid/content/Context;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ContextAwareEventListener implements AdaptyFlowEventListener {
    private final InterfaceC13254te0 contextProvider;
    private final AdaptyFlowEventListener delegate;

    public ContextAwareEventListener(AdaptyFlowEventListener adaptyFlowEventListener, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(adaptyFlowEventListener, "delegate");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "contextProvider");
        this.delegate = adaptyFlowEventListener;
        this.contextProvider = interfaceC13254te0;
    }

    public final Context getContext() {
        return (Context) this.contextProvider.invoke();
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onActionPerformed(AdaptyUI.Action action, Context context) {
        AbstractC10379bz0.m10865q(action, "action");
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onActionPerformed(action, (Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onAnalyticEvent(String name, Map<String, ? extends Object> params, Context context) {
        AbstractC10379bz0.m10865q(name, "name");
        AbstractC10379bz0.m10865q(params, "params");
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onAnalyticEvent(name, params, (Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public AdaptyFlowEventListener.PurchaseParamsCallback.Companion onAwaitingPurchaseParams(AdaptyPaywallProduct product, Context context, AdaptyFlowEventListener.PurchaseParamsCallback onPurchaseParamsReceived) {
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(onPurchaseParamsReceived, "onPurchaseParamsReceived");
        return this.delegate.onAwaitingPurchaseParams(product, (Context) this.contextProvider.invoke(), onPurchaseParamsReceived);
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public boolean onBackPressed(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return this.delegate.onBackPressed((Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onError(AdaptyError error, Context context) {
        AbstractC10379bz0.m10865q(error, "error");
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onError(error, (Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onFinishWebPaymentNavigation(AdaptyPaywallProduct product, AdaptyError error, Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onFinishWebPaymentNavigation(product, error, (Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onFlowClosed() {
        this.delegate.onFlowClosed();
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onFlowShown(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onFlowShown((Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public boolean onLoadingProductsFailure(AdaptyError error, Context context) {
        AbstractC10379bz0.m10865q(error, "error");
        AbstractC10379bz0.m10865q(context, "context");
        return this.delegate.onLoadingProductsFailure(error, (Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onProductSelected(AdaptyPaywallProduct product, Context context) {
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onProductSelected(product, (Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onPurchaseFailure(AdaptyError error, AdaptyPaywallProduct product, Context context) {
        AbstractC10379bz0.m10865q(error, "error");
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onPurchaseFailure(error, product, (Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onPurchaseFinished(AdaptyPurchaseResult purchaseResult, AdaptyPaywallProduct product, Context context) {
        AbstractC10379bz0.m10865q(purchaseResult, "purchaseResult");
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onPurchaseFinished(purchaseResult, product, (Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onPurchaseStarted(AdaptyPaywallProduct product, Context context) {
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onPurchaseStarted(product, (Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onRestoreFailure(AdaptyError error, Context context) {
        AbstractC10379bz0.m10865q(error, "error");
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onRestoreFailure(error, (Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onRestoreStarted(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onRestoreStarted((Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onRestoreSuccess(AdaptyProfile profile, Context context) {
        AbstractC10379bz0.m10865q(profile, "profile");
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onRestoreSuccess(profile, (Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onShowAppRate(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onShowAppRate((Context) this.contextProvider.invoke());
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onShowRequestPermission(String permission, Map<String, String> customArgs, AdaptyFlowEventListener.PermissionCallback callback, Context context) {
        AbstractC10379bz0.m10865q(callback, "callback");
        AbstractC10379bz0.m10865q(context, "context");
        this.delegate.onShowRequestPermission(permission, customArgs, callback, (Context) this.contextProvider.invoke());
    }
}
