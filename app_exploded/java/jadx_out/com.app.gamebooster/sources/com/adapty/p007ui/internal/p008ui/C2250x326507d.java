package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.store.FlowState;
import com.adapty.p007ui.internal.store.ScrollCommand;
import com.adapty.p007ui.internal.store.UiState;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedScrollCommand$1$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2250x326507d extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ FlowViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2250x326507d(FlowViewModel flowViewModel) {
        super(0);
        this.$viewModel = flowViewModel;
    }

    @Override // p000.InterfaceC13254te0
    public final ScrollCommand invoke() {
        UiState ui;
        FlowState state = this.$viewModel.getState();
        if (state == null || (ui = state.getUi()) == null) {
            return null;
        }
        return ui.getScrollCommand();
    }
}
