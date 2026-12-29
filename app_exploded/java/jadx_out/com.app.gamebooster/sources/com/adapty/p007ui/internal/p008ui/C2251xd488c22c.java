package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.store.FlowState;
import com.adapty.p007ui.internal.store.TimerSetCommand;
import com.adapty.p007ui.internal.store.UiState;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.C13157t00;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedTimerCommands$1$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2251xd488c22c extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ FlowViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2251xd488c22c(FlowViewModel flowViewModel) {
        super(0);
        this.$viewModel = flowViewModel;
    }

    @Override // p000.InterfaceC13254te0
    public final Map<String, TimerSetCommand> invoke() {
        UiState ui;
        Map<String, TimerSetCommand> timerCommands;
        FlowState state = this.$viewModel.getState();
        return (state == null || (ui = state.getUi()) == null || (timerCommands = ui.getTimerCommands()) == null) ? C13157t00.f57499a : timerCommands;
    }
}
