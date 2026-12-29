package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.store.FlowState;
import com.adapty.p007ui.internal.store.TextsState;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.C13157t00;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedTexts$1$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ FlowViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedTexts$1$1(FlowViewModel flowViewModel) {
        super(0);
        this.$viewModel = flowViewModel;
    }

    @Override // p000.InterfaceC13254te0
    public final Map<String, AdaptyUI.FlowConfiguration.TextItem> invoke() {
        TextsState texts;
        Map<String, AdaptyUI.FlowConfiguration.TextItem> items;
        FlowState state = this.$viewModel.getState();
        return (state == null || (texts = state.getTexts()) == null || (items = texts.getItems()) == null) ? C13157t00.f57499a : items;
    }
}
