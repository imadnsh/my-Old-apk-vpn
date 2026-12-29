package com.adapty.p007ui.listeners;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.adapty.errors.AdaptyError;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.internal.data.cloud.BrowserLauncher;
import com.adapty.internal.p006di.Dependencies;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyProfile;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.models.AdaptyPurchaseResult;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.adapty.utils.AdaptyLogLevel;
import com.google.android.gms.tasks.Task;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C10910fC2;
import p000.C11574jI1;
import p000.C1531X5;
import p000.HU1;
import p000.IF1;
import p000.II1;
import p000.JI1;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J+\u0010&\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\u0003J\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u000fJ\u001f\u0010,\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010-J'\u0010.\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u0010-J'\u00103\u001a\u00020\u000b2\u0006\u00102\u001a\u0002012\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u00106J\u0017\u00108\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u0010\u000fJ\u001f\u0010;\u001a\u00020\u000b2\u0006\u0010:\u001a\u0002092\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b;\u0010<¨\u0006="}, m32050d2 = {"Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;", "<init>", "()V", "", "name", "", "", "params", "Landroid/content/Context;", "context", "LTi2;", "onAnalyticEvent", "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V", "onShowAppRate", "(Landroid/content/Context;)V", AdaptyUiEventListener.PERMISSION, "customArgs", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;", "callback", "onShowRequestPermission", "(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;Landroid/content/Context;)V", "Lcom/adapty/ui/AdaptyUI$Action;", "action", "onActionPerformed", "(Lcom/adapty/ui/AdaptyUI$Action;Landroid/content/Context;)V", "", "onBackPressed", "(Landroid/content/Context;)Z", "Lcom/adapty/models/AdaptyPaywallProduct;", "product", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;", "onPurchaseParamsReceived", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;", "onAwaitingPurchaseParams", "(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;)Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;", "Lcom/adapty/errors/AdaptyError;", "error", "onFinishWebPaymentNavigation", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V", "onLoadingProductsFailure", "(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)Z", "onFlowClosed", "onFlowShown", "onProductSelected", "(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V", "onPurchaseFailure", "(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V", "onPurchaseStarted", "Lcom/adapty/models/AdaptyPurchaseResult;", "purchaseResult", "onPurchaseFinished", "(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V", "onError", "(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V", "onRestoreFailure", "onRestoreStarted", "Lcom/adapty/models/AdaptyProfile;", "profile", "onRestoreSuccess", "(Lcom/adapty/models/AdaptyProfile;Landroid/content/Context;)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class AdaptyFlowDefaultEventListener implements AdaptyFlowEventListener {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onShowAppRate$lambda$3$lambda$2(AdaptyFlowDefaultEventListener adaptyFlowDefaultEventListener, JI1 ji1, Activity activity, Task task) {
        Object m34972o;
        AbstractC10379bz0.m10865q(adaptyFlowDefaultEventListener, "$this_runCatching");
        AbstractC10379bz0.m10865q(ji1, "$manager");
        AbstractC10379bz0.m10865q(activity, "$activity");
        AbstractC10379bz0.m10865q(task, "task");
        if (task.isSuccessful()) {
            try {
                m34972o = ((HU1) ji1).m3210m(activity, (II1) task.getResult());
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            Throwable m31478a = C11574jI1.m31478a(m34972o);
            if (m31478a != null) {
                UtilsKt.log(AdaptyLogLevel.WARN, new AdaptyFlowDefaultEventListener$onShowAppRate$1$1$2$1(m31478a));
            }
        }
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onActionPerformed(AdaptyUI.Action action, Context context) {
        Object m34972o;
        AbstractC10379bz0.m10865q(action, "action");
        AbstractC10379bz0.m10865q(context, "context");
        if (action.equals(AdaptyUI.Action.Close.INSTANCE)) {
            Activity activityOrNull = UtilsKt.getActivityOrNull(context);
            if (activityOrNull != null) {
                activityOrNull.onBackPressed();
                return;
            }
            return;
        }
        if (action instanceof AdaptyUI.Action.OpenUrl) {
            try {
                BrowserLauncher browserLauncher = (BrowserLauncher) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(BrowserLauncher.class), null);
                Uri parse = Uri.parse(((AdaptyUI.Action.OpenUrl) action).getUrl());
                AbstractC10379bz0.m10864p(parse, "parse(action.url)");
                browserLauncher.openUrl(context, parse, ((AdaptyUI.Action.OpenUrl) action).getPresentation());
                m34972o = Ti2.f14964a;
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            Throwable m31478a = C11574jI1.m31478a(m34972o);
            if (m31478a == null) {
                return;
            }
            UtilsKt.log(AdaptyLogLevel.ERROR, new AdaptyFlowDefaultEventListener$onActionPerformed$2$1(action, m31478a));
        }
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onAnalyticEvent(String name, Map<String, ? extends Object> params, Context context) {
        AbstractC10379bz0.m10865q(name, "name");
        AbstractC10379bz0.m10865q(params, "params");
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public AdaptyFlowEventListener.PurchaseParamsCallback.Companion onAwaitingPurchaseParams(AdaptyPaywallProduct product, Context context, AdaptyFlowEventListener.PurchaseParamsCallback onPurchaseParamsReceived) {
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(onPurchaseParamsReceived, "onPurchaseParamsReceived");
        onPurchaseParamsReceived.invoke(AdaptyPurchaseParameters.Empty);
        return AdaptyFlowEventListener.PurchaseParamsCallback.INSTANCE;
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public boolean onBackPressed(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return true;
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onError(AdaptyError error, Context context) {
        AbstractC10379bz0.m10865q(error, "error");
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onFinishWebPaymentNavigation(AdaptyPaywallProduct product, AdaptyError error, Context context) {
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onFlowClosed() {
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onFlowShown(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public boolean onLoadingProductsFailure(AdaptyError error, Context context) {
        AbstractC10379bz0.m10865q(error, "error");
        AbstractC10379bz0.m10865q(context, "context");
        return false;
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onProductSelected(AdaptyPaywallProduct product, Context context) {
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onPurchaseFailure(AdaptyError error, AdaptyPaywallProduct product, Context context) {
        AbstractC10379bz0.m10865q(error, "error");
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onPurchaseFinished(AdaptyPurchaseResult purchaseResult, AdaptyPaywallProduct product, Context context) {
        AbstractC10379bz0.m10865q(purchaseResult, "purchaseResult");
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onPurchaseStarted(AdaptyPaywallProduct product, Context context) {
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onRestoreFailure(AdaptyError error, Context context) {
        AbstractC10379bz0.m10865q(error, "error");
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onRestoreStarted(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onRestoreSuccess(AdaptyProfile profile, Context context) {
        AbstractC10379bz0.m10865q(profile, "profile");
        AbstractC10379bz0.m10865q(context, "context");
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onShowAppRate(Context context) {
        Object m34972o;
        AbstractC10379bz0.m10865q(context, "context");
        Activity activityOrNull = UtilsKt.getActivityOrNull(context);
        if (activityOrNull == null) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            HU1 hu1 = new HU1(new C10910fC2(context));
            m34972o = hu1.m3211n().addOnCompleteListener(new C1531X5(this, hu1, activityOrNull, 0));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            return;
        }
        UtilsKt.log(AdaptyLogLevel.WARN, new AdaptyFlowDefaultEventListener$onShowAppRate$2$1(m31478a));
    }

    @Override // com.adapty.p007ui.listeners.AdaptyFlowEventListener
    public void onShowRequestPermission(String permission, Map<String, String> customArgs, AdaptyFlowEventListener.PermissionCallback callback, Context context) {
        AbstractC10379bz0.m10865q(callback, "callback");
        AbstractC10379bz0.m10865q(context, "context");
        callback.invoke(false, null);
    }
}
