package com.adapty.p007ui.internal.store;

import android.app.Activity;
import com.adapty.Adapty;
import com.adapty.errors.AdaptyError;
import com.adapty.models.AdaptyProfile;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.models.AdaptyPurchaseResult;
import com.adapty.models.AdaptyWebPresentation;
import com.adapty.p007ui.internal.listeners.ContextAwareEventListener;
import com.adapty.p007ui.internal.store.Effect;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.AdaptyResult;
import com.adapty.utils.ErrorCallback;
import com.adapty.utils.ResultCallback;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.RunnableC1397V5;

@Metadata(m32049d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017¨\u0006\u0018"}, m32050d2 = {"Lcom/adapty/ui/internal/store/PurchaseEffectHandler;", "Lcom/adapty/ui/internal/store/EffectHandler;", "LSG;", "scope", "", "flowKey", "Lkotlin/Function0;", "Landroid/app/Activity;", "activityProvider", "Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;", "listenerProvider", "<init>", "(LSG;Ljava/lang/String;Lte0;Lte0;)V", "Lcom/adapty/ui/internal/store/Effect;", "effect", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "handle", "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V", "LSG;", "Ljava/lang/String;", "Lte0;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PurchaseEffectHandler implements EffectHandler {
    private final InterfaceC13254te0 activityProvider;
    private final String flowKey;
    private final InterfaceC13254te0 listenerProvider;
    private final InterfaceC1218SG scope;

    public PurchaseEffectHandler(InterfaceC1218SG interfaceC1218SG, String str, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        AbstractC10379bz0.m10865q(str, "flowKey");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "activityProvider");
        AbstractC10379bz0.m10865q(interfaceC13254te02, "listenerProvider");
        this.scope = interfaceC1218SG;
        this.flowKey = str;
        this.activityProvider = interfaceC13254te0;
        this.listenerProvider = interfaceC13254te02;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handle$lambda$0(Activity activity, final Effect effect, final PurchaseEffectHandler purchaseEffectHandler, final Function1 function1) {
        AbstractC10379bz0.m10865q(activity, "$activity");
        AbstractC10379bz0.m10865q(effect, "$effect");
        AbstractC10379bz0.m10865q(purchaseEffectHandler, "this$0");
        AbstractC10379bz0.m10865q(function1, "$dispatch");
        Effect.StartPurchaseFlow startPurchaseFlow = (Effect.StartPurchaseFlow) effect;
        Adapty.makePurchase(activity, startPurchaseFlow.getProduct(), startPurchaseFlow.getParams(), new ResultCallback<AdaptyPurchaseResult>() { // from class: com.adapty.ui.internal.store.PurchaseEffectHandler$handle$3$1
            @Override // com.adapty.utils.Callback
            public final void onResult(AdaptyResult<AdaptyPurchaseResult> adaptyResult) {
                InterfaceC1218SG interfaceC1218SG;
                AbstractC10379bz0.m10865q(adaptyResult, "result");
                interfaceC1218SG = PurchaseEffectHandler.this.scope;
                AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new PurchaseEffectHandler$handle$3$1$onResult$1(function1, adaptyResult, effect, PurchaseEffectHandler.this, null), 3);
            }
        });
    }

    @Override // com.adapty.p007ui.internal.store.EffectHandler
    public void handle(final Effect effect, final Function1 dispatch) {
        AbstractC10379bz0.m10865q(effect, "effect");
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        if (effect instanceof Effect.AwaitPurchaseParams) {
            ContextAwareEventListener contextAwareEventListener = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener != null) {
                contextAwareEventListener.onAwaitingPurchaseParams(((Effect.AwaitPurchaseParams) effect).getProduct(), contextAwareEventListener.getContext(), new AdaptyFlowEventListener.PurchaseParamsCallback() { // from class: com.adapty.ui.internal.store.PurchaseEffectHandler$handle$1
                    @Override // com.adapty.ui.listeners.AdaptyFlowEventListener.PurchaseParamsCallback
                    public final void invoke(AdaptyPurchaseParameters adaptyPurchaseParameters) {
                        InterfaceC1218SG interfaceC1218SG;
                        AbstractC10379bz0.m10865q(adaptyPurchaseParameters, "params");
                        interfaceC1218SG = PurchaseEffectHandler.this.scope;
                        AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new PurchaseEffectHandler$handle$1$invoke$1(dispatch, adaptyPurchaseParameters, effect, null), 3);
                    }
                });
            }
        } else {
            if (!(effect instanceof Effect.StartPurchaseFlow)) {
                if (!(effect instanceof Effect.StartWebPurchase)) {
                    if (effect instanceof Effect.StartRestoreFlow) {
                        UtilsKt.log(AdaptyLogLevel.VERBOSE, new PurchaseEffectHandler$handle$5(this));
                        Adapty.restorePurchases(new ResultCallback<AdaptyProfile>() { // from class: com.adapty.ui.internal.store.PurchaseEffectHandler$handle$6
                            @Override // com.adapty.utils.Callback
                            public final void onResult(AdaptyResult<AdaptyProfile> adaptyResult) {
                                InterfaceC1218SG interfaceC1218SG;
                                AbstractC10379bz0.m10865q(adaptyResult, "result");
                                interfaceC1218SG = PurchaseEffectHandler.this.scope;
                                AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new PurchaseEffectHandler$handle$6$onResult$1(dispatch, adaptyResult, PurchaseEffectHandler.this, null), 3);
                            }
                        });
                        return;
                    }
                    return;
                }
                Activity activity = (Activity) this.activityProvider.invoke();
                if (activity == null) {
                    return;
                }
                UtilsKt.log(AdaptyLogLevel.VERBOSE, new PurchaseEffectHandler$handle$4(this));
                Effect.StartWebPurchase startWebPurchase = (Effect.StartWebPurchase) effect;
                AdaptyWebPresentation adaptyWebPresentation = AbstractC10379bz0.m10859k(startWebPurchase.getOpenIn(), "browser_in_app") ? AdaptyWebPresentation.InAppBrowser : AdaptyWebPresentation.ExternalBrowser;
                final ContextAwareEventListener contextAwareEventListener2 = (ContextAwareEventListener) this.listenerProvider.invoke();
                Adapty.openWebPaywall(activity, startWebPurchase.getProduct(), adaptyWebPresentation, new ErrorCallback() { // from class: com.adapty.ui.internal.store.PurchaseEffectHandler$handle$callback$1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.adapty.utils.Callback
                    public final void onResult(AdaptyError adaptyError) {
                        if (adaptyError != null) {
                            UtilsKt.log(AdaptyLogLevel.ERROR, new PurchaseEffectHandler$handle$callback$1$onResult$1(this, adaptyError));
                            ContextAwareEventListener contextAwareEventListener3 = ContextAwareEventListener.this;
                            if (contextAwareEventListener3 != null) {
                                contextAwareEventListener3.onFinishWebPaymentNavigation(null, adaptyError, contextAwareEventListener3.getContext());
                                return;
                            }
                            return;
                        }
                        UtilsKt.log(AdaptyLogLevel.VERBOSE, new PurchaseEffectHandler$handle$callback$1$onResult$2(this));
                        ContextAwareEventListener contextAwareEventListener4 = ContextAwareEventListener.this;
                        if (contextAwareEventListener4 != null) {
                            contextAwareEventListener4.onFinishWebPaymentNavigation(((Effect.StartWebPurchase) effect).getProduct(), null, ContextAwareEventListener.this.getContext());
                        }
                    }
                });
                return;
            }
            Activity activity2 = (Activity) this.activityProvider.invoke();
            if (activity2 != null) {
                UtilsKt.log(AdaptyLogLevel.VERBOSE, new PurchaseEffectHandler$handle$2(this));
                activity2.runOnUiThread(new RunnableC1397V5(activity2, (Object) effect, (Object) this, (Object) dispatch, 16));
            }
        }
    }
}
