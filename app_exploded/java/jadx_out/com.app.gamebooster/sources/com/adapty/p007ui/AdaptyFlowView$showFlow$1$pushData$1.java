package com.adapty.p007ui;

import android.content.Context;
import com.adapty.errors.AdaptyError;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.FlowViewModel;
import com.adapty.p007ui.internal.p008ui.UserArgs;
import com.adapty.p007ui.internal.utils.ProductLoadingFailureCallback;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.adapty.p007ui.listeners.AdaptyUiTimerResolver;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "()V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowView$showFlow$1$pushData$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ AdaptyCustomAssets $customAssets;
    final /* synthetic */ AdaptyFlowEventListener $eventListener;
    final /* synthetic */ AdaptyUI.FlowConfiguration $flowConfiguration;
    final /* synthetic */ AdaptyFlowInsets $insets;
    final /* synthetic */ AdaptyUiObserverModeHandler $observerModeHandler;
    final /* synthetic */ List<AdaptyPaywallProduct> $products;
    final /* synthetic */ AdaptyUiTagResolver $tagResolver;
    final /* synthetic */ AdaptyUiTimerResolver $timerResolver;
    final /* synthetic */ FlowViewModel $vm;
    final /* synthetic */ AdaptyFlowView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowView$showFlow$1$pushData$1(FlowViewModel flowViewModel, AdaptyUI.FlowConfiguration flowConfiguration, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, List<AdaptyPaywallProduct> list, AdaptyFlowView adaptyFlowView) {
        super(0);
        this.$vm = flowViewModel;
        this.$flowConfiguration = flowConfiguration;
        this.$eventListener = adaptyFlowEventListener;
        this.$insets = adaptyFlowInsets;
        this.$customAssets = adaptyCustomAssets;
        this.$tagResolver = adaptyUiTagResolver;
        this.$timerResolver = adaptyUiTimerResolver;
        this.$observerModeHandler = adaptyUiObserverModeHandler;
        this.$products = list;
        this.this$0 = adaptyFlowView;
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36459invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36459invoke() {
        FlowViewModel flowViewModel = this.$vm;
        UserArgs.Companion companion = UserArgs.INSTANCE;
        AdaptyUI.FlowConfiguration flowConfiguration = this.$flowConfiguration;
        final AdaptyFlowEventListener adaptyFlowEventListener = this.$eventListener;
        AdaptyFlowInsets adaptyFlowInsets = this.$insets;
        AdaptyCustomAssets adaptyCustomAssets = this.$customAssets;
        AdaptyUiTagResolver adaptyUiTagResolver = this.$tagResolver;
        AdaptyUiTimerResolver adaptyUiTimerResolver = this.$timerResolver;
        AdaptyUiObserverModeHandler adaptyUiObserverModeHandler = this.$observerModeHandler;
        List<AdaptyPaywallProduct> list = this.$products;
        final AdaptyFlowView adaptyFlowView = this.this$0;
        flowViewModel.setNewData(companion.create$adapty_ui_release(flowConfiguration, adaptyFlowEventListener, adaptyFlowInsets, adaptyCustomAssets, adaptyUiTagResolver, adaptyUiTimerResolver, adaptyUiObserverModeHandler, list, new ProductLoadingFailureCallback() { // from class: com.adapty.ui.AdaptyFlowView$showFlow$1$pushData$1.1
            @Override // com.adapty.p007ui.internal.utils.ProductLoadingFailureCallback
            public final boolean onLoadingProductsFailure(AdaptyError adaptyError) {
                AbstractC10379bz0.m10865q(adaptyError, "error");
                AdaptyFlowEventListener adaptyFlowEventListener2 = AdaptyFlowEventListener.this;
                Context context = adaptyFlowView.getContext();
                AbstractC10379bz0.m10864p(context, "context");
                return adaptyFlowEventListener2.onLoadingProductsFailure(adaptyError, context);
            }
        }));
    }
}
