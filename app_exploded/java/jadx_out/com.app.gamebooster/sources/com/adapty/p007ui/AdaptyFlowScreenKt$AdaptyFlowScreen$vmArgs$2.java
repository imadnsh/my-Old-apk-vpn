package com.adapty.p007ui;

import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.adapty.p007ui.listeners.AdaptyUiTimerResolver;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.Cg2;
import p000.EI0;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2 extends EI0 implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ AdaptyCustomAssets $customAssets;
    final /* synthetic */ AdaptyFlowEventListener $eventListener;
    final /* synthetic */ AdaptyUI.FlowConfiguration $flowConfiguration;
    final /* synthetic */ AdaptyFlowInsets $insets;
    final /* synthetic */ AdaptyUiObserverModeHandler $observerModeHandler;
    final /* synthetic */ List<AdaptyPaywallProduct> $products;
    final /* synthetic */ AdaptyUiTagResolver $tagResolver;
    final /* synthetic */ AdaptyUiTimerResolver $timerResolver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2(AdaptyUI.FlowConfiguration flowConfiguration, List<AdaptyPaywallProduct> list, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, int i, int i2) {
        super(2);
        this.$flowConfiguration = flowConfiguration;
        this.$products = list;
        this.$eventListener = adaptyFlowEventListener;
        this.$insets = adaptyFlowInsets;
        this.$customAssets = adaptyCustomAssets;
        this.$tagResolver = adaptyUiTagResolver;
        this.$timerResolver = adaptyUiTimerResolver;
        this.$observerModeHandler = adaptyUiObserverModeHandler;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        AdaptyFlowScreenKt.AdaptyFlowScreen(this.$flowConfiguration, this.$products, this.$eventListener, this.$insets, this.$customAssets, this.$tagResolver, this.$timerResolver, this.$observerModeHandler, interfaceC1537XB, Cg2.m1345r0(this.$$changed | 1), this.$$default);
    }
}
