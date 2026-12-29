package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.internal.store.Effect;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.InterfaceC1218SG;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, m32050d2 = {"Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;", "Lcom/adapty/ui/internal/store/EffectHandler;", "LSG;", "scope", "", "flowKey", "<init>", "(LSG;Ljava/lang/String;)V", "Lcom/adapty/ui/internal/store/Effect;", "effect", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "handle", "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V", "LSG;", "Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ObserverModeEffectHandler implements EffectHandler {
    private final String flowKey;
    private final InterfaceC1218SG scope;

    public ObserverModeEffectHandler(InterfaceC1218SG interfaceC1218SG, String str) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        AbstractC10379bz0.m10865q(str, "flowKey");
        this.scope = interfaceC1218SG;
        this.flowKey = str;
    }

    @Override // com.adapty.p007ui.internal.store.EffectHandler
    public void handle(final Effect effect, final Function1 dispatch) {
        AbstractC10379bz0.m10865q(effect, "effect");
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        if (effect instanceof Effect.InitiateObserverModePurchase) {
            UtilsKt.log(AdaptyLogLevel.VERBOSE, new ObserverModeEffectHandler$handle$1(this));
            Effect.InitiateObserverModePurchase initiateObserverModePurchase = (Effect.InitiateObserverModePurchase) effect;
            initiateObserverModePurchase.getHandler().onPurchaseInitiated(initiateObserverModePurchase.getProduct(), new AdaptyUiObserverModeHandler.PurchaseStartCallback() { // from class: com.adapty.ui.internal.store.ObserverModeEffectHandler$handle$2
                @Override // com.adapty.ui.listeners.AdaptyUiObserverModeHandler.PurchaseStartCallback
                public final void invoke() {
                    InterfaceC1218SG interfaceC1218SG;
                    UtilsKt.log(AdaptyLogLevel.VERBOSE, new ObserverModeEffectHandler$handle$2$invoke$1(ObserverModeEffectHandler.this));
                    interfaceC1218SG = ObserverModeEffectHandler.this.scope;
                    AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new ObserverModeEffectHandler$handle$2$invoke$2(dispatch, effect, null), 3);
                }
            }, new AdaptyUiObserverModeHandler.PurchaseFinishCallback() { // from class: com.adapty.ui.internal.store.ObserverModeEffectHandler$handle$3
                @Override // com.adapty.ui.listeners.AdaptyUiObserverModeHandler.PurchaseFinishCallback
                public final void invoke() {
                    InterfaceC1218SG interfaceC1218SG;
                    UtilsKt.log(AdaptyLogLevel.VERBOSE, new ObserverModeEffectHandler$handle$3$invoke$1(ObserverModeEffectHandler.this));
                    interfaceC1218SG = ObserverModeEffectHandler.this.scope;
                    AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new ObserverModeEffectHandler$handle$3$invoke$2(dispatch, effect, null), 3);
                }
            });
        } else if (effect instanceof Effect.InitiateObserverModeRestore) {
            UtilsKt.log(AdaptyLogLevel.VERBOSE, new ObserverModeEffectHandler$handle$4(this));
            ((Effect.InitiateObserverModeRestore) effect).getRestoreHandler().onRestoreInitiated(new AdaptyUiObserverModeHandler.RestoreStartCallback() { // from class: com.adapty.ui.internal.store.ObserverModeEffectHandler$handle$5
                @Override // com.adapty.ui.listeners.AdaptyUiObserverModeHandler.RestoreStartCallback
                public final void invoke() {
                    InterfaceC1218SG interfaceC1218SG;
                    UtilsKt.log(AdaptyLogLevel.VERBOSE, new ObserverModeEffectHandler$handle$5$invoke$1(ObserverModeEffectHandler.this));
                    interfaceC1218SG = ObserverModeEffectHandler.this.scope;
                    AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new ObserverModeEffectHandler$handle$5$invoke$2(dispatch, null), 3);
                }
            }, new AdaptyUiObserverModeHandler.RestoreFinishCallback() { // from class: com.adapty.ui.internal.store.ObserverModeEffectHandler$handle$6
                @Override // com.adapty.ui.listeners.AdaptyUiObserverModeHandler.RestoreFinishCallback
                public final void invoke() {
                    InterfaceC1218SG interfaceC1218SG;
                    UtilsKt.log(AdaptyLogLevel.VERBOSE, new ObserverModeEffectHandler$handle$6$invoke$1(ObserverModeEffectHandler.this));
                    interfaceC1218SG = ObserverModeEffectHandler.this.scope;
                    AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new ObserverModeEffectHandler$handle$6$invoke$2(dispatch, null), 3);
                }
            });
        } else if (effect instanceof Effect.ObserverModeWarning) {
            UtilsKt.log(((Effect.ObserverModeWarning) effect).getLevel(), new ObserverModeEffectHandler$handle$7(this, effect));
        }
    }
}
