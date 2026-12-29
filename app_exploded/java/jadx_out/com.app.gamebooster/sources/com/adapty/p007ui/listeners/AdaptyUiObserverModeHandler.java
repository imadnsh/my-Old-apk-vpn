package com.adapty.p007ui.listeners;

import com.adapty.models.AdaptyPaywallProduct;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0005\u000e\u000f\u0010\u0011\u0012J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", "", "Lcom/adapty/models/AdaptyPaywallProduct;", "product", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;", "onStartPurchase", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;", "onFinishPurchase", "LTi2;", "onPurchaseInitiated", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;)V", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;", "getRestoreHandler", "()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;", "PurchaseFinishCallback", "PurchaseStartCallback", "RestoreFinishCallback", "RestoreHandler", "RestoreStartCallback", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface AdaptyUiObserverModeHandler {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class DefaultImpls {
        public static RestoreHandler getRestoreHandler(AdaptyUiObserverModeHandler adaptyUiObserverModeHandler) {
            return null;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;", "", "LTi2;", "invoke", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface PurchaseFinishCallback {
        void invoke();
    }

    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;", "", "LTi2;", "invoke", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface PurchaseStartCallback {
        void invoke();
    }

    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;", "", "LTi2;", "invoke", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface RestoreFinishCallback {
        void invoke();
    }

    @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;", "", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;", "onStartRestore", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;", "onFinishRestore", "LTi2;", "onRestoreInitiated", "(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface RestoreHandler {
        void onRestoreInitiated(RestoreStartCallback onStartRestore, RestoreFinishCallback onFinishRestore);
    }

    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;", "", "LTi2;", "invoke", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface RestoreStartCallback {
        void invoke();
    }

    RestoreHandler getRestoreHandler();

    void onPurchaseInitiated(AdaptyPaywallProduct product, PurchaseStartCallback onStartPurchase, PurchaseFinishCallback onFinishPurchase);
}
