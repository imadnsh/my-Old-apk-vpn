package com.adapty.p007ui;

import android.content.Context;
import com.adapty.internal.utils.MetaInfoRetriever;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.FlowViewModel;
import com.adapty.p007ui.internal.p008ui.FlowViewModelArgs;
import com.adapty.p007ui.internal.p008ui.UserArgs;
import com.adapty.p007ui.internal.script.SDKGlobals;
import com.adapty.p007ui.internal.script.StateHandler;
import com.adapty.p007ui.internal.utils.FlowMode;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.adapty.p007ui.listeners.AdaptyUiTimerResolver;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C13157t00;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "()V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowView$showFlow$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ FlowViewModelArgs $args;
    final /* synthetic */ AdaptyCustomAssets $customAssets;
    final /* synthetic */ AdaptyFlowEventListener $eventListener;
    final /* synthetic */ AdaptyUI.FlowConfiguration $flowConfiguration;
    final /* synthetic */ AdaptyFlowInsets $insets;
    final /* synthetic */ AdaptyUiObserverModeHandler $observerModeHandler;
    final /* synthetic */ List<AdaptyPaywallProduct> $products;
    final /* synthetic */ AdaptyUiTagResolver $tagResolver;
    final /* synthetic */ AdaptyUiTimerResolver $timerResolver;
    final /* synthetic */ AdaptyFlowView this$0;

    @Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "()V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.AdaptyFlowView$showFlow$1$1 */
    public static final class C22041 extends EI0 implements InterfaceC13254te0 {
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
        public C22041(AdaptyFlowView adaptyFlowView, FlowViewModel flowViewModel, AdaptyUI.FlowConfiguration flowConfiguration, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, List<AdaptyPaywallProduct> list) {
            super(0);
            this.this$0 = adaptyFlowView;
            this.$vm = flowViewModel;
            this.$flowConfiguration = flowConfiguration;
            this.$eventListener = adaptyFlowEventListener;
            this.$insets = adaptyFlowInsets;
            this.$customAssets = adaptyCustomAssets;
            this.$tagResolver = adaptyUiTagResolver;
            this.$timerResolver = adaptyUiTimerResolver;
            this.$observerModeHandler = adaptyUiObserverModeHandler;
            this.$products = list;
        }

        @Override // p000.InterfaceC13254te0
        public /* bridge */ /* synthetic */ Object invoke() {
            m36458invoke();
            return Ti2.f14964a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m36458invoke() {
            AdaptyFlowView$showFlow$1.invoke$pushData(this.this$0, this.$vm, this.$flowConfiguration, this.$eventListener, this.$insets, this.$customAssets, this.$tagResolver, this.$timerResolver, this.$observerModeHandler, this.$products);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowView$showFlow$1(AdaptyFlowView adaptyFlowView, AdaptyUI.FlowConfiguration flowConfiguration, FlowViewModelArgs flowViewModelArgs, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, List<AdaptyPaywallProduct> list) {
        super(0);
        this.this$0 = adaptyFlowView;
        this.$flowConfiguration = flowConfiguration;
        this.$args = flowViewModelArgs;
        this.$eventListener = adaptyFlowEventListener;
        this.$insets = adaptyFlowInsets;
        this.$customAssets = adaptyCustomAssets;
        this.$tagResolver = adaptyUiTagResolver;
        this.$timerResolver = adaptyUiTimerResolver;
        this.$observerModeHandler = adaptyUiObserverModeHandler;
        this.$products = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$pushData(AdaptyFlowView adaptyFlowView, FlowViewModel flowViewModel, AdaptyUI.FlowConfiguration flowConfiguration, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, List<AdaptyPaywallProduct> list) {
        adaptyFlowView.runOnceWhenAttached(new AdaptyFlowView$showFlow$1$pushData$1(flowViewModel, flowConfiguration, adaptyFlowEventListener, adaptyFlowInsets, adaptyCustomAssets, adaptyUiTagResolver, adaptyUiTimerResolver, adaptyUiObserverModeHandler, list, adaptyFlowView));
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36457invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36457invoke() {
        FlowViewModel viewModel;
        StateHandler stateHandler;
        StateHandler stateHandler2;
        StateHandler stateHandler3;
        viewModel = this.this$0.getViewModel();
        if (viewModel == null) {
            return;
        }
        UserArgs userArgs = (UserArgs) viewModel.getDataState().getValue();
        AdaptyUI.FlowConfiguration viewConfig = userArgs != null ? userArgs.getViewConfig() : null;
        boolean configChangeHandoffPending = viewModel.getConfigChangeHandoffPending();
        viewModel.setConfigChangeHandoffPending(false);
        if (viewConfig == this.$flowConfiguration && viewModel.getState() != null) {
            invoke$pushData(this.this$0, viewModel, this.$flowConfiguration, this.$eventListener, this.$insets, this.$customAssets, this.$tagResolver, this.$timerResolver, this.$observerModeHandler, this.$products);
            return;
        }
        if (configChangeHandoffPending && viewConfig != null && AbstractC10379bz0.m10859k(viewConfig.getId(), this.$flowConfiguration.getId()) && viewModel.getState() != null) {
            stateHandler3 = this.this$0.getStateHandler();
            UtilsKt.adoptFlowStateForConfigChange(stateHandler3, viewConfig, this.$flowConfiguration);
        }
        stateHandler = this.this$0.getStateHandler();
        if (stateHandler.getStateOwner() != this.$flowConfiguration) {
            viewModel.getDataState().setValue(null);
        }
        SDKGlobals sDKGlobals = SDKGlobals.INSTANCE;
        MetaInfoRetriever metaInfoRetriever = this.$args.getMetaInfoRetriever();
        Context context = this.this$0.getContext();
        AbstractC10379bz0.m10864p(context, "context");
        String buildSDKEnvJson = sDKGlobals.buildSDKEnvJson(metaInfoRetriever, context, this.$flowConfiguration.getMode(), this.$flowConfiguration.getLocale(), this.$flowConfiguration.getLocalizationId(), this.$flowConfiguration.getIsRtl());
        FlowMode mode = this.$flowConfiguration.getMode();
        String buildStaticSDKProductsJson = mode instanceof FlowMode.Live ? sDKGlobals.buildStaticSDKProductsJson(((FlowMode.Live) mode).getFlow()) : sDKGlobals.buildSDKProductsJson(C13157t00.f57499a);
        stateHandler2 = this.this$0.getStateHandler();
        AdaptyUI.FlowConfiguration flowConfiguration = this.$flowConfiguration;
        UtilsKt.initializeFlowStateAsync(stateHandler2, flowConfiguration, buildSDKEnvJson, buildStaticSDKProductsJson, new C22041(this.this$0, viewModel, flowConfiguration, this.$eventListener, this.$insets, this.$customAssets, this.$tagResolver, this.$timerResolver, this.$observerModeHandler, this.$products));
    }
}
