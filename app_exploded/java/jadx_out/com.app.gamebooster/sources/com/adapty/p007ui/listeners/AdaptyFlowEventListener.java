package com.adapty.p007ui.listeners;

import android.content.Context;
import com.adapty.errors.AdaptyError;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyProfile;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.models.AdaptyPurchaseResult;
import com.adapty.p007ui.AdaptyUI;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0002;<J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0015\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b!\u0010\u001eJ'\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b(\u0010'J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b)\u0010\u001cJ\u001f\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b,\u0010-J5\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u00010\u0001002\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b4\u0010\u001cJ?\u00109\u001a\u00020\u00062\b\u00105\u001a\u0004\u0018\u00010.2\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0018\u0001002\u0006\u00108\u001a\u0002072\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b9\u0010:¨\u0006="}, m32050d2 = {"Lcom/adapty/ui/listeners/AdaptyFlowEventListener;", "", "Lcom/adapty/ui/AdaptyUI$Action;", "action", "Landroid/content/Context;", "context", "LTi2;", "onActionPerformed", "(Lcom/adapty/ui/AdaptyUI$Action;Landroid/content/Context;)V", "", "onBackPressed", "(Landroid/content/Context;)Z", "Lcom/adapty/models/AdaptyPaywallProduct;", "product", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;", "onPurchaseParamsReceived", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;", "onAwaitingPurchaseParams", "(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;)Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;", "Lcom/adapty/errors/AdaptyError;", "error", "onFinishWebPaymentNavigation", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V", "onLoadingProductsFailure", "(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)Z", "onFlowClosed", "()V", "onFlowShown", "(Landroid/content/Context;)V", "onProductSelected", "(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V", "onPurchaseFailure", "(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V", "onPurchaseStarted", "Lcom/adapty/models/AdaptyPurchaseResult;", "purchaseResult", "onPurchaseFinished", "(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V", "onError", "(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V", "onRestoreFailure", "onRestoreStarted", "Lcom/adapty/models/AdaptyProfile;", "profile", "onRestoreSuccess", "(Lcom/adapty/models/AdaptyProfile;Landroid/content/Context;)V", "", "name", "", "params", "onAnalyticEvent", "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V", "onShowAppRate", AdaptyUiEventListener.PERMISSION, "customArgs", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;", "callback", "onShowRequestPermission", "(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;Landroid/content/Context;)V", "PermissionCallback", "PurchaseParamsCallback", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface AdaptyFlowEventListener {

    @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\"\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H¦\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;", "", "", "granted", "", "detailResult", "LTi2;", "invoke", "(ZLjava/lang/String;)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface PermissionCallback {
        void invoke(boolean granted, String detailResult);
    }

    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;", "", "Lcom/adapty/models/AdaptyPurchaseParameters;", "purchaseParams", "LTi2;", "invoke", "(Lcom/adapty/models/AdaptyPurchaseParameters;)V", "IveBeenInvoked", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface PurchaseParamsCallback {

        /* renamed from: IveBeenInvoked, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;", "", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.listeners.AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked, reason: from kotlin metadata */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }
        }

        void invoke(AdaptyPurchaseParameters purchaseParams);
    }

    void onActionPerformed(AdaptyUI.Action action, Context context);

    void onAnalyticEvent(String name, Map<String, ? extends Object> params, Context context);

    PurchaseParamsCallback.Companion onAwaitingPurchaseParams(AdaptyPaywallProduct product, Context context, PurchaseParamsCallback onPurchaseParamsReceived);

    boolean onBackPressed(Context context);

    void onError(AdaptyError error, Context context);

    void onFinishWebPaymentNavigation(AdaptyPaywallProduct product, AdaptyError error, Context context);

    void onFlowClosed();

    void onFlowShown(Context context);

    boolean onLoadingProductsFailure(AdaptyError error, Context context);

    void onProductSelected(AdaptyPaywallProduct product, Context context);

    void onPurchaseFailure(AdaptyError error, AdaptyPaywallProduct product, Context context);

    void onPurchaseFinished(AdaptyPurchaseResult purchaseResult, AdaptyPaywallProduct product, Context context);

    void onPurchaseStarted(AdaptyPaywallProduct product, Context context);

    void onRestoreFailure(AdaptyError error, Context context);

    void onRestoreStarted(Context context);

    void onRestoreSuccess(AdaptyProfile profile, Context context);

    void onShowAppRate(Context context);

    void onShowRequestPermission(String permission, Map<String, String> customArgs, PermissionCallback callback, Context context);
}
