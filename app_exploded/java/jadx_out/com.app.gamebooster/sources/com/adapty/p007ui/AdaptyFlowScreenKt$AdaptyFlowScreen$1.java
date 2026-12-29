package com.adapty.p007ui;

import android.app.Activity;
import android.content.Context;
import com.adapty.errors.AdaptyError;
import com.adapty.internal.p006di.Dependencies;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.FlowViewModel;
import com.adapty.p007ui.internal.p008ui.FlowViewModelArgs;
import com.adapty.p007ui.internal.p008ui.UserArgs;
import com.adapty.p007ui.internal.script.SDKGlobals;
import com.adapty.p007ui.internal.script.StateHandler;
import com.adapty.p007ui.internal.utils.FlowMode;
import com.adapty.p007ui.internal.utils.ProductLoadingFailureCallback;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.internal.utils.UtilsKt$withAdaptyUIActivated$2$1;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.adapty.p007ui.listeners.AdaptyUiTimerResolver;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C1033PU;
import p000.C11574jI1;
import p000.C13157t00;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC0966OU;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowScreenKt$AdaptyFlowScreen$1 extends EI0 implements Function1 {
    final /* synthetic */ Context $context;
    final /* synthetic */ AdaptyCustomAssets $customAssets;
    final /* synthetic */ AdaptyFlowEventListener $eventListener;
    final /* synthetic */ AdaptyUI.FlowConfiguration $flowConfiguration;
    final /* synthetic */ AdaptyFlowInsets $insets;
    final /* synthetic */ AdaptyUiObserverModeHandler $observerModeHandler;
    final /* synthetic */ List<AdaptyPaywallProduct> $products;
    final /* synthetic */ AdaptyUiTagResolver $tagResolver;
    final /* synthetic */ AdaptyUiTimerResolver $timerResolver;
    final /* synthetic */ FlowViewModel $viewModel;
    final /* synthetic */ FlowViewModelArgs $vmArgs;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.AdaptyFlowScreenKt$AdaptyFlowScreen$1$1 */
    public static final class C22031 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ Context $context;
        final /* synthetic */ AdaptyCustomAssets $customAssets;
        final /* synthetic */ AdaptyFlowEventListener $eventListener;
        final /* synthetic */ AdaptyUI.FlowConfiguration $flowConfiguration;
        final /* synthetic */ AdaptyFlowInsets $insets;
        final /* synthetic */ AdaptyUiObserverModeHandler $observerModeHandler;
        final /* synthetic */ List<AdaptyPaywallProduct> $products;
        final /* synthetic */ AdaptyUiTagResolver $tagResolver;
        final /* synthetic */ AdaptyUiTimerResolver $timerResolver;
        final /* synthetic */ FlowViewModel $viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22031(FlowViewModel flowViewModel, AdaptyUI.FlowConfiguration flowConfiguration, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, List<AdaptyPaywallProduct> list, Context context) {
            super(0);
            this.$viewModel = flowViewModel;
            this.$flowConfiguration = flowConfiguration;
            this.$eventListener = adaptyFlowEventListener;
            this.$insets = adaptyFlowInsets;
            this.$customAssets = adaptyCustomAssets;
            this.$tagResolver = adaptyUiTagResolver;
            this.$timerResolver = adaptyUiTimerResolver;
            this.$observerModeHandler = adaptyUiObserverModeHandler;
            this.$products = list;
            this.$context = context;
        }

        @Override // p000.InterfaceC13254te0
        public /* bridge */ /* synthetic */ Object invoke() {
            m36456invoke();
            return Ti2.f14964a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m36456invoke() {
            AdaptyFlowScreenKt$AdaptyFlowScreen$1.invoke$pushData(this.$viewModel, this.$flowConfiguration, this.$eventListener, this.$insets, this.$customAssets, this.$tagResolver, this.$timerResolver, this.$observerModeHandler, this.$products, this.$context);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowScreenKt$AdaptyFlowScreen$1(FlowViewModel flowViewModel, AdaptyUI.FlowConfiguration flowConfiguration, FlowViewModelArgs flowViewModelArgs, Context context, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, List<AdaptyPaywallProduct> list) {
        super(1);
        this.$viewModel = flowViewModel;
        this.$flowConfiguration = flowConfiguration;
        this.$vmArgs = flowViewModelArgs;
        this.$context = context;
        this.$eventListener = adaptyFlowEventListener;
        this.$insets = adaptyFlowInsets;
        this.$customAssets = adaptyCustomAssets;
        this.$tagResolver = adaptyUiTagResolver;
        this.$timerResolver = adaptyUiTimerResolver;
        this.$observerModeHandler = adaptyUiObserverModeHandler;
        this.$products = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$pushData(FlowViewModel flowViewModel, AdaptyUI.FlowConfiguration flowConfiguration, final AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, List<AdaptyPaywallProduct> list, final Context context) {
        flowViewModel.setNewData(UserArgs.INSTANCE.create$adapty_ui_release(flowConfiguration, adaptyFlowEventListener, adaptyFlowInsets, adaptyCustomAssets, adaptyUiTagResolver, adaptyUiTimerResolver, adaptyUiObserverModeHandler, list, new ProductLoadingFailureCallback() { // from class: com.adapty.ui.AdaptyFlowScreenKt$AdaptyFlowScreen$1$pushData$1
            @Override // com.adapty.p007ui.internal.utils.ProductLoadingFailureCallback
            public final boolean onLoadingProductsFailure(AdaptyError adaptyError) {
                AbstractC10379bz0.m10865q(adaptyError, "error");
                return AdaptyFlowEventListener.this.onLoadingProductsFailure(adaptyError, context);
            }
        }));
    }

    @Override // kotlin.jvm.functions.Function1
    public final InterfaceC0966OU invoke(C1033PU c1033pu) {
        Object m34972o;
        AbstractC10379bz0.m10865q(c1033pu, "$this$DisposableEffect");
        try {
            m34972o = (StateHandler) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(StateHandler.class), null);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            if (!(m31478a instanceof NullPointerException)) {
                throw m31478a;
            }
            UtilsKt.log(AdaptyLogLevel.WARN, UtilsKt$withAdaptyUIActivated$2$1.INSTANCE);
            UtilsKt.ensureAdaptyUIInitialized();
            m34972o = (StateHandler) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(StateHandler.class), null);
        }
        StateHandler stateHandler = (StateHandler) m34972o;
        UserArgs userArgs = (UserArgs) this.$viewModel.getDataState().getValue();
        AdaptyUI.FlowConfiguration viewConfig = userArgs != null ? userArgs.getViewConfig() : null;
        boolean configChangeHandoffPending = this.$viewModel.getConfigChangeHandoffPending();
        this.$viewModel.setConfigChangeHandoffPending(false);
        if (viewConfig != this.$flowConfiguration || this.$viewModel.getState() == null) {
            if (configChangeHandoffPending && viewConfig != null && AbstractC10379bz0.m10859k(viewConfig.getId(), this.$flowConfiguration.getId()) && this.$viewModel.getState() != null) {
                UtilsKt.adoptFlowStateForConfigChange(stateHandler, viewConfig, this.$flowConfiguration);
            }
            if (stateHandler.getStateOwner() != this.$flowConfiguration) {
                this.$viewModel.getDataState().setValue(null);
            }
            SDKGlobals sDKGlobals = SDKGlobals.INSTANCE;
            String buildSDKEnvJson = sDKGlobals.buildSDKEnvJson(this.$vmArgs.getMetaInfoRetriever(), this.$context, this.$flowConfiguration.getMode(), this.$flowConfiguration.getLocale(), this.$flowConfiguration.getLocalizationId(), this.$flowConfiguration.getIsRtl());
            FlowMode mode = this.$flowConfiguration.getMode();
            String buildStaticSDKProductsJson = mode instanceof FlowMode.Live ? sDKGlobals.buildStaticSDKProductsJson(((FlowMode.Live) mode).getFlow()) : sDKGlobals.buildSDKProductsJson(C13157t00.f57499a);
            AdaptyUI.FlowConfiguration flowConfiguration = this.$flowConfiguration;
            UtilsKt.initializeFlowStateAsync(stateHandler, flowConfiguration, buildSDKEnvJson, buildStaticSDKProductsJson, new C22031(this.$viewModel, flowConfiguration, this.$eventListener, this.$insets, this.$customAssets, this.$tagResolver, this.$timerResolver, this.$observerModeHandler, this.$products, this.$context));
        } else {
            invoke$pushData(this.$viewModel, this.$flowConfiguration, this.$eventListener, this.$insets, this.$customAssets, this.$tagResolver, this.$timerResolver, this.$observerModeHandler, this.$products, this.$context);
        }
        final Context context = this.$context;
        final FlowViewModel flowViewModel = this.$viewModel;
        return new InterfaceC0966OU() { // from class: com.adapty.ui.AdaptyFlowScreenKt$AdaptyFlowScreen$1$invoke$$inlined$onDispose$1
            @Override // p000.InterfaceC0966OU
            public void dispose() {
                Activity activityOrNull = UtilsKt.getActivityOrNull(context);
                if (activityOrNull == null || !activityOrNull.isChangingConfigurations()) {
                    return;
                }
                flowViewModel.setConfigChangeHandoffPending(true);
            }
        };
    }
}
