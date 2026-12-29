package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.internal.listeners.ContextAwareEventListener;
import com.adapty.p007ui.internal.store.Effect;
import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/ListenerEffectHandler;", "Lcom/adapty/ui/internal/store/EffectHandler;", "Lkotlin/Function0;", "Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;", "listenerProvider", "<init>", "(Lte0;)V", "Lcom/adapty/ui/internal/store/Effect;", "effect", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "handle", "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V", "Lte0;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ListenerEffectHandler implements EffectHandler {
    private final InterfaceC13254te0 listenerProvider;

    public ListenerEffectHandler(InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "listenerProvider");
        this.listenerProvider = interfaceC13254te0;
    }

    @Override // com.adapty.p007ui.internal.store.EffectHandler
    public void handle(Effect effect, final Function1 dispatch) {
        ContextAwareEventListener contextAwareEventListener;
        AbstractC10379bz0.m10865q(effect, "effect");
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        if (effect instanceof Effect.NotifyListener.ActionPerformed) {
            ContextAwareEventListener contextAwareEventListener2 = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener2 == null) {
                return;
            }
            contextAwareEventListener2.onActionPerformed(((Effect.NotifyListener.ActionPerformed) effect).getAction(), contextAwareEventListener2.getContext());
            return;
        }
        if (effect instanceof Effect.NotifyListener.ProductSelected) {
            ContextAwareEventListener contextAwareEventListener3 = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener3 == null) {
                return;
            }
            contextAwareEventListener3.onProductSelected(((Effect.NotifyListener.ProductSelected) effect).getProduct(), contextAwareEventListener3.getContext());
            return;
        }
        if (effect instanceof Effect.NotifyListener.PurchaseStarted) {
            ContextAwareEventListener contextAwareEventListener4 = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener4 == null) {
                return;
            }
            contextAwareEventListener4.onPurchaseStarted(((Effect.NotifyListener.PurchaseStarted) effect).getProduct(), contextAwareEventListener4.getContext());
            return;
        }
        if (effect instanceof Effect.NotifyListener.PurchaseFinished) {
            ContextAwareEventListener contextAwareEventListener5 = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener5 == null) {
                return;
            }
            Effect.NotifyListener.PurchaseFinished purchaseFinished = (Effect.NotifyListener.PurchaseFinished) effect;
            contextAwareEventListener5.onPurchaseFinished(purchaseFinished.getResult(), purchaseFinished.getProduct(), contextAwareEventListener5.getContext());
            return;
        }
        if (effect instanceof Effect.NotifyListener.PurchaseFailed) {
            ContextAwareEventListener contextAwareEventListener6 = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener6 == null) {
                return;
            }
            Effect.NotifyListener.PurchaseFailed purchaseFailed = (Effect.NotifyListener.PurchaseFailed) effect;
            contextAwareEventListener6.onPurchaseFailure(purchaseFailed.getError(), purchaseFailed.getProduct(), contextAwareEventListener6.getContext());
            return;
        }
        if (effect instanceof Effect.NotifyListener.RestoreStarted) {
            ContextAwareEventListener contextAwareEventListener7 = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener7 == null) {
                return;
            }
            contextAwareEventListener7.onRestoreStarted(contextAwareEventListener7.getContext());
            return;
        }
        if (effect instanceof Effect.NotifyListener.RestoreSucceeded) {
            ContextAwareEventListener contextAwareEventListener8 = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener8 == null) {
                return;
            }
            contextAwareEventListener8.onRestoreSuccess(((Effect.NotifyListener.RestoreSucceeded) effect).getProfile(), contextAwareEventListener8.getContext());
            return;
        }
        if (effect instanceof Effect.NotifyListener.RestoreFailed) {
            ContextAwareEventListener contextAwareEventListener9 = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener9 == null) {
                return;
            }
            contextAwareEventListener9.onRestoreFailure(((Effect.NotifyListener.RestoreFailed) effect).getError(), contextAwareEventListener9.getContext());
            return;
        }
        if (effect instanceof Effect.NotifyListener.FlowShown) {
            ContextAwareEventListener contextAwareEventListener10 = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener10 == null) {
                return;
            }
            contextAwareEventListener10.onFlowShown(contextAwareEventListener10.getContext());
            return;
        }
        if (effect instanceof Effect.NotifyListener.FlowClosed) {
            ContextAwareEventListener contextAwareEventListener11 = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener11 != null) {
                contextAwareEventListener11.onFlowClosed();
                return;
            }
            return;
        }
        if (effect instanceof Effect.NotifyListener.OnError) {
            ContextAwareEventListener contextAwareEventListener12 = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener12 == null) {
                return;
            }
            contextAwareEventListener12.onError(((Effect.NotifyListener.OnError) effect).getError(), contextAwareEventListener12.getContext());
            return;
        }
        if (effect instanceof Effect.NotifyListener.AnalyticEvent) {
            ContextAwareEventListener contextAwareEventListener13 = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener13 == null) {
                return;
            }
            Effect.NotifyListener.AnalyticEvent analyticEvent = (Effect.NotifyListener.AnalyticEvent) effect;
            contextAwareEventListener13.onAnalyticEvent(analyticEvent.getName(), analyticEvent.getParams(), contextAwareEventListener13.getContext());
            return;
        }
        if (effect instanceof Effect.NotifyListener.ShowAppRate) {
            ContextAwareEventListener contextAwareEventListener14 = (ContextAwareEventListener) this.listenerProvider.invoke();
            if (contextAwareEventListener14 == null) {
                return;
            }
            contextAwareEventListener14.onShowAppRate(contextAwareEventListener14.getContext());
            return;
        }
        if (!(effect instanceof Effect.NotifyListener.ShowRequestPermission) || (contextAwareEventListener = (ContextAwareEventListener) this.listenerProvider.invoke()) == null) {
            return;
        }
        Effect.NotifyListener.ShowRequestPermission showRequestPermission = (Effect.NotifyListener.ShowRequestPermission) effect;
        final String callbackId = showRequestPermission.getCallbackId();
        final String permission = showRequestPermission.getPermission();
        final Map<String, String> customArgs = showRequestPermission.getCustomArgs();
        contextAwareEventListener.onShowRequestPermission(permission, customArgs, new AdaptyFlowEventListener.PermissionCallback() { // from class: com.adapty.ui.internal.store.ListenerEffectHandler$handle$callback$1
            @Override // com.adapty.ui.listeners.AdaptyFlowEventListener.PermissionCallback
            public final void invoke(boolean z, String str) {
                String str2 = callbackId;
                if (str2 != null) {
                    dispatch.invoke(new Message.JSPermissionCallbackInvoked(str2, permission, customArgs, z, str));
                }
            }
        }, contextAwareEventListener.getContext());
    }
}
